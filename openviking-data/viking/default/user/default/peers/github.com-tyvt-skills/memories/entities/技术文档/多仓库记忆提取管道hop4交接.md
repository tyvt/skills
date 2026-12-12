# 多仓库记忆提取管道 hop4 交接
github.com-tyvt-skills 在 2026-12-12 04:05 会话完成状态差核对与批量召回抽查，随后因成本触顶准备交接 hop5。

## 交接状态
- chain_id=多仓库记忆提取管道；本会话自认 hop=4，§9 要求续接（§4 未完成项 3–7 仍开放，1、2 已解决）。
- 成本多次 over-budget 预警触顶，按 §9 交接 hop5，不在超预算会话启动 43 仓长批量。
- 结束前正准备读取本地时间以写交接文档并计算 schedule_create 的 DTSTART（约 +15s，Asia/Shanghai）。

## 状态差核对（已解决）
- 基线 BAK：done_sha=466、category_done=3633；当前 CUR：done_sha=476、category_done=3837，增量 +10/+204，合计 214。
- decisions 与 category_keys 均为 object、count=1（嵌套对象）；state keys=done_sha、decisions、category_done、category_keys。
- 12 仓批量：written=190、sum_dup=24（2+2+1+6+0+0+7+0+2+3+0+1）。
- 结论：state 增量 214 = written 190 + dup 24，属设计行为非异常；decision-dup 仍追加 done_sha（extract_decisions.py:316）、category-dup 仍追加 category_done（:361），但都不计入 written。

## 批量执行与召回
- 批量脚本覆盖 12 仓：园区V0、园区V2H5、园区V0H5、园区V0APP后端、园区表决H5、苏州市区租赁一件事H5、租赁一件事V0、租赁一件事V1、i淮安H5、iHome小程序、iHomePC、苏找房web；合计 written=190。
- 带 `source_repo`/`commit_sha` frontmatter 的批量决策文件非空且高可召回（95%/93%），园区V0/租赁一件事仓库名首次命中、无需重试。
- `ov ls` 可直接作用于 viking:// URI（guard 提示仅信息性）；bug_root_cause 桶文件计数=7，含 `/-`、`/-2-0`、`/-C`、`/-G` 子目录。

## 未完成与约束
- 未完成项 3–7：扩批到门户/苏住房/太仓系等用户采纳范围（约 43 仓），交新会话执行。
- 核对结论依赖 `scripts\memory-pipeline\extract_decisions.py:309-361` 的 decision/category 双路径逻辑。
- 禁止在超预算会话内重跑宽搜/整读与重复勘察；hop5 直接开跑。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop4交接",
  "source_extraction_id": "7dec36c74ca146e580b8cbab42014b58",
  "version": 1,
  "memory_type": "entities"
}
-->