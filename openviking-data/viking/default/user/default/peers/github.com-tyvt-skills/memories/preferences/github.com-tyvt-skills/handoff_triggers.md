- Triggers for session-handoff: cost-meter equivalent cost over threshold or a single step with uncachedInputTokens >10k and the extremely high prompt; reasoning-watchdog alerts for consecutive pure reasoning steps; step count >=150; per-step miss (uncachedInputTokens/steps)>10k; explicit user phrases such as handoff, switch session, cost exceeded, or start a new session if it cannot continue.
- Use handoff-policy.mjs should交接() for precise determination; do not rely on intuition.
- Context pressure is no longer a trigger: in 1301 historical sessions, pressure >60% triggered 0 handoffs and the maximum was 51%, so that threshold is dead.
- maxHops defaults to 10 from cost-meter max交接Hops; hop>=maxHops terminates the chain.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "handoff_触发",
  "source_抽取ion_id": "c2199faad5d74e5f812f40fbd8298135",
  "version": 1,
  "memory_type": "preferences"
}
-->