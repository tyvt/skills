#!/usr/bin/env node
/**
 * 一条命令完成「取码 → 识别 → 登录 → 判 token → 可选退出」闭环。
 * 关键点：uuid 与图片来自同一个 /code 响应；识别走 stdin base64（不落盘）；
 * 空答案直接换图，不吞 stderr；失败重试上限可配。
 *
 * 用法:
 *   node captcha-login.mjs --base http://localhost:8165 --user zsbase \
 *     --password-ref '{{ov_privacy:...}}' [--rounds 1] [--logout] [--json]
 *
 * 参数:
 *   --base URL            站点根地址（必填）
 *   --user USER           登录账号
 *   --password PASS       明文密码（临时，仅内存；优先用 --password-ref）
 *   --password-ref REF    OpenViking 隐私引用（本脚本不解析，需外部注入 env CAPTCHA_PASSWORD）
 *   --code-path PATH      取码路径，默认 /api/v2.0/code
 *   --login-path PATH     登录路径，默认 /api/v2.0/security/auth/userLogin
 *   --logout-path PATH    退出路径，默认 /api/v2.0/security/auth/logout
 *   --rounds N            登录+退出循环次数，默认 1
 *   --max-attempts N      单次登录内识别重试上限，默认 5
 *   --aes KEY:IV          AES-CBC 密钥，默认苏住房G端内置值
 *   --json                仅输出 JSON 结果
 * 环境变量:
 *   CAPTCHA_PASSWORD      密码（由调用方从隐私引用解析后注入，不落盘）
 *   CAPTCHA_VISION_MODEL / CAPTCHA_GATEWAY_URL / MAGPIE_GATEWAY_KEY 透传给 solve-captcha
 */
import fs from 'node:fs'
import { spawnSync } from 'node:child_process'
import crypto from 'node:crypto'
import { fileURLToPath } from 'node:url'
import path from 'node:path'
import { pickImageField, toBase64 } from './fetch-captcha.mjs'

const HERE = path.dirname(fileURLToPath(import.meta.url))
const SOLVER = path.join(HERE, 'solve-captcha.mjs')

export function parseLoginArgs(argv) {
  const get = (n, d) => { const i = argv.indexOf('--' + n); return i >= 0 ? (argv[i + 1] ?? d) : d }
  return {
    base: (get('base', '') || '').replace(/\/+$/, ''),
    user: get('user', ''),
    codePath: get('code-path', '/api/v2.0/code'),
    loginPath: get('login-path', '/api/v2.0/security/auth/userLogin'),
    logoutPath: get('logout-path', '/api/v2.0/security/auth/logout'),
    rounds: Math.max(1, parseInt(get('rounds', '1'), 10) || 1),
    maxAttempts: Math.max(1, parseInt(get('max-attempts', '5'), 10) || 5),
    aes: get('aes', 'A-16-Byte-keyValA-16-Byte-keyVal:A-16-Byte-String'),
    wantLogout: argv.includes('--logout'),
    wantJson: argv.includes('--json'),
    password: get('password', process.env.CAPTCHA_PASSWORD || ''),
  }
}

// AES-CBC Pkcs7，与前端 passwordEncrypt 模块一致；无 CryptoJS 依赖时用 node:crypto 等价实现
export function encryptPassword(plain, aesSpec) {
  if (!plain) return plain
  const [key, iv] = aesSpec.split(':')
  // 前端 key 实际为 32 字节（A-16-Byte-keyVal ×2）→ AES-256-CBC
  const cipher = crypto.createCipheriv('aes-256-cbc', Buffer.from(key, 'utf8'), Buffer.from(iv, 'utf8'))
  return Buffer.concat([cipher.update(String(plain), 'utf8'), cipher.final()]).toString('base64')
}

export function extractToken(body) {
  const j = typeof body === 'string' ? (() => { try { return JSON.parse(body) } catch { return {} } })() : body
  // 苏住房G 前端用 data.accessToken(JWT) 作 Bearer；保留对 access_token/data.token 的兼容
  return String(j?.data?.accessToken || j?.data?.access_token || j?.data?.token || j?.access_token || j?.accessToken || j?.token || '')
}

