# 物业手持B端登录 HTTP 400 排查
这是针对物业手持B端使用手持端 H5 登录面板时 HTTP 400「用户名或密码错误」的排查记录，最终定位为 8180 生效 nginx 配置与部署面板 registry 不一致。

## 登录页与表单
- 真实登录页为 `src/pages/login/index.vue`，提交逻辑约 200–240 行；约 237–238 行登录错误时清空 code 并刷新验证码。
- `validate()` 要求 `form.code` 与 `form.uuid`，uuid 由 `ImgCode` 的 `@get-code` 提供；按钮是唯一标注「立即登录」的 `uni-button`。
- 原生 `fill` 把值放进三个 DOM input 但未触发 uni-app v-model `input` 事件，Vue data 仍为空、登录停在 `#/` 并提示用户名；此阶段判定为 v-model 事件问题而非验证码识别，随后成本触顶并写交接 hop6。

## 2026-11-26 请求证据
- 两个面板账号均返回 HTTP 400「用户名或密码错误」；netlog 只有 hop9 旧验证码 `6*6=36` 的一条 `userLogin`（code=36、HTTP 400），与输入验证码 1 不一致；点击没有新请求，密码框含密文 `NE3Cqwy3nFw3Nna6VXxScQ==`，后续排查推翻此阶段结论。
- hop11 干净 patch XHR 并清空 netlog 后，点击「立即登录」触发新 `userLogin`，新 uuid `041e…`、验证码 `4+9=?` 答案 13；密码密文仍为 `NE3Cqwy3nFw3Nna6VXxScQ==`，后端仍 HTTP 400，证明请求按正确值发出，问题非验证码绑定或点击。

## 根因与处置
- 根因是 8180 生效 nginx 配置 `物业手持B端-local.conf` 把 `/api/v2.0` 反代到 `https://www.ylzhwy.com:8081`，而部署面板 registry 中可用 `backend_gateway` 为 `http://unlimited.c.h5.query.mobile.v2.suzhufang.shiqu.suzhou.test.zhishusz.com`、`login_user=601117997`；错误网关拒绝有效凭据，属 conf/registry 不一致而非代码问题。
- 此后成本达 184k 超过 150k 且第 4 节非空，交接至 hop12，交接文档与 `schedule-0faf1e43…` 排定的新会话 `session-71da…` 于 17:01:03 触发。


<!-- MEMORY_FIELDS
{
  "category": "问题排查",
  "name": "suzhufang_login_400",
  "source_extraction_ids": [
    "c8bbf425d48247e496d0f81cbbf93354",
    "d8e6401ac0de4bcda940b88f5e81ecbf"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->