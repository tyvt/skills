# zhi2-mobile-shimin 相关记录
该索引保存指向 zhi2-mobile-shimin 中被引用的技术模式和事故的指针。

## 技术模式
- visit-log 功能的细节位于 `visit_log_tracking`。
- 被引用的技术模式实体：`scoped_deep_fix`, `fddydetail_sections_missing`, `formmanual_load_check`, `vote_houseno_missing`, `decision_result_vote`, `dual_identity_flows`, `zspopup_pseudo_empty`, `z_paging_relocate_fix`, `api_dispatcher_consol`, `sfb_token_fix`, `url_token_session_fix`, `main_pkg_optimize`, `list_paging_migrate`, `richtext_rel_url_fix`, `cancel_cfg_key_fix`, `filelist_import_fix`, `c_announcement_zspaging`, `realname_skip_idtype`, `menuimage_defineoptions_fix`, `ref8443_render_mode`, `font_pixel_diff`, `ref8443_native_button`, `ref8443_header_fix`, `sfb_tdz_fix` 和 `notice_arrow_fix`。
- `notice_arrow_fix` 的先例表明，在 `index.vue` 的 CSS scoped 中，`.base-item` 的 flex 样式应用于 `<base-card>` 组件节点时不会穿透到小程序中，导致 `uni-icons` 图标堆叠在标题下方；经验证的修复方法是在父模板中直接编写一个内部 div wrapper，并将 flex 放在它上面。

## 事故
- ZenTao 7172，2026-12-02 的维修照片重复，已被追踪到水印模式实体和相关事件。
- ZenTao 7174，图片/数据库路径损坏的维修 upload，已被追踪到 `bug7174_repair_upload`；2026-12-03 签署表单中的人脸识别回归已被追踪到 `signing_face_recognition`。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->