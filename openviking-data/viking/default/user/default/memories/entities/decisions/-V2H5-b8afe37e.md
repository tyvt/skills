---
decision_id: -V2H5-b8afe37e
source_repo: 园区V2H5
commit_sha: b8afe37ef34bd13deeba14dfdeffda7df74c77a8
created: 2026-03-20
dedup_key: 73a1b1d42877bd62
---

# fix: 修复微信小程序echarts报错，切换开发环境API，改用bun管理依赖



- 开发环境API改为 http://218.90.239.146:8888
- 修复 echarts canvas 节点获取失败问题
- 为 GaugeChart 组件添加唯一 canvasId
- wx-canvas.js 添加 try-catch 防止 Proxy 对象访问报错
- echarts-uniapp.vue 添加空值检查和错误处理
- gaugeChartOptions.js 兼容小程序环境
- 移除 node_modules，改用 bun 安装依赖

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->