# 禅道需求 1558
禅道需求 1558「【苏住房】学习园地增加阅读人次统计」是苏住房学习园地阅读计数后端功能，2026-12-02 已完成验收回写：六类详情验证通过、前后端推送、禅道 task 3015 附六图回写，链路终止。

## 需求与验收
- URL `http://zentao-biz.zhi.com/index.php?m=story&f=view&storyID=1558`；6 类菜单对应 richText 1/2/3/5（新闻公告/政策法规/流程指南/经典案例）、video（在线课堂）、problem（FAQ）。
- 参考表 `t_visit_log`：`id bigint`、`trace_id varchar(64)`、`user_type tinyint G/C`、`user_id bigint`、`biz_type tinyint`、`biz_id bigint`、`visit_time datetime(3)`；索引 `uk_trace_id`、`idx_biz_user (biz_type,biz_id,user_type,user_id)`、`idx_visit_time (visit_time)`。
- 验收：同访客 60 秒内两次仅 +1 PV 且主表 1 行；不同 userId 各 +1 UV；匿名计 PV 不计 UV；发布者不计；Redis 与主表 COUNT 一致；Redis 故障详情仍 200 且 count 0。
- 详情 GET 白名单需允许无 token 访客（三次详情 GET + count），埋点 POST 容忍匿名访问。

## 方案与评审
- 批准方案 sha `4bf37100…7a3aa`、version=5、88 分；用户三次确认实现并指定分支，禅道回写无需二次确认；RichText 详情映射 `@RequestMapping("/v2.0/article/richText")`（:38）+ `@GetMapping("/{richTextId}")`（:84-88）。
- 设计：同步主表插入、Redis 仅统计、DB 去重 UV、缺 key 懒重建、1 天 TTL 续期；无 bloom/队列/worker/对账/归档表（主表永久且为 truth=COUNT），无死信表（失败重试不丢弃）；新增独立 POST 埋点同步插入，三个详情 GET 只读，60s gate，try-catch 隔离，Redis 错误/缺 key 回退主表，仍失败返回 0。
- 后端位于 `service-expand` 的 `com.zhishu.article`，仿 like 模块；身份取 `UserLoginInfo`/`LoginInfo` 的 `userId`/`userType`（G/C）；文章表无发布者用户 ID，`PUBLISH_USER` 是「管理员%」昵称，按名排除发布者不可靠；项目有 `RedisService`（`RedisTemplate`）和 `RedissonClient`。
- 原评审 PASS（84 分、P0=0、3 个 P1 灰区），version=2 sha `8ec96e6d…564a`；架构变更后 `e69a73e4…df82af`、`0334fc1c…97c5b`、`550dd897…` 均失效；首轮否决 2 个 P0（step3 与 PV-truth COUNT 冲突、step9 漏 count 白名单）后修正。
- DB-only v3、Redis v4/v7 与两次 v7 后 P1 补丁（`DATABASECHANGELOG` 中 DDL、低频全量对账回退+死信跳过）复审 PASS（88 分）；delta-mode 因 orchestrator 无 base_sha 改用 plan_path 发送全文；3 个 P1 灰区：SETNX 成功但 INCR/queue 失败丢 60s PV、归档脚本事务/并发未定义、Video 双详情入口与发布者写入函数未列全；计划文件 `D:/plan/苏住房后端/session-b236184c-82ae-4351-9948-fda435c8e3e6.md`，用户改后 8 次编辑核验无 archive/dead-letter 残留（:34/37/38/43/47/49），会话成本曾达 161k，超过 150k 交接阈值。

