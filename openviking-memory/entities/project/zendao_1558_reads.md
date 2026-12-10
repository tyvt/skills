# Zendao 1558 Reading Statistics Backend（记录）
This project adds reading count and unique reader statistics to the Learning Garden backend for Zendao 1558 and continues through a hop-based handoff chain.

## Goal And Acceptance
- Final goal: complete frontend-backend integration and local deployment testing with Su Zhu Fang G local.
- Acceptance: agent-browser opens six detail page types; published articles show reading count (total readers) and increase after refresh; unpublished articles are not tracked.
- After user confirms screenshots, commit/push the frontend and write back Zendao task 3015 with screenshots.

## Completed Work And Environment
- Earlier hops marked backend code, three-repository commits, and Zendao writeback complete, but a later handoff showed no green compile.
- On 2026-12-01 hop12 fixed VisitLogServiceImpl by changing `RedisTemplate<String,Object>` to `StringRedisTemplate`, allowing backend startup on port 9610.
- Hop12 rebuilt with `-am` after temporarily switching `zhi2-property` to `origin/develop/v2.6.2-suzhufang-dev` (contains `scopePage`), then restored the submodule; the fresh jar contained six visitLog classes and mapper XML; curl confirmed 60-second deduplication, anonymous visits not counting UV, and one database row written.
- Backend API exposes POST/GET `/v2.0/article/visitLog/record` and `/count` with `bizType`/`bizId` on port 9610.
- `T_VISIT_LOG` had been created in the SYSDBA schema, but the app queries SERVICE_EXPAND on Dameng `172.9.1.1:5236`; hop12 created the table in SERVICE_EXPAND via JDBC; nginx was started/configured with frontend HTTP 200, visitLog proxying to 9610, and temporary captcha/login routes after a config backup.

## Gateway And Auth Findings
- Chain `task3014-visitlog` continued from hop5 (cost ceiling) through hop13 around dev gateway visitLog routing and agent-browser pure-frontend UV verification; frontend validation gate was not entered and Zendao #3014 was not written back; chain reminders/AGENTS P0 forbid maxHops and require continuation until Section 4 is clear; see `tech_doc/task3014_visitlog_handoff_hop6`, `D:/plan/苏住房防汛C端/HANDOFF-CHAIN-task3014-visitlog-hop8-20261202-1447.md`, and hop12/hop13 docs.
- hop5-8: local gateway 8080 (PID 30940) read Nacos `192.168.1.110:18848`, namespace yulin, dataId `common-gateway.yml`, with `/v2.0/article/**` → `lb://service-expand`, unlike the handoff's dev Nacos `192.168.1.71:8848` with `zhi2-gateway.yml` → `lb://zhi2-article`; yulin initially had zero service-expand instances so gateway returned 404 "service not found"; hop6 suspected remote `172.10.1.1:9610` lacked the jar, but hop7 registered `127.0.0.1:9610` as a persistent healthy instance and gateway still returned 404 (suspected LB cache/discovery namespace not refreshed), with nginx 8165 visitLog also 404.
- hop7 runtime: gateway 8080, nginx 8165 (PID 22032), jar 9610 (PID 18000) listening, no source changes/commit/Zendao writeback, cost ceiling 160k, hop8 scheduled 14:48:34, browser e2e/screenshots/Zendao task 3015 writeback undone; TODOs were confirm registration, strip `/api` in `suzhufang-g-local.conf` and reload nginx, verify G policy UV 1→2 with screenshots, then commit/push and write back Zendao #3014 after user confirmation and cleanup; an earlier hop13 blocker had 8080 login "service not found" from wrong profile/Nacos params and was handed off/scheduled for 16:58.
- 2026-12-02 hop12 resolved the blocking 404: common-framework auth service was not running (9211 had no LISTENING) and gateway error.log showed `503 SERVICE_UNAVAILABLE "Unable to find instance for common-framework"` at 15:01:51.500, matching browser 404; wrong captcha produced a 200 business error while correct captcha routed to `lb://common-framework` with no instance and produced 404; captcha recognition, nginx rewrite, and gateway route registration were excluded; the two-Nacos difference was gateway on yulin vs auth service defaulting to dev.
- Hop12 launched common-framework on 9211 with discovery/config on yulin Nacos (`192.168.1.110:18848`, namespace yulin, 22 configs including `common-framework.yml`), registration IP `192.168.1.129`, yulin credentials; PID 24056 healthy with 9211 LISTENING, no new "Unable to find instance" errors after startup (last still 15:01:51), non-fatal MyBatis/logback errors; `common-framework.yml` points to DM auth DB `112.46.76.238:15236/COMMON_FRAMEWORK`, separate from visitLog DB; service-expand was running with discovery disabled (doc/runtime discrepancy left undisturbed).

