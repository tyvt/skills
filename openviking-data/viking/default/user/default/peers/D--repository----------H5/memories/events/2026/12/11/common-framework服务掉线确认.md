# Summary
2026-12-11 19:01:02，重取验证码（ER6V）后再次触发 C 端登录仍返回 401，DEBUG log 显示 getUserResult code=500 msg=获取用户失败:[503] Load balancer does not contain an instance for the service common-framework、userNull=true，据此确认 common-framework 服务掉线（Nacos 无实例）而非密码问题（密码已两次反证通过），token 200 验证被阻塞；针对 AuthServiceImpl:567-590 的 572 dept NPE 已补 DEPT_ID=102240 数据修复，是否生效待服务恢复验证。本跳未改项目代码、未重跑 build、未 commit，后续需待服务恢复后重验 token 200。
# 2026-12-11 (Friday) ChatLog:
**user [peer=D--repository----------H5]**: ...- 触发登录 19:01:02 → `{"code":401,"msg":"账号或密码错误"}`；DEBUG log 第 74 行 `getUserResult code=500 msg=获取用户失败:[503] ... common-framework`、userNull=true → **服务仍掉线**，非密码问题（密码已两次反证通过，勿再纠结）。
  - 本跳**未改任何项目代码、未重跑 build、未 commit**。...
...
**user [peer=D--repository----------H5]**: ...js:9`）；登录 `POST /leaseContract/c/user/login`。
- token 链路：`common-framework/.../AuthServiceImpl.java:567-590`（572 dept NPE，已补 DEPT_ID=102240 数据修复）。...

<!-- MEMORY_FIELDS
{
  "event_name": "common-framework服务掉线确认",
  "goal": "确认登录阻塞原因",
  "summary": "2026-12-11 19:01:02，重取验证码（ER6V）后再次触发 C 端登录仍返回 401，DEBUG log 显示 getUserResult code=500 msg=获取用户失败:[503] Load balancer does not contain an instance for the service common-framework、userNull=true，据此确认 common-framework 服务掉线（Nacos 无实例）而非密码问题（密码已两次反证通过），token 200 验证被阻塞；针对 AuthServiceImpl:567-590 的 572 dept NPE 已补 DEPT_ID=102240 数据修复，是否生效待服务恢复验证。本跳未改项目代码、未重跑 build、未 commit，后续需待服务恢复后重验 token 200。",
  "ranges": "21-22,31",
  "source_extraction_id": "da0ff1dec31d4b528d2a4741141ea58f",
  "version": 1,
  "memory_type": "events"
}
-->