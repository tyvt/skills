# 禅道7194 权数更新批量保存失败的加密脏数据根因
禅道 7194 是无锡锡山V2 zhi2-web-admin 后端 estate-manage 的权数更新缺陷：证件号加密脏数据导致批量保存失败，2026-12-03 完成只读代码排查但代码未改动。

## 缺陷与补加密点
- 现象：权数更新报 `java.lang.RuntimeException: 批量保存失败，请确认`；用户要求"你改代码吧，运维我和他沟通"，验收只做代码侧修复，`UPDATE is_encrypted=1` 的数据修复由运维负责。
- 根因：脏数据 `obligee_id_number` 已是 64 位 hex 密文但 `is_encrypted=0`，查询补加密时被二次加密成 160 hex，超出 `t_decision_player.id_number` 列宽(64)，导致批量保存失败。
- `HouseObligeeServiceImpl.java` 的 `queryAndCheckEncrypt`(:208-215，`:211` 加密 idNumber、`:214` 加密 phone) 与 `resolveEncryptedIdNumber`(:346-354，`:348` 加密 idNumber) 在 `is_encrypted=0` 时无条件加密，缺"已是密文则跳过"的幂等判断。
- `queryAndCheckEncrypt` 被 `selectByHouseIds`(:294-301) 调用并喂给失败的批量保存路径；`resolveEncryptedIdNumber` 被 `selectIdCardSetByHouseIds`(:327) 调用。
- 关键：两处补加密只在查询时内存补加密、不写回库，故库里的 `64hex + is_encrypted=0` 是入库时带入，根因在写入/同步侧。

## 加密拦截器机制
- `HouseObligee.java:96/125` 的 `obligeeIdNumber`/`phone` 带 `@EncryptField(SM4)`，`:151` 的 `isEncrypted` 带 `@EncryptFlag` 且无默认值（new 为 null，落库按列默认 0）。
- `EncryptionInterceptor.java:88-119`（common-utils，拦截所有 INSERT/UPDATE）只看 flag：`if (isAlreadyEncrypted) return;`(:96) 时 flag=true 整条跳过，flag≠true 则加密所有 `@EncryptField` 并在 `:116-119` 置 flag=true，从不检查值本身是否已是密文。
- `EncryptionInterceptor:36` 在 `encryption.enabled=false` 时短路、不碰值不打 flag；`DataEncryptionServiceImpl.java:38` 加密直接返回原值；上游值已是密文又恰在关闭窗口写入即形成 `64hex + is_encrypted=0`。
- 解密任务 `HouseObligeeEncryptionTask.java:159` 显式 `setIsEncrypted(false)`，加密任务 `:75-80` 置 true。

## 证件号写入路径与日志
- 全部是上游同步/接入路径、非前端手工录入：不动产同步 `HouseObligeeSyctaskItemServiceImpl:313 setObligeeIdNumber(owner.getQlrzjhm())`→`:322`→`updateHouseObligeeAndUserIdentity`→`saveBatch`(`HouseObligeeServiceImpl:827`)；三方接口 `HouseObligeeServiceImpl:1354 setObligeeIdNumber(item.getQlrzjhm())`→`:1361 save()`；共享平台 `syncHouseObligee:948`→`saveRemoteDataPlatformData:962 saveBatch`；加密/解密任务 `HouseObligeeEncryptionTask:75/:154`→`updateBatchById:88/:166`。
- `:824`、`:959` 的 `update(LambdaUpdateWrapper)` 不走实体加密拦截器，但只改 `the_state`、不写证件号；仅凭代码无法唯一锁定 `house_id=4084146` 由哪条路径写入，需日志/DB 审计交叉验证。
- 日志均不记录证件号明文/密文（脱敏设计），只记 houseId 与条数：`HouseObligeeServiceImpl:1362 log.debug("新增权利人：{}，房屋ID：{}")`（三方同步）、`:1297 log.info("不动产数据同步完成，成功：{}，失败：{}")`（不动产同步）、`HouseObligeeSyctaskItemServiceImpl:328 log.error("处理查询计划{}时发生错误")`（按 houseId）。
- 日志模块为 `zhi2-property-server`（包 `com.zhishu.property.houseObligee` 与 `houseObligeeSyc`），加密开关配置源在 common-utils 的 `DataEncryptionServiceImpl`；建议运维按 `house_id=4084146` 搜 `新增权利人`/`房屋ID`/`处理查询计划` 定位写入任务。

## 修复方向状态
- 2026-12-03 计划审核 PASS(88/100，0 P0，P1/P2 边界测试与 Maven 命令建议在实施中吸收)，但用户指出"直接加幂等只是兜底治标"，因补加密不写回库、脏数据是入库带入，决定改为先排查写入侧根因，计划暂不实施、`approved_sha256` 不回填。
- 排查已完成，代码未改动，结论为需写入侧对症修复并配合运维数据修复；用户本轮最后被问是否把排查结论整理成文档给运维，尚未回复。


<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "bug7194_root_cause",
  "source_extraction_id": "92c9cf7be37643cfbb5bae386a0aae22",
  "version": 1,
  "memory_type": "entities"
}
-->