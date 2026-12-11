# OpenViking 英文 sidecar 生成来源
OpenViking 中无 CJK 的英文 abstract/overview（sidecar）主要由资源入库与会话更新生成，而非记忆翻译流水线。

## 主要来源
- resources 是主因：约 957 条外文 sidecar 中 956 条位于 `resources/`，形态约 480 个 `.abstract.md` 加 477 个 `.overview.md`，是代码/资源语义索引（类名、函数说明等），由仓库 `add_resource` 入库后 OpenViking 自动生成。
- 按目录聚合：`resources/repos/zhi2-autonomy/zhi2-autonomy-server` 约 576 条，`MicroCommunityWeb/src` 约 226 条，`MicroCommunityWeb/public` 约 84 条，`zhi2-autonomy-api` 约 60 条。
- sessions 极少：仅 1 条 `sessions/dsh-session-8dfbc3fa-.../.overview.md`，frontmatter 标注 `generated_by.component: Session`、`trigger: session_update`，模板为英文（如 `# Session Directory Structure`），会话更新会重写。
- peers 不是 sidecar 洪水：主要是记忆 markdown 正文/标题；本轮 sidecar 候选中 peers 为 0。

## 处理约束
- 仅替换固定英文小标题的脚本（如 `ov_sidecar_overview_all.py`）对 Java/Vue 资源摘要基本无效，apply 后 `changed=0`。
- 要接近清零需对 `resources/**` 批量中文化，或把技术摘要列入白名单并改扫描口径；会话 overview 需服务端改模板才能稳定输出中文。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "概念",
  "name": "英文 sidecar 生成来源",
  "source_extraction_id": "defc1554d32d4d529a4abd105c99fc03",
  "version": 1,
  "memory_type": "entities"
}
-->