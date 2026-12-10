# Aprovação do plano de aprofundamento do mine（记录）
Em 2026-12-10, o plano 'Story1546 C端 mine 深化（APPLICANT_USER_ID 隔离 + 四态统计）' foi aprovado (status approved, human_confirmed true, risk low, review_override false, sha256 9ec73ae4bfe606ed7cc4dd5195cf86af25ceec2dde27b642cd341dd60fb60c08), sem necessidade de nova aprovação. Decisões-chave do plano: adicionar a coluna APPLICANT_USER_ID VARCHAR(64) na T_LEASE_CONTRACT via JDBC (dbx bloqueado por SQL_BLOCKED), mapear o campo applicantUserId na entidade LeaseContract, propagar currentUserId() nos endpoints de criação/save/extensionSave, e implementar mine com LambdaQueryWrapper em que userId nulo não filtra e retorna tudo (compatibilidade com mock SSO), além das estatísticas dos quatro estados. No momento da análise, existia apenas o scaffolding (DTOs/VOs e stub /mine com contagens zeradas), restando os passos 2 a 6.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom=D:\repository\苏州市房地产检测V3后端仓库; cwdSource=workingDirectory.]
=== FILE: D:\plan\苏州市房地产检测V3后端仓库\session-0193ff3d-3094-42e7-96d4-a991177cad60.md (Lines 1-41 of 41) ===
[Notice: revision=cc90b030dfe0865a0444a9765dd40bdde4fbc5362276bcfc9d02fb2e5cf22df1; bytes=4206.]
1 | ---
2 | status: approved
3 | human_confirmed: true
4 | approved_sha256: 9ec73ae4bfe606ed7cc4dd5195cf86af25ceec2dde27b642cd341dd60fb60c08
5 | risk: low
6 | review_override: false
7 | session: session-0193ff3d-3094-42e7-96d4-a991177cad60
8 | title: Story1546 C端 mine 深化（APPLICANT_USER_ID 隔离 + 四态统计）
9 | ---
10 |
11 | # Story1546 C端 mine 深化
12 |
13 | ## 一、前因后果
14 | story1546 要求 C 端「我的备案」按申请用户隔离并给四态统计；当前 `/mine` 是返回全 0 的空壳桩。设计文档要求 `APPLICANT_USER_ID` 隔离，但库中无该列、框架 `createUser` 为 userName 且 C 端无登录态，故需补列并采用「隔离键为 null 时不过滤、返回全量」兼容 SSO mock。
15 |
16 | ## 二、已核验事实
17 | - E1 `zhi3-presale/.../controller/LeaseContractCendController.java:137-149`：`/mine` 空壳桩，counts 全 0、list 空、total=0。
18 | - E2 同文件 `:64-71` `currentUserId()` 依赖 `SecurityUtils.isLogin()`，mock 下恒 null；`:79-85` `loginByTicket` 仍 TODO。
19 | - E3 `contract/domain/LeaseContract.java:21` 继承 `BaseApprovalDO`（bizState/approveState 在父类）；`:225` 有 `applicantType`；`:39` 有 `recordContractCode`；无 `applicantUserId`。
20 | - E4 `contract/service/impl/LeaseContractServiceImpl.java:183/251` 建档落 applicantType；`:721-769` `save()` 仅更新租赁信息；`:780` `extensionSave()`；`:1173` 已有 `this.page(new Page<>(pageNum,pageSize),wrapper)` 分页范例。
21 | - E5 `contract/mapper/LeaseContractMapper.java:16-36`：仅 BaseMapper + 两条 XML 手工语句，无 mine 查询，可复用 MyBatis-Plus 分页。
22 | - E6 `contract/domain/cend/CendMineVo.java:21-31`：counts/list/total 已定义；QueryDto(pageNum/pageSize/bizState)、ItemVo 字段见交接文档第6节。
23 | - E7 `story1546-C端接口设计.md:83/103/161` 要求 APPLICANT_USER_ID 隔离；hop38 已用 JDBC 补 APPLICANT_TYPE（勿重补），APPLICANT_USER_ID 待补。
24 |
25 | ## 三、实施方案（分步）
26 | | 步骤 | 落点文件:函数 | 改动 | 验证 |
27 | |---|---|---|---|
28 | | 1 | DB `T_LEASE_CONTRACT` | 走 hop38 JDBC 先例（驱动/账号从 Nacos 读，不落盘）补可空列 `APPLICANT_USER_ID VARCHAR(64)`；禁用 dbx（SQL_BLOCKED） | JDBC 查列存在 |
29 | | 2 | `LeaseContract.java:225` 后 | 加 `private String applicantUserId;`（驼峰映射新列） | 编译通过 |
30 | | 3 | `LeaseContractCendController.java:90/112/240` | 建档/保存/延续登记调用 service 时传入 `currentUserId()`；mock 阶段为 null，不补 SSO 桩 | 编译通过 |
31 | | 4 | `LeaseContractServiceImpl.java:183/721/780` | 建档落 `applicantUserId`；save/extensionSave 对已有单据仅非 null 时更新，null 保留原值 | 编译通过 |
32 | | 5 | `LeaseContractServiceImpl.java` 新增 `mine` | `LambdaQueryWrapper`：userId 非空才 eq(applicantUserId)，否则不过滤；bizState 非空再 eq；`this.page(Page<>(pageNum,pageSize),wrapper)` 取 total；四态计数按 controller `:246-257` 同口径在同一过滤条件下统计 | 后端 build + curl |
33 | | 6 | `LeaseContractCendController.java:137-149` | 调 service.mine 并组装 CendMineVo；ItemVo 映射 leaseContractId/houseAddress/statusLabel/applicantType/applyDate/leasePeriod/recordContractCode | 后端 build + curl |
34 | | 7 | worktree 构建 | `mvn -pl zhi3-presale -am -DskipTests package`（项目既有等价命令） | 7 项编译通过 |
35 | | 8 | 提交与回写 | 走 submodule-commit；前端验证门出图并用户确认后再提交推送 + 回写禅道附图（免二次问） | 见验证计划 |
36 |
37 | ## 四、验证计划
38 | - 后端：worktree 内跑构建命令，7 项编译通过；未执行写「未执行」。
39 | - 接口：curl 3.6 `/mine`（无登录态）→ counts 为全库四态实数、list 非空、total>0；带 bizState 筛选生效；不重跑 hop41 已完成端点。
40 | - 前端（涉及页面展示）：`agent-browser` 实机打开 C 端 mine 页 → 截图落 `$env:TEMP` 带时间戳 → `read_image` 自检 → 同一正文 `present` + `![验证证据](<C:/.../Temp/xxx-YYYYMMDD-HHMMSS.png>)` 内嵌 → 用户确认 → 提交推送 + 禅道回写附图 → 最后清产物。
41 | - 变化受 git 管理，回滚用 git revert；不重跑 hop38 补列、hop41 curl、hop33 build、hop24 验证门。
[Notice: 41 items displayed; complete=true; TruncatedBy: none; nextOffset=42; omitted=0; matched=41; failed=0.]
...
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: Plan is approved (frontmatter confirmed, sha256 present) — no re-approval or ask needed. Code anchors show steps 2–6 are pending. Let me gather the exact edit targets in one batch: the small VO/DTO files and the precise `ServiceImpl`/controller sections.

