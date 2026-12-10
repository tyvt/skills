# Summary
On 2026-12-10, the OpenViking write failure for repo 苏州市房地产检测V3后端仓库, sha c57b437e, category bug_root_cause, key bug_root_cause:f892066fe30344dc, and issue '-' was traced to make_memory sanitizing the repo with re.sub(r'[^A-Za-z0-9_/-]+', '-', repo), appending '-' + sha[:8], and appending '-bug_root_cause', producing viking://user/default/memories/entities/bug_root_cause/-V3--c57b437e-bug_root_cause.md.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ╭─ OpenViking API Error ───────────────
Traceback (most recent call last):
  File "<string>", line 4, in <module>
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 356, in process_repo
    _write_commit(content, uri)
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 275, in _write_commit
    return _write_with_retry(uri, tmp)
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 228, in _write_with_retry
    ov(["write", uri, "--from-file", tmp])   # 去 --wait：提交即返回，落库由 verify_written 校验
  File "D:\repository\skills\scripts\memory-pipeline\write_memory.py", line 33, in ov
    raise RuntimeError(f"ov 失败: {' '.join(args[:3])} :: {p.stderr[:200]}")
RuntimeError: ov 失败: write viking://user/default/memories/entities/bug_root_cause/-V3--c57b437e-bug_root_cause.md --from-file :: ov write viking://user/default/memories/entities/bug_root_cause/-V3--c57b437e-bug_root_cause.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmpgb2zv6d7.md

╭─ OpenViking API Error ───────────────
[dry-run] ov write viking://user/default/memories/entities/bug_root_cause/-V3--c57b437e-bug_root_cause.md  (repo=苏州市房地产检测V3后端仓库 sha=c57b437e cat=bug_root_cause key=bug_root_cause:f892066fe30344dc issue=-)
[exit code: 1]
...
**user [peer=github.com-tyvt-skills]**: <path>D:\repository\skills\scripts\memory-pipeline\extract_decisions.py</path>
<type>file</type>
<content>
180: def make_memory(repo, sha, subject, body, date, ck, memory_type=None, source_issue=None,
181:                 changed_files=None):
182:     did = f"{re.sub(r'[^A-Za-z0-9_/-]+', '-', repo)}-{sha[:8]}"
183:     signals = [w for w in EN if w in subject.lower()] + [w for w in ZH if w in subject]
184:     line = ("决策背景：命中决策信号 " + ",".join(signals[:4]) + "。") if signals else ""
185:     extra = ""
186:     if memory_type:
187:         # 类别 did 带类后缀：同一 commit 命中多类时 URI 不冲突；decision 路径不传此参数。
188:         did = f"{did}-{memory_type}"
189:         extra += f"memory_type: {memory_type}\n"
190:         if source_issue:
191:             extra += f"source_issue: {source_issue}\n"
192:         if changed_files:
193:             extra += f"changed_files: {changed_files}\n"
194:     content = (
195:         f"---\n"
196:         f"decision_id: {did}\n"
197:         f"source_repo: {repo}\n"
198:         f"commit_sha: {sha}\n"
199:         f"created: {date}\n"
200:         f"dedup_key: {ck}\n"
201:         f"{extra}"
202:         f"---\n\n"
203:         f"# {subject}\n\n{line}\n\n{body[:1200]}\n"
204:     )
205:     return did, content
206:
207:
208: def _dedup_hit(out, ck):
209:     """从 ov search 输出判断 ck 命中；剔除首行 `cmd:` CLI 回显（必含 ck，否则恒真误判）。"""
210:     body = "\n".join(line for line in out.splitlines() if not line.startswith("cmd:"))
211:     return ck in body
212:
213:
214: def _ov_search_dup(ck):
215:     """ov 语义查重；命中 dedup_key 视为重复。失败时保守返回 False，不阻断写入。"""
216:     try:
217:         out = ov(["search", f"dedup_key:{ck}", "--limit", "3"])
218:         return _dedup_hit(out, ck)
219:     except Exception:
220:         return False
221:
222:
223: def _write_with_retry(uri, tmp, retries=3, delay=2):
224:     """写入记忆（不带 --wait，规避服务端语义处理假超时）；返回是否提交成功。

(Showing lines 180-224 of 532. Use offset=225 to continue.)
</content>

<!-- MEMORY_FIELDS
{
  "event_name": "failed_uri_generation",
  "goal": "Trace URI generation",
  "summary": "On 2026-12-10, the OpenViking write failure for repo 苏州市房地产检测V3后端仓库, sha c57b437e, category bug_root_cause, key bug_root_cause:f892066fe30344dc, and issue '-' was traced to make_memory sanitizing the repo with re.sub(r'[^A-Za-z0-9_/-]+', '-', repo), appending '-' + sha[:8], and appending '-bug_root_cause', producing viking://user/default/memories/entities/bug_root_cause/-V3--c57b437e-bug_root_cause.md.",
  "ranges": "66-76,78-94",
  "source_extraction_id": "0ca3b7d830ca469e8720e51bf5b85c13",
  "version": 1,
  "memory_type": "events"
}
-->