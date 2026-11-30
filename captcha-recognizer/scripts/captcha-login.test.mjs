import { test } from 'node:test'
import assert from 'node:assert/strict'
import { pickImageField, toBase64 } from './fetch-captcha.mjs'
import { parseLoginArgs, encryptPassword, extractToken } from './captcha-login.mjs'

test('字段自动探测：data / img / image 三种历史响应都能取到', () => {
  const s = 'A'.repeat(64)
  assert.equal(pickImageField({ data: s }), 'data')
  assert.equal(pickImageField({ img: s }), 'img')
  assert.equal(pickImageField({ image: s }), 'image')
  assert.equal(pickImageField({ code: 200, uuid: 'x' }), '')
})

test('toBase64 去掉 data:image 前缀与空白', () => {
  assert.equal(toBase64('data:image/png;base64,QUJD\n '), 'QUJD')
  assert.equal(toBase64('QUJD'), 'QUJD')
})

test('parseLoginArgs 默认值与显式覆盖', () => {
  const d = parseLoginArgs(['--base', 'http://x:8165/', '--user', 'zsbase'])
  assert.equal(d.base, 'http://x:8165')
  assert.equal(d.codePath, '/api/v2.0/code')
  assert.equal(d.loginPath, '/api/v2.0/security/auth/userLogin')
  assert.equal(d.rounds, 1)
  assert.equal(d.maxAttempts, 5)
  assert.equal(d.wantLogout, false)
  const o = parseLoginArgs(['--base', 'http://x', '--rounds', '10', '--max-attempts', '2', '--logout', '--json'])
  assert.equal(o.rounds, 10); assert.equal(o.maxAttempts, 2)
  assert.equal(o.wantLogout, true); assert.equal(o.wantJson, true)
})

test('AES 加密与前端 CryptoJS 契约一致（key/iv/Pkcs7，输出 base64）', () => {
  const out = encryptPassword('Zs@2026Aa!', 'A-16-Byte-keyValA-16-Byte-keyVal:A-16-Byte-String')
  assert.ok(out && out.length % 4 === 0)
  assert.equal(Buffer.from(out, 'base64').length % 16, 0)
  // 相同输入确定性强（CBC + 固定 iv）
  assert.equal(out, encryptPassword('Zs@2026Aa!', 'A-16-Byte-keyValA-16-Byte-keyVal:A-16-Byte-String'))
})

test('extractToken 兼容嵌套 data.access_token 与顶层 token', () => {
  assert.equal(extractToken('{"data":{"access_token":"abc"}}'), 'abc')
  assert.equal(extractToken({ token: 'xyz' }), 'xyz')
  assert.equal(extractToken('not json'), '')
  assert.equal(extractToken('{"code":500,"msg":"验证码不能为空"}'), '')
})
