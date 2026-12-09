# Autonomy Dev Database
Dameng database connections used for the zhi2-autonomy development environment.
## Connection
- DBX connection "自治-惠山dev-5236" has ID 317db4b2.
- Host dameng.v2.benefit.xishan.wuxi.dev.zhi.com, port 5236, database ZHISHU_AUTONOMY.
- A separate autonomy test connection "自治-test-192.168.1.110" uses host 192.168.1.110, port 15236, database ZHISHU_AUTONOMY.
## Schema Notes
- Dameng table and column names are uppercase, for example T_DECISION_PLAYER and T_DECISION_RESPONSE.
- T_DECISION_RESPONSE includes columns DECISION_PLAYER_ID_NUMBER, DECISION_PLAYER_ID_TYPE, and DECISION_PLAYER_NAME.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhishu-estate-manage",
  "category": "database",
  "name": "autonomy_dev_database",
  "source_extraction_id": "5edd80998b2243a18c8484bfc344b83c",
  "version": 1,
  "memory_type": "entities"
}
-->