---
decision_id: -/zhi2-web-admin-dcb72b5a
source_repo: 门户/zhi2-web-admin
commit_sha: dcb72b5a778a64a40fdd6b1d6b3e70dce581a36b
created: 2026-11-02
dedup_key: 4e77099f969d002f
---

# perf(weak-network): 移除 8.4MB 思源黑体，改用系统字体栈



SourceHanSansCN-Regular.otf 是未子集化的完整思源黑体（8,364,840 字节），
且二进制字体不参与 gzip 压缩，被设为全局正文字体后每次首屏都要下载，
按 400kbps 估算仅这一项就要等约 3 分钟，是弱网下的最大瓶颈。

- 删除 public/assets/css/fonts/SourceHanSansCN-Regular.otf
- 移除 index.scss 中的 @font-face 声明
- body / .el-button / .public-portal / 公告标题与元信息的字体栈统一改为
  'Microsoft YaHei', 'PingFang SC', 'Helvetica Neue', Arial, sans-serif

实测四个门户页面采样元素的渲染宽度改动前后差异均为 0，布局无回归；
浏览器不再发起该字体请求，控制台无报错。


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->