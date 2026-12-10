#!/usr/bin/env node
/**
 * install.mjs —— 依赖安装启动器：bun 优先，自动回退 npm
 *
 * 目标：本机装了 bun 就用 bun 安装依赖；没装 bun 的团队成员
 * 执行同样的 `npm run install-dependencies` 会自动回退到 npm，无需任何改动。
 *
 * 用法：
 *   node scripts/install.mjs [args...]     在仓库根目录安装全部 workspace 依赖
 *
 * 环境变量：
 *   PM=npm|bun       强制指定包管理器（默认：检测到 bun 用 bun，否则 npm）
 *   PM_DRY_RUN=1     只打印将要执行的命令，不真正执行
 *   INSTALL_RUN_SCRIPTS=1  安装后执行 lifecycle（默认跳过 prepare/husky 等，避免依赖未装全时失败）
 */
import { spawnSync } from 'node:child_process'
import path from 'node:path'
import { fileURLToPath } from 'node:url'

const ROOT = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..')
const WIN = process.platform === 'win32'

function usage() {
  console.log(`install.mjs —— 依赖安装启动器（bun 优先、npm 兜底）

用法:
  node scripts/install.mjs [args...]   # 在仓库根目录安装全部 workspace 依赖

环境变量:
  PM=npm|bun    强制指定包管理器（默认: 有 bun 用 bun，否则 npm）
  PM_DRY_RUN=1  只打印命令，不执行

示例:
  npm run install-dependencies        # 自动选择 bun 或 npm
  PM=npm node scripts/install.mjs     # 强制走 npm`)
}

function fail(msg) {
  console.error(`[install] ${msg}`)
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
// 允许 `install.mjs -- --force` 这种写法，避免出现双重 `--`
const rawArgs = argv[0] === '--' ? argv.slice(1) : argv

/**
 * npm 执行 `npm run xxx --no-audit --no-fund` 时，会把这些 CLI 配置原样追加到
 * 脚本命令后面。它们不是要安装的包名，直接透传给 `npm install` 会被当成包去
 * registry 查找，报 E404 '--no-fund@*'，导致依赖一个都没装上。
 *
 * 这里把「配置类」参数过滤掉（npm install 默认就在 .npmrc / 环境变量里读这些配置），
 * 只把真正的安装目标（包名、版本、路径等）留给 npm install。
 */
const npmConfigFlags = new Set([
  '--no-audit',
  '--audit',
  '--no-fund',
  '--fund',
  '--no-color',
  '--color',
  '--no-progress',
  '--progress',
  '--no-update-notifier',
  '--update-notifier',
  '--dry-run',
  '--no-save',
  '--save',
])

function splitArgs(list) {
  const targets = []
  const forwarded = []
  for (let i = 0; i < list.length; i++) {
    const arg = list[i]
    if (npmConfigFlags.has(arg)) {
      forwarded.push(arg)
      continue
    }
    // --loglevel=error / --loglevel error 这类带值配置
    if (/^--(loglevel|registry|cache|prefix|userconfig|globalconfig)(=|$)/.test(arg)) {
      forwarded.push(arg)
      if (!arg.includes('=') && i + 1 < list.length) forwarded.push(list[++i])
      continue
    }
    targets.push(arg)
  }
  return { targets, forwarded }
}

const { targets, forwarded } = splitArgs(rawArgs)
if (forwarded.length) {
  console.log(`[install] 已忽略 npm 配置类参数：${forwarded.join(' ')}`)
}

const pm = resolveRunner()

const runScripts = process.env.INSTALL_RUN_SCRIPTS === '1'

let cmd
let args
if (pm === 'bun') {
  // bun install 支持 workspace；-f 与 npm 的 --force 等价（强制重装）
  cmd = 'bun'
  args = ['install', '-f', ...(runScripts ? [] : ['--ignore-scripts']), ...targets]
} else {
  cmd = 'npm'
  args = ['install', '-f', ...(runScripts ? [] : ['--ignore-scripts']), ...targets]
}

if (process.env.PM_DRY_RUN === '1') {
  console.log(`[install] runner=${pm} cwd=${ROOT}`)
  console.log(`[install] ${cmd} ${args.join(' ')}`)
  process.exit(0)
}

console.log(`[install] install via ${pm}（${ROOT}）`)
const res = spawnSync(cmd, args, { cwd: ROOT, stdio: 'inherit', shell: WIN })
if (res.error) fail(`执行失败: ${res.error.message}`)
process.exit(res.status ?? 1)
