# Route And Menu Patterns
This card records Su Housing G routing, menu, version-check, and branch-sync patterns from the former technical pattern index.

## Routing
- shell_route_storedPath / ruoyi_shell_route_path_fix: shell routes in ruoyi.js/getRouteFilePath return an empty path so storedPath is used (see preference).
- todo_shell_menu: a single-menu Layout shell was mistaken for a valid component.
- todo_detailid_compat: ruoyi.js accepts detailId, extracts the primary key with dataId ?? detailId, returns missingId to block bad jumps when parameters are absent, and removes console.log.

## Menus And Navigation
- jump_align_pattern: top navigation, empty-state link, and URL preset were changed as a trio.
- filing_menu_config: the empty-state link failed to parse the old filePath.
- navbar_menu_width_sync: style and JS constant must both use 120px.
- suzhufang_more_dropdown: Navbar.vue More functions dropdown adds width:max-content width handling and parent overflow:visible to prevent clipping.

## Build And Version
- log_feature_branch_sync: new files in both develop branches must be cherry-picked.
- version_check_root: version-check.js infers deployment root from entry script[type=module] to avoid nested route misparse; fetchVersion checks res.ok and Content-Type to prevent SyntaxError; vite.config.js extracts writeVersionJson and adds middleware serving /version.json.


<!-- MEMORY_FIELDS
{
  "category": "su_housing_g_tech",
  "name": "route_menu_patterns",
  "source_extraction_id": "344dca4aeaeb47ad830a5a8f1f0b743a",
  "version": 1,
  "memory_type": "entities"
}
-->