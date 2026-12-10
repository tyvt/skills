# zs-admin（实体记录）
zs-admin is a Vite-based Vue 2 admin frontend for a real estate lifecycle application, described in package.json as 房地产全生命周期.

## Identity
- Package name: zs-admin.
- Version: 1.0.0; author: zs; license: MIT.
- Repository path: D:\repository\太仓G\zhi1-web-admin.

## Stack
- Scripts: dev uses vite, test uses vite build --mode test, and build uses vite build --logLevel error.
- Dependencies include vue-router 3.6.5, vuex 3.6.2, axios 0.27.2, dayjs 1.11.4, echarts 5.3.3, and @wangeditor/editor 5.1.12.
- DevDependencies include vite 5.0.0, @vitejs/plugin-vue2 2.3.1, eslint 8.56.0, and sass 1.62.1.

## Navigation
- src/layout/components/Navbar.vue shows top-nav only when topNav is true and both kaoping and inspect are false.
- topNav is read from $store.state.settings.topNav.
- TopNav/index.vue builds top menus from permission.topbarRouters and starts with visibleNumber 5.

## History
- Commit 1ba7de40f, authored by ty on 2024-07-10 09:03:59 +0800, added src/layout/components/TopNav/index.vue.
- Commit 27495e1e7, authored by ty on 2024-07-10 16:55:51 +0800, changed TopNav image imports to relative paths during the Vite refactor.
- Commit 7e024753d, titled 系统顶部菜单重构, changed Navbar.vue and TopNav/index.vue in apps/chanpin with 15 insertions and 23 deletions.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "software_project",
  "name": "zs_admin",
  "source_extraction_id": "49ef61e7ee484c46b6b2e9cfdbdb6a77",
  "version": 1,
  "memory_type": "entities"
}
-->