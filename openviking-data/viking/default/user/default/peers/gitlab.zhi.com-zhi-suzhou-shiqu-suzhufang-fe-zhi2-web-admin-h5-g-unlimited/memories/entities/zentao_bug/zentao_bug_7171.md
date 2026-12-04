# 禅道缺陷 7171
苏住房 G 端 zhi2-web-admin「停车泊位租赁管理」页「下载模板」弹窗的「选择车位号」占位文案被截断；2026-12-02 经两轮修复（最终给 `.template-dialog__body` 加 `width:100%`），8167 实机验证通过、代码提交推送、禅道回写 resolved/fixed，链路终止。

## 缺陷与根因
- 禅道链接 `http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7171`；codeerror 类型、浏览器可复现，禅道截图 `25366.png`，无评论；chain_id=bug7171-input-placeholder。
- 组件 `zhi2-web-admin/src/views/benefit/parkingSpaceContractFiling/components/DownloadTemplateDialog.vue`；`spacePlaceholder` 返回「请先选择物业管理区域」（11 字）在窄输入框被截断，另一变体「不选则导出该区域全部 N 个已备案车位」更长。
- 弹窗 `zs-size="common"`（约 900px），`<el-row :gutter="40">` + 两 `el-col :span="12"`（第18–31行）；`zs-form`/`el-row` 收缩贴合内容不撑满（整行约 430px / 弹窗约 896px），`.el-form-item` 约 177px，全局 `.el-form .el-input{width:100%}` 未生效，输入框停在约 175px。
- 首轮修复 `.el-input{min-width:230px}`（第340–342行）大于列宽约 215px，撑破列宽吃掉 gutter，旧截图 `verify-7171-20261202-174855.png` 显示两框几乎贴在一起（间距约 2px）、右侧大片留白，用户指出后要求优化间距重验。

## 修复与验证
- 过程中曾误用嵌套 `::v-deep`、仅 `width:100%`、SCSS `//` 注释导致构建失败，均已纠正；首轮 `min-width:230px` 实测两输入框 230px、scrollWidth==clientWidth、占位文案含「域」字完整显示。
- 用户选定「优化间距后重验」，原计划 `approved + human_confirmed` 授权实施。先试 form 上加 `width:100%` 无效（两框各 230px、gap=-13px）；根因是 `.template-dialog__body` 为 flex 子项收缩到 650px（父容器 860px），列内容区仅 177px。
- 最终修复：`DownloadTemplateDialog.vue:286` 给 `.template-dialog__body` 加 `width:100%` 撑满弹窗内容区（form 上的 width:100% 已回退）。
- 8167 实机复验：`.template-dialog__body` 650px→860px，两输入框各 247px、gap=40px、占位文案 `trunc:false` 完整；eslint 0、npm test 构建 exit 0。
- 新截图 `C:/Users/Administrator/AppData/Local/Temp/zentao-7171/verify-7171-20261202-175941.png`（1256×581，占位文案「请选择物业管理区域 / 请先选择物业管理区域」完整，格式五项自检过：尖括号/无反斜杠/.png/时间戳 20261202-175941/在 /Temp/ 下）入会话并经用户确认。
- 本地后端 127.0.0.1:8080（8165 的 nginx upstream）不可达、captcha 停在「点击刷新」，本地复现受阻；部署面板 local=8165、test=8167；8167 公司测试环境代理公司测试网关（200）实机登录验证（验证码 OCR 答案 30）。

## 提交与禅道回写
- 仅 `DownloadTemplateDialog.vue` 被修改，worktree 分支 `develop/v2.6.2-suzhufang-story1558`，ahead/behind 0/0 免 rebase；提交前设 `GIT_EDITOR=true`，不碰 version.json/.env。
- 提交 HEAD=5ecf64eaa，推送成功，远端 SHA 与本地一致（5ecf64eaa）。
- 禅道回写：截图上传得 fileID=25442；openedBy=zhunan（回写 assignedTo 退回此）、经办 tiany、product=10/project=141/execution=142；事务 UPDATE zt_bug→resolved、INSERT zt_action（14 列，含内嵌图 + files=25442）、挂 zt_file 到 bug。
- 复核落库：status=resolved、resolution=fixed、resolvedBy=tiany、resolvedDate 已写、assignedTo=zhunan、action.files=25442；事务提交并关闭 session。

## 收尾
- 临时目录 `zentao-7171/` 已删并复核 CLEANED；两个后台 job 均已完成无残留；第4节未完成项清空，链路终止、不排下一跳。
- 原 hop1 交接：2026-12-02 因成本触顶（1.01M）P0 停手（hop=1/10），下一跳 session `8b6960bb-e431-409d-a35b-e98dcf1fe3ba` 于 17:50:20 投递；9 节文档 `D:\plan\苏住房G\HANDOFF-CHAIN-bug7171-input-placeholder-hop1-20261202-1749.md`。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7171",
  "source_extraction_id": "813532a0be3847cca6d037e0bf76537e",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->