## 实现与联调
- 三仓建分支 `develop/v2.6.2-suzhufang-dev-story1558`；service-expand 基于远端 dev tip `1471f3d`（旧 DETACHED `c7ebf5a` 落后 33 提交，本地 dev `c753aae` 也落后）；env-only `bootstrap.yml`（test→dev）已 stash、未提交。
- 已实现建表 SQL + master.xml、完整 visitLog domain/mapper/service/controller、三个详情 VO/controller 读取 pv/uv、网关 AuthFilter 方法级白名单（Nacos 仅路径白名单会误放行详情路径上的其他 POST/PUT）；编译 service-expand 无新增错误（flood/electrocar/transaction 7 文件中 4 个既有错误），common-gateway BUILD SUCCESS；远端 SHA service-expand `b133ef3`、gateway `f7ce369`、parent `9510330`。
- 禅道回写 2026-12-01 完成并终止链路：用户更正目标为后端子任务 task 3015（非 story）；task done、consumed=6/left=0、finishedBy=tiany、指派回 tiany；zt_action 三条 finished/recordworkhour/commented，事务内与提交后双重复核一致；任务卡截至 hop19 已重拍 6 类截图并通过视觉自检，进入验证门待用户确认，git 推送与禅道 task 3015 附图仍待办。
- hop8 文档 `HANDOFF-CHAIN-禅道1558学习园地阅读人次统计后端-hop8-20261201-1548.md`；hop8 排程 2026-12-01 15:49:23（`schedule-fe0c6d5b…`、`new_once`、`session-fd9644d1…`，无 maxHops）；早期 hop1 14:09:55、hop2 14:19:37、hop5 15:08、hop6 15:16:35（记录架构决策与坑）。
- hop11 2026-12-01 16:16–16:27 前端埋点完成：新增 `src/api/article/visitLog.js`、`visitBizType.js`、`visitLogMixin.js`（hook `form.js` 的 `detailCallback`），仅 view 且 `publishState=='1'` record、count 恒读、try-catch 降级；改 3 个详情页显示「阅读次数（共阅读人数）」；`npm run build` 通过，`苏住房G/dist` 含 visit-log 代码（4 assets）；干净检出 `develop/v2.6.2-suzhufang`（112dd03），他人 screen-motion worktree 未碰。

