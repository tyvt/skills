# HarmonyOS 应用市场 996 报错与打包签名要点
上传 AppGallery 的 .app 报 996（未知异常导致软件包解析失败）时，优先核对包内 HAP 文件名与 pack.info 的 name 是否一致，以及打包是否保留了签名块。

## 996 常见原因
- HAP 文件名与 pack.info 中 packages[0].name 不一致（如 entry-default-signed.hap 对应 name=entry-default）会触发 996；需让 HAP 文件名与 name 完全相同。
- 华为官方说明中 996 表示未知异常导致软件包解析失败；也可能与签名/证书配置或平台侧异常相关，重试无效需提交工单联系华为技术支持。

## 打包签名要点
- 用 app_packing_tool.jar --mode app 打包时必须加 --replace-pack-info false，否则签名块被剥离、内含 HAP 独立验签失败。
- 打包后用 hap-sign-tool.jar sign-app -mode localSign 签名，并对 APP 与内含 HAP 做双层 verify-app 验签。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "harmonyos_pack_996",
  "source_extraction_id": "79a66c8286344638bef8e59ba352c751",
  "version": 1,
  "memory_type": "entities"
}
-->