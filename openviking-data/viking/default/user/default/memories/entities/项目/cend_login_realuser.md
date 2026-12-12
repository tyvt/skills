# cend-login-realuser 任务链
用于修复 C 端 mine 数据隔离并接入真实用户登录的开发项目，以同名成本交接链分跳推进，交接文档落本地。

## 目标与方案
- 原始目标（用户原话）：修复 applicantType 为 Null 脏数据；C 端按登录用户 ID（申请人 ID）过滤列表；新增 C 端登录页并用真实用户测试，删除全部 mock 逻辑。
- 登录方案已确认不可推翻：非生产环境用账号密码+图形验证码，仅生产环境用苏服办 SSO，无需再问登录方式。
- 验收口径：真实用户可登录；mine 按 applicant_user_id 隔离、17 行无归属单据不出现；build:h5 通过 + agent-browser 截图 + 用户确认后本地 commit。

## 约束与决策
- 提交方式锁定：仅本地 commit，不推送、无禅道回写；用户确认通过即默认授权本地 commit，不再二次询问。
- 计划已 approved/human_confirmed 并回填 approved_sha256，勿重审、勿重问、勿改 frontmatter；实施超出方案须重新出增量计划送审。
- chain_id=cend-login-realuser 无跳数上限，终止只看交接文档第 4 节是否清空，排程 prompt 不带 maxHops/末跳字样。

## 关键锚点
- 交接文档 `D:/plan/苏州市区租赁一件事H5/HANDOFF-CHAIN-cend-login-realuser-hop<N>-<yyyyMMdd-HHmm>.md`。
- 后端仅改 worktree `D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend`（分支 feature/story1546-cend），不动 dev 主检出；后端验证用 `mvn -pl zhi3-presale -am -DskipTests package`。
- 前端仓库 `D:/repository/苏州市区租赁一件事H5`；前端基线 build 于 hop5 已通过，勿重跑。


<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "cend_login_realuser",
  "source_extraction_id": "7140bcc559df4f2e813986eaa8ba196b",
  "version": 1,
  "memory_type": "entities"
}
-->