# 多仓库记忆提取管道扩仓 hop7 起始
github.com-tyvt-skills 的扩仓链于 2026-12-12 续接 hop7，读取 hop6 交接文档并核查环境后准备启动正式写批次；截至本会话结束未起写进程、未改代码。

## 链元信息与目标
- chain_id=多仓库记忆提取管道扩仓，hop=7，不设 maxHops（AGENTS.md P0 2026-11-23；reminder 的「上限 10」按「文档与上下文冲突以文档为准」忽略）；完成判定＝第 4 节全部清空（零覆盖仓 OV 产出记忆且抽查召回非空、分类扩面/结构修复有结论、state 提交决策明确、过程产物清理）。
- 原始目标（用户 2026-12-12 09:47）：「我目前的仓库批量抽取完成了哪些，还有哪些可做，总结一下」→「按你的建议做吧」采纳 P0：对零覆盖仓扩仓补提，先做门户/苏住房/园区/太仓系，复用现成命令、单写进程、每批抽查；验收＝零覆盖仓在 OV 产出记忆文件且抽查召回可用。
- 已完成勿重做：hop1 盘点、hop3 修复+selftest+园区 12 仓批次（commit 446f0c6eb、plan approved_sha256=520f0bd0…c40a3eb5a v24 已过 gate）、hop4 召回抽查与 state 差额结案、hop5 盘点、hop6 12 仓 dry-run。

## 第 4 节待办（hop6 继承，按优先级）
- [P1 核心] 正式写批次：复制 $env:TEMP\mempipe-expand-batch1.ps1 改 $repos+新日志名（勿覆盖 batch1.*），对 12 仓按 --only <仓名> --wait 单写进程逐仓跑，比对 written/write_failed，每批正文特征词 ov find 抽查召回；12 仓已 dry-run 确认 written>0 跳过过滤，太仓物管后端纳入正常跑，之后再续 54 候选（容器组 dry-run 过滤 written=0）。
- [P1] 分类扩面：config.yaml:49-73 categories 仅 4 类（bug_fix/bug_root_cause/config/deploy_env），决策信号只落 decisions；改脚本须重走 plan gate。
- [P2] bug_root_cause 结构损坏：桶内 19 条 ov find 检索不到，根级 5 条文件名截断（-C--3dee5abd、-V3--c57b437e）。
- [P3] 跨仓污染（MicroCommunityWeb top 全为 zhi2-web-admin、无仓级过滤）、state 提交决策（extract_state.json tracked 且 dirty：done_sha=476/category_done=3837/decisions=415/category_keys=3567，hop3–hop6 未提交）、过程产物清理（收尾删 batch1.*、mempipe-hop6-probe.ps1/.log、dsh-spill-*）。

## hop7 起始环境与探针数据
- 2026-12-12 核查 NO_WRITER_PROCESS；TEMP 下 mempipe-expand-batch1.ps1/.log/.failed.txt/.uris.txt 均在（failed/uris 均 2 字节即空）。
- batch1.ps1 模板 12 仓＝园区V0/园区V2H5/园区V0H5/园区V0APP后端/园区表决H5、苏州市区租赁一件事H5/租赁一件事V0/V1、i淮安H5/iHome小程序/iHomePC/苏找房web；日志尾见 iHomePC written=11、苏找房web written=20、verify_failed=0。
- hop6 12 仓 dry-run written：门户 370、门户H5 14、门户后端 9、苏住房C 335、苏住房G 924、苏住房后端 454、苏住房防汛C端 245、太仓G 115、太仓一网通办H5 28、太仓存量房 176、太仓物管 110（11 仓合计 2780、exit=0）；太仓物管后端 ov search 卡死已 kill、未测。
- 54 候选（hop5 口径 66 清单去掉本跳 12 仓）：estate-manage、estate-manage-v3、i淮安公版、产品2.0、保障房G、兴化物管、园区公共收益、园区物管2.0、城建馆G端/游客核验/游客预约、大丰V0、宜兴公共收益、家园区一网通办、宿迁交易平台G/移动端、宿迁存量房、宿迁苏服办、建湖G、惠山二期G/H5、惠山小程序、惠山物管V1/后端、扬州存量房、无锡市区G/小程序嵌入H5、无锡锡山V2/业主决策H5、昆山G/市民、榆林G、江阴H5/公共收益、泰兴G/小程序、淮安存量房/涟水存量房V0/物管、物业手持B端、相城G、省协会G、考评子系统G端/H5、苏州市区苏服办、苏州市房地产检测V3后端/监测/监测V3、苏找房G端/移动端、通州V0、锡山物管V0、靖江商品房V0/物管。

## 锚点与已知坑
- extract_decisions.py（hop3 commit 446f0c6eb 已用 git -c http.version=HTTP/1.1 push）：:285-300 split 修复、:305-392 跳过点记账、:103-123 discover、:548-600 main（--only/--dry-run/--wait）；config.yaml:49-73 4 类。
- dry-run 也调 ov search 去重、可能卡死（判据＝父 python CPU 极低挂 >5min、子 ov.exe ov search dedup_key:*），处置＝Stop-Process 强 kill 父子后正式批次重试、勿当代码 bug；state 备份落 TEMP 不进仓库。
- ov find 按仓名混入 peers/* 精编记忆，验证写入须用正文特征词+核对 frontmatter source_repo/commit_sha；PowerShell -like '[dry-run] ov write*' 的 [...] 报错、改 -match '^\[dry-run\]'；read 首次探索被 guard 拦（精确路径用 pwsh Get-Content -LiteralPath 或带 offset/limit）；git status 大量脏 OV-data 文件、提交须显式限定单文件。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "多仓库记忆提取管道扩仓hop7",
  "source_extraction_id": "cac672a1eba44148b02f068e6f94120d",
  "version": 1,
  "memory_type": "entities"
}
-->