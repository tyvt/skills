# Zhi2 Decision Logic
The getMaintainResult decision-detail logic in the zhi2-autonomy module.
## Implementation
- Located in APPDecisionServiceImpl.java under com.zhishu.autonomy.app.service.impl.
- getMaintainResult sets decisionRangeIds solely from selfDecisionRangeIds(decisionId), not from frontend parameters.
- selfDecisionRangeIds uses the login user's idNumber from SecurityUtils.getCtUserLoginInfo() as the trusted key.
- It first queries t_decision_player by idNumber and decisionId, then falls back to t_decision_response filtered by theState=VALID, decisionId, and decisionPlayerIdNumber when empty.
## Fail-Closed Behavior
- Unauthenticated users, blank idNumber, empty fallback results, and exceptions all yield an empty decisionRangeIds list.
- The design deliberately does not trust frontend-supplied idNumber or rangeId values.
## Related Tables
- T_DECISION_PLAYER and T_DECISION_RESPONSE store decision participation and vote records in the dev database.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhishu-estate-manage",
  "category": "software_component",
  "name": "zhi2_decision_logic",
  "source_extraction_id": "5edd80998b2243a18c8484bfc344b83c",
  "version": 1,
  "memory_type": "entities"
}
-->