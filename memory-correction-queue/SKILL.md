---
name: memory-correction-queue
description: 当 agent 从 OpenViking 召回的记忆被当场发现错误时，用本技能标记原记忆并入修正队列；每周 process 全自动删除/覆盖错误记忆、不积压。凡涉及「召回记忆与实时证据冲突」「标记错误记忆」「修正队列」时加载。
---

# 错误记忆当场标记 + 每周修正队列

## 触发条件
仅当**本轮工具实时证据**证明召回记忆错误时才标记，二态判定：
- **INVALID → 标记**：幻觉/测试垃圾/隐私违规/与代码或 DB 或用户新陈述不符。
- **VALID → 不标记**：现状与记忆一致。证据不足按现状核对，无法证明有效即判 INVALID。
- 证据优先级：本轮工具实时代码核对 > 用户新陈述 > 召回记忆交叉一致性 > source_of_truth 权威记忆。
- **禁止**凭印象/单凭无 frontmatter 或空证据就标记（那不是错误证据）。证据须落到 `文件:行号` 或接口/SQL 返回。

## 当场标记（mark）
```bash
python D:/repository/skills/scripts/memory_correction.py mark \
  --uri "<viking://user/default/memories/.../xxx.md>" \
  --verdict invalid \
  --evidence "D:/repo/proj/src/a.py:42 现状为 X,记忆写 Y" \
  --action delete        # 或 --action overwrite --replacement-file <新正文文件>
```
- mark 会：先把原文+frontmatter 快照落 `~/.dsh/cache/memory-correction/snapshots/<id>.md`，再把原记忆打 `correction_pending/correction_verdict/correction_queued_at/correction_note` 四字段，最后入队 pending。
- 同一 URI 已有活动条目会跳过，不重复入队。
- overwrite 必须给新正文文件且非空，否则拒绝。
- 标记后回报 queue id 与证据给会话，用户可见。

## 队列运维
```bash
python .../memory_correction.py list [--status pending] [--verbose]
python .../memory_correction.py stats
python .../memory_correction.py process --dry-run   # 先看不写
python .../memory_correction.py process             # 每周全自动执行
python .../memory_correction.py restore <id>        # 误判回滚(置 restored, 不再被处理)
python .../memory_correction.py requeue <id>        # 显式重入 pending
```

## 每周处理（自动）
- DSH 定时任务 `OpenViking 错误记忆每周修正`（target=new，每周日 03:00）执行 `process`：自愈 → 哈希校验 → delete 走 `ov rm` / overwrite 走 `ov write` → 回读验证 → 清 pending。
- 用户 2026-12-10 定调：**删除+覆盖全自动、无需人工确认**，覆盖 11-18「INVALID 删除需人工确认」旧规则，仅限本队列通道。
- 哈希不符（并发改动）记 refuse 跳过，绝不覆盖新内容；失败项留 failed 仅报表。
- 审计日志 `~/.dsh/cache/memory-correction/audit.jsonl`；快照是 OV 侧删除的唯一回滚依据（git 不覆盖 OV 数据）。

## 边界
- 只处理 `viking://user/default/memories/` 下单文件 `.md`；禁目录/递归。
- 与 `memory_audit.py` 分工：audit=随机抽检写 audit_status；本技能=当场发现错误写 correction_* 并进队列，互不覆盖对方字段。
- 工具调用失败按 `tool-call-hygiene` 自愈，同形态不重试。
