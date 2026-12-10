/**
 * dsh-orchestrator 配置校验。
 *
 * 故意不依赖 @deepseek-ai/schemastery：本插件装在 profile 之外，拿不到那个包，
 * import 会让整行加载失败、profile 起不来。cordis 认 Standard Schema 协议
 * （对象上有 ~standard.validate()，同步返回 { value } 或 { issues }），手写小实现。
 *
 * @module dsh-orchestrator/config
 */

export const DEFAULTS = {
  pythonExe: 'python',
  projectDir: '',
  timeoutMs: 300000,
  // 分段/停滞检测：子进程超过该毫秒数无任何 stdout/stderr 新输出即判定卡住。
  // 0 表示关闭停滞检测（仅受 timeoutMs 约束），保持向后兼容。
  stallMs: 120000,
  // 软上限告警线：单次调用耗时到点仅在日志输出 [orchestrate/warn]，不 kill、不改返回。
  // 0 表示关闭告警。默认 240000（依据 full 实测 P90=242s 取略低告警线）。
  warnCapMs: 240000,
  verbose: false,
}

function positive(value, fallback) {
  const number = Number(value)
  return Number.isFinite(number) && number > 0 ? Math.floor(number) : fallback
}

function validate(input) {
  const source = input === null || input === undefined ? {} : input
  if (typeof source !== 'object' || Array.isArray(source)) {
    return { issues: [{ message: 'orchestrator: config must be an object' }] }
  }
  const projectDir = typeof source.projectDir === 'string' ? source.projectDir.trim() : ''
  if (projectDir === '') {
    return { issues: [{ message: 'orchestrator: projectDir is required (path to langgraph-orchestrator)' }] }
  }
  const pythonExe = typeof source.pythonExe === 'string' && source.pythonExe.trim() !== ''
    ? source.pythonExe.trim()
    : DEFAULTS.pythonExe
  // stallMs：允许 0（显式关闭）或以正整数覆盖；缺省回落 DEFAULTS.stallMs。
  const stallSource = Number(source.stallMs)
  const stallMs = Number.isFinite(stallSource) && stallSource >= 0
    ? Math.floor(stallSource)
    : DEFAULTS.stallMs
  // warnCapMs：允许 0（关闭告警）或正整数覆盖；缺省回落 DEFAULTS.warnCapMs。
  const warnSource = Number(source.warnCapMs)
  const warnCapMs = Number.isFinite(warnSource) && warnSource >= 0
    ? Math.floor(warnSource)
    : DEFAULTS.warnCapMs
  return {
    value: {
      pythonExe,
      projectDir,
      timeoutMs: positive(source.timeoutMs, DEFAULTS.timeoutMs),
      stallMs,
      warnCapMs,
      verbose: source.verbose === true,
    },
  }
}

export const Config = {
  '~standard': {
    version: 1,
    vendor: 'dsh-orchestrator',
    validate,
  },
}
