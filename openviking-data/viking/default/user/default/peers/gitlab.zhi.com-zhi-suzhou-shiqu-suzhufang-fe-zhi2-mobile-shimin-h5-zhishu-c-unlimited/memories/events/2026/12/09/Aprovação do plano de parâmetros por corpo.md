# Aprovação do plano de parâmetros por corpo（记录）
Em 2026-12-09, o plano D:\plan\苏住房C\visitlog-post-body-session.md foi aprovado com confirmação humana para mudar `POST /v2.0/article/visitLog/record` de parâmetros query para body em backend, C端 e G端. A causa registrada foi o erro 1105 porque o backend usava `@RequestParam`; o plano previa `VisitLogRecordDto` com `@RequestBody @Validated`, `recordVisit` enviando `bizType`/`bizId` no corpo, `/count` mantido com `@RequestParam`, dist regenerado pelos builds e commits separados nos três repositórios sem push.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: [cwd: resolvedFrom=D:\repository\苏住房C; cwdSource=workingDirectory.]
=== FILE: D:\plan\苏住房C\visitlog-post-body-session.md (Lines 1-41 of 41) ===
[Notice: revision=b06b555ad523083fa78c0ebb3c27f888e440e3341d4eed0bbe5ff2b197d76e5a; bytes=3578.]
1 | ---
2 | status: approved
3 | human_confirmed: true
4 | risk: low
5 | session: visitlog-post-body
6 | approved_sha256: 12c940535342cf4e185dbf683f09496360e6dfd2c85329342acf62e69f15fae8
7 | approved_version: 1
8 | title: visitLog/record 埋点由 query 改 body 传参（后端+C端+G端）
9 | ---
10 |
11 | # visitLog/record 埋点由 query 改 body 传参
12 |
13 | ## 一、前因后果
14 | curl 用 JSON body 传 `{bizType,bizId}` 调 `POST /v2.0/article/visitLog/record` 报 1105「bizType不能为空」，根因是后端 `record` 用 `@RequestParam` 只从 query/form 取参，不读 body。按用户约定「POST 接口参数一律放 body」，需后端改 `@RequestBody`，C 端与 G 端埋点调用同步改为 body 传参。
15 |
16 | ## 二、现状与证据
17 | - E1 `苏住房后端/.../visitLog/controller/VisitLogController.java:30-32` `record(@RequestParam bizType, @RequestParam bizId)`，GET `/count` 同为 `@RequestParam`（不改）。
18 | - E2 `苏住房C/zhi2-mobile-shimin/src/api/visitLog.js:6-11` `recordVisit` 用 `api.post(url, null, {params:{bizType,bizId}})`，参数在 query。
19 | - E3 `苏住房G/zhi2-web-admin/src/api/article/visitLog.js:6-8` G 端 `recordVisit` 用 `POST(url, null, {params})`，同 query；该文件在 `develop/v2.6.2-suzhufang` 分支（当前检出 develop/v2.6.2-suzhufang-maintain 无此文件）。
20 | - E4 `苏住房后端/.../article/like/domain/LikeDto.java:23-44` DTO 风格：`@Data` + `@ApiModel` + `@NotNull(message=...)` + `@ApiModelProperty`；`@RequestBody @Validated` 用法见 `like/controller/LikeController.java:115`。
21 | - E5 `苏住房后端/.../visitLog/service/impl/VisitLogServiceImpl.java:181-194` `insertOnce(bizType,bizId,...)` 接收两个标量参数，controller 只需从 DTO 取值后透传。
22 |
23 | ## 三、实施方案
24 | | 步骤 | 落点文件 | 改动 | 验证 |
25 | |---|---|---|---|
26 | | 1 | 后端 `visitLog/domain/VisitLogRecordDto.java`（新增） | `@Data` + `@ApiModel`，字段 `Integer bizType`(`@NotNull`)、`Long bizId`(`@NotNull`)，风格对齐 LikeDto | 编译 |
27 | | 2 | 后端 `VisitLogController.java:30-32` | `record` 改 `@RequestBody @Validated VisitLogRecordDto dto`，内部调 `visitLogService.record(dto.getBizType(), dto.getBizId())`；`/count` 保持 `@RequestParam` 不动 | 编译 |
28 | | 3 | C 端 `zhi2-mobile-shimin/src/api/visitLog.js:6-11` | `recordVisit` 改 `api.post(url, {bizType,bizId}, {...silentReq})`，body 传参，去掉 params | 构建 |
29 | | 4 | G 端 `zhi2-web-admin/src/api/article/visitLog.js:6-8` | 切 `develop/v2.6.2-suzhufang` 分支后 `recordVisit` 改 `POST(url, {bizType,bizId})`，body 传参 | 构建 |
30 | | 5 | C/G 两端 dist 编译产物 | 由前端构建重新生成，不改 dist 源文件 | 构建产出 |
31 |
32 | ## 四、验证计划
33 | - 后端：`service-expand` 模块编译（Maven），确认 `@RequestBody` DTO 无编译/校验冲突。
34 | - C 端/G 端：各自前端构建通过（构建命令见各仓 package.json）。
35 | - 接口回归：用用户提供的 curl（改 body 传参、bearer token 有效）调 record，期望不再报 1105；`/count` GET 回归不受影响。
36 | - 本次为纯接口传参方式改动，无 UI/样式/交互变更，不触发前端实机截图门。
37 |
38 | ## 五、范围与不做什么
39 | - 涉及：后端 service-expand（1 新增 DTO + 1 改 controller）、C 端 visitLog.js、G 端 visitLog.js。
40 | - 不做：`/count` GET 接口、埋点业务实现 ServiceImpl、bizType 枚举、dist 源文件手改、他人 worktree（bug7346-readcount/screen-motion）。
41 | - 提交：三个仓库分别提交（后端、C 端子模块、G 端子模块），不推送；worktree 隔离按各仓当前检出分支。
[Notice: 41 items displayed; complete=true; TruncatedBy: none; nextOffset=42; omitted=0; matched=41; failed=0.]

<!-- MEMORY_FIELDS
{
  "event_name": "Aprovação do plano de parâmetros por corpo",
  "goal": "aprovar mudança de parâmetros",
  "summary": "Em 2026-12-09, o plano D:\\plan\\苏住房C\\visitlog-post-body-session.md foi aprovado com confirmação humana para mudar `POST /v2.0/article/visitLog/record` de parâmetros query para body em backend, C端 e G端. A causa registrada foi o erro 1105 porque o backend usava `@RequestParam`; o plano previa `VisitLogRecordDto` com `@RequestBody @Validated`, `recordVisit` enviando `bizType`/`bizId` no corpo, `/count` mantido com `@RequestParam`, dist regenerado pelos builds e commits separados nos três repositórios sem push.",
  "ranges": "111-135",
  "source_extraction_id": "af0b1972836c481aa563368b3bd915d6",
  "version": 1,
  "memory_type": "events"
}
-->