
# zhi2-mobile-shimin_相关记录

技术记忆（zhi2-mobile-shimin_相关记录）。

# Registros relacionados de zhi2-mobile-shimin
Este índice guarda ponteiros para padrões técnicos e incidentes citados em zhi2-mobile-shimin.

## Padrões técnicos
- Detalhes da funcionalidade de visit-log ficam em `visit_log_tracking`.
- Entidades de padrões técnicos citadas: `scoped_deep_fix`, `fddydetail_sections_missing`, `formmanual_load_check`, `vote_houseno_missing`, `decision_result_vote`, `dual_identity_flows`, `zspopup_pseudo_empty`, `z_paging_relocate_fix`, `api_dispatcher_consol`, `sfb_token_fix`, `url_token_session_fix`, `main_pkg_optimize`, `list_paging_migrate`, `richtext_rel_url_fix`, `cancel_cfg_key_fix`, `filelist_import_fix`, `c_announcement_zspaging`, `realname_skip_idtype`, `menuimage_defineoptions_fix`, `ref8443_render_mode`, `font_pixel_diff`, `ref8443_native_button`, `ref8443_header_fix`, `sfb_tdz_fix` e `notice_arrow_fix`.
- O precedente `notice_arrow_fix` indica que estilo flex de `.base-item` no CSS scoped de `index.vue` aplicado ao nó do componente `<base-card>` não penetra no mini-programa, fazendo o ícone `uni-icons` empilhar abaixo do título; a correção comprovada é colocar flex em um div wrapper interno escrito diretamente no template pai.

## Incidentes
- ZenTao 7172, foto duplicada em reparo em 2026-12-02, foi rastreado na entidade de padrão de marca d'água e em eventos relacionados.
- ZenTao 7174, upload de reparo com imagens/caminhos de banco quebrados, foi rastreado em `bug7174_repair_upload`; a regressão de reconhecimento facial no formulário de assinatura em 2026-12-03 foi rastreada em `signing_face_recognition`.

<!-- MEMORY_FIELDS
{
  "category": "referência técnica",
  "name": "registros_zhi2_mobile",
  "source_extraction_id": "af0b1972836c481aa563368b3bd915d6",
  "version": 1,
  "memory_type": "entities"
}
-->
