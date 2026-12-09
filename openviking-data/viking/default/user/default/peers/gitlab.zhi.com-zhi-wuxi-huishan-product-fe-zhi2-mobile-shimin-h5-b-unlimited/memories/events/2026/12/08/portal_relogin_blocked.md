# Summary
On 2026-12-04, the portal-return branch of acceptance check 3 was still being reproduced: after injecting the portal-return-url key, relogin failed repeatedly and the user was investigating console errors and login API responses. The test account was 601117997, the password was to be sourced from deploy_env's fdc-v3-test-biz environment variable, and the browser session was z7120b.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: ...- 验收①②已实机验证通过（a11y 佐证，姓名「李翠萍」旁 StaticText「未登录」），不重跑
- 验收③直接登录分支通过：点击「未登录」跳本地登录页 #/，显示账号密码表单
- 验收③门户分支复刻中：注入 portal-return-url key 后重新登录多次失败，正查 console 错误与登录接口响应
- 测试账号 601117997，密码取自 deploy_env 的 fdc-v3-test-biz 环境变量；browser session z7120b

## 约束与待办
- 约束：验证门未过禁止提交/回写；...

<!-- MEMORY_FIELDS
{
  "event_name": "portal_relogin_blocked",
  "goal": "Investigate portal relogin",
  "summary": "On 2026-12-04, the portal-return branch of acceptance check 3 was still being reproduced: after injecting the portal-return-url key, relogin failed repeatedly and the user was investigating console errors and login API responses. The test account was 601117997, the password was to be sourced from deploy_env's fdc-v3-test-biz environment variable, and the browser session was z7120b.",
  "ranges": "5-6",
  "source_extraction_id": "94f00ecd45e8403f833bb6681aa9a247",
  "version": 1,
  "memory_type": "events"
}
-->