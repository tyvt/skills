---
decision_id: -V3--2866aa8a-deploy_env
source_repo: 苏州市房地产检测V3后端仓库
commit_sha: 2866aa8abfbaaa7d6580c653cfc5d269d1368659
created: 2026-12-07
dedup_key: deploy_env:a052cdf1b2af4ecd
memory_type: deploy_env
---

# http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7269 7269 【苏州房产客测环境】租赁合同备案申请的点击【延续登记】保存后生成的数据没有录入时间-后端：LeaseContractPageVo 新增 entryTime(录入时间)字段，LeaseContractServiceImpl.toPageVo 按 updateTime 兜底 createTime 取值——录入列表原绑定的 recordTime 是备案时间(备案审核通过 finishFiled 才写入)，延续登记新建的待提交单据尚未备案恒为空导致录入时间列空白；口径与单据期望一致(录入数据无修改取录入新增时间createTime/有修改取最新一次修改时间updateTime)，备案列表备案时间列与备案证明文档生成不受影响

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->