# Summary
2026-12-12 直接调用 POST /leaseContract/c/user/login，以 account、password、clientId、captcha 提交，返回 code=200 与 token、userId 2094740000000000001、userName C*******、idNumberMask 320500*********001，确认验证码 OCR 识别准确。
# 2026-12-12 (Saturday) ChatLog:
**user [peer=D--repository----------H5]**: {"code":200,"msg":"操作成功","data":{"token":[REDACTED],"userId":"2094740000000000001","userName":"C*******","idNumberMask":"320500*********001"}}
**assistant [peer=D--repository----------H5]**: API 登录成功（OCR 准确）。把 token 注入浏览器 localStorage，跳过验证码反复。

<!-- MEMORY_FIELDS
{
  "event_name": "C端接口登录取令牌成功",
  "goal": "接口登录验证",
  "summary": "2026-12-12 直接调用 POST /leaseContract/c/user/login，以 account、password、clientId、captcha 提交，返回 code=200 与 token、userId 2094740000000000001、userName C*******、idNumberMask 320500*********001，确认验证码 OCR 识别准确。",
  "ranges": "94-95",
  "source_extraction_id": "de7db7e54a494adf996928a0676c3342",
  "version": 1,
  "memory_type": "events"
}
-->