# Story1546调试数据库连接
2026-12-11 排查 C 端登录 401 时核对了 DBX 中的 Dameng 数据源与目标测试账号所在库。

## 相关连接
- “门户Dameng-dev2”连接 ID 为 `b88a0070-0b16-4e5a-bf22-82392b8e7e70`，类型 dameng，主机 `dameng.v2.fangchanzonghe.shiqu.suzhou.dev.zhi.com`，端口 5236，数据库 `ZHISHU_PORTAL`。
- “苏住房dev”连接 ID 为 `131f47ca-1268-433d-9e81-c9fc32831b86`，类型 dameng，主机/IP `172.9.1.1`，端口 5236；其 `COMMON_FRAMEWORK.SYS_USER` 中未查到目标测试账号。

## 排查线索
- presale 能获取正确 hash 只证明目标账号 hash 存在，不足以证明两个候选库是同一库。
- 目标测试账号补 `SYS_USER.DEPT_ID=102240` 后仍返回 401；`SYS_DEPT 102240` 已确认 `STATUS=0/DEL_FLAG=0` 正常。
- 当前线索倾向 common-framework 使用含目标账号的门户Dameng-dev2，但根因尚未闭环，需在运行时确认 user.dept 的实际值与代码/数据源版本。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "后端调试环境",
  "name": "story1546_debug_databases",
  "source_extraction_id": "3ba6e50bd8964700a9d4cd71d0f3eed4",
  "version": 1,
  "memory_type": "entities"
}
-->