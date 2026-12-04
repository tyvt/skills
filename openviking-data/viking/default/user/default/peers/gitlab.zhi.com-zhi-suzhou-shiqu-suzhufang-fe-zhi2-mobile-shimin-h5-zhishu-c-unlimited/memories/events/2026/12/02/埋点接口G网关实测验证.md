# Summary
2026-12-02，负责人请求在 G 开发环境网关用测试账号 15190562801 验证文章、问题、视频的埋点。助手完成接口级实测：在 G 域名网关 http://unlimited.g.h5.admin.web.v2.suzhufang.shiqu.suzhou.dev.zhi.com 上，文章资讯（bizType=1）、政策文章（bizType=2）、常见问题（bizType=6）在 record 后 PV/UV 均由 0/0 变为 1/1，在线课堂视频（bizType=4）由 1/0 变为 2/1；未发布内容、不存在的 id 记录后仍为 0/0，无 token 游客 record 返回 200，bizType 与 bizId 组合独立计数。结论为埋点接口可用，C 端调用逻辑与 G 端展示口径一致。因 agent-browser 访问 *.zhi.com 与 *.zhishusz.com 被 ERR_BLOCKED_BY_CLIENT 拦截，端到端页面点击验证未能完成，改用接口级验证。助手未改动任何代码，也未清理工作区中他人未提交的改动（ImageGrid.vue、ZsUploader.vue 等）与仓库根残留空文件。
# 2026-12-02 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: 测试文章、问题、视频的埋点，连到http://unlimited.g.h5.admin.web.v2.suzhufang.shiqu.suzhou.dev.zhi.com/开发环境网关，用15190562801/{{ov_privacy:default:viking://~/privacy/credential/deploy_env-suzhufang-c-local#/values/password}}这个用户测试
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: **结论：埋点接口在 G 开发网关实测可用，四类内容在 record 后 PV/UV 从 0 变 1（视频那条 PV 2 是因为它本来就有 1 次），C 端调用逻辑与 G 端展示口径一致。**未改动任何代码。

**链路**（C 端 `zhi2-mobile-shimin`，分支 `suzhou-shiqu-suzhufang-main-v2.1`）
- `src/api/visitLog.js:4` → `POST /api/v2.0/article/visitLog/record?bizType&bizId`；`visitLog.js:11` → `GET .../count`
- `src/utils/syncVisitStat.js:5` 仅在 `publishState === '1'` 时上报，失败 `catch(() => {})` 不阻塞
- 调用点：[detail.vue:36](zhi2-mobile-shimin/src/pages/news/detail.vue#L36) 资讯、[PolicyDetail.vue:54](zhi2-mobile-shimin/src/pages_my/onlineService/PolicyDetail.vue#L54) 政策、[QuestionDetail.vue:34](zhi2-mobile-shimin/src/pages_my/onlineService/QuestionDetail.vue#L34) 问题、[ClassDetail.vue:52](zhi2-mobile-shimin/src/pages_my/onlineService/ClassDetail.vue#L52) 视频
- bizType（[visitBizType.js:11-38](zhi2-mobile-shimin/src/utils/visitBizType.js#L11-L38)）：资讯=1、政策法规=2、办事指南=3、在线课堂/视频=4、典型案例=5、常见问题=6

**实测结果**（G 网关 `.../dev.zhi.com`，账号 15190562801）

| 内容 | 接口 | bizType | 记录前 PV/UV | record | 记录后 PV/UV |
|---|---|---|---|---|---|
| 文章资讯 | `richText/list?richTextType=6` | 1 | 0/0 | 200 `data:true` | **1/1** |
| 政策文章 | `richText/list?richTextType=3` | 2 | 0/0 | 200 | **1/1** |
| 常见问题 | `problem/page` | 6 | 0/0 | 200 | **1/1** |
| 在线课堂视频 | `video/page` | 4 | 1/0 | 200 | **2/1** |

边界用例：未发布（`publishState=0`）问题记录后计数仍为 0/0（符合「只埋已发布」）；不存在的 id 为 0/0；无 token 的游客 record 也返回 200（与 G 端按 token/设备计 UV 的口径吻合）；bizType 与 bizId 组合独立计数（同 id 换 bizType 查为 0/0）。

**两点待定**
1. 网页自动化本次无法完成端到端页面点击验证：本机会话里 `agent-browser` 访问 `*.zhi.com` / `*.zhishusz.com` 一律 `ERR_BLOCKED_BY_CLIENT`（公网可访问、`127.0.0.1` 可访问，属域名策略拦截），所以改用接口级验证。需要点页面复验时得放开该域名或换机器。
2. 当前工作区有他人未提交的改动（`ImageGrid.vue`、`ZsUploader.vue` 等）与仓库根残留空文件（`i.outerHTML.slice(0`、`k+'` 等），本次未触碰，也没清理——是否清理由你决定。

<!-- MEMORY_FIELDS
{
  "event_name": "埋点接口G网关实测验证",
  "goal": "验证埋点接口可用性",
  "summary": "2026-12-02，负责人请求在 G 开发环境网关用测试账号 15190562801 验证文章、问题、视频的埋点。助手完成接口级实测：在 G 域名网关 http://unlimited.g.h5.admin.web.v2.suzhufang.shiqu.suzhou.dev.zhi.com 上，文章资讯（bizType=1）、政策文章（bizType=2）、常见问题（bizType=6）在 record 后 PV/UV 均由 0/0 变为 1/1，在线课堂视频（bizType=4）由 1/0 变为 2/1；未发布内容、不存在的 id 记录后仍为 0/0，无 token 游客 record 返回 200，bizType 与 bizId 组合独立计数。结论为埋点接口可用，C 端调用逻辑与 G 端展示口径一致。因 agent-browser 访问 *.zhi.com 与 *.zhishusz.com 被 ERR_BLOCKED_BY_CLIENT 拦截，端到端页面点击验证未能完成，改用接口级验证。助手未改动任何代码，也未清理工作区中他人未提交的改动（ImageGrid.vue、ZsUploader.vue 等）与仓库根残留空文件。",
  "ranges": "0,188-201",
  "source_extraction_id": "98541e52d027479dace69f62897c8f87",
  "version": 1,
  "memory_type": "events"
}
-->