# memory_correction.py — 错误记忆修正队列

配套技能：`../memory-correction-queue/SKILL.md`。

## 缓存位置（均在工作区外，不进 git）
- 队列：`~/.dsh/cache/memory-correction/queue.jsonl`（JSONL，`status` 决定生命周期）
- 快照：`~/.dsh/cache/memory-correction/snapshots/<id>.md`（删除/覆盖前的原文+frontmatter，回滚唯一依据）
- 审计：`~/.dsh/cache/memory-correction/audit.jsonl`

## 状态机
```
reserved --写OV成功--> pending --process--> done / failed / refuse
   ^                                              |
   |                                         restore / requeue
   +--自愈(元数据比对)--------------------------------+
```
- `reserved`：mark 已入队但 OV 写入/回读未完成；process 启动自愈扫描补写或 refuse。
- `pending`：等待每周处理。
- `done/failed/refuse/restored`：终态，不进 process；`requeue <id>` 可显式改回 pending。

## 命令速查
| 命令 | 用途 |
|---|---|
| `mark --uri --evidence --action delete\|overwrite [--replacement-file] [--verdict]` | 当场标记+快照+入队 |
| `list [--status] [--verbose]` / `stats` | 查看队列 |
| `process [--dry-run]` | 每周处理；dry-run 只打印不写 OV |
| `restore <id>` / `requeue <id>` | 回滚 / 重入 |

## 关键口径
- `body_sha256_16` 只对**去除 frontmatter 后的正文**计算，mark 改 frontmatter 不影响校验。
- delete 走 `ov rm <uri> --wait`；overwrite 走 `ov write --from-file --wait` 并回读验证，保留原非 correction_* frontmatter。
- 哈希不符=并发改动→refuse 跳过，绝不覆盖。
- 只处理 `viking://user/default/memories/` 下单文件 `.md`，禁目录递归。

## 与 memory_audit.py 的边界
- `memory_audit.py`：随机抽检，写 `audit_status/last_checked/verdict_note`。
- `memory_correction.py`：当场发现错误，写 `correction_*` 四字段并进队列，每周自动处理。
- 两者字段互不重叠，可对同一记忆先后发生。
