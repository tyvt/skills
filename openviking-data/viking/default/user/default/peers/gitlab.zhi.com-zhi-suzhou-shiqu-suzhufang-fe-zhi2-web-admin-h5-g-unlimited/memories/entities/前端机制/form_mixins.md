# 表单 mixins（form.js 与 detailMixins.js）
zhi2-web-admin 中 `src/mixins/form.js` 与 `src/mixins/detailMixins.js` 提供的通用表单与详情逻辑。
## form.js 提交与防重
- `submitLocked` 标记用于防重复提交（按钮连点不会重复建单）：`submitForm`（debounce 包装）开始时置 true、结束置 false，期间重复调用直接 return。
- 代码注释提示：若外层 Promise 永久 pending，`submitForm` 既不提交也不提示，加锁后会把保存按钮永久锁死。
- 接口路径 `addApiFull`/`editApiFull`/`detailApiFull` 由 `moduleName` + `businessName` + 后缀拼成，各后缀默认为空、页面可重写；`apiMethod` 默认 `get`。
## form.js 详情请求
- `getDetailRequiredParams` 返回 moduleName、businessName、id；`validateDetailRequiredParams` 检查缺失参数，缺参则跳过请求并 `console.warn`。
- `getDetail` 校验不通过则直接 return；请求头带 `'Desensitize-Flag': this.desensitizeFlag`，结束后置 `loading = false`。
## detailMixins.js 表单与缓存
- mixins 为 `[form, area]`，组件含 Headline、HeadTitle、zsTableColumn、DetailTemplate；`desensitizeFlag` 默认 `'0'`。
- 计算属性 `isCache` 恒为 true，`colXl` 在 add 模式为 8 否则 16，`colMd` 在 add 模式为 8 否则 24。
- `formMode` watcher 处理 add/view/edit：add/edit 时按 `$route.path` 从 sessionStorage 恢复表单，view 时调用 `init`；`form` watcher 在表单变化时把新值写入 sessionStorage，view 模式移除缓存，`created` 时保存 `originForm`。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "前端机制",
  "name": "form_mixins",
  "source_extraction_id": "510a5d00c7c240aea5154f592de20e29",
  "version": 1,
  "memory_type": "entities"
}
-->