---
decision_id: -G/zhi2-web-admin-84d3fa3f-config
source_repo: 无锡市区G/zhi2-web-admin
commit_sha: 84d3fa3fa19cdcae546c7d0995dd740c48bda078
created: 2026-05-25
dedup_key: config:d06b2c69dad76728
memory_type: config
---

# refactor(table): improve table configuration handling and column management



- Introduced utility functions for loading and merging table column configurations from Vuex and localStorage.
- Updated GlobalTableConfig component to utilize new utility functions for better column visibility and order management.
- Enhanced zs-table component to track column order changes and ensure proper rendering.
- Refactored table mixin to streamline column synchronization and configuration application.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->