<!-- MEMORY_FIELDS
{
  "event_name": "Aprovação do plano de aprofundamento do mine",
  "goal": "Aprovar o plano mine",
  "summary": "Em 2026-12-10, o plano 'Story1546 C端 mine 深化（APPLICANT_USER_ID 隔离 + 四态统计）' foi aprovado (status approved, human_confirmed true, risk low, review_override false, sha256 9ec73ae4bfe606ed7cc4dd5195cf86af25ceec2dde27b642cd341dd60fb60c08), sem necessidade de nova aprovação. Decisões-chave do plano: adicionar a coluna APPLICANT_USER_ID VARCHAR(64) na T_LEASE_CONTRACT via JDBC (dbx bloqueado por SQL_BLOCKED), mapear o campo applicantUserId na entidade LeaseContract, propagar currentUserId() nos endpoints de criação/save/extensionSave, e implementar mine com LambdaQueryWrapper em que userId nulo não filtra e retorna tudo (compatibilidade com mock SSO), além das estatísticas dos quatro estados. No momento da análise, existia apenas o scaffolding (DTOs/VOs e stub /mine com contagens zeradas), restando os passos 2 a 6.",
  "ranges": "12-37,78",
  "source_extraction_id": "6340e383f46c4cc7a6348fbfa0b5a499",
  "version": 1,
  "memory_type": "events"
}
-->