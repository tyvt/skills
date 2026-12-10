# zhi2-mobile-admin-h5-c-unlimited（实体记录）


# zhi2-mobile-admin-h5-c-unlimited
zhi2-mobile-shimin-h5-c-unlimited 的管理端 H5 子模块，由 uni CLI 构建，输出指向父仓根目录以供 CI 打包。

## 描述
- GitLab 路径：gitlab.zhi.com/zhi/huaian/all/wuguan/fe/zhi2-mobile-admin-h5-c-unlimited
- 是 zhi2-mobile-shimin-h5-c-unlimited 的子模块；分支 dev_wuxi-sfb
- 构建脚本：uni build --outDir ../dist（输出到父仓根目录）

## 关键事实
- pm.mjs 构建以 cwd=子模块目录运行 npm，因此 --outDir ../dist 解析为父仓根目录 dist/
- CI 的 tar dist/* 在仓库根目录执行，所以构建产物必须落在仓库根目录（而非子模块目录）
- 历史：3a562de（2026-05-18）设置 ../dist；d778f9f（2026-11-04 10:40）误改为 ./dist，导致 CI 失败；在 620919a 中回退
- 提交 620919a（dev_wuxi-sfb）修复 CI；标签 202611041456

## 关联
- 是 zhi2-mobile-shimin-h5-c-unlimited 的子模块（父分支 main-sfb）

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-shiqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "git_submodule",
  "name": "zhi2_admin_h5",
  "source_extraction_id": "56449f4768b3493f8d03e1689ad0a8ae",
  "version": 1,
  "memory_type": "entities"
}
-->