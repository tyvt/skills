# Decision Participant ID Number Length Overflow（记录）
During autonomy voting-rights updates, an owner ID number's SM4-encrypted ciphertext exceeds the t_decision_player.id_number column width, causing batch-insert failure; this is not duplicate data or a unique-key conflict. The root cause is ciphertext length exceeding the target column, not an abnormally long source ID number.

## Root Cause And Call Chain
- Frontend owner/vote/detail.vue:686 → POST /autonomy/decision/updateDecisionPlayerAndWeight → gateway → DecisionController.java:339/341 → DecisionServiceImpl.java:2901 → :2917 → initializePlayer.
- DecisionServiceImpl.java:1757-1783 first queries t_decision_range by decision_id (same-day log decisionRangeList=61 households), then calls houseObligeeService.queryByHouseIds by house_id to obtain the ID number.
- DecisionServiceImpl.java:1783 assigns mfHouseObligee.getObligeeIdNumber() to decisionPlayer.setIdNumber, batch-written via DecisionPlayerMapper.xml:342/345/349/371 batchInsertObject into t_decision_player.id_number.
- Key: getObligeeIdNumber() returns SM4 ciphertext, not plaintext — queryByHouseIds → HouseObligeeServiceImpl:294-301 → queryAndCheckEncrypt returns deterministic ciphertext (base64/hex string, length > 64); there is also resolveEncryptedIdNumber at HouseObligeeServiceImpl:337-356, whose comment says unencrypted data gets one SM4 encryption so callers always receive deterministic ciphertext.
- Ciphertext written into t_decision_player.id_number (VARCHAR(64)) overflows; Dameng throws Column [ID_NUMBER] out of length / BatchUpdateException; at 2026-12-02 20:00:51/20:01:08/20:02:26 the same error occurred on three consecutive clicks.

## Logs And Forensics
- Logs are in the autonomy service zhi2-autonomy (backend process), not the frontend; app name is in bootstrap.yml:10.
- logback.xml:7,11 → ${LOG_PATH}/${APP_NAME}/application.log and error.log (default /root/logs/<PROJECT_ID>/zhi2-autonomy/); bootstrap.yml:40 → logs/zhi2-autonomy/debug.log.
- Search by decision id 2128083461511606272 or around 2026-12-02 20:00 for keyword "批量保存失败:" (with original exception), then "异常："; druid at debug.log:20945-20964 prints SQL parameters as ? placeholders with no actual ID value, and the error carries no specific value either, so plaintext/ciphertext values can only be checked in the business DB.
- SqlSessionUtil.batchSave:63 catch throws a generic "批量保存失败，请确认" with the original exception hidden in logs; outer DecisionServiceImpl:1799 and :2923 wrap it twice into frontend "异常异常…"; batchSave belongs to the be-core dependency jar whose source is not in the estate-manage repo, and this repo's same-text DMSqlSessionUtil:48-49 in data-property and zhi2-maintenance is not called by the autonomy module.

## Troubleshooting Misconceptions
- Querying plaintext table t_house_obligee.obligee_id_number (VARCHAR(256), actually 18/15-digit plaintext) with LENGTH > 64 returns 0 rows: plaintext is far below 64; the overflowing value is ciphertext.
- The earlier inference "source VARCHAR(256) → target VARCHAR(64) plaintext overflow" was wrong; the table structure was verified in a Huishan similar DB (T_HOUSE_OBLIGEE.HOUSE_ID/OBLIGEE_ID_NUMBER, T_DECISION_RANGE.DECISION_ID/HOUSE_ID); if Xishan's structure matches it can be queried directly.

## Fix Directions
- Change column t_decision_player.id_number: expand it to the actual SM4 ciphertext length, usually VARCHAR(128) or VARCHAR(256), referencing the owner table's ciphertext column width.
- Have ops first verify: SELECT COLUMN_NAME, DATA_LENGTH, DATA_TYPE FROM ALL_TAB_COLUMNS WHERE UPPER(TABLE_NAME)='T_DECISION_PLAYER' AND UPPER(COLUMN_NAME)='ID_NUMBER'; then sample historical ciphertext lengths with MAX/MIN(LENGTH(id_number)) FROM t_decision_player.
- Add a length check/truncation at the DecisionServiceImpl:1783 assignment; make SqlSessionUtil.batchSave preserve the original exception message to avoid swallowing the root cause.
- This side's DBX connects only to Huishan/Suzhou housing etc. DBs, not the Xishan production DB; 64/256 are values measured in similar DBs, so treat the production DB's ALL_TAB_COLUMNS measurement as authoritative; if production is already 256 but still errors, check whether the value exceeds 256.
- The ID number is personal sensitive information; recommend minimizing circulation after checking.


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "decision_player_id_number_overflow",
  "source_extraction_id": "36be3d73e15a41fc8a76e49a14226017",
  "version": 3,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "decision_player_id_number_overflow",
  "source_extraction_id": "36be3d73e15a41fc8a76e49a14226017",
  "version": 3,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "decision_player_id_number_overflow",
  "source_extraction_id": "36be3d73e15a41fc8a76e49a14226017",
  "version": 3,
  "memory_type": "entities"
}
-->