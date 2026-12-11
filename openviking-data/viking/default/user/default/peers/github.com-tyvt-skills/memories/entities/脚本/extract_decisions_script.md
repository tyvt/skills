# extract_decisions.py
scripts/memory-pipeline/extract_decisions.py 是把决策抽取写入 OpenViking 记忆的流水线脚本。

## 命令行为
- 提交 c93b060cf：移除 --wait，为 bug_root_cause 增加 changed_files 与 --cat。
- 仍定义 --wait CLI 标志（第 487 行，help "实际执行写入"），用法示例在第 9-10 行；仅内部 `ov write` 调用去掉 --wait（第 228 行 `ov(["write", uri, "--from-file", tmp])`），持久化验证交给 verify_written。

## 去重
- _dedup_hit 在检查 dedup_key 于 ov search 输出中是否存在前，先移除以 `cmd:` 开头的行，避免 CLI 回显让所有结果都命中。
- _ov_search_dup 用 limit 3 搜索 `dedup_key:<ck>`，出错时保守返回 False，使去重失败不阻塞写入。

## 写入重试与验证
- _write_with_retry 用 `ov write <uri> --from-file <tmp>`（不带 --wait）避免假超时，瞬时 RuntimeError 最多重试 3 次、间隔 2 秒，非瞬时错误直接抛出，TimeoutExpired 延后到回读。
- verify_written 每批 20 个 URI 用 `ov read` 回读，最多 3 次、间隔 2 秒，接受非空且无 NOT_FOUND/not found 的输出，返回失败 URI。
- _write_commit 通过系统临时目录中 UTF-8 `.md` NamedTemporaryFile（delete=False）写入单条记忆正文，返回提交是否成功。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "脚本",
  "name": "extract_decisions_script",
  "source_extraction_id": "4c0cd07ed20048118259b8721e1e60d6",
  "version": 1,
  "memory_type": "entities"
}
-->