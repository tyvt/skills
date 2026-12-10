# Falha de compilação por dependência ausente（记录）
Em 2026-12-08, a recompilação falhou no módulo zhi2-property-api porque BuildingVO.java, TLpHouseinfoList.java, TLpHouseFloor.java e TLpUnitinfoList.java não encontraram com.zhishu.be.core.domain; foi identificado como problema preexistente de zhi2-property, não das alterações.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
[ERROR] /D:/repository/estate-manage/zhi2-property/zhi2-property-api/src/main/java/com/zhishu/property/api/house/domain/BuildingVO.java:[3,33] �����com.zhishu.be.core.domain������
[ERROR] /D:/repository/estate-manage/zhi2-property/zhi2-property-api/src/main/java/com/zhishu/property/api/house/domain/BuildingVO.java:[15,33] �Ҳ�������
[INFO] BUILD FAILURE
[ERROR] /D:/repository/estate-manage/zhi2-property/zhi2-property-api/src/main/java/com/zhishu/property/api/house/domain/TLpHouseinfoList.java:[3,33] �����com.zhishu.be.core.domain������
[ERROR] /D:/repository/estate-manage/zhi2-property/zhi2-property-api/src/main/java/com/zhishu/property/api/house/domain/TLpHouseinfoList.java:[13,39] �Ҳ�������
[ERROR] /D:/repository/estate-manage/zhi2-property/zhi2-property-api/src/main/java/com/zhishu/property/api/house/domain/TLpHouseFloor.java:[4,33] �����com.zhishu.be.core.domain������
[ERROR] /D:/repository/estate-manage/zhi2-property/zhi2-property-api/src/main/java/com/zhishu/property/api/house/domain/TLpHouseFloor.java:[9,36] �Ҳ�������
[ERROR] /D:/repository/estate-manage/zhi2-property/zhi2-property-api/src/main/java/com/zhishu/property/api/house/domain/TLpUnitinfoList.java:[3,33] �����com.zhishu.be.core.domain������
[ERROR] /D:/repository/estate-manage/zhi2-property/zhi2-property-api/src/main/java/com/zhishu/property/api/house/domain/TLpUnitinfoList.java:[14,38] �Ҳ�������
[ERROR] /D:/repository/estate-manage/zhi2-property/zhi2-property-api/src/main/java/com/zhishu/property/api/house/domain/BuildingVO.java:[3,33] �����com.zhishu.be.core.domain������
[ERROR] /D:/repository/estate-manage/zhi2-property/zhi2-property-api/src/main/java/com/zhishu/property/api/house/domain/BuildingVO.java:[15,33] �Ҳ�������
EXIT=1

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 构建失败在 `zhi2-property` 子模块（缺少 `com.zhishu.be.core.domain`），不是我的改动。先确认是 `-am` 拉入的预存在问题：

<!-- MEMORY_FIELDS
{
  "event_name": "Falha de compilação por dependência ausente",
  "goal": "Registrar falha de compilação",
  "summary": "Em 2026-12-08, a recompilação falhou no módulo zhi2-property-api porque BuildingVO.java, TLpHouseinfoList.java, TLpHouseFloor.java e TLpUnitinfoList.java não encontraram com.zhishu.be.core.domain; foi identificado como problema preexistente de zhi2-property, não das alterações.",
  "ranges": "18-28",
  "source_extraction_id": "e36eb8e745434f27b60d42b3ff2b06a8",
  "version": 1,
  "memory_type": "events"
}
-->