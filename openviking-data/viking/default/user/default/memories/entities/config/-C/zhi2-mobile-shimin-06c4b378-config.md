---
decision_id: -C/zhi2-mobile-shimin-06c4b378-config
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: 06c4b3780362274cc538e6588ba49804d4edad2a
created: 2026-08-04
dedup_key: config:5c7705909fe28266
memory_type: config
---

# refactor: Replace setTabBarIndex with onTabPageShow in multiple components



- Updated the onShow lifecycle method in community, home, my, project, and property components to use onTabPageShow for setting the tab bar index, improving code consistency.
- Removed unused menuStore.loadMenu calls from these components to streamline functionality.
- Cleaned up imports in Home_Suzhufang and Property_Suzhufang components by removing unnecessary dependencies.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->