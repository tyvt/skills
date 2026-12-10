---
decision_id: -V3/zhi2-web-admin-f5a0ca12
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: f5a0ca1292567b84e79bd56ae9f6a8775d56f7ba
created: 2026-10-12
dedup_key: 729645928020a254
---

# fix(leaseContract): 产权核验弹窗加宽至 660px，产权证书编号行不再折行



- 产权证书编号为组合输入（苏(年份)苏州市不动产权第XX号），
  单列默认 500px 会被挤成两行，通过自定义类局部加宽至 660px
- cert-no-row 改为 nowrap，文字 span 加 white-space:nowrap
- 覆盖选择器带四层类名（0,4,0），稳定压过 zs-dialog 的
  form-single 宽度规则（0,3,0），不依赖样式 chunk 加载顺序

验证：e2e 8 条全绿（52.7s），截图确认编号行单行展示无溢出

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->