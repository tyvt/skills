# 禅道缺陷7177 图片查看器按钮无法点击
禅道缺陷 7177 是靖江物管图片查看器放大/旋转等按钮无法点击的问题；2026-12-02 hop2 完成实机验证与用户确认、CSS 提交推送、禅道带图回写 resolved/fixed 及环境产物收尾，链路终止不排下一跳。

## 问题与根因
- chain_id=禅道7177图片查看器按钮，maxHops=10；完成判定只看未完成项清空/目标达成，与跳数无关。目标：修复按钮无法点击→实机验证截图→用户确认→提交推送 CSS→带图回写禅道→清理产物。
- 根因：viewerjs.css 为陈旧样式 v1.11.1，实际安装 viewerjs@1.15.2，按钮被 .viewer-canvas 遮挡；精确替换后与 node_modules 安装版 md5 一致。
- 真正 viewer 入口是 dialog 第 2 个 image-item（真实 jpg，isPic=true）触发 $viewerApi；此前点 57px PDF 占位图走 FileListDialog.vue:155-164 的 isPic=false 分支 window.open 跳 404。
- 测试数据：钢丝绳待办实为第 7 条「靖江碧桂园13号楼2单元货梯钢丝绳坏更换」，详情页 ks/5624?step=2；附件汇总第 1 类含 PDF+钢丝绳图 2 文件。

## 环境与登录
- uni-app 登录页验证码须 type 键入触发 v-model；fill 报「验证码错误」（前3次失败原因），改 type --clear 通过（验证码 5+7=12）。
- 本地 8104 dist 原代理 dev 域名不认禅道账号；远程 112.4.105.145:8990 是前端+后端同域 /prod-api 完整站点，禅道账号可用。
- hop1 用 replace_all 把 nginx 配置 5 处 dev 域名改为 112.4.105.145:8990 并 reload 成功；.env 是开工前既有脏文件（VITE_APP_PROXY_ADDRESS 指向 IP），禁提交。
- 8104 面板登记 fdc-v3/prod，实际是靖江物管 dev 手动 nginx；临时指向未入面板 registry，恢复无需回写面板。

## 验证与确认
- 远端会话 bug7177-0b3c778c52e0 仍登录、viewer 11 按钮齐备；本地 bug7177local-0b3c778c52e0 用新 CSS。图 src=localhost:8104/statics 致 naturalWidth=0（本地无 /statics），切到 data-URI 缩略图 natW=57 完成验证。
- P0：5 按钮 elementFromPoint 均 hitSelf=true（不再被 .viewer-canvas 遮挡）；真实点击 Zoom In 宽 57→95、Rotate Right transform rotate(90deg)。
- 截图 bug7177-verified-20261202-165831.png（1256×628、60KB、TEMP 正斜杠带时间戳、read_image 自检有效）内嵌 present；用户 2026-12-02 确认通过。
- hop1 已完成勿重跑：禅道取数、附件下载、远端复现、根因定位、plan_review 通过+用户确认实施、CSS 替换、基线及改后 build 均 exit=0、8104 部署 200。

## 提交回写与收尾
- 提交前 main 分支 HEAD d00ea98d8561、ahead/behind=0、dirty=3（.env 禁提交/viewerjs.css 目标/.task-state/ 过程产物）；version.json 无 gitHash 跳过核对；提交 11e97ce422 仅含 CSS，推送 origin/main 远端 SHA 一致。
- build-gate：基线 exit=0（16:32:07）、改后 exit=0（16:35:40），本会话未改代码字节，无需重跑。
- 禅道走 dbx MCP（新禅道 zentao-biz.zhi.com）：product=17/project=245/execution=246/openedBy=zhoudongdong；验证图上传 fileID=25422；事务 UPDATE zt_bug+INSERT zt_action+挂附件复核通过，status=resolved/resolution=fixed/resolvedBy=tiany/resolvedBuild=trunk/assignedTo=zhoudongdong，action files=25422。
- 恢复：nginx 5 处 IP→dev 域名、.env 恢复 dev 域名并删临时注释，nginx -t 通过、reload exit=0、git status 干净。
- 收尾：删除 $env:TEMP 下 22 个 bug7177-* 与 .task-state/ 复核为 0，job_list 无后台任务；完成判定全达成，链路终止；hop2 交接文档 D:/plan/靖江物管/HANDOFF-CHAIN-禅道7177图片查看器按钮-hop2-20261202-165218.md。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7177",
  "source_extraction_id": "68319270fb134737931b9b1ca2adf592",
  "peer_id": "gitlab.zhi.com-zhi-taizhou-jingjiang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->