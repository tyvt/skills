- If section 4 is empty or a termination condition is met, report that the chain terminates and do not schedule another hop; when P0/AGENTS.md forbids maxHops or end-hop markers, use an empty section 4 or section 9 completion criteria as the termination check.
- Otherwise, after writing the document, use schedule_create for 目标=new_once with DTSTART about 15 seconds from now (10-20 seconds, Get-Date computed fresh, <=30 seconds) and title `接续 <task name>（成本交接·hop<N>/<M>）`.
- In the next-hop prompt, first report the goal and pending work; do not rerun completed work; if the document conflicts with context, the document wins and the conflict must be explained; include chain_id, current hop, and continue/terminate conditions.
- If AGENTS.md/P0 forbids maxHops or hop counts in the prompt, keep only a few concrete items.
- Record schedule id, delivery time, hop count, and 目标; note that the chain will finish in later sessions and that termination must be 已上报.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "handoff_排程",
  "source_抽取ion_id": "c2199faad5d74e5f812f40fbd8298135",
  "version": 1,
  "memory_type": "preferences"
}
-->