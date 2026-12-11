# V3 后端附件上传机制（t_appendix）
苏州市房地产检测V3 后端的附件由前端直接调用 common-framework 的 t_appendix 服务上传，业务 controller 不提供单独的 fileUpload 接口。

## 上传方式
- 租赁合同备案附件：前端直接调用 common-framework 的 t_appendix 服务上传，业务编码 busCode=zlhtba；登记备案申请书为必传要件。
- 租赁合同注销材料附件：前端先经 t_appendix 上传（busCode=zlhtzxaq，配置ID 21005），busId=注销申请ID。
- 备案要件附件的上传/查询/删除均由前端直接调用 common-framework 的 t_appendix 服务，业务侧保存附件 ID 集合。

## 备案要件配置码
- 租赁合同备案 busCode=zlhtba；注销侧流程与附件共用同一 busCode，口径与备案一致（LeaseContractCancelConstant.java:7）。
- `zlhtba_djbasqs`＝登记备案申请书，恒必传（LeaseContractServiceImpl.java:112,1698）。
- `zlhtba_zcglwts`＝资产管理委托书，租赁机构（organType=lease）单据必传（:114,1699）。
- `zlhtba_gyrtyczzm`＝共有人同意出租证明，是否有共有人＝有时必传，禅道2555改口径（:116,1700）。
- 前端先调 t_appendix 上传拿到 appendixIds 再随单据提交挂载（LeaseContractSaveDto.java:87、LeaseContractServiceImpl.java:780,1634）。

## 代码位置
- 后端 worktree：`D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend`，模块 zhi3-presale。
- C 端租赁合同控制器：`zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\contract\controller\LeaseContractCendController.java`。
- 相关注释见 LeaseContractController.java、LeaseContractCancelController.java、LeaseContractCancelConstant.java；附件配置表为 T_APPENDIX_CONFIG。

<!-- MEMORY_FIELDS
{
  "category": "后端机制",
  "name": "t_appendix_service",
  "source_extraction_id": "aaa58d6d25684f18a7cfeb6ee49d4b51",
  "version": 2,
  "memory_type": "entities"
}
-->