---
audit_status: invalid
last_checked: 2026-11-29T09:12:29+08:00
verdict_note: 主体为部署/凭证/会话过程日志；dist 目录缺失无法验证 importmap shim，api userLogin/uuid 未命中，无可核查代码事实
---
# zhi2-web-admin 泰兴G
zhi2-web-admin 泰兴G是泰兴物管G平台首页迁移所用前端项目和本地部署环境。

## 项目与环境
- 关联禅道任务2981；任务范围、根因、待办与交接链见"禅道任务2981泰兴G首页迁移"实体。
- 基线build于2026-11-28 14:40:26通过；dist shim添加空form-data stub及dist/index.html中的importmap，清除默认导入`import On from "form-data"`；不重跑build以免移除shim。
- shim后登录页成功渲染，无form-data错误。

## 接口与登录
- 因泰兴无env_accounts行而新建；POST /api/secrets/inject返回200且injected=true。
- /api/v2.0/code在captcha字段返回验证码答案及匹配uuid，无需OCR。
- 登录使用/security/auth/userLogin，参数为用户名、AES-CBC加密密码、code、uuid；密码密钥须按客户端完整32字节值解析。
- 登录成功获得accessToken；导航到/?token=<accessToken>#/index会将其注入sessionStorage作为Admin-Token。

## 部署与凭据
- hop3前已完成部署注册、nginx配置、凭证注册、连通性检查。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "zhi2_taixing_g",
  "source_extraction_id": "a5eb9dd9636e4e3198cdfae8740ff72d",
  "version": 7,
  "memory_type": "entities"
}
-->