# 多仓库记忆提取管道扩仓 hop5 交接
github.com-tyvt-skills 的多仓库记忆提取管道扩仓链 2026-12-12 由 hop5 交接文档接续；交接时为步骤边界，无写进程/build/test/前端验证/ask 等待，本跳未改代码、未提交，仅核查环境与盘点候选仓。

## 链元信息与本跳变更
- chain_id=多仓库记忆提取管道扩仓，hop=5，不设 maxHops：AGENTS.md P0（2026-11-23）规定链路无硬跳数上限，终止只看第 4 节清空；reminder 的「上限 10」不适用，文档与上下文冲突以文档为准。
- 原始目标：用户 2026-12-12 09:47「我目前的仓库批量抽取完成了哪些，还有哪些可做，总结一下」后回「按你的建议做吧」采纳 P0：对零覆盖仓扩仓补提，先门户/苏住房/园区/太仓系，复用现成命令、单写进程、每批抽查；验收＝零覆盖仓在 OV 产出记忆且抽查召回可用。
- 完成判定＝第 4 节全部清空（43 组仓 OV 产出且抽查召回非空、分类扩面/结构修复有结论、state 提交决策明确、过程产物清理）。
- 约束：单写进程（同一时刻不得起第二个 extract_decisions.py）；代码改动已 gate 过（plan approved_sha256=520f0bd0…c40a3eb5a v24），新改动须重送审+人工确认；--dry-run 不写状态；state 备份在 TEMP 不进仓库。

## 已完成继承与本跳核查（勿重做）
- hop1–hop4：extract_decisions.py:296/297 split 缺陷已修并 commit 446f0c6eb(main)+push（HTTP/1.1 绕 schannel）；selftest/园区V0 dry-run(written=583)/plan v24 gate 全绿。
- 园区系+租赁系 12 仓批次 12/12 exit=0、written 合计 190、write_failed=0；hop4 召回抽查通过（正文特征词 6 条 score 0.91–0.95）、state 差额 24 结案＝dup 跳过机制。
- 本跳核查：NO_WRITER_PROCESS；TEMP 下 mempipe-expand-batch1.ps1/.log/.failed.txt/.uris.txt 与 12 仓日志均在，日志 written=20+20+3+20+4+12+20+20+20+20+11+20=190，与 hop4 一致（不重跑）。
- 候选盘点：discover() TOTAL=140（子模块条目 62、顶层 78）；排除已覆盖 17 与 hop3 已跑 12 后顶层候选 66；hop1 权威口径 55 组零覆盖＝49 自身 git 仓+6 共享子模块（zhi2-mobile-visitor/zhi2-mobile-admin-h5-c-unlimited/wygl-wxxcx-dev-slh），hop3 已跑 12、余 43 组。

## 第 4 节待办与候选仓清单
- [P1 核心] 其余零覆盖仓扩仓批次：从 66 候选取、优先门户H5/门户后端、苏住房系、太仓系；复制 $env:TEMP\mempipe-expand-batch1.ps1 改 $repos 与新日志名（勿覆盖 hop3 batch1.*），单写进程逐仓 --wait，可先 --dry-run 过滤 written=0 容器组，每批后正文特征词 ov find 抽查。
- [P1] 分类扩面：config.yaml:49 仅 4 类（bug_fix/bug_root_cause/config/deploy_env），决策信号只落 decisions 321 条；改脚本须重走 plan gate。
- [P2] bug_root_cause 结构损坏：桶内 19 条 ov find 检索不到、根级 5 条文件名截断（-C--3dee5abd/-V3--c57b437e）。
- [P3] 跨仓污染（MicroCommunityWeb top 全为 zhi2-web-admin）、state 提交决策（extract_state.json dirty：done_sha=476/category_done=3837/decisions=415/category_keys=3567，hop3–hop5 未提交）、过程产物清理（$env:TEMP\mempipe-expand-batch1.*、dsh-spill-*）。
- 66 个顶层候选仓（第 6 节原文，供下一跳直接取用）：estate-manage | estate-manage-v3 | i淮安公版 | 产品2.0 | 保障房G | 兴化物管 | 园区公共收益 | 园区物管2.0 | 城建馆G端 | 城建馆游客核验 | 城建馆游客预约 | 大丰V0 | 太仓G | 太仓一网通办H5 | 太仓存量房 | 太仓物管 | 太仓物管后端 | 宜兴公共收益 | 家园区一网通办 | 宿迁交易平台G | 宿迁交易平台移动端 | 宿迁存量房 | 宿迁苏服办 | 建湖G | 惠山二期G | 惠山二期H5 | 惠山小程序 | 惠山物管V1 | 惠山物管V1后端 | 扬州存量房 | 无锡市区G | 无锡市区小程序嵌入H5 | 无锡锡山V2 | 无锡锡山业主决策H5 | 昆山G | 昆山市民 | 榆林G | 江阴H5 | 江阴公共收益 | 泰兴G | 泰兴小程序 | 淮安存量房 | 淮安涟水存量房V0 | 淮安物管 | 物业手持B端 | 相城G | 省协会G | 考评子系统G端 | 考评子系统H5 | 苏住房C | 苏住房G | 苏住房后端 | 苏住房防汛C端 | 苏州市区苏服办 | 苏州市房地产检测V3后端仓库 | 苏州市房地产监测 | 苏州市房地产监测V3 | 苏找房G端 | 苏找房移动端 | 通州V0 | 锡山物管V0 | 门户 | 门户H5 | 门户后端 | 靖江商品房V0 | 靖江物管

## 锚点与坑
- 文件锚点：extract_decisions.py :285-300/:305-392/:103-123/:548-600；config.yaml:49-72 categories 4 类；extract_state.json（dirty，计数见上）。
- 勿重跑 hop1 ov ls 盘点（>10 分钟）、hop3 selftest/dry-run/12 仓批次、hop4 召回抽查与差额核对；勿用「3 段 split 缺陷」说法（已修，实测 4 段、空正文 parts[3] strip 后为空、len==3 才是历史分支）。
- ov ls CLI 可直连 viking:// URI、输出 40 列折行按 ^\d+\. file 计数勿匹配 .md$；ov find 按仓名混入 peers/* 精编记忆，验证须用正文特征词+核对 frontmatter source_repo/commit_sha；PowerShell -like '[dry-run] ov write*' 的 [...] 是通配符会报错、改用 -match '^\[dry-run\]'。
- push 首次 schannel 失败→git -c http.version=HTTP/1.1 push origin main；git status 大量脏 OV-data、提交须显式限定单文件；plan_review 24 轮 pass 勿重复送审；read 首次探索被 guard 拦时改带 offset/limit 的 pwsh Get-Content -LiteralPath。
- 新会话第一步：回报目标与第 4 节待办、不重跑第 3 节；从第 4 节第 1 项批次扩仓做起；第 4 节清空则完成，再触顶按 session-handoff skill 交接 hop=6（chain_id 不变、不写 maxHops），DTSTART 用 Get-Date 现算 +10~20 秒。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "多仓库记忆提取管道扩仓hop5交接",
  "source_extraction_id": "8c0ef65991e348f5b1430c43d4a5f588",
  "version": 1,
  "memory_type": "entities"
}
-->