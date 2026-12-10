# Suxiaofu（实体记录）
HarmonyOS stageMode app at `D:\repository\suxiaofu` prepared for AppGallery release with Huawei production signing.

## Project Facts
- Local directory `D:\repository\suxiaofu`; not a git repository; stageMode; vendor `szzfcjj`; debug false; root `oh-package.json5` declares modelVersion `5.0.0`, name `suxiaofu-harmony`, version `1.0.0`, description "苏小服 WebView 应用", and empty dependencies/devDependencies.
- BundleName changed on 2026-12-07 from `com.szzfcjj.suxiaofu` to `com.zhishu.suxiaofu` to match the release provisioning profile; app version 1.0.0 (version code 1000000), EntryAbility, device types phone/tablet/2in1, runtimeOS HarmonyOS.
- `entry/src/main/module.json5` declares INTERNET, APPROXIMATELY_LOCATION, LOCATION, WRITE_IMAGEVIDEO (line 42), and READ_IMAGEVIDEO (line 47); `EntryAbility.ets:15-16` requests WRITE_IMAGEVIDEO and READ_IMAGEVIDEO.
- Current `pack.info` lists API compatible/target 26 and releaseType Beta1 (2026-12-07); root contains `suxiaofu-unsigned.hap`, and older `suxiaofu-signed.hap` dated 2026-11-27 was not from current signing materials.
- Backend endpoint `https://szfmh.szzfcjj.cn:8999` in `entry/src/main/ets/pages/Index.ets:9` is hardcoded and must remain unchanged.

## Signing Materials
- `苏小服发布证书.cer`: Huawei CBG enterprise Release certificate chain valid 2026-12-07 to 2029-12-07.
- `苏小服Release.p7b`: release/app_gallery provisioning profile for `com.zhishu.suxiaofu`, developer-id `890086000300304461`, valid until 2029-12-07.
- `suxiaofu.p12`: keystore alias `suxiaofu`, SHA256withECDSA, 256-bit EC secp256r1; password kept in vault and only for hap-sign-tool CLI.
- `suxiaofu.csr`: CSR with 256-bit EC secp256r1 public key and SHA256withECDSA signature.
- Release signing uses certpath `苏小服发布证书.cer`, keyAlias `suxiaofu`, profile `苏小服Release.p7b`, storeFile `suxiaofu.p12`, signAlg SHA256withECDSA.

## Build Configuration
- DevEco Studio is `D:/DevEco Studio`, SDK `D:/DevEco Studio/sdk`, node v24.14.1; hvigor CLI is `D:/DevEco Studio/tools/hvigor/bin/hvigorw`, also run as `node /d/DevEco Studio/tools/hvigor/bin/hvigorw.js`; no project wrapper.
- Required environment variables are `DEVECO_SDK_HOME="D:/DevEco Studio/sdk"`, `JAVA_HOME="D:/sdk/apps/temurin8-jdk/current"`, and PATH including `/d/DevEco Studio/tools/node` and `/d/sdk/apps/temurin8-jdk/current/bin`; strict mode enables `caseSensitiveCheck` and `useNormalizedOHMUrl`; product default uses `compatibleSdkVersion 26.0.0` and `targetSdkVersion 26.0.0`.
- Application code uses ArkTS; the entry module builds into a HAP (Harmony Application Package); current `build-profile.json5` has `signingConfigs=[]` and product signingConfig removed; plaintext password in build configs causes hvigor `00303116`.
- On 2026-12-07, deploying HAP `com.zhishu.suxiaofu` to a device failed with code `9568320` "no signature file" because the product lacked signingConfig `default` after removal for release packaging, generating an unsigned HAP; DevEco automatic signing keeps `app.signingConfigs=[]` as normal, with material from `.sign/sign-config.json5` referenced by product name.
- The 11:48 backup at `C:/Users/ADMINI~1/AppData/Local/Temp/suxiaofu-build-backup/build-profile.json5` had signingConfig `default` and worked for device debug; a 2026-12-07 correction planned restoring signingConfig `default` in product `build-profile.json5`, and plan `D:/plan/suxiaofu/session-signing-fix-20261207.md` was rejected once for not handling `app.signingConfigs` and then resubmitted; `entry/obfuscation-rules.txt` was created, old release config in `.sign/sign-config.json5` was deleted, a new debug config was regenerated on 2026-12-07 14:02 (cert `6Vx...=`, keyAlias `debugKey`, SHA256withECDSA), and backups in `/tmp/suxiaofu-build-backup/` and `signed-out/` must remain until `.app` delivery.

## Build Artifacts and Status
- Unsigned HAP at `D:\repository\suxiaofu\entry\build\default\outputs\default\entry-default-unsigned.hap`; release assembleHap succeeded; signed HAP at `D:\repository\suxiaofu\signed-out\entry-default-signed.hap` passed verify-app with Huawei enterprise Release chain valid until 2029-12-07.
- `pack.info` at `D:\repository\suxiaofu\entry\build\default\outputs\default\pack.info` lists bundleName `com.zhishu.suxiaofu`, version 1.0.0 (1000000), module entry-default, while `pkgContextInfo.json` has empty bundleName/moduleName/version fields; final `pack.info` at `C:\Users\Administrator\AppData\Local\Temp\final-packinfo\pack.info` confirms bundleName `com.zhishu.suxiaofu`, version 1.0.0 (code 1000000), deviceType phone/tablet/2in1, module entry-default, mainAbility EntryAbility, apiVersion compatible/target 26, releaseType Beta1.
- Tool jars are at `D:/DevEco Studio/sdk/default/openharmony/toolchains/lib/{hap-sign-tool.jar,app_packing_tool.jar,app_unpacking_tool.jar}`; `packing-tool-options.js` references `--mode`, `--hap-path`, `--pack-info-path`, `--pkg-context-path`, and `--out-path`.
- Release target is `.app` (APP Pack) for AppGallery upload; on 2026-12-07 sign-app, verify-app, inner HAP verification, and final `.app` verification all succeeded with SHA-256 digest verify true, so pack and verification were complete; final APP pack is `D:\repository\suxiaofu\signed-out\suxiaofu-release-final.app` (29018 bytes), with `D:\repository\suxiaofu\signed-out\suxiaofu-release-signed.app` (23985 bytes) and `D:\repository\suxiaofu\suxiaofu-release.app` (9136 bytes); `signed-out` also contains `entry-default-signed.hap` (54135 bytes), `outCertChain.cer` (3283 bytes), and `outProfile.p7b` (4152 bytes).
- Verified signing chain on 2026-12-07: leaf serial `9fd52e871dfc3def29b03ce44ee` valid 2026-12-07 11:28:32 to 2029-12-07 11:28:32 (SHA384withECDSA, 256-bit EC), under CA Huawei CBG Developer Relations CA G2 (serial `5e6b835db5a9381f`, valid 2020-07-09 to 2030-07-07, SHA384withECDSA, 384-bit EC) from Huawei CBG Root CA G2; cleanup after packing failed on 2026-12-07 with "ls.exe: Not a directory" (exit code 1), and prior side effects may remain.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "suxiaofu",
  "source_extraction_id": "95ee1f113a8848c39a5818a8b9d2e0e7",
  "version": 6,
  "memory_type": "entities"
}
-->