export function solveFromBase64(b64) {
  const r = spawnSync(process.execPath, [SOLVER, '-', '--json'], {
    input: b64, encoding: 'utf8', timeout: 120000,
    env: { ...process.env }
  })
  if (r.error) throw new Error('solve spawn: ' + r.error.message)
  const stderr = (r.stderr || '').trim()
  if (r.status !== 0) throw new Error('solve exit=' + r.status + ' stderr=' + stderr.slice(0, 300))
  const line = (r.stdout || '').trim().split('\n').filter(Boolean).pop() || ''
  let ans
  try { ans = JSON.parse(line) } catch { throw new Error('solve bad json: ' + line.slice(0, 200) + ' stderr=' + stderr.slice(0, 200)) }
  if (!ans.answer) throw new Error('solve empty answer: raw=' + ans.raw + ' stderr=' + stderr.slice(0, 200))
  return ans
}

export async function loginOnce(cfg) {
  const errs = []
  for (let attempt = 1; attempt <= cfg.maxAttempts; attempt++) {
    // 1) 取码：一次响应绑定 uuid + 图片
    const codeRes = await fetch(cfg.base + cfg.codePath, {
      headers: { Accept: '*/*', 'User-Agent': 'Mozilla/5.0' }
    })
    const ct = codeRes.headers.get('content-type') || ''
    if (!ct.includes('json')) throw new Error('code api non-JSON: ' + ct)
    const codeBody = await codeRes.json()
    const field = pickImageField(codeBody)
    if (!field) throw new Error('no image field: keys=' + Object.keys(codeBody).join(','))
    const b64 = toBase64(codeBody[field])
    const uuid = String(codeBody.uuid || codeBody.uuidStr || '')
    if (!b64 || !uuid) { errs.push(`attempt${attempt}: empty b64/uuid`); continue }

    // 2) 识别：stdin base64，不落盘；空答案/失败直接换图重试
    let answer
    try { answer = solveFromBase64(b64).answer }
    catch (e) { errs.push(`attempt${attempt}: solve ${e.message.slice(0, 120)}`); continue }

    // 3) 登录：AES 加密密码 + 同响应 uuid
    const body = {
      username: cfg.user,
      password: encryptPassword(cfg.password, cfg.aes),
      code: answer,
      uuid
    }
    let loginRes
    try {
      loginRes = await fetch(cfg.base + cfg.loginPath, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json', Accept: 'application/json', 'User-Agent': 'Mozilla/5.0' },
        body: JSON.stringify(body)
      })
    } catch (e) { errs.push(`attempt${attempt}: post ${e.message.slice(0, 120)}`); continue }
    const text = await loginRes.text()
    const token = extractToken(text)
    if (token) return { ok: true, attempt, answer, tokenLen: token.length, token, raw: text.slice(0, 200), errs }
    errs.push(`attempt${attempt}: no token (${text.slice(0, 120)})`)
  }
  return { ok: false, attempts: cfg.maxAttempts, errs }
}

export async function logoutOnce(cfg, token) {
  // 与前端一致：逻辑 DELETE 走 POST + zs-method:delete（request 拦截器把 delete 改成 post）
  const res = await fetch(cfg.base + cfg.logoutPath, {
    method: 'POST',
    headers: { Authorization: 'Bearer ' + token, 'zs-method': 'delete', 'User-Agent': 'Mozilla/5.0' },
    body: undefined
  })
  const text = await res.text()
  return { ok: res.ok || /"code"\s*:\s*200/.test(text), status: res.status, raw: text.slice(0, 160) }
}

async function main() {
  const cfg = parseLoginArgs(process.argv.slice(2))
  if (!cfg.base || !cfg.user || !cfg.password) throw new Error('need --base --user and CAPTCHA_PASSWORD/--password')
  const rounds = []
  for (let r = 1; r <= cfg.rounds; r++) {
    const t0 = Date.now()
    const login = await loginOnce(cfg)
    const item = { round: r, login, ms: Date.now() - t0 }
    if (login.ok && cfg.wantLogout) item.logout = await logoutOnce(cfg, login.token)
    // 输出不回显 token 明文
    delete item.login.token
    rounds.push(item)
  }
  const ok = rounds.filter(x => x.login.ok).length
  const summary = { total: cfg.rounds, ok, rate: ok / cfg.rounds, rounds }
  if (cfg.wantJson) console.log(JSON.stringify(summary))
  else {
    for (const x of rounds) console.log(`round ${x.round}: ${x.login.ok ? 'OK' : 'FAIL'} attempt=${x.login.attempt || x.login.attempts} ${x.ms}ms ${x.login.ok ? '' : x.login.errs.join('; ')}`)
    console.log(`success ${ok}/${cfg.rounds}`)
  }
  if (ok < cfg.rounds) process.exitCode = 2
}
if (process.argv[1] && import.meta.url === new URL(`file://${process.argv[1]}`).href) {
  main().catch(e => { console.error('[captcha-login] ' + e.message); process.exit(1) })
}
