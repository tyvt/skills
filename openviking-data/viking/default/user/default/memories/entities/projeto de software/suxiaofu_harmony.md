# 苏小服 HarmonyOS
Projeto HarmonyOS do aplicativo WebView 苏小服, localizado em D:\repository\suxiaofu.

## Identificação
- Nome do pacote oh-package: suxiaofu-harmony; descrição: "苏小服 WebView 应用".
- bundleName: com.szzfcjj.suxiaofu; vendor: szzfcjj.
- Versão: 1.0.0; versionCode: 1000000; debug: false.
- minAPIVersion: 12; targetAPIVersion: 26; apiReleaseType: Release1.
- compatibleSdkVersion e targetSdkVersion: 26.0.0; runtimeOS: HarmonyOS.

## Configuração de build
- O build-profile.json5 tem signingConfigs vazio, mas o produto default referencia signingConfig "default".
- buildModeSet inclui debug e release; o módulo entry usa o target default aplicado ao produto default.
- local.properties define sdk.dir=D:/DevEco Studio/sdk e nodejs.dir=D:/DevEco Studio/tools/node.
- A senha de assinatura foi fornecida por referência privada e não deve ser registrada em memória.

## Materiais de assinatura
- Na raiz havia suxiaofu-signed.hap, suxiaofu-unsigned.hap, suxiaofu.csr, suxiaofu.p12, 苏小服Release.p7b e 苏小服发布证书.cer.
- O keystore PKCS12 suxiaofu.p12 tem alias suxiaofu e entrada PrivateKeyEntry; a senha fornecida funcionou.
- O certificado do alias é CN=suxiaofu, válido de 2026-12-07 a 2051-12-01, EC secp256r1 e SHA256withECDSA.
- 苏小服发布证书.cer mostrou CN=Huawei CBG Root CA G2, CA:true, EC secp384r1, válido de 2020-03-16 a 2049-03-16.
- keytool e Java estavam disponíveis; openssl não estava no PATH.


<!-- MEMORY_FIELDS
{
  "category": "projeto de software",
  "name": "suxiaofu_harmony",
  "source_extraction_id": "c68f6b0476d340cd83fd620054083222",
  "version": 1,
  "memory_type": "entities"
}
-->