# Lease Ui Content（记录）
UI copy and sample content observed in the story1546 lease H5 contract pages.

## Copy And Status
- Page headings include 个人信息, 办理进度, 申请信息, 我的备案申请, 审核驳回, and 个人住房租赁合同备案.
- One status line reads 当前节点：区县审核.
- Numeric card examples include 1 in warning color, 2 in success color, and 1 in error color.
- Sample application titles include 竹辉新村 6幢203室, 干将雅苑 3幢502室, and 星湖名邸 12幢901室.

## Filing Homepage Records
- 竹辉新村 6幢203室: 待提交, 我是出租方, 姑苏区 竹辉路 168 号, 2026-11-18 保存, 租期 2026.12.01-2027.11.30.
- 干将雅苑 3幢502室: 审核中, 我是出租方, 姑苏区 干将东路 128 号, 2026-11-16 提交, 租期 2026.12.01-2027.11.30.
- 星湖名邸 12幢901室: 已驳回, 我是承租方, 工业园区 星湖街 218 号, 2026-11-10 提交, 租期 2026.11.15-2027.11.14.
- 狮山御庭 5幢1203室: 已备案, 我是出租方, 高新区 狮山路 88 号, 2026-10-02 提交, 租期 2026.10.10-2027.10.09.

## 详情页与证明页内容
- detailTenantry.vue 审核驳回卡：2026-11-12 10:05 · 工业园区住建；驳回原因“上传的租赁合同缺少承租方签字页，请补签后重新上传完整合同照片（含第 1 页至签字盖章页）”。
- detailTenantry.vue 申请信息：房屋坐落 工业园区星湖街218号12幢901，行政区划 工业园区，出租方 王*华，承租方 陈*涛，合同签订日期 2026-11-10，租期 2026-11-15 至 2027-11-14。
- detailLeaser.vue 进度：当前第 3 步（共 4 步），姑苏区住建工作人员正在核验合同信息与上传材料；提交申请（2026-11-16 14:32 信息录入完成并提交）与系统受理（2026-11-16 14:35 已推送至姑苏区住建）均已完成。
- detailLeaser.vue 申请信息：房屋坐落 姑苏区干将东路128号3幢502室，行政区划 姑苏区，出租方 张*明，承租方 李晓雨，合同签订日期 2026-11-01，租期 2026-12-01 至 2027-11-30。
- certificate.vue 示例 applyNo BA202611160042，地址 姑苏区干将东路128号3幢502室，出租方 张*明，承租方 李晓雨，日期 2026-11-16；“下载电子证明”按钮调用 certificate 接口取 certificateUrl 后用 uni.downloadFile 与 uni.openDocument 打开，无 URL 时提示“证明生成中，请稍后”。

## 步骤页当事人示例
- stepTenantry.vue 默认 tab 为「承租方」，next() 跳转 /pages/leaseContract/stepAnnex。
- stepTenantry.vue 示例出租方 张*明：居民身份证，证件号 6527***********0416，手机 138****5678；示例承租方 李晓雨：居民身份证，证件号 320***********5678，手机 139****2233。

<!-- MEMORY_FIELDS
{
  "category": "lease_h5",
  "name": "lease_ui_content",
  "peer_id": "D--repository----------H5",
  "source_extraction_id": "5664f8edfcaa4adab5464c38479fa3a7",
  "version": 4,
  "memory_type": "entities"
}
-->