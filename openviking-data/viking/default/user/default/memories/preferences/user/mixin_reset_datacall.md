# 摘要
- In mixin `resetQuery()` (`src/mixins/table.js`) and `reset()` (`src/mixins/dialogMixins.js`), use `this.$options.data.call(this)` to obtain initial data so inherited list and dialog resets bind to the component instance.
- In extending components, such as `benefit/alert/index.vue` and 10 other files, replace `this.$options.data()` with `this.$options.data.call(this)`.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "mixin_reset_datacall",
  "source_extraction_id": "2622c01b5d544801989998dbdaa31c66",
  "version": 2,
  "memory_type": "preferences"
}
-->