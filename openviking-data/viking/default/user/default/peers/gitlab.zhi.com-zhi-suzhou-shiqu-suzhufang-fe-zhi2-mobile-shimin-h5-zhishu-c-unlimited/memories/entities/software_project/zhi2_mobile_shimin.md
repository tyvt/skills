# zhi2-mobile-shimin（实体记录）


# zhi2-mobile-shimin
一个面向苏州住房服务的 uni-app 项目，仅构建 mp-weixin。

## 构建
- 仅构建 mp-weixin（package.json:5-6）；没有 H5 或 App 目标。
- 构建命令运行 uni build -p mp-weixin --outDir ../dist，外加后处理脚本：裁剪主包静态资源与组件 wxss 泄漏、合并主包泄漏、迁移 datetime-picker/uni-icons/z-paging、恢复 vendor 依赖、校验 dist 并清理孤立资源。
- 包体积检查通过：MAIN 上传估算 2007.2KB，pages_owner 上传估算 2037.1KB。

## 验证
- mp-weixin 的 wxss/wxml 输出无法在浏览器中渲染，因此无法使用 agent-browser 真机截图。
- 验证采用构建加 wxss/wxml 产物双重核对；真机视觉验收（长标题、小屏幕、放大的系统字体）由人工完成。
- 构建检查包括零个损坏的组件引用和 [validate-dist] ok。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited",
  "category": "software_project",
  "name": "zhi2_mobile_shimin",
  "source_extraction_id": "b77df40a4c464cfeb1f9c2db79643abe",
  "version": 1,
  "memory_type": "entities"
}
-->