## Handoffs, Dev Site, And C-End Finding
- hop12 cost hit 155k and handed off to hop13 with `D:/plan/苏住房防汛C端/HANDOFF-CHAIN-task3014-visitlog-hop13-20261202-1512.md` (9 sections) and `schedule-e966228d-6058-45cf-9fc1-192966d30cf9` (DTSTART 15:14:02, new_once, no maxHops); auth service left running; hop13 TODO: G login (enlarge captcha → type e149 → click e143) → agent-browser pure-frontend UV 1→2 verification (C-side tracks only) → validation gate screenshots/self-check/present/user confirmation → three-branch commit and Zendao #3014 writeback with screenshots → cleanup; DSH Web session-list visual ordering could not be verified (no tool).
- 2026-12-02 16:32 +08 dev-site landing: suzhufang-g/dev landed on port 8166 with successful 200 visitLog curl; plan 88/100, 0 P0 was user-confirmed; handoff doc `D:/plan/苏住房防汛C端/HANDOFF-CHAIN-task3014-visitlog-hop5-20261202-1632.md`; generator/config details in `tech_doc/nginx_conf_generator`; pending G-detail pure-frontend UV 1→2 verification with screenshots, frontend validation gate, three-branch commit/push, Zendao #3014 writeback with image, and cleanup.
- 2026-12-02 09:48-09:56 hop handed off to hop18 at cost ceiling 28k unhinted step / 152k session with §4 non-empty and no maxHops: logged-in C端 session `task-4382d7d38d88` had 住房服务 only query tools, 工作台 only inspection tools, homepage only two news articles with no more link, and the homepage flood-safety article `id=2085668835393298433&type=article` was not the target.
- Read-only curl located target article `2104459757774024706`, '关于切实做好中秋、国庆双节期间住宅小区安全管理工作的通知', type=1 政策法规, in 学习园地 list (type=study, first tab 政策法规), dated 2026-09-28 (@e92); opening C端 detail did not increment count (company dev gateway still uv1/pv2) because C端 detail chain `fetchDetail`→`articleDetail`→`GET /v2.0/article/richText/{id}` (`RichTextController:96`) only reads counts and no `recordVisit`/visitLog call exists in C端 src; the real `POST /visitLog/record` is fired by G端 `visitLogMixin.js` detail-view mixin; approved C端 plan `c-visitlog-track-only.md` references `PolicyDetail.vue`/`syncVisitStat.js` absent from C端 repo, so next hop must locate G端 repo.
- Navigation pitfalls: SPA hash-only `open` does not re-navigate (force reload), use `back` not `go-back`, pipe eval via `eval --stdin` heredoc/temp file to avoid MSYS semicolon mangling, and browser commands may hang ~120s (use background + job_output); handoff doc written and hop18 scheduled with no maxHops, minimal prompt, new_once, DTSTART ~15s ahead.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "zendao_1558_reads",
  "source_extraction_id": "49a25ce9de2d4a2d9624fee7b4f38a55",
  "version": 7,
  "memory_type": "entities"
}
-->