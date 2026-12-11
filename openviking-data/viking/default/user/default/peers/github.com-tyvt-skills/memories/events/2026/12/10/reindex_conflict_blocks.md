# 摘要
于 2026-12-10, `viking://user/default/memories/entities/bug_root_cause` repeatedly returned `[CONFLICT] already has a reindex in progress`; the queue was backed up with Reindex 1 and ContentWrite about 9028, later Pending about 9073 and In progress 17, so extract `--wait`, changed_files_ab, and MCP per-item writes were blocked; `ov glob` count was 18 below 20 and `ov task list -o json` returned an empty array.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: {"ok":false,"error":{"code":"CONFLICT","message":"URI viking://user/default/memories/entities/bug_root_cause already has a reindex in progress","details":{"uri":"viking://user/default/memories/entities/bug_root_cause"}}}
[exit code: 1]
**assistant [peer=github.com-tyvt-skills]**: 队列仍拥堵（Reindex 1、ContentWrite 约 9028）。正在查进行中的 reindex 任务并读 `extract` 主流程。
**user [peer=github.com-tyvt-skills]**: |    Reindex     |    0    |      1      |     0     |    0     |   0    |   1   |
...
**user [peer=github.com-tyvt-skills]**: {"ok":false,"error":{"code":"CONFLICT","message":"URI viking://user/default/memories/entities/bug_root_cause already has a reindex in progress","details":{"uri":"viking://user/default/memories/entities/bug_root_cause"}}}
**assistant [peer=github.com-tyvt-skills]**: Reindex 锁仍被占用。正在查找取消或查询进行中的 reindex 任务的方法。
...
**user [peer=github.com-tyvt-skills]**: {"ok":true,"result":[]}
...
**user [peer=github.com-tyvt-skills]**: ...## 交接原因与阈值证据

- hop=29（schedule 接续）：`ov reindex viking://user/default/memories/entities/bug_root_cause` 仍 **CONFLICT**；`ov status` Pending≈9073、In progress 17。`extract --wait` / `changed_files_ab` 未执行。

## 原始目标

20–30 条 bug_root_cause 小批；完成判定：7 条写入 + glob≥20 + find 改善。

## 已完成

- hop=29：读 hop28；回报目标与 §4。
- `ov reindex` → CONFLICT。
- `ov status`：Pending 9073，In progress 17。
- `ov glob` → count=18（<20）。

## 未完成

1. reindex 无 CONFLICT → `python extract_decisions.py --cat bug_root_cause --limit 7 --wait`
2. 写入后 `ov reindex` 子树 + `python changed_files_ab.py`
3. glob≥20、verify_written=0、find 改善

**待写 7 URI：** 见 hop26 交接。

## 关键决策与约束

chain_id=bug_root_cause消费层与小批提取 hop=29。busy 禁止 extract。ov=`C:\Program Files\Python310\Scripts\ov.exe`。

## 文件锚点

scripts/memory-pipeline/extract_decisions.py、changed_files_ab.py。

## 验证状态

未执行（reindex busy）；glob=18。

## 已知坑

busy 禁止 extract。

## 新会话第一步

1. 读本文件 §2/§4；hop=30。
2. reindex 无 CONFLICT → extract --wait + changed_files_ab。


<!-- MEMORY_FIELDS
{
  "event_name": "reindex_conflict_blocks",
  "goal": "Track reindex blockage",
  "summary": "On 2026-12-10, `viking://user/default/memories/entities/bug_root_cause` repeatedly returned `[CONFLICT] already has a reindex in progress`; the queue was backed up with Reindex 1 and ContentWrite about 9028, later Pending about 9073 and In progress 17, so extract `--wait`, changed_files_ab, and MCP per-item writes were blocked; `ov glob` count was 18 below 20 and `ov task list -o json` returned an empty array.",
  "ranges": "14-16,59-60,86,141-148",
  "source_extraction_id": "c4fd3e5143f14fa09de87bb9e94f95a1",
  "version": 1,
  "memory_type": "events"
}
-->