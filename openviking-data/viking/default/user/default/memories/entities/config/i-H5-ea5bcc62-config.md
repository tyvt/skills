---
decision_id: i-H5-ea5bcc62-config
source_repo: i淮安H5
commit_sha: ea5bcc627906fc50a88dbce2c41e1f312074bbf2
created: 2026-03-05
dedup_key: config:335a297e02b751ab
memory_type: config
---

# perf: 优化图片资源，将 PNG 格式转换为 JPG 格式以减小包体积



- 将所有静态图片资源从 PNG 格式转换为 JPG 格式
- 更新相关组件和页面中的图片引用路径
- 优化小程序配置，调整分包策略
- 涉及文件：空状态图、背景图、事件图标、维修图标等共 22 个图片资源
- 预计可显著减小应用包体积，提升加载性能"

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->