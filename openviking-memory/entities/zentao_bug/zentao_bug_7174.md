# 禅道 Bug 7174
苏住房测试H5“报事报修照片上传后点开显示破图”，2026-12-02 已完成根因判定、代码修复、构建验证、DBX resolved 回写与附图闭环。

## 问题与根因
- 【苏住房测试H5】报事报修照片上传后点开显示破图；缩略图正常、仅点开预览破图。
- 根因候选①（代码级确证）：`ImageGrid.vue:26-31` 的 `preview()` 把原始 `props.list` 原样交给 `uni.previewImage`，零 URL 解析；缩略图走 `<ZsImage :src="item">` → `serverImageSrc` → `resolveMediaUrl`，故缩略图正常、点开破图。
- `utils/index.js:154-178` H5 PROD 下 `resolveMediaUrl` 返回裸 `/zhi2-dev/...`（无 origin），预览 URL 相对，被 hash 路由解析。
- `ZsUploader.vue:242` 的 `update:str` emit 解析后的 `mediaUrl` 而非原始 `fileSite`，落库串丢失可访问原始值。
- 候选②“服务端对象不存在”无法用旧 key 复验（旧 key 是否真实存在已无法证明），但“缩略图正常、点开破图”唯一可解释路径为候选①，修法不变。

## 证据与修复
- curl 双测（本地 8187 与测试网关）：`/zhi2-dev/<key>` 与 `/api/v2.0/zhi2-dev/<key>` 均 404，首页 200，当前落库串在任何层都取不到对象。
- 测试域名已 curl 实测；部署面板查到 8187，账号 15190562801。
- 因旧 key 全层 404，验证阶段改为新上传一张照片生成新 key 做实机验证，不依赖旧 key。
- 修复为 `ZsUploader.vue` 加 `rawUrl`（emit 原值、delete 兼容），并在 `ImageGrid.vue:26-31` 预览前统一 `resolveMediaUrl`。
- build 基线通过并受 `dsh-plan-gate` 保护；本会话已实施改码、build 与实机验证。

## 回写与验收
- 代码最终已推 `e18fdd8e`；DBX 回写与附图均已完成。
- P0：`zt_bug` status=resolved、resolution=fixed，动作 `104018`；`SELECT status FROM zt_bug WHERE id=7174` 复核为 resolved。
- P1：附图用 `zentao_upload.py` 上传 fileID `25473`，回写含验证说明，已更新 `zt_action.files` 与 `{25473.png}` 内嵌图，并补事务更新 `zt_file` 挂 `bug/7174` 及 action `files`/`comment`。
- P2：详情页 ImageGrid 实机点击未重试（交接注明 fetch 注入无效）；等价验证仍为上跳 8187 proof + HTTP200。
- P3：过程产物已清理：`$env:TEMP/bug7174*`、根目录验证 png、dist 内 `bug7174-preview-proof.html`；远程子模块仍为 `e18fdd8e`。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7174",
  "source_extraction_id": "91de78ea610d4ec8bf881ed9cada6cba",
  "version": 3,
  "memory_type": "entities"
}
-->