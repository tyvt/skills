# 防汛C端浏览器登录操作
防汛 C 端浏览器验证中的登录状态判断、输入技巧和 agent-browser 排障时间线。

## 会话与输入
- 新浏览器会话无 localStorage token 时，空求援列表“暂无求援记录”表示未登录；须按 handoff 第 7 节完整重登，登录后首条求援工单为 QYGD20261123000006。
- 验证码必须用 `type` 而非 `fill` 输入，因为 uni-app v-model 不响应 `fill`；密码框报“位数不能多于16位”时先核实际长度、清空再 `type`，避免重复追加。
- 登录失败停留在登录页且不写 token，同时刷新验证码并清空输入；成功跳转首页（`TOKEN_OK`）。
- 成功后 token 约 270 字符；注入浏览器、reload，并写入 `loginUser` 缓存，避免头像或用户信息缺失。
- `deploy_env-flood-c-test` 隐私树条目只配 password、不配 username，因此此前从历史会话查找 HTTP 登录可用账号。

## 排障时间线
- 2026-11-25 uni-app 登录表单在 agent-browser 反复超时；HTTP 级登录（取验证码、识别、AES 加密密码、POST 登录 API）更可靠，产出 token、角色 `admin`、`terminalType G`，并用待办工单 2125426551918952449（QYGD20261125000005）验证。
- 2026-11-25 排障发现验证码与 uuid 未配对会失败；需查 `captchaOnOff` 与验证码脚本调用，在同一 agent-browser 页面填验证码避免 uuid 不匹配，并用 8162 浏览器 token 注入验证历史页。
- 2026-11-26 8162 登录仍被图形验证码和会话绑定阻断；改为直接调用 `userLogin` API 校验凭据，再把成功 token 注入浏览器做业务验证。
- 2026-11-26 防汛大屏 E2E 登录约定：从 `/v2.0/code` 取明文验证码完成登录，再进大屏验证 hover 不再显示详情卡。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "防汛C端浏览器登录操作",
  "source_extraction_id": "35091fc2d11848448cf558fd3620352b",
  "version": 1,
  "memory_type": "entities"
}
-->