# ov_hop34_cand_apply.py（候选修补回写脚本）
用于把扫描出的英文/外文候选记忆与 sidecar 批量修补并回写的本地 Python 脚本，位于 `%TEMP%/ov_hop34_cand_apply.py`。

## 回写机制
- `write_one(uri, full)` 先去掉 `viking://user/default/` 前缀得到相对路径；当 URI 含 `/sessions/` 或不是纯 ASCII 时直接写磁盘文件，否则调用 API `post(uri, full)` 回写。
- `fix_md(uri, rel_path)` 读取正文，若首行是 `# ` 标题则用 `zh_title` 译成中文，再用 `patch_body` 修补正文后写回。
- `fix_sidecar(rel_path)` 动态加载 `%TEMP%/ov_sidecar_overview_all.py`，调用其 `fix` 修补 sidecar，仅内容有变化时才写盘。
- 逐条处理 `TEMP/ov_disk_scan/candidates.json` 与 `sidecar_candidates.json`，每条间隔 0.12 秒。

## 输出与已知问题
- 结束打印 `cand_ok`、`cand_fail`、`sidecar_changed` 汇总。
- ASCII URI 的 `bug_root_cause` 记忆会走 API post，可能返回 HTTP 409 中断，需改用磁盘直写或冲突消解。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "脚本",
  "name": "ov_hop34_cand_apply",
  "source_extraction_id": "defc1554d32d4d529a4abd105c99fc03",
  "version": 1,
  "memory_type": "entities"
}
-->