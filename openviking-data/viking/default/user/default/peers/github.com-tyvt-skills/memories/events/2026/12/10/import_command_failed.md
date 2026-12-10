# 摘要
# Summary
On 2026-12-10, a real import with --limit 1 and --wait failed with rc=2 because the generated command began `ov ov add-resource`; ov.exe reported a command error.
# 2026-12-10 (Thursday) ChatLog:
**assistant [peer=github.com-tyvt-skills]**: Discovery found 122 targets (72 submodules, 50 main repos). Let me verify the worktree exclusion and run a bounded first-batch import validation (1 target, `--wait`).
...
**user [peer=github.com-tyvt-skills]**: ...[summary] total=1 done=0 skipped=0 failed=0
=== real import limit 1 --wait ===
[discover] root=D:\repository targets=1 (sub=0, main=1)
[import 1/1] MicroCommunityWeb/<main> -> viking://~/resources/repos/MicroCommunityWeb
  FAIL(rc=2): ov ov add-resource D:\repository\MicroCommunityWeb --parent-auto-create viking://~/resources/repos --reason ��ֿ������ȡ�ܵ� Phase1 ������Դ���� --tags source_repo=MicroCommunityWeb --ignore-dirs node_modules,dist,build,target,__pycache__ --wait

Usage: ov.exe <COMMAND>
Try: ov.exe --help

�q�� Command Error ����������
[summary] total=1 done=0 skipped=0 failed=1
**assistant [peer=github.com-tyvt-skills]**: Found a bug: `build_cmd` prepends `"ov"` but `ov()` also prepends it → `ov ov add-resource`. The worktree exclusion worked (no hit). Let me fix the double-prefix.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "event_name": "import_command_failed",
  "goal": "Diagnose import failure",
  "summary": "On 2026-12-10, a real import with --limit 1 and --wait failed with rc=2 because the generated command began `ov ov add-resource`; ov.exe reported a command error.",
  "ranges": "18,21-24",
  "source_extraction_id": "4d4fa9a5149746b999c5f838ecd327ef",
  "version": 1,
  "memory_type": "events"
}
-->