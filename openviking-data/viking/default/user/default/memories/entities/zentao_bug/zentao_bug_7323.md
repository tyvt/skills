# 禅道缺陷 7323
禅道 7323 是无锡锡山业主决策 H5 的业委会选举 UI 优化缺陷，2026-12-07 计划重审通过并获用户确认实施，代码改动尚未开始。

## 缺陷与验收
- 禅道 bug 7323《【锡山小程序】业委会选举UI优化调整》，原始目标仅链接 http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7323；status=active/type=Page/product=22/project=204/execution=205，zt_action 仅 opened/assigned/edited、无后端接口变更备注。
- 验收两点：①候选人确认/签字/最新选举记录详情/选举记录详情 4 处灰底「背景层固定，当前显示半截」；②默认头像换附件新版、针对全局（不仅选举）。
- steps 615 字取全；附件 26078/26083/26085/26086 为现象截图（确认页红字、签字页、记录详情灰底水平截断），26101「默认头像.svg」56×56（圆底 #F6FAFF + 人形 #B2D1FE，tiany 17:26:33 追加）；4 图下载到 D:\禅道附件\bug\7323\ 并 vision 判读。
- chain_id=禅道7323选举背景层与全局默认头像、hop=1、maxHops=10；完成判定=构建 exit0 + 前端出图经用户确认 + 提交推送 + 禅道 status=resolved 且 comment 附图 + 产物清零。

## 定位与环境
- 背景层落点：form.vue:112-118（确认/签字共享 .container，无 min-height）、ResultDetail.vue:85-90 与 ResultRecord.vue:102-107（.container flex:1 父级未定高）；既有约定 CandidateDetail.vue:116-120 非 scoped <style> 给 page 设灰底。
- 头像资源：header_img.png（选举兜底）、default-avatar.png（登录/首页，文件名 .png 实为 WebP 字节）；容器均正方形（CandidateList 76rpx、CandidateDetail 180rpx、login/home 142rpx），ZsImage.vue:23-26 的 szf/default.png 是城市插画非头像、不改。
- 环境：worktree main-feature-v2、dirty=0、HEAD 609f2ec1508f（独立仓无子模块）；部署面板 xishan-owner-h5 仅 local port 8194，dist=D:/repository/无锡锡山业主决策H5/dist，HTTP 200。

## 计划与确认进度
- 计划 D:/plan/无锡锡山业主决策H5/session-d5b8f9c0-9efe-4de2-8525-4fc494bb918e.md：首轮 plan_review pass 82 分，按 3 条 P1 编辑补充头像转换方法/容器尺寸/目标端说明及「四页截图必做」后重审 pass 80 分、P0=0、approved_sha256=ed5701e6fa164240cdcc2a1a34ebb50498133f1d710048f805b09846f2976a54、approved_version=1。
- 2026-12-07 用户经 ask_user_question 选「确认实施」；读计划时 frontmatter 仍 status: draft / human_confirmed: false，待回填 approved。
- 头像源 C:/Users/Administrator/AppData/Local/Temp/zentao-7323/avatar-render.png（headless Chromium 由 26101 渲成 112×112 PNG，形态自检正确，HTML 同目录 render.html）；基线 npm run build exit 0。
- 已知坑：agent-browser daemon 卡住、登录需灵犀 SDK headless 进不去；default-avatar.png 实为 WebP 需改扩展名查看；项目内文本用 ops_inspect_local_file、技能目录用 shell cat、.vue 不能 read_image。


<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7323",
  "source_extraction_id": "0e8547729bc6480e8c93c919bd491a09",
  "version": 1,
  "memory_type": "entities"
}
-->