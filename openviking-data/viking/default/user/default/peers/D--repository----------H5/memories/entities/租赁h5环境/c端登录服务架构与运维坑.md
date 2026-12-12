# C端登录服务架构与运维坑
Story1546 C 端账号密码登录涉及的 presale 与 common-framework 服务关系、Nacos 运维坑与卡点结论（2026-12-11）。

## 服务关系
- presale：本地 worktree 服务，2026-12-11 已重启，读最新代码与 DB。
- common-framework：远程常驻独立部署服务，不归本 worktree 管，可用性与连接库数据不受本地控制。
- 登录链路：presale 调 `http://common-framework/system/user/getByUserName`（RemoteUserService#getUserInfo）取用户信息，本地比对 BCrypt 密码后签 token。

## 运维坑
- Nacos HTTP 接口返回 403 为已知坑，不要再重试。
- common-framework 实例可能从 Nacos 掉线，导致 presale 调 getByUserName 报 503；具体掉线见事件记录。

## 卡点结论
- 2026-12-11 调试结论：password 校验通过，卡点在 token 签发端的 dept NPE 与 common-framework 服务波动。
- 账号 dept_id 已补为 102240、DB 层 dept 非 null；token 200 验证被 common-framework 外部服务掉线阻塞，待服务恢复后验证。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "租赁H5环境",
  "name": "C端登录服务架构与运维坑",
  "source_extraction_id": "46131dc9babb451fb3bea66ca117edca",
  "version": 1,
  "memory_type": "entities"
}
-->