## 最新进展与交接
- nginx 配置备份后新增 `/api/v2.0/article/visitLog/` location 于通用 `/api/v2.0/` 前，`nginx -t` 与 reload 通过；重打包坑为 hop7 jar 缺 visitLog 类，Maven `-am` 在模块 8/15（1294 文件）因 zhi2-property api 缺 `scopePage` 基线错误失败（flood/electrocar，与 visitLog 无关），后续按不带 `-am` 重打包、9610 启动、curl record/count 与 nginx login rewrite 已完成；P0 硬交接文档 `D:/plan/苏住房后端/HANDOFF-CHAIN-禅道1558学习园地阅读人次统计后端-hop11-20261201-1627.md`（9 节）；hop12 排程 `schedule-2654c866…`、`session-90a98c4f…`、DTSTART 16:27:42、`new_once`；hop13→hop14 当前载荷 hop13，未完成非空继续，已验通 build、9610、curl、DB 双 schema、8165/nginx（`/code` 200、visitLog 直达 9610），仍失败/未做为 8080 网关登录链路、浏览器实机与截图。
- 8080 待办：停错误实例，dev 覆盖启动并补 `spring.cloud.nacos.username/password=nacos/{{ov_privacy:default:viking://~/privacy/credential/nacos-taicang-dev#/values/password}}`，确认 8080 LISTENING 且 `/v2.0/security/auth/userLogin` 不再「服务未找到」；阻塞为网关仍 test/yulin 或 Nacos 账号未覆盖；agent-browser 用 `http://localhost:8165/#/login`（账号见 deploy-env）、验证码 OCR + 密码 AES-CBC 登录，验证 6 类详情页已发布计数递增、未发布不埋点，`$env:TEMP` 截图内嵌并经用户确认；收尾推送前后端、task 3015 附图回写、恢复 nginx、停 9610/8080、清理产物。
- 2026-12-02 续 hop11 第 9 节排查 8080 网关登录链路：窄读 `AuthFilter`、`VisitLogServiceImpl`、`HeaderInterceptor`、`getUserLoginInfoWithNoCheck`、`AuthUtil.getLoginInfo` 及 service-expand 安全白名单配置，核查 expand 是否在拦截器前拦截未鉴权请求；先写计划送审再改 `AuthFilter`；UV 不累加疑因 `USER_TYPE` 为空；8165 visitLog 直连 9610 不经网关，待确认前端 record 是否带 `Authorization`；已查 `T_VISIT_LOG` 列名；Bearer 写入后仍 NULL 疑 token 过期，改用登录接口换新 token 复测 record。浏览器验收进展：8080 网关已恢复，`getInfo` 经 8165 返回 200；开始浏览器登录并逐类截图验收，当前为物业管理首页（含学习园地 Tab），从首页新闻入口进详情看到「阅读次数」并截图核对刷新后数值变化，已从首页学习园地 Tab 进入各详情并补全 6 类截图。
- 2026-12-02 01:10-01:29 hop22：SQL 确认 `T_VISIT_LOG` 从未写入 `USER_ID`（CNT=0），根因是 8165 直连 9610、不经 8080，Redis 无会话导致 `USER_ID` 全 NULL；网关日志显示 visitLog 曾过 `AuthFilter` 但直连 8080 为 404；决定并在 `VisitLogServiceImpl.java` 增加 Bearer JWT 兜底（`resolveUserFromAccessToken`），hop22 增量计划已撰写、审核并获用户确认；实现中修正错误的 `resolveUserFromAccessToken` 调用并实现方法体；Maven 因无关模块失败后改为仅编译 visitLog 类；新 token 已有，但 SQL 仍 `CNT(USER_ID)=0`，因为新逻辑尚未编译部署；新会话还需让 UV 统计的 `resolveVisitorKey` 也走 JWT 兜底，并且只在 `visitLog` 模块内编译验证。
- 阻塞与交接：hop22 再次因同一 `RemoteComplexService` 缺 `scopePage`（flood/electrocar，与 visitLog 无关）导致 mvn 失败；先在 `RemoteComplexService` 补 `scopePage`，再重启 expand 做 record 验证；后续顺序为编译 → 重启 9610 → 8165 record → SQL `USER_ID=1` → 6 类浏览器验收与禅道 3015；成本已过 1M 并达 1.03M，按 P0 规范写交接、排下一跳后停手，本会话不再继续干活；新会话约 09:29:50 起（`schedule-0f3987d2…`），从 hop22 交接文档 `D:/plan/苏住房后端/HANDOFF-CHAIN-禅道1558学习园地阅读人次统计后端-hop22-20261202-0928.md` §9 接续：补 `scopePage` → 部署 expand → 验 UV → 截图回写。
- 2026-12-02 01:30-01:43 续 hop22 §9：先修 `RemoteComplexService.scopePage` 与编译，在 property 服务核查是否已有实现；建 todo_write、跑 Maven 编译基线后补全 `scopePage` 并继续 edit；编译已通过，但打包因 9610 进程占用 jar 失败，已停进程重打包并重启 9610；下一步带 Bearer 调用 record 并用 SQL 核对 `USER_ID`。
- 2026-12-02 01:46-01:50 hop23：scopePage 已补全并经 service-expand-server 打包，9610 已用含 JWT 兜底的 jar 启动；visitLog Bearer `record`→200、库 `USER_ID=1`、直连 bizType=1 count `pv=5`；浏览器进新闻 `?formMode=view` 有「阅读次数」文案但显示 0（0），详情未回填（字段为 `-`）致 `visitBizId` 为空、`syncVisitStat` 未拉到数，疑 bizType 映射不一致（正核对前端 `toBizType`），6 类验收未完成；已执行 P0 成本交接，文档 `D:/plan/苏住房后端/HANDOFF-CHAIN-禅道1558学习园地阅读人次统计后端-hop23-20261202-0948.md`，已 schedule_create hop24（new_once，约 09:49:59）→ 优先修详情加载/接口再做 6 类截图与禅道 3015。
- 2026-12-02 01:50-02:09 hop23→24 交接：详情全为 `-`、阅读 0（0）主因是 hop14 新闻样例 `1729053789584936961` 的 `THE_STATE=1` 被 `@TableLogic` 视为删除，`GET richText/{id}` 只回空 VO；`THE_STATE=0`（如 `2085668835393298433`）API 有完整 title，验收改用有效 ID（见交接文档第 3 节）。agent-browser 仍被「登录已过期」挡住，magpie 验证码本轮未出答案。第 4 节剩余待办：8165 稳定登录（勿只靠过期 token）、六类详情实机+截图、验证门后提交/禅道；本会话因成本档位停手，未做推送/禅道。交接文档 `D:/plan/苏住房后端/HANDOFF-CHAIN-禅道1558学习园地阅读人次统计后端-hop24-20261202-1008.md`；已排 hop25 `schedule-43183199-…`（约 10:08:25，new_once，读 hop24 文档），下一跳按第 9 节先登录再六类截图。
- 2026-12-02 hop29→hop30 验证门与根因纠正：初验 problem `0(0)`+「服务器异常」弹窗，经代码+联调日志确认非埋点/接口缺陷，而是 hop29 抓图脚本 `capture2.sh:26` 硬编码路由 `vm.$router.push('/problem/1729420047417380866')` 选错 id——该 id 在 `T_PROBLEM` 存在但 `THE_STATE=1`（@TableLogic 逻辑删除）→ `selectById` 返回 null → `problem2Vo:447` NPE → 500「系统异常」→ 全局 axios 拦截器弹窗（滞留 SPA 污染后续截图）→ form 无 id → `visitBizId` 空 → `visitLogMixin.js:33` return → 0(0)；先前「数据未回填」判断已纠正。换有效 id `2029125423509536770`（THE_STATE=0, PUBLISH_STATE=1）后正常，代码无需改。
- 六图重抓（zt1558c，每步先关残留弹窗，逐图 analyze_image 自检无弹窗、阅读次数清晰、数据正常）：news 5(1)/flow 24(1)/policy 19(1)/case 23(1)/video 19(1)/problem 1(1)，pv 比 hop29 各 +1；5 个富文本/视频 id 均 THE_STATE=0 有效，唯一坏 id 为旧 problem；前端 build 因 V8 OOM 失败属预存在环境限制、与本次改动无关。
- 提交推送（用户确认后，用户指定「前端切分支提交推送」）：前端 zhi2-web-admin 新建并切分支 `develop/v2.6.2-suzhufang-story1558`（基于本地 HEAD、独立分支），eslint 通过，提交 `80530bde1`（6 文件 +141/-3）并 `git push -u`；后端 service-expand 子模块 `901b864`（VisitLogServiceImpl +48/-2）与父仓 gitlink `25b6f5b` 均推送并核对远端 SHA 一致；`cp.txt` 过程产物未提交。
- 禅道 task 3015 回写与收尾：task 原已 closed（done/工时/指派三要素早完成），仅追加附六图 commented（action 103546，comment 1294 字节，六图 fileID 25342–25347 内嵌并挂 zt_file，project=141/execution=142）；TEMP 下 zt1558b/c 截图、hop29/hop30 脚本与 token 全部删除并复核无残留；第 4 节四项 P0 全清、链路终止不再排下一跳。待定：前端新分支 `develop/v2.6.2-suzhufang-story1558` 为独立分支，是否合入主线/提 MR 由用户决定。

<!-- MEMORY_FIELDS
{
  "category": "zentao_story",
  "name": "zentao_story_1558",
  "source_extraction_id": "d959aac5275c4f64830a74a40315e592",
  "peer_id": "gitlab.zhi.com-zhishu-estate-manage",
  "version": 19,
  "memory_type": "entities"
}
-->