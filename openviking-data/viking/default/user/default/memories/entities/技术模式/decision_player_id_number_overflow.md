# 决策参与人证件号长度溢出
自治模块表决权更新时，业主证件号经 SM4 加密后的密文超过 t_decision_player.id_number 列宽，导致批量插入失败；非重复数据或唯一键冲突。根因是加密后密文长度超出目标列宽，不是源数据证件号本身异常长。

## 根因与链路
- 前端 owner/vote/detail.vue:686 → POST /autonomy/decision/updateDecisionPlayerAndWeight → 网关 → DecisionController.java:339/341 → DecisionServiceImpl.java:2901 → :2917 → initializePlayer
- DecisionServiceImpl.java:1757-1783 先按 decision_id 查 t_decision_range（当日日志 decisionRangeList=61 户），再按 house_id 调 houseObligeeService.queryByHouseIds 取证件号
- DecisionServiceImpl.java:1783 将 mfHouseObligee.getObligeeIdNumber() 赋给 decisionPlayer.setIdNumber，经 DecisionPlayerMapper.xml:342/345/349/371 batchInsertObject 批量写入 t_decision_player.id_number
- 关键：getObligeeIdNumber() 拿到的是 SM4 密文而非明文 —— queryByHouseIds → HouseObligeeServiceImpl:294-301 → queryAndCheckEncrypt 返回加密后的确定性密文（base64/hex 串，长度 > 64）；代码另有 resolveEncryptedIdNumber，HouseObligeeServiceImpl:337-356 注释「未加密数据补一次 SM4 加密……调用方拿到的始终是确定性密文」
- 密文写入 t_decision_player.id_number（VARCHAR(64)）溢出，达梦抛 Column [ID_NUMBER] out of length / BatchUpdateException；2026-12-02 20:00:51/20:01:08/20:02:26 连点三次同一错误

## 日志与取证
- 日志在自治服务 zhi2-autonomy（后端进程），不在前端；应用名见 bootstrap.yml:10
- logback.xml:7,11 → ${LOG_PATH}/${APP_NAME}/application.log 与 error.log（默认 /root/logs/<PROJECT_ID>/zhi2-autonomy/）；bootstrap.yml:40 → logs/zhi2-autonomy/debug.log
- 按决策 id 2128083461511606272 或 2026-12-02 20:00 前后搜关键词「批量保存失败:」（带原始异常），其次「异常：」；但 druid 在 debug.log:20945-20964 把 SQL 参数打印成 ? 占位符、不含证件号实际值，报错也不带具体值，明文/密文值只能查业务库
- SqlSessionUtil.batchSave:63 catch 后抛笼统「批量保存失败，请确认」，原始异常藏进日志；外层 DecisionServiceImpl:1799、:2923 两层包装成前端「异常异常…」；batchSave 属 be-core 依赖 jar，源码不在 estate-manage 仓，本仓 data-property、zhi2-maintenance 的同文案 DMSqlSessionUtil:48-49 自治模块不调用

## 排查误区
- 查明文表 t_house_obligee.obligee_id_number（VARCHAR(256)，实际为 18/15 位明文）并过滤 LENGTH > 64 返回 0 行：明文远小于 64，超长的是密文
- 先前「源表 VARCHAR(256) → 目标 VARCHAR(64) 明文溢出」的推断有误；表结构已在惠山同类库验证（T_HOUSE_OBLIGEE.HOUSE_ID/OBLIGEE_ID_NUMBER、T_DECISION_RANGE.DECISION_ID/HOUSE_ID），锡山表结构若一致可直接跑

## 修复方向
- 改列：t_decision_player.id_number；按实际 SM4 密文长度扩容，通常 VARCHAR(128) 或 VARCHAR(256)，可参考业主表密文列宽
- 让运维先核实：SELECT COLUMN_NAME, DATA_LENGTH, DATA_TYPE FROM ALL_TAB_COLUMNS WHERE UPPER(TABLE_NAME)='T_DECISION_PLAYER' AND UPPER(COLUMN_NAME)='ID_NUMBER'；再查同库历史密文长度样本 MAX/MIN(LENGTH(id_number)) FROM t_decision_player
- 在 DecisionServiceImpl:1783 赋值处增加长度校验/截断；SqlSessionUtil.batchSave 保留原始异常 message 避免吞根因
- 本侧 DBX 只有惠山/苏住房等库、无锡山生产库连接，64/256 为同类库实测值，以生产库 ALL_TAB_COLUMNS 实测为准；若生产已是 256 仍报错，需查该值是否超过 256
- 该证件号属个人敏感信息，建议查完最小化流转


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "decision_player_id_number_overflow",
  "source_extraction_id": "902ce718e7e044c9b9189f79d18d2c74",
  "version": 2,
  "memory_type": "entities"
}
-->