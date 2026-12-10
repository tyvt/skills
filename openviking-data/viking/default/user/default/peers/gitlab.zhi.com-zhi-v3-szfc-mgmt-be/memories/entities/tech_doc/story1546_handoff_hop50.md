# HANDOFF-CHAIN-story1546-fe-be-dev-hop50（实体记录）
Handoff document for the story1546 C-end lease front-end/back-end sync task hop50, read and reported on 2026-12-10; this session traced why the Liquibase column was not applied before hitting the cost ceiling.

## Document and chain
- Path `D:/plan/苏州市房地产检测V3后端仓库/HANDOFF-CHAIN-story1546-fe-be-dev-hop50-20261210-0908.md`, revision=0d8cbc7b9e3849d0a4c07eabe69af91123703fad627057f86ffa837955c331aa, 7954 bytes, 62 lines; prior hop49 `...hop49-20261210-0905.md`; self-contained.
- chain_id=story1546-fe-be-dev, hop=50, no maxHops (AGENTS.md P0 + hops14-49; skill default 10 conflicts, document wins); triggered at effective session cost 152k>150k after locating the /mine 500 root cause.
- Original goal (verbatim user): "同步开始前后端开发"; acceptance = back-end 7 compile items + front-end 12-page validation gate + 3.1-3.11 API integration; remaining = mine deepening + commit + writeback with Zendao screenshots.
- Approved plan `session-0193ff3d-3094-42e7-96d4-a991177cad60.md`, sha256=9ec73ae4bfe606ed7cc4dd5195cf86af25ceec2dde27b642cd341dd60fb60c08; do not re-review or re-ask.

## Completed (do not redo)
- Steps 1-7 source fully landed (hops48/49): SQL changeSet `V3.0.0-20261210-001.sql` + master.xml changeSet `changelog-presale-20261210-001` (APPLICANT_USER_ID VARCHAR(64 CHAR)+COMMENT+columnExists guard); applicantUserId and mine() implemented in entity/DTO/Controller/ServiceImpl.
- Step 7 compile: `mvn -pl zhi3-presale -am -DskipTests compile` BUILD SUCCESS 4/4 (hop49 09:03:32).
- hop50 repackage+restart: killed old PID 21976 (held 9213) -> `mvn -pl zhi3-presale -am -DskipTests package` BUILD SUCCESS 4/4 (09:06:02, repackage ok, generated *.jar.original) -> `java -jar zhi3-presale/target/zhi3-presale-3.0.0-SNAPSHOT.jar` from worktree root, Started 09:06:23, registered Nacos 192.168.1.129:9213.
- Real curl /mine: `curl -X POST http://127.0.0.1:9213/leaseContract/c/mine -H 'Content-Type: application/json' -d '{"pageNum":1,"pageSize":10}'` -> 500 "服务器异常"; four-state counts returned real numbers 19/5/2/2 proving count logic correct, list query threw exception.

## Blockers and next steps
- [BLOCKER] APPLICANT_USER_ID column missing: list SQL (mapper `LeaseContractMapper.selectList` custom column list) explicitly includes applicant_user_id; dev DB reports "无效的列名[APPLICANT_USER_ID]" (Dameng dm.jdbc.driver.DMException: error near line 1); step1 Liquibase changeSet not applied to this DB. Check whether master.xml changeSet is scanned, columnExists guard misjudged, wrong dev DB, or Liquibase did not run.
- This session's trace: master.xml line 228 changeSet is isomorphic to 20261209-001, onFail=MARK_RAN + columnExists(schemaName=ZHISHU_PRESALE, tableName=T_LEASE_CONTRACT, columnName=APPLICANT_USER_ID); SQL is ALTER TABLE ... ADD APPLICANT_USER_ID VARCHAR(64 CHAR) + COMMENT; presale job bash-ac9876abd71d4fb6 belongs to a prior session and could not be read.
- Next-hop order: verify Liquibase column applied -> fix column (do not use dbx for DDL, all SQL_BLOCKED; prefer Liquibase app restart or contact DBA) -> re-run curl /mine (real counts / non-empty list / total>0) -> front-end validation gate if UI touched -> commit+push and Zendao screenshot writeback -> clean artifacts; section 4 non-empty -> schedule hop51.
- Schedule with schedule_create: DTSTART computed now+10~20s, TZID=Asia/Shanghai, FREQ=DAILY;COUNT=1, target=new_once, prompt carries only handoff path + section 9 + chain meta + one-line goal, no maxHops.

## Decisions and pitfalls
- Isolation key must be APPLICANT_USER_ID only; never CREATE_USER (C-end mock null); null means no filter (return all), SSO fills real ID for auto-isolation; currentUserId() returns Long, so String.valueOf is required when injecting into DTO/comparison (null->null).
- Four user confirmations: scope=front+back sync, branch feature/story1546-cend, applicantType already added, SSO mock-first; hop45 confirmed implementation/commit method, do not re-ask; Zendao writeback needs no second ask; front-end gate P0 = screenshot->self-check->present+inline->user confirm->writeback->clean artifacts last.
- Verification status: compile/package ✅ 4/4; presale restart ✅ 09:06:23 Nacos 9213; curl /mine ❌ 500 (missing column, not old stub; do not treat as all-zero failure); front-end gate not verifiable, not committed, not written back.
- Build/DB pitfalls: export JAVA_HOME='D:/sdk/apps/temurin21-jdk/21.0.13-9.0' (Windows format) before mvn; repackage failure -> stop 9213 process / delete *.jar.original first; APPLICANT_TYPE already added, do not re-add; APPLICANT_USER_ID changeSet added, do not just re-add without checking application; dbx DDL all SQL_BLOCKED.
- Tool pitfalls: Nacos uses tenant= not namespace=, password at bootstrap.yml:13-14 not to be written down; do not hunt auth/token (disproved hop35), no disql; skill param name is name; read .md with ops_inspect_local_file not read_image; deploy query `query_env.py <project> <env>` (fdc-v3 dev->gateway 8080/presale 9213/port 8101); hop50 hit 152k, next hop first check column->fix->curl re-verify with narrow reads; presale logs via job_output on bash-ac9876abd71d4fb6 (grep log file if session ended).

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "tech_doc",
  "name": "story1546_handoff_hop50",
  "source_extraction_id": "6a900d99e739408fa7300ef6154b59c4",
  "version": 1,
  "memory_type": "entities"
}
-->