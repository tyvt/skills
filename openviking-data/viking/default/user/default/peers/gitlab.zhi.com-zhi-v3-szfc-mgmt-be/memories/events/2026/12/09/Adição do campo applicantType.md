# Adição do campo applicantType（记录）
Em 2026-12-09, os arquivos LeaseContractSaveDto.java, LeaseContractVerificationDto.java e LeaseContractVo.java foram atualizados com o campo applicantType (1=locador, 2=locatário) para a Story1546; constatou-se que não era necessário alterar o XML do mapper porque o CRUD da tabela principal usa mapeamento automático do MyBatis-Plus.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: 实体用 `@Schema` 注解、DDL 已加列、mapper XML 无主表显式列清单（仅两个自定义 update，CRUD 走 MyBatis-Plus 自动映射）——因此 B3d 的"mapper 列映射"无需改 XML，只需给 3 个 DTO/VO 加同名字段。并行落地。
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: The file D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\contract\domain\LeaseContractSaveDto.java has been updated successfully.
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: The file D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\contract\domain\LeaseContractVerificationDto.java has been updated successfully.
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: The file D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\contract\domain\LeaseContractVo.java has been updated successfully.

<!-- MEMORY_FIELDS
{
  "event_name": "Adição do campo applicantType",
  "goal": "Registrar alterações B3d",
  "summary": "Em 2026-12-09, os arquivos LeaseContractSaveDto.java, LeaseContractVerificationDto.java e LeaseContractVo.java foram atualizados com o campo applicantType (1=locador, 2=locatário) para a Story1546; constatou-se que não era necessário alterar o XML do mapper porque o CRUD da tabela principal usa mapeamento automático do MyBatis-Plus.",
  "ranges": "66-69",
  "source_extraction_id": "a9c9fb4ad79048f1967f6d06d3fb4c39",
  "version": 1,
  "memory_type": "events"
}
-->