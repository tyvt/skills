---
decision_id: -C--f7863a7d-bug_fix
source_repo: 苏住房防汛C端
commit_sha: f7863a7d401c0b6e1eed34c7b06a920c67afd52c
created: 2026-11-09
dedup_key: bug_fix:5c13c153fccfe344
memory_type: bug_fix
---

# fix(portal): 修复富文本详情正文图片不显示



文章/公告/消息详情接口返回的正文是文件服务相对路径图片（/zhi2-pro/...），
门户 H5 站点未反代该路径，rich-text 直接渲染导致正文整块空白。

- 新增 src/utils/richText.ts：formatRichTextContent 补全文件服务域名
  （VITE_MEDIA_BASE_URL，默认 https://szfweb.szzfcjj.cn:8887）、
  解码 HTML 实体、转义非法尖括号、给 img 加内联最大宽度
- portalData.fetchDetail 接入格式化；resolveMedia 不再丢弃文件服务相对路径
- 补 richText 单测与详情页 E2E 回归

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->