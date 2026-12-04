# G 端取码与验证码识别技术模式
task3014-visitlog 链在苏住房 G 端登录取码、验证码判读与输入中验证的技术模式与坑。

## 取码接口与改写
- G 端 `/api/v2.0/code` 根因是网关认 `/v2.0/code` 不认 `/api/v2.0/code`，需改 nginx 反代；登录 POST 仍走 `/api/v2.0` 会得到 404，`security/auth` 也需做同样的 `/v2.0` 改写；取码 JSON 结构已确认，nginx 仍 404 时核对 rewrite 与取码接口。

## 验证码判读与输入
- 用验证码 5（9−4）重试登录；视觉模型把「9-7」误读为「8-7=1」，用户纠正答案 2；`fill`→`type` 修复 v-model 不响应，uni-app 验证码用 `type` 更保险；验证码提交后会刷新，须同轮判读当前图，随后判读 code=11 并键入正确。
- 验证码答案须与页面同一次 `/code` 请求的 uuid 配对；另取的验证码即使识别正确也会因 uuid 不一致而失败，应在浏览器内刷新验证码、截图识读后立即提交。
- `@e10` 是可点击验证码区域（generic）而非 img；验证码是 base64 GIF，完整 src 约 4KB，可从 DOM 提取；文档提到 `$TEMP/visitlog_decode.py` 处理过验证码。
- base64 带 JSON 双引号时 captcha-recognizer stdin/去引号后仍静默无输出；MSYS `/tmp` 实际为 `C:\Users\ADMINI~1\AppData\Local\Temp`，改用 Windows 路径落盘后 magpie-vision 判读为 `4+6=10`。
- 浏览器内 eval 注入脚本时双重 JSON 编码会导致脚本失效，需改为单次 JSON 编码。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "zhi2_g_captcha",
  "source_extraction_id": "e6d11fa8c8064ea6b1c0d53e11c05e4d",
  "version": 2,
  "memory_type": "entities"
}
-->