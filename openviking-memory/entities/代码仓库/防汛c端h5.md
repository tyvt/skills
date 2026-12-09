# 防汛C端H5
苏住房防汛 C 端移动查询 H5 仓库，包含历史记录页筛选与计数接口相关实现。

## 验证配置
- C 端本地站点为 `http://localhost:8150/`，会话 token 键为 `flood-token-v1`。
- C 端登录需要图形验证码和短信验证码；未登录时历史记录页仍可渲染，筛选 chip 静态可见。
- 计数/列表接口为 `/v2.0/safety/flood/inspection/page`；验证时通过挂起该接口保持骨架状态。
- 本地站点与端口信息来自部署面板。

## 相关文件
- `src/pages/history/index.vue` 为历史记录页筛选 chip 与计数显示所在文件。
- `src/styles/theme.css` 存放 `.filter` 样式。

## 提交状态
- 2026-12-04 修复提交后 `dev` 与 `origin/dev` 均为 `a582271`。
- 该提交同时包含并发 actor 的两处无关改动 `workbench/index.vue` 标题与 `theme.css` nowrap；经用户确认按现状推送，未 reset 或丢弃他人改动。
- 推送后过程产物已清理，工作区干净。

<!-- MEMORY_FIELDS
{
  "category": "代码仓库",
  "name": "防汛C端H5",
  "source_extraction_id": "fa77b9f26e5f443a9947e23a13229f2b",
  "version": 1,
  "memory_type": "entities"
}
-->