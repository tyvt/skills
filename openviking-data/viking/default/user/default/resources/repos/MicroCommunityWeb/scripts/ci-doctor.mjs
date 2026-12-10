#!/usr/bin/env node
/**
 * ci-doctor.mjs —— CI 依赖环境自检
 *
 * 目标：当构建报「找不到 vite」这类依赖缺失错误时，用一条命令看清
 * 到底是哪一环没到位：工作目录结构、lockfile、node_modules、关键依赖。
 *
 * 用法：
 *   node scripts/ci-doctor.mjs
 *
 * 退出码：0 = 一切就绪，1 = 有问题（日志里会写明具体缺什么）
 */
import fs from 'node:fs'
import path from 'node:path'
import { fileURLToPath } from 'node:url'

const ROOT = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..')

const problems = []

function log(label, value) {
  console.log(`  ${label}: ${value}`)
}

function section(title) {
  console.log(`\n=== ${title} ===`)
}

function readJson(file) {
  try {
    return JSON.parse(fs.readFileSync(file, 'utf8'))
  } catch {
    return null
  }
}

/**
 * 找子应用目录：优先取根 package.json 的 workspaces（支持 apps/* 这类 glob）；
 * 单包仓库（没有 workspaces）返回 ROOT 自身；都找不到返回 null。
 */
function resolveAppDir() {
  const rootPkg = readJson(path.join(ROOT, 'package.json'))
  const workspaces = Array.isArray(rootPkg?.workspaces) ? rootPkg.workspaces.map(String) : []
  if (workspaces.length === 0) return ROOT

  for (const ws of workspaces) {
    const star = ws.indexOf('*')
    if (star !== -1) {
      const baseDir = path.join(ROOT, ws.slice(0, star).replace(/\/+$/, ''))
      if (!fs.existsSync(baseDir)) continue
      for (const entry of fs.readdirSync(baseDir, { withFileTypes: true })) {
        if (!entry.isDirectory() || entry.name === 'node_modules') continue
        const dir = path.join(baseDir, entry.name)
        if (fs.existsSync(path.join(dir, 'package.json'))) return dir
      }
      continue
    }
    const dir = path.join(ROOT, ws)
    if (fs.existsSync(path.join(dir, 'package.json'))) return dir
  }
  return null
}

const APP = resolveAppDir()
const isSingle = APP === ROOT

function checkPkg(name, dir) {
  const pkgFile = path.join(dir, 'package.json')
  const pkg = readJson(pkgFile)
  if (!pkg) {
    log(name, `缺少或无法解析 ${pkgFile}`)
    problems.push(`${name} 缺少 package.json`)
    return null
  }
  const nm = path.join(dir, 'node_modules')
  const hasNm = fs.existsSync(nm)
  log(name, `package.json 存在，node_modules ${hasNm ? '存在' : '不存在'}`)
  return { pkg, hasNm, dir }
}

/**
 * 判断包管理器：package.json 的 packageManager 字段优先，其次看 lockfile 特征。
 * monorepo（如 pnpm workspace）不能一律用 npm ci 校验。
 */
function detectPM() {
  const buildSh = path.join(ROOT, 'build.sh')
  if (fs.existsSync(buildSh)) {
    const s = fs.readFileSync(buildSh, 'utf8')
    if (/\bpnpm\b/.test(s)) return 'pnpm'
    if (/\bbun\b/.test(s)) return 'bun'
    if (/\bnpm\s+(install|ci)\b/.test(s)) return 'npm'
  }
  const pkg = readJson(path.join(ROOT, 'package.json'))
  if (fs.existsSync(path.join(ROOT, 'package-lock.json'))) return 'npm'
  if (fs.existsSync(path.join(ROOT, 'pnpm-lock.yaml'))) return 'pnpm'
  if (fs.existsSync(path.join(ROOT, 'yarn.lock'))) return 'yarn'
  const declared = String(pkg?.packageManager || '')
  if (declared.startsWith('pnpm@')) return 'pnpm'
  if (declared.startsWith('yarn@')) return 'yarn'
  if (declared.startsWith('npm@')) return 'npm'
  if (fs.existsSync(path.join(ROOT, 'pnpm-workspace.yaml'))) return 'pnpm'
  return 'npm'
}

const LOCK_BY_PM = { npm: 'package-lock.json', pnpm: 'pnpm-lock.yaml', yarn: 'yarn.lock', bun: 'bun.lock' }

