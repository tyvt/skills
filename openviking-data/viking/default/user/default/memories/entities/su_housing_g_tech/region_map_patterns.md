# Region And Map Patterns
This card records Su Housing G region-selection, region-tree, home-region, and map display patterns from the former technical pattern index.

## Region Selection
- area_cascade_clear: area.js mixin centralizes cascade clearing; region or street changes clear lower levels; detail backfill using _lastRegionCode comparison does not clear.
- zs_region_select_unsuitable: read-only administrative region uses zs-select instead of zs-region-select.
- dynamic_admin_region: assets/funds panoramic supervision area chart dynamically parses administrative regions from the API; backend change merged 2026-11-05.
- region_tree_leaf: regionTree.vue forces street nodes to leaves by deptTypes maximum level and removes children; CSS hides .el-tree-node__expand-icon.is-leaf and third-level expand arrows.
- home_region_dynamic: home index-v2 region filter dynamically fetches administrative divisions via fetchCityRegionTabOptions plus regionOptionsFetchSeq anti-race logic.

## Map Display
- map_overlay_reinforce: co-managed community map blue/green bubble overlays were reinforced with _markerRedrawSeq/_overlayLayers pooling to prevent residue.
- map_xaxis_fix: regulatory account count x-axis tilts district labels when there are more than 6 districts.


<!-- MEMORY_FIELDS
{
  "category": "su_housing_g_tech",
  "name": "region_map_patterns",
  "source_extraction_id": "344dca4aeaeb47ad830a5a8f1f0b743a",
  "version": 1,
  "memory_type": "entities"
}
-->