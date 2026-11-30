import fs from 'node:fs'
import os from 'node:os'
import path from 'node:path'
// fetch fresh captcha from the suzhou platform code api, save image, print uuid
const base = process.env.CAPTCHA_BASE || 'http://58.210.252.230:9002'
const endpoint = process.env.CAPTCHA_ENDPOINT || '/api/v3.0/code'

// 字段自动探测：历史站点分别返回 data / img / image 三种图片字段；uuid 与图片同响应绑定
export function pickImageField(j) {
  for (const k of ['data', 'img', 'image', 'captchaImg', 'base64']) {
    if (typeof j?.[k] === 'string' && j[k].length > 40) return k
  }
  return ''
}
export function toBase64(v) {
  return String(v || '').replace(/^data:image\/[a-zA-Z]+;base64,/, '').replace(/\s+/g, '')
}

async function main() {
  const res = await fetch(base + endpoint, {
    headers: {
      Accept: 'application/json, text/plain, */*',
      'User-Agent': 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36',
      Referer: base + '/',
      ...(process.env.CAPTCHA_COOKIE ? { Cookie: process.env.CAPTCHA_COOKIE } : {})
    }
  })
  const ct = res.headers.get('content-type') || ''
  if (!ct.includes('json')) {
    const txt = await res.text()
    throw new Error('code api returned non-JSON (' + ct + '): ' + txt.slice(0, 120))
  }
  const j = await res.json()
  const field = pickImageField(j)
  if (!field) throw new Error('no image field in code response; keys=' + Object.keys(j).join(','))
  const b64 = toBase64(j[field])
  if (!b64) throw new Error('empty image field: ' + field)
  const uuid = String(j.uuid || j.uuidStr || '')
  const out = process.argv[2]
  if (out) {
    fs.writeFileSync(out, Buffer.from(b64, 'base64'))
    fs.writeFileSync(out.replace(/\.\w+$/, '') + '_uuid.txt', uuid)
  }
  console.log(JSON.stringify({ uuid, base64: b64, dataUrl: 'data:image/jpeg;base64,' + b64,
    captchaOnOff: j.captchaOnOff, field, endpoint }))
}
if (process.argv[1] && import.meta.url === new URL(`file://${process.argv[1]}`).href) {
  main().catch(e => { console.error('[fetch-captcha] ' + e.message); process.exit(1) })
}
