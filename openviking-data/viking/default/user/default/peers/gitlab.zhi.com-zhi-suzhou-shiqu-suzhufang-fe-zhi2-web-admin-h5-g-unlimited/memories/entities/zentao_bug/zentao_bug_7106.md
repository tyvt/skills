# 禅道缺陷 7106（小区公告返回404）
禅道 bug 7106 是物业手持B端（D:\repository\物业手持B端，分支 main-suzhufang）的前端修复任务，禅道链接 http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7106；截至 2026-11-30 hop10 前端验证门已通过、用户已确认，提交推送与禅道回写待 hop11 接续。

## 症状与根因
- 症状一：公告页 `#/pages/announcement/index` 把发布单位显示成字面值“发布单位”，真实值为“江苏诗漫林物业管理有限公司”；测试库 SYS_MSG.PUBLISH_UNIT 实为真名，属前端文案问题。
- 症状二：公告页返回后 404 `/api/v2.0/property/backlog/statistics?complexId=667597262967227`；`src/api/home.js:33-37` 调用、`src/pages/home/index.vue:332` 调用点，当前苏住房后端已无该接口（仅旧 estate-manage 有）。
- 发布单位根因：`src/pages/announcement/index.vue:156` 兜底 `|| '发布单位'` 导致显示字面值。
- 仓库范围经用户两次确认：先选苏住房C（zhi2-mobile-shimin），后据证据改确认为物业手持B端；该端点仅存在于物业手持B端与泰兴小程序，不在苏住房C/G端 admin，host `unlimited.b.h5.shimin.mobile...` 为判别依据。

## 修复与构建
- 用户授权前后端一起改，范围仅限后端 SysMsgListVo 加两处前端；三处改动已落地并 diff 核对：SysMsgListVo 补 publishUnit 字段、公告页兜底显示 `-`、首页移除 getBacklogStatistics 路由。
- 三处改动属已完成工作，禁止重做。
- 基线及改动后前端构建均 exit 0；后端 Maven exit 1 经 stash 对比证明为既有问题、与本修复无关。
- 禅道数据与根因已核对完成。

## 验证门（hop10 已通过）
- 复用已登录会话 bug7106-e91695ee90b8（不再走验证码）出首页 full 图 `C:/Users/Administrator/AppData/Local/Temp/bug7106-home-20261130-165713.png` 与公告页 full 图 `C:/Users/Administrator/AppData/Local/Temp/bug7106-announcement-20261130-165747.png`，均自检有效、present 并内嵌。
- 接口 16200.119 status=200、code=200、msg=查询成功、rows=[]（当前账号无公告故空态），404 已消除；首页待办区正常渲染 `--`，未再报错。
- 用户 2026-11-30 确认「验证通过，提交推送并回写禅道」。
- 登录于 hop9 成功（userLogin code:200 拿 token）、停 `#/pages/home/index`；验证码一次性且有时效，勿跨跳复用答案，不得重走验证码。
- 两仓 worktree 快照：前端 main-suzhufang（dirty=3），后端改动在 common-framework 子模块（DETACHED，dirty=2），SysMsgListVo 在该子模块内。

## 交接与待办（hop11）
- 交接文档 hop10 `D:\plan\苏住房G\HANDOFF-CHAIN-禅道7106小区公告返回404-hop10-20261130-1655.md`；hop11 `D:\plan\苏住房G\HANDOFF-CHAIN-禅道7106小区公告返回404-hop11-20261130-1702.md`（含三处改动、验证证据、待办与禁止重做项）。
- 成本触顶 150k 按 skill 交接；接续会话 schedule-2481af76…（hop11，new_once，DTSTART 17:03:57 现算 +15 秒，prompt 未带 maxHops）；新会话置顶为宿主 UI 行为，当前工具无法核验/纠正，已按 target=new_once 正确排程。
- 待办：两仓提交推送（排除 bun.lock/bootstrap.yml/_review.json，common-framework DETACHED 按 submodule-commit 走分支 worktree）→ 禅道 7106 回写附图 → 产物清零（含 token 临时文件）。
- 截图证据本跳不删，留待落禅道后清理。


<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7106",
  "source_extraction_id": "ca51bdae821a402b86c24310cb517d20",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "version": 6,
  "memory_type": "entities"
}
-->