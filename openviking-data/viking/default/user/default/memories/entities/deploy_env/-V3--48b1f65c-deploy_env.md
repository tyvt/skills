---
decision_id: -V3--48b1f65c-deploy_env
source_repo: 苏州市房地产检测V3后端仓库
commit_sha: 48b1f65ca7ac75757eb97d707cb78ec75da54853
created: 2026-12-07
dedup_key: deploy_env:a0f2f3f6322be0aa
memory_type: deploy_env
---

# http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7270 7270 【苏州房产客测环境】租赁合同备案申请-选择录入数据，弹窗里筛选列表应该是合同录入编号-后端：LeaseContractQueryDto 新增 entryContractCode 查询字段，LeaseContractServiceImpl.pageInternal 增加录入编号非空时的 like 模糊查询分支——备案申请选择录入数据弹窗数据源为待提交(bizState=0)录入数据，该阶段尚未生成备案编号，原按 recordContractCode 筛选恒为空、无法命中；pageInternal 为备案列表/录入列表/弹窗三入口共用，其他页面不传该参数属增量条件，既有行为不变

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->