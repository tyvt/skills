---
decision_id: -/zhi2-web-admin-f7996b98-config
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: f7996b98bc1bc5ed91601e87b5560da84df60789
created: 2026-01-14
dedup_key: config:569cafe050c8a7fe
memory_type: config
---

# feat(图片预览): 实现全局图片预览组件并替换各处的window.open方式



添加全局图片预览组件ImageViewer，通过Vuex管理预览状态
修改多处文件预览逻辑，统一使用全局预览组件替代window.open
添加新的代理配置/zhi2到vite.config.js

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->