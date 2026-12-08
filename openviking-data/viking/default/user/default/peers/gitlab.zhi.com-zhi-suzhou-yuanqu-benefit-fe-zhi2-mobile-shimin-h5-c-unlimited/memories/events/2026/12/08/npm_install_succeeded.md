# Summary
On 2026-12-08, the user reported that npm install completed successfully in 29s, adding 745 packages and leaving 440 node_modules entries. The output contained only deprecation warnings.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Backend compile running (job `bash-285501b90647493d`). In parallel, start `npm install` for the frontend.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
started background job bash-ca435305ce7149b3 ("Run npm install in background")
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Both long jobs started. Let me check their progress via the logs (narrow tail reads).
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...[ERROR]   mvn <args> -rf :zhi2-property-api
EXIT=1
=== npm result ===
npm warn deprecated npmlog@5.0.1: This package is no longer supported.
npm warn deprecated @humanwhocodes/config-array@0.11.14: Use @eslint/config-array instead
npm warn deprecated @babel/plugin-proposal-private-property-in-object@7.21.11: This proposal has been merged to the ECMAScript standard and thus this plugin is no longer maintained. Please use @babel/plugin-transform-private-property-in-object instead.
npm warn deprecated rimraf@3.0.2: Rimraf versions prior to v4 are no longer supported
npm warn deprecated glob@7.2.3: Glob versions prior to v9 are no longer supported
npm warn deprecated are-we-there-yet@2.0.0: This package is no longer supported.
npm warn deprecated @humanwhocodes/object-schema@2.0.3: Use @eslint/object-schema instead
npm warn deprecated sourcemap-codec@1.4.8: Please use @jridgewell/sourcemap-codec instead
npm warn deprecated phin@2.9.3: Package no longer supported. Contact Support at https://www.npmjs.com/support for more info.
npm warn deprecated gauge@3.0.2: This package is no longer supported.
npm warn deprecated phin@3.7.1: Package no longer supported. Contact Support at https://www.npmjs.com/support for more info.
npm warn deprecated crypto-js@4.2.0: Active development of CryptoJS has been discontinued. This library is no longer maintained.
npm warn deprecated @dcloudio/uni-ui@1.4.28: @1.4.29
npm warn deprecated eslint@8.56.0: This version is no longer supported. Please see https://eslint.org/version-support for other options.

added 745 packages in 29s

145 packages are looking for funding
  run `npm fund` for details
EXIT=0
=== node_modules count ===
440

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "npm_install_succeeded",
  "goal": "Record npm install result",
  "summary": "On 2026-12-08, the user reported that npm install completed successfully in 29s, adding 745 packages and leaving 440 node_modules entries. The output contained only deprecation warnings.",
  "ranges": "42-44,70-79",
  "source_extraction_id": "2f832c184f5a4b07b544c801292b7b83",
  "version": 1,
  "memory_type": "events"
}
-->