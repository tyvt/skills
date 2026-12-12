# 附件页 stepAnnex.vue
2026-12-11 复核 src/pages/leaseContract/stepAnnex.vue，确认模板已改为按 `files` 分类数据渲染附件行并完成删除绑定。

## 当前结构
- 第 18-24 行 `files` 响应式数组有 5 组：`房产证`、`产权人身份证正面`、`产权人身份证反面`、`住房租赁合同`、`其他材料（选填）`，每组初始 `list: []`；第 25 行定义 `async function choose(e)`。
- 第 159、183、207、231、253 行的按钮分别绑定 `choose({list: files[0].list})` 到 `choose({list: files[4].list})`；对应第 166、190、214、238、260 行用 `v-for="(f, fi) in files[N].list"` 遍历，`key` 为 `f.path||fi`。
- 第 169、193、217、241、263 行文件名绑定 `{{ f.name }}`，第 172、196、220、244、266 行删除按钮调用 `removeFile(0, fi)` 到 `removeFile(4, fi)`；源码检索未发现硬编码文件名或 `removeFile($event)`。
- 2026-12-11 早前浏览器快照仍显示房产证.jpg、身份证正面.jpg、身份证反面.jpg、合同第1页.jpg、合同第2页.jpg、补充协议.pdf、物业交割单.jpg 的旧页；后续定位为 nginx 静态资源 `expires 7d` 缓存所致。
- 2026-12-11 通过 reload via navigate 打开 `http://127.0.0.1:8202/#/pages/leaseContract/stepAnnex?` 后，页面显示“附件上传”、5 个“上传”按钮、承诺协议与“上一步/提交备案申请”，零硬编码文件名/假文件项；hard reload 输出 undefined。
- 2026-12-11 点击第一个 `上传` 按钮（`@e40`）后触发 `choose()`，toast 文本经 eval 为 `请先完成产权核验 | 请先完成产权核验`；此前 hop5 无反应，P0 阻塞已修复并证明。

## 上传与提交
- `choose(e)` 拦截 `uploading` 和缺失 `draft.leaseContractId`，`uni.chooseImage({ count: 9 })` 后按 path 去重；`listByBusCode('zlhtba')` 后按 `CONFIG_CODE_REQUIRED` 精确匹配唯一配置并取 `appendixConfigId`。
- `choose(e)` 逐张调用 `upload({ filePath, busId: draft.leaseContractId, appendixConfigId, busCode: 'zlhtba' })`，把 `vo.appendixId` 写入 `id` 并 `attachment.addFiles({ path, id })`；失败时回滚本次 `list` 和 `attachment.files` 变更。
- `submitForm()` 先校验 `agreed`，再 `submit({ id: draft.leaseContractId })`，成功后提示“提交成功”并在 800 ms 后跳转 `/pages/leaseContract/index`。
- `agreed` 与 `uploading` 均为 `ref(false)`；承诺协议 checkbox 使用 `v-model="agreed"`。

## 样式与标记
- 第 151 行房产证字段前有必填星号 `<span class="text-light-error">*</span>`。
- 文件名 span 使用 class `font-body text-body-md text-light-on-surface truncate`。
- 删除按钮 aria-label 为“删除附件”，class 包含 `w-7 h-7 rounded-sm text-light-outline hover:text-light-error hover:bg-light-error-container/50 flex items-center justify-center shrink-0 transition-colors duration-state-change`。
- 旧静态页中的删除标签曾显示“删除 房产证.jpg”等具体文件名；当前源码绑定以 `f.name` 和分类索引为准。

<!-- MEMORY_FIELDS
{
  "category": "代码文件",
  "name": "step_annex_vue",
  "source_extraction_id": "636240de28a24910b3d4e54c25dc05b3",
  "peer_id": "D--repository----------H5",
  "version": 4,
  "memory_type": "entities"
}
-->