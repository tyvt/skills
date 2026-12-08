# Summary
On 2026-12-07, the user chose to change the suxiaofu HarmonyOS app's bundleName from com.szzfcjj.suxiaofu to com.zhishu.suxiaofu so it matches the release provisioning profile required for production signing.
# 2026-12-07 (Monday) ChatLog:
**assistant**: 已核对根目录材料。这是一套 HarmonyOS 生产签名材料，清单如下：

**生产包必需材料 / 现状**
| 材料 | 文件 | 状态 |
|---|---|---|
| 发布证书 .cer | `苏小服发布证书.cer` | ✓ 企业 Release 证书，华为 CA 签发，有效至 2029-12-07 |
| 发布 Profile .p7b | `苏小服Release.p7b` | ✓ type=release / app_gallery，有效至 2029-12-07 |
| 密钥库 .p12 | `suxiaofu.p12` | ✓ 密码 `{{ov_privacy:default:viking://~/privacy/credential/deploy_env-suzhufang-c-local#/values/password}}` 已验证，别名 `suxiaofu` |
| CSR | `suxiaofu.csr` | ✓ |
| 签名配置 signingConfigs | `build-profile.json5` | ✗ 当前是空数组，product 却引用了不存在的 `default` 配置 |
| 已有产物 | `suxiaofu-signed.hap` | 11-27 旧包，releaseType=Beta1，非本次材料签出 |

**两个必须先定的问题**：

1. **包名冲突（阻断项）**：Profile 的 `bundle-name` 是 `com.zhishu.suxiaofu`，而 `AppScope/app.json5` 写的是 `com.szzfcjj.suxiaofu`。两者不一致，用这套 Profile 签生产包必然失败，必须二选一。
2. **交付产物**：AppGallery 上架要 `.app`（APP Pack），单 HAP 只能直接安装/测试。需要确认你要哪种。

定了我再出实施计划并补齐签名配置。
**user**: {"answers":[{"id":"bundlename","selected":["改用 com.zhishu.suxiaofu"]},{"id":"artifact","selected":["上架用 .app（APP Pack）"]}]}

<!-- MEMORY_FIELDS
{
  "event_name": "bundlename_change",
  "goal": "select final bundle name",
  "summary": "On 2026-12-07, the user chose to change the suxiaofu HarmonyOS app's bundleName from com.szzfcjj.suxiaofu to com.zhishu.suxiaofu so it matches the release provisioning profile required for production signing.",
  "ranges": "43-44",
  "source_extraction_id": "a2199ccd13784640921637d0c924a6df",
  "version": 1,
  "memory_type": "events"
}
-->