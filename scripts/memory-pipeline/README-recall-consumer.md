# 消费层检索（Agent）

## 何时用
- 查询像根因/组件名/`bug_root_cause` 时，**在** `mcp__openviking__search` **之外**跑本目录 CLI，用 `changed_files` 重排后再 `mcp read`。
- 离线 A/B 已结束；不要继续拧系数。

## 命令
```powershell
cd D:\repository\skills\scripts\memory-pipeline
python agent_recall_rerank.py "zs-table fill-height" --json
python recall_diagnose.py --json
```

## 诊断标签
| 标签 | 含义 |
|------|------|
| `OK_NARROW` | 窄域 `bug_root_cause/` find 已召回 |
| `SCOPE_GAP` | 仅宽域 `entities/` 能召回 |
| `FIND_GAP` | 模式 grep 命中 URI，但未满足 read+token 双证 |
| `INDEX_GAP` | **read OK + 全库 grep token OK + 窄/宽 find 均无** → 语义索引弱，可试 reindex 或 grep 扩池 |
| `ABSENT` | 三路皆无 → **先** `ov read` URI：**读得到**则再全库 `ov grep` 独特词；grep 有、find 无 = **`INDEX_GAP`**（见 `decision-range` 锚点） |
| `CLI_ERROR` | find 超时或子进程失败，**不等于** ABSENT |

## 二期门控（连续 3 天稳定再下沉插件）

真人「top3 被接受、未人工 grep 兜底」暂无埋点 → **日检代理**：`recall_consumer_monitor.py`

| 严格 pass（单锚点） | `uris_top` 非空 + 期望 URI 在 rerank **top3** + `grep_expand_count==0` |
| 日通过 | 全部锚点严格 pass |
| `plugin_gate_ready` | 连续 **3 个自然日** 均有日检且均通过 |

```powershell
cd D:\repository\skills\scripts\memory-pipeline
python recall_consumer_monitor.py --json
```

缓存：`%USERPROFILE%\.dsh\cache\recall-consumer-monitor\daily-YYYY-MM-DD.json`

DSH 定时任务「记忆消费层日检」每日 09:00（`target=new_once`）自动跑上式并回报摘要。

## 二期实现
在 `@openviking/dsh-memory-plugin` 的 `recall-core.mjs` 对 find 结果做同类后处理（本仓当前仅 patch 审计字段）；**仅当 `plugin_gate_ready=true` 再启动下沉**。
