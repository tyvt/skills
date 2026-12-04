# Summary
On 2026-12-02, after the restoreWeixinWx bridge fix (49f5a36, tag 202612020841) made the bridge work, the real-device Lutong host still showed '保存失败'. The user supplied api/estate/AppDecision/getShareFilesByApp where fileThumbnailSite was the relative /statics/2025/05/09/0cece5e6-98c6-41f8-ac46-dc3d91a279af.pdf, and confirmed the production PDF https://kwt.ksjzaq.com/statics/2025/05/09/0cece5e6-98c6-41f8-ac46-dc3d91a279af.pdf returned HTTP 200 without auth. The team concluded the real-device host misassembled relative paths (PC relative downloads had worked) and released commit 4866110 / tag 202612021002 adding absolutizeDownloadUrlForHost to convert /statics/... to the absolute https://kwt.ksjzaq.com/statics/... URL inside downloadFile's data, with vConsole logging [downloadFile] {in, out, type}. Deployment and real-device verification were requested; if '保存失败' persists, the Lulutong host action's wx.downloadFile/saveFile must be investigated.
# 2026-12-02 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-kunshan-wuguan-fe-zhi1-mobile-shimin-h5-zhishu-c-unlimited]**: [响应] api/estate/AppDecision/getShareFilesByApp {"msg":"操作成功","code":200,"data":[{"configAppendix":{"uploadState":null,"fileMinSize":0,"deptName":null,"fileAutoUpdate":"0","mffileBS":null,"configAppendixCode":null,"declareType":null,"remark":null,"createUserName":null,"recordUserName":null,"theState":"0","filePermission":"2","updateBy":null,"fileMaxSize":10000000000,"fileVisibleAuthorizeName":null,"beginTime":null,"fileVisibleAuthorize":null,"approveState":null,"configName":"相关附件","isRequired":"0","configAppendixId":1397,"fileDirId":null,"bizState":null,"updateUserName":null,"deptId":null,"fileDirName":null,"updateUser":"KSXM","externalId":null,"fileSource":"1","updateTime":"2025-04-27 10:40:39","dataIds":null,"sort":1,"params":{},"busLevel":null,"keyWord":null,"createBy":null,"recordUser":null,"recordTime":null,"busCode":"080402","fileTemplate":null,"createTime":"2025-01-10 14:33:21","versions":null,"fileMaxAmount":10,"createUser":"KSXM","endTime":null,"searchValue":null,"fileType":"0,3","busCodeList":null},"busCode":null,"fileDirVersionId":null,"versionNo":null,"menuName":null,"tServerFiles":[{"configName":null,"tenementId":null,"fileName":"赛格（含住宅、办公楼、商业）.pdf","configAppendixId":1397,"numbers":"1294","deptId":null,"fileThumbnailSite":"/statics/2025/05/09/0cece5e6-98c6-41f8-ac46-dc3d91a279af.pdf","updateUser":null,"remark":null,"numbersList":null,"updateTime":null,"fileSite":null,"classification":null,"attachmentClassify":null,"aggregate":false,"busCode":null,"fileSize":null,"createTime":"2025-05-09 13:16:18","createUser":"6002198","attachmentId":59778,"fileType":"pdf"}]}]}

https://kwt.ksjzaq.com/statics/2025/05/09/0cece5e6-98c6-41f8-ac46-dc3d91a279af.pdf
生产PDF地址是这个
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-kunshan-wuguan-fe-zhi1-mobile-shimin-h5-zhishu-c-unlimited]**: ...PC 相对路径曾能下，真机宿主更吃 **绝对 statics**。

**已改并发版**（`4866110`，tag **`202612021002`**）

- `absolutizeDownloadUrlForHost`：`/statics/...` → `https://kwt.ksjzaq.com/statics/...` 再塞进 `downloadFile` 的 `data`
- vConsole 会打：`[downloadFile] { in, out, type }`，`out` 应等于你发的生产地址

请部署 **`202612021002`** 后真机再点 **赛格…pdf**。
若仍「保存失败」，把 vConsole 里 `out` 整段贴出来；若 URL 已对，就要鹿路通查 `action=downloadFile` 里 `wx.downloadFile`/`saveFile` 的失败原因（跟 H5 无关了）。

<!-- MEMORY_FIELDS
{
  "event_name": "download_url_absolutization",
  "goal": "Fix host download URL",
  "summary": "On 2026-12-02, after the restoreWeixinWx bridge fix (49f5a36, tag 202612020841) made the bridge work, the real-device Lutong host still showed '保存失败'. The user supplied api/estate/AppDecision/getShareFilesByApp where fileThumbnailSite was the relative /statics/2025/05/09/0cece5e6-98c6-41f8-ac46-dc3d91a279af.pdf, and confirmed the production PDF https://kwt.ksjzaq.com/statics/2025/05/09/0cece5e6-98c6-41f8-ac46-dc3d91a279af.pdf returned HTTP 200 without auth. The team concluded the real-device host misassembled relative paths (PC relative downloads had worked) and released commit 4866110 / tag 202612021002 adding absolutizeDownloadUrlForHost to convert /statics/... to the absolute https://kwt.ksjzaq.com/statics/... URL inside downloadFile's data, with vConsole logging [downloadFile] {in, out, type}. Deployment and real-device verification were requested; if '保存失败' persists, the Lulutong host action's wx.downloadFile/saveFile must be investigated.",
  "ranges": "23-25,36-38",
  "source_extraction_id": "1c718712d9104aa48e17bc8a7214a487",
  "version": 1,
  "memory_type": "events"
}
-->