#!/usr/bin/env node
/**
 * 真实站点登录/退出稳定性连测（默认 10 轮）。
 * 凭据从环境变量 CAPTCHA_PASSWORD 读取（由调用方从隐私引用解析后注入，不落盘）。
 * 用法: CAPTCHA_PASSWORD=... node captcha-login.bench.mjs --base http://localhost:8165 --user zsbase --rounds 10 --logout --json
 */
import { parseLoginArgs, loginOnce, logoutOnce } from './captcha-login.mjs'

const cfg = parseLoginArgs(process.argv.slice(2))
if (!cfg.base || !cfg.user || !cfg.password) {
  console.error('[bench] need --base --user and CAPTCHA_PASSWORD')
  process.exit(1)
}

const rounds = []
const t0 = Date.now()
for (let r = 1; r <= cfg.rounds; r++) {
  const start = Date.now()
  const login = await loginOnce(cfg)
  const item = { round: r, login: { ok: login.ok, attempt: login.attempt ?? login.attempts, errs: login.errs }, ms: Date.now() - start }
  if (login.ok && cfg.wantLogout) item.logout = await logoutOnce(cfg, login.token)
  rounds.push(item)
  if (!cfg.wantJson) console.log(`round ${r}: login=${login.ok ? 'OK' : 'FAIL'}(try ${item.login.attempt}) logout=${item.logout ? (item.logout.ok ? 'OK' : 'FAIL') : 'skip'} ${item.ms}ms`)
}
const ok = rounds.filter(x => x.login.ok && (!cfg.wantLogout || x.logout?.ok)).length
const summary = {
  total: cfg.rounds, ok, failed: cfg.rounds - ok, rate: +(ok / cfg.rounds).toFixed(3),
  totalMs: Date.now() - t0,
  avgAttempts: +(rounds.reduce((s, x) => s + x.login.attempt, 0) / cfg.rounds).toFixed(2),
  rounds
}
if (cfg.wantJson) console.log(JSON.stringify(summary))
else console.log(`\nsuccess ${ok}/${cfg.rounds} (${(summary.rate * 100).toFixed(0)}%), avg solves=${summary.avgAttempts}, total=${summary.totalMs}ms`)
process.exitCode = ok === cfg.rounds ? 0 : 2
