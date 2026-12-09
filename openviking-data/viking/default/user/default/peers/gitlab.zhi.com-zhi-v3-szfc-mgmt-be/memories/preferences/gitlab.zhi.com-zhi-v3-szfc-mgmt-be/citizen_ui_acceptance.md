- For 苏住房C市民端 (zhi2-mobile-shimin) page rework, iOS native code is the only authoritative reference; UI must be restored pixel by pixel and logic must be 100% consistent.
- If assets are missing, take them from the iOS project; do not self-draw or use approximate images.
- Organize the menu area according to the iOS implementation using configuration (icon + text + navigation), not by pasting each image separately.
- Before delivery, compare screenshots page by page with the design draft; the user accepts and verifies page by page by explicitly naming pages.
- Remove same-source residue completely: if "家园区" is wrongly shown, remove all homeland-related logic instead of hiding the entry, and globally recheck same-source residual modules.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "user": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "topic": "citizen_ui_acceptance",
  "source_extraction_id": "c72f8502db5a43fc96736d377b31b406",
  "version": 1,
  "memory_type": "preferences"
}
-->