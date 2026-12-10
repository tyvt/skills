---
decision_id: -V3/zhi2-web-admin-f55e48dd
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: f55e48dd51a9831a41c33a1e0c4ce5699647766c
created: 2026-11-02
dedup_key: d6b4b56bbc0c20e0
---

# fix(priceFiling): 价格备案楼幢导入改用统一 zs-import 组件(bug6049)



价格备案申请详情页「楼幢」子表的导入，原来页面内自绘 zs-dialog + el-upload，
导入成功后用 this.$alert(response.msg, '导入结果') 弹出原生 Element 提示框，
与其它模块的导入提示不统一。

改为使用全局注册的 zs-import 组件：
- 成功走 msgSuccess（统一成功提示），失败走 msgError；
- 支持 responseType=blob 的校验结果文件下载，失败可下载校验结果；
- 模板下载沿用原 importTemplate，通过 @download 事件接线。

清理随之失效的旧实现：getToken 引入、upload.open/title/isUploading/
updateSupport/headers 字段、isShowImport，以及 handleFileUploadProgress/
handleFileSuccess/submitFileForm 三个方法。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->