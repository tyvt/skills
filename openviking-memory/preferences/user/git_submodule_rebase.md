# 摘要
- For git branches with many submodule pointer commits, such as `suzhou-shiqu-suzhufang-main-v2.1-mp` where 64 of 109 commits touch pointers, never run `git rebase`; keep the current clean state or use `git merge` instead.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "git_submodule_rebase",
  "source_extraction_id": "2622c01b5d544801989998dbdaa31c66",
  "version": 2,
  "memory_type": "preferences"
}
-->