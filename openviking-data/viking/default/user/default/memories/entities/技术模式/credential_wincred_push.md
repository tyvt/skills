---
audit_status: valid
last_checked: 2026-11-30T05:56:00+08:00
verdict_note: 2026-11-30 全局 credential.helper 已由 manager 永久改为 wincred 并验证通过；原每次推送加 -c credential.helper=wincred 的回退手法在同机不再需要。
---
# git 凭据助手 wincred 配置
2026-11-30 起本机 C:/Users/Administrator/.gitconfig 的 credential.helper 由 manager 永久改为 wincred，推送不再需要每次加 -c credential.helper=wincred。

## 当前状态（2026-11-30 起）
- 全局 credential.helper=wincred（永久）；git 版本 2.56.0.windows.4.niugit，exec-path 仅含 git-credential-wincred.exe、无 manager。
- 原先 credential.helper=manager 指向未安装的 GCM，执行 git push origin dev 会卡住；改为 wincred 后不再卡住。
- 验证：git credential fill protocol=http host=gitlab.zhi.com 在 20s 内返回 username/password 且 rc=0，不再卡住。
- 后续同机推送无需再加 -c credential.helper=wincred，也无需补 PATH 或复制 manager.exe 别名。
- 注意：其他依赖 GCM 存储格式的工具若读不到旧凭据，可能需重新录入一次。

## 历史回退手法与凭据来源
- 在全局仍为 manager、系统缺少 credential-manager 时，当时需在不修改全局 Git 配置的情况下改用可用凭据存储完成推送，做法是用 git -c credential.helper=wincred push origin dev 单条覆盖凭据助手。
- 该回退会产生无害警告，但推送可成功完成；工作区脏文件仍未 stage、未随 push 带上。
- Windows 凭据管理器已缓存 git:http://tiany@gitlab.zhi.com（User: tiany），wincred 可直接读取该条目；全局 credential-manager 缺失仅为无害告警。

## 验证与归属
- 会话 2026-11-25：H5 项目 dev 用 wincred 成功推送 d2effe5..87d84b0 dev -> dev，仅推 dev 上已有 2 个提交（c35a626、87d84b0），未重做 #6969 代码/验证/禅道。
- 会话 2026-11-30：用 git -c credential.helper=wincred 读取 Windows 缓存的 tiany@gitlab.zhi.com 凭据，推送子模块到 origin dev_wuxi-sfb 成功（152e69b..18aa0be）；git ls-remote origin dev_wuxi-sfb 返回 18aa0be161a1184598c102316ddc72eddabfe711，与本地 HEAD 一致。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "credential_wincred_push",
  "source_extraction_id": "6a9b6def839843ebb37df1121b7e899d",
  "version": 3,
  "memory_type": "entities"
}
-->