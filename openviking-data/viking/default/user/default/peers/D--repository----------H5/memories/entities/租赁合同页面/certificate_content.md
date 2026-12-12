# 电子证明页内容（记录）
story1546 租赁合同 H5 的 certificate.vue 展示证明示例并提供电子证明下载行为。

## 示例信息
- 示例 applyNo 为 BA202611160042，地址为 姑苏区干将东路128号3幢502室，出租方为 张*明，承租方为 李晓雨，日期为 2026-11-16。

## 下载行为
- “下载电子证明”按钮调用 certificate 接口取 certificateUrl 后用 uni.downloadFile 与 uni.openDocument 打开，无 URL 时提示“证明生成中，请稍后”。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "租赁合同页面",
  "name": "certificate_content",
  "source_extraction_id": "051c4a4fedb146a5a6a618512662403c",
  "version": 1,
  "memory_type": "entities"
}
-->