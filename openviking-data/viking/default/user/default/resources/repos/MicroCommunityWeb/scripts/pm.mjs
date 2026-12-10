#!/usr/bin/env node
/**
 * pm.mjs —— 开发服务器（vite dev）启动器：bun 优先，自动回退 npm
 *
 * 目标：本机装了 bun 就用 bun 起 dev server；没装 bun 的团队成员
 * 执行同样的 `npm run dev` 会自动回退到 node/npm，无需任何改动或配置。
 *
 * 仅作用于开发服务器，不影响 build / test 等打包流程。
 *
 * 用法：
 *   node scripts/pm.mjs <task> [args...]     执行 dev（默认）或任意 npm script
 *
 * 工作目录解析顺序：
 *   1. PM_WORKSPACE=<目录>        显式指定（相对于仓库根）
 *   2. 仓库根自身就是应用（package.json 无 workspaces 且有 dev 脚本）
 *   3. package.json 的 workspaces[0]（取第一个匹配到的 workspace 目录）
 *   4. 兜底 zhi2-web-admin
 *
 * 环境变量：
 *   PM=npm|bun       强制指定包管理器（默认：检测到 bun 用 bun，否则 npm）
 *   BUN_RUNTIME=1    用 bun 运行时执行 vite（bun --bun run dev），默认仅用 bun 调度、vite 仍由 node 运行
 *   PM_DRY_RUN=1     只打印将要执行的命令，不真正执行
 *   PM_WORKSPACE=xx  指定 workspace 目录（默认自动探测）
 */
import { spawnSync } from 'node:child_process'
import fs from 'node:fs'
import path from 'node:path'
import { fileURLToPath } from 'node:url'

const ROOT = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..')
const WIN = process.platform === 'win32'

/** 读取并解析 JSON，失败返回 null */
function readJson(file) {
  try {
    return JSON.parse(fs.readFileSync(file, 'utf8'))
  } catch {
    return null
  }
}

/** 解析实际执行目录：优先 PM_WORKSPACE，其次 workspaces[0]，再兜底 zhi2-web-admin */
function resolveWorkspace() {
  const forced = (process.env.PM_WORKSPACE || '').trim()
  if (forced) {
    const dir = path.resolve(ROOT, forced)
    if (!fs.existsSync(path.join(dir, 'package.json'))) {
      fail(`PM_WORKSPACE=${forced}，但 ${dir} 下没有 package.json`)
    }
    return dir
  }

  const rootPkg = readJson(path.join(ROOT, 'package.json'))
  const workspaces = Array.isArray(rootPkg?.workspaces) ? rootPkg.workspaces : []

  for (const entry of workspaces) {
    // 支持 glob（apps/* 之类），逐个展开取第一个存在的
    const candidates = entry.includes('*')
      ? fs
          .readdirSync(ROOT, { withFileTypes: true })
          .filter((d) => d.isDirectory())
          .map((d) => d.name)
          .filter((name) => new RegExp(`^${entry.replace(/[.+?^${}()|[\]\\]/g, '\\$&').replace(/\*/g, '[^/]+')}$`).test(name))
      : [entry]

    for (const candidate of candidates) {
      const dir = path.resolve(ROOT, candidate)
      if (fs.existsSync(path.join(dir, 'package.json'))) return dir
    }
  }

  // 仓库根自身就是应用
  if (rootPkg?.scripts?.dev && !workspaces.length) return ROOT

  const fallback = path.join(ROOT, 'zhi2-web-admin')
  if (fs.existsSync(path.join(fallback, 'package.json'))) return fallback
  return ROOT
}

function usage() {
  console.log(`pm.mjs —— dev server 启动器（bun 优先、npm 兜底）

用法:
  node scripts/pm.mjs [task] [args...]   # task 默认 dev

环境变量:
  PM=npm|bun        强制指定包管理器（默认: 有 bun 用 bun，否则 npm）
  BUN_RUNTIME=1     使用 bun 运行时执行 vite（bun --bun run dev）
  PM_DRY_RUN=1      只打印命令，不执行
  PM_WORKSPACE=xx   指定 workspace 目录（默认自动探测）

示例:
  npm run dev                     # 自动选择 bun 或 npm
  npm run dev:npm                 # 强制走 npm
  npm run dev -- --port 8080      # 透传参数给 vite`)
}

function fail(msg) {
  console.error(`[pm] ${msg}`)
  process.exit(1)
}

function hasBun() {
  const r = spawnSync('bun', ['--version'], { stdio: 'ignore', shell: WIN })
  return r.status === 0
}

function resolveRunner() {
  const force = (process.env.PM || '').trim().toLowerCase()
  if (force === 'npm') return 'npm'
  if (force === 'bun') {
    if (!hasBun()) fail('PM=bun，但未检测到 bun。安装：https://bun.sh')
    return 'bun'
  }
  return hasBun() ? 'bun' : 'npm'
}

const argv = process.argv.slice(2)
if (argv[0] === '-h' || argv[0] === '--help') {
  usage()
  process.exit(0)
}

const WORKSPACE = resolveWorkspace()
const pm = resolveRunner()
const [task = 'dev', ...rawRest] = argv
// 允许 `pm.mjs dev -- --port 8080` 这种写法，避免出现双重 `--`
const rest = rawRest[0] === '--' ? rawRest.slice(1) : rawRest

let cmd
let args
if (pm === 'bun') {
  cmd = 'bun'
  args = [...(process.env.BUN_RUNTIME === '1' ? ['--bun'] : []), 'run', task, ...rest]
} else {
  cmd = 'npm'
  args = ['run', task, ...(rest.length ? ['--', ...rest] : [])]
}

// 与 npm run 行为保持一致：把根目录与子目录的 node_modules/.bin 都注入 PATH
const env = {
  ...process.env,
  PATH: [
    path.join(WORKSPACE, 'node_modules', '.bin'),
    path.join(ROOT, 'node_modules', '.bin'),
    process.env.PATH || '',
  ].join(path.delimiter),
}

if (process.env.PM_DRY_RUN === '1') {
  console.log(`[pm] runner=${pm} cwd=${WORKSPACE}`)
  console.log(`[pm] ${cmd} ${args.join(' ')}`)
  process.exit(0)
}

console.log(`[pm] ${task} via ${pm}（${path.relative(ROOT, WORKSPACE) || '.'}）`)
const res = spawnSync(cmd, args, { cwd: WORKSPACE, stdio: 'inherit', shell: WIN, env })
if (res.error) fail(`执行失败: ${res.error.message}`)
process.exit(res.status ?? 1)