console.log('[ci-doctor] 依赖环境自检')
console.log(`  node: ${process.version}`)
console.log(`  cwd: ${process.cwd()}`)
console.log(`  仓库根: ${ROOT}`)

section('仓库结构')
log('根 package.json', fs.existsSync(path.join(ROOT, 'package.json')) ? '存在' : '缺失')
if (isSingle) {
  log('仓库类型', '单包（无 workspaces）')
} else if (APP) {
  log('子应用目录', `${path.basename(APP)}（存在）`)
  log('子应用是否为 git 子模块', fs.existsSync(path.join(APP, '.git')) ? '是（应已 checkout）' : '否/未初始化')
} else {
  log('子应用目录', 'workspaces 里声明的目录都不存在')
  problems.push('workspaces 声明的子应用目录缺失，说明 git 子模块没有 checkout')
}

section('lockfile')
const pm = detectPM()
log('包管理器', pm)
for (const f of ['package-lock.json', 'pnpm-lock.yaml', 'yarn.lock', 'bun.lock']) {
  const p = path.join(ROOT, f)
  log(f, fs.existsSync(p) ? `存在（${(fs.statSync(p).size / 1024).toFixed(0)}KB）` : '不存在')
}
if (!fs.existsSync(path.join(ROOT, LOCK_BY_PM[pm]))) {
  problems.push(`根目录没有 ${LOCK_BY_PM[pm]}（${pm}），CI 装不出确定版本的依赖`)
}

section('依赖安装')
const rootInfo = checkPkg('根目录', ROOT)
const appInfo = isSingle ? rootInfo : APP ? checkPkg(path.basename(APP), APP) : null
if (rootInfo && !rootInfo.hasNm) problems.push('根目录没有 node_modules（依赖未安装）')

// vite 可能被提升到根 node_modules（workspaces 的正常行为）
const dirs = [ROOT]
if (!isSingle && APP) dirs.unshift(APP)
const candidates = dirs.map((d) => path.join(d, 'node_modules', 'vite', 'package.json'))
let found = null
for (const c of candidates) {
  const v = readJson(c)
  if (v) {
    found = { version: v.version, file: c }
    break
  }
}
if (found) {
  log('实际可用的 vite', `${found.version} -> ${path.dirname(found.file)}`)
  const declared = appInfo?.pkg?.devDependencies?.vite ?? rootInfo?.pkg?.devDependencies?.vite
  log('package.json 声明', declared ?? '未声明')
  if (declared && found.version !== String(declared).replace(/^[\^~=]/, '')) {
    problems.push(`vite 版本不一致：实际 ${found.version}，声明 ${declared}`)
  }
} else {
  log('实际可用的 vite', '未找到')
  problems.push('项目内没有 vite（注意：不要用 npm install --omit=dev）')
}

section('关键构建依赖')
for (const dep of ['vite', '@vitejs/plugin-vue2', 'sass', 'unocss', 'rollup']) {
  let hit = null
  for (const d of dirs) {
    const j = readJson(path.join(d, 'node_modules', dep, 'package.json'))
    if (j) {
      hit = j
      break
    }
  }
  log(dep, hit ? hit.version : '缺失')
}

section('环境变量')
for (const key of ['NODE_ENV', 'NODE_OPTIONS', 'npm_config_production', 'npm_config_omit', 'CI']) {
  const v = process.env[key]
  if (v !== undefined) log(key, v)
}
if (process.env.NODE_ENV === 'production') {
  problems.push('NODE_ENV=production 会导致 npm 跳过 devDependencies（vite 就装不上）')
}
if (process.env.npm_config_production === 'true' || /dev/.test(process.env.npm_config_omit || '')) {
  problems.push('npm 配置要求省略 devDependencies，vite 会被跳过')
}

section('结论')
if (problems.length === 0) {
  console.log('  依赖环境就绪，可以执行构建。')
  process.exit(0)
}
console.log('  发现以下问题：')
for (const p of problems) console.log(`   - ${p}`)
console.log('\n  建议在【仓库根目录】执行：')
console.log('    git submodule sync --recursive && git submodule update --init --recursive')
console.log(`    ${pm === 'pnpm' ? 'pnpm install --frozen-lockfile' : pm === 'yarn' ? 'yarn install --frozen-lockfile' : pm === 'bun' ? 'bun install --frozen-lockfile' : 'npm ci        # 或 node scripts/install.mjs'}`)
process.exit(1)
