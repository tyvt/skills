---
decision_id: -V3/zhi2-web-admin-92250ea5
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 92250ea56f7d4413d5a8ed946952c99be217cdeb
created: 2026-11-06
dedup_key: c5f518464eb28e83
---

# fix(presale-cashsale): 现售备案申请营业执照已带出但保存仍提示必填 (bug 6306)



根因：AppendixPackageSection.reload() 在本次 reload 内 ensurePrefillPackages 才把
prefillPackages 从空变为有值，随后立即调用 AnnexUpload.getList()；此时子组件
handleConfig(prop) 仍是父级上一次渲染的旧值(false)，导致 applyAppendixPrefill 未生效，
营业执照/资质证书等企业备案带出件未写入 upload.fileList，validateRequired 仍判定必填未上传。

修复：getList 完成后用父级最新 prefillContext 再执行一次 applyAppendixPrefill（幂等），
确保带出件落入 fileList，展示与保存前必填校验一致。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->