# zhi2-mobile-shimin-h5-c-unlimited（实体记录）


# zhi2-mobile-shimin-h5-c-unlimited
无锡市区居民 H5 前端父仓（包名 suzhufang@1.0.0），通过 GitLab CI 构建，内含一个嵌套的 admin 子模块。

## 描述
- GitLab 路径： gitlab.zhi.com/zhi/wuxi/shiqu/benefit/fe/zhi2-mobile-shimin-h5-c-unlimited
- 包名： suzhufang （版本 1.0.0）；构建配置： rel
- 父仓分支： main-sfb（2026-11-04 CI 修复后的提交 d2a039b）
- 使用 GitLab runner zhi-runner-pre WgnM5oiW（系统 ID r_F1ksuTk5wX7U），gitlab-runner 16.9.0
- CI 脚本： /home/gitlab-runner/scripts/nodejs-build.sh

## 构建与 CI
- CI 流程： npm run build（根目录）-> node scripts/pm.mjs build -> 在子模块中运行 npm run build（cwd=submodule） -> uni build --outDir ../dist -> 输出到仓库根目录 dist/ -> 在仓库根目录 tar dist/*
- Node v22.23.4, NPM 10.9.9, NODE_OPTIONS --max-old-space-size=8192（堆 8240 MB）
- 标签约定：在父仓和子模块上打带注释的时间戳标签 YYYYMMDDHHMM；例如 202611041456

## 关系
- 是以下子模块的父仓 zhi2-mobile-admin-h5-c-unlimited（分支 dev_wuxi-sfb）
- Gitlink 更新为子模块提交 620919a（2026-11-04 修复后）

## 关键事实
- 2026-11-04 CI 在 tar 步骤失败（未找到 dist/*）；通过将子模块的 --outDir 回退为 ../dist 修复
- Tag 202611041456 已推送到父仓 (d2a039b) 和子模块（620919a）

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-shiqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "git_project",
  "name": "zhi2_shimin_h5",
  "source_extraction_id": "56449f4768b3493f8d03e1689ad0a8ae",
  "version": 1,
  "memory_type": "entities"
}
-->