# 摘要
On 2026-12-10 at 10:43-10:44, an assistant 探测 for `viking://user/default/memories/entities/bug_root_cause/_探测-hop17.md` failed with 资源 is 繁忙, and `ov task list` showed running session_commit tasks and pending content_write tasks, including a pending write to a peer events memory.
# 2026-12-10 (Thursday) ChatLog:
**assistant [peer=github.com-tyvt-skills]**: 探针检测子树锁状态，并查看 `ov task list`。
**user [peer=github.com-tyvt-skills]**: Error: openviking/write 已上报 an error:
Error executing tool write: 资源 is 繁忙 and cannot be written now: viking://user/default/memories/entities/bug_root_cause/_探测-hop17.md
**user [peer=github.com-tyvt-skills]**: task_id                               task_type       status     created_at          updated_at          processing_seconds  资源_id                                                                                                                                                                                   meta                stage      result                                                                                                                                                                                                                                                            created_at_iso                    updated_at_iso
34c8f83f-161b-4776-98a5-443fe1ee9bd8  session_commit  running    1796899358.7113843   1796899359.679931  113.42894649505617  dsh-session-14ea2807-2a3a-4c70-9f8e-85bb68516516                                                                                                                                              {}                  null       null                                                                                                                                                                                                                                                              2026-12-10T10:42:38.711384+00:00  2026-12-10T10:42:39.679931+00:00
a598ad5c-d5a9-4338-a376-60dba1af00eb  session_commit  running    1796899285.8834956  1796899286.8562813  186.25107741355896  dsh-session-aa099a30-ae6a-402d-a2cd-705ddeac7240                                                                                                                                              {}                  null       null                                                                                                                                                                                                                                                              2026-12-10T10:41:25.883496+00:00  2026-12-10T10:41:26.856281+00:00
b0910962-042a-4f04-8afc-6860adcd0acf  session_commit  running    1796899192.1233575  1796899193.1275752  279.98535323143005  dsh-session-d86ee494-0bb9-454f-b4c1-e4f647df6c08                                                                                                                                              {}                  null       null                                                                                                                                                                                                                                                              2026-12-10T10:39:52.123358+00:00  2026-12-10T10:39:53.127575+00:00
061da82b-8043-40bd-a0f4-7650052b1aa5  session_commit  completed   1796899178.372541   1796899340.992425  162.25297713279724  dsh-session-c64ec363-befe-4523-b463-c89

[...]

                                                                                            2026-12-10T10:32:02.809520+00:00  2026-12-10T10:32:02.809520+00:00
71da6f41-9daf-463e-9d9a-81133cd4fb67  content_write   pending    1796898722.6379511  1796
[token-guard] 结果已截断；logRef=99575371bcf946c39274f267e854fba6，用 p0_log_read 窄读（2000字符/40行）。

<!-- MEMORY_FIELDS
{
  "event_name": "探测_资源_繁忙",
  "goal": "Check 子树 lock",
  "summary": "On 2026-12-10 at 10:43-10:44, an assistant 探测 for `viking://user/default/memories/entities/bug_root_cause/_探测-hop17.md` failed with 资源 is 繁忙, and `ov task list` showed running session_commit tasks and pending content_write tasks, including a pending write to a peer events memory.",
  "ranges": "71-79",
  "source_抽取ion_id": "c2199faad5d74e5f812f40fbd8298135",
  "version": 1,
  "memory_type": "events"
}
-->