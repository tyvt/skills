---
name: dist-served-bundle-forensics
description: Forensics whether the browser runs the latest dist build by aligning loaded chunk filenames with dist artifacts, scanning bundles for fix markers, and busting cache before behavioral assertions. Use when build succeeds but behavior unchanged, build-info commit-id disagrees with source commits, or nginx serves stale hashed assets.
whenToUse: Frontend already rebuilt (exit 0) yet E2E or manual checks still show old UI logic; need to prove cache vs wrong deploy vs fix never bundled; or need tail-sliced nginx access logs while the file is locked.
version: 1
---

# dist 与运行包取证

判定「浏览器实际跑的包」是否与本地 `dist` 一致，以及产物里是否含某次修复。**不**把构建成功、`dist` 目录 mtime、或 `build-info` 上的 `commit-id` 单独当作运行已更新的证据。

## Steps

1. **固定调查对象**  
   记下：项目根、`dist` 根路径、访问 URL（含 hash 路由）、目标页面路由、本次修复对应的**源码语义标记**（如新增分支 `extension`、`ensureLastColumnFlex`、特定 `localStorage` 键前缀），以及 eval 用的行为断言脚本路径（若有）。

2. **在 dist 产物中确认修复是否进包**  
   - 用窄范围列出相关 chunk：`Get-ChildItem -LiteralPath '<dist>/assets' -Filter '*.js'` 或按页面名 glob（**勿**对 git 仓库根做宽 glob）。  
   - 在**页面级 chunk**（如 `*stepHouseInfo*.js`、table mixin chunk）内检索改动特征：  
     `Select-String -Path (Join-Path '<dist>/assets' '*.js') -Pattern '<marker1>','<marker2>' -SimpleMatch -List`  
     或 `pwsh` 读文件 `-Raw` 后在 `IndexOf` 附近截取 300–700 字符展示语义片段。  
   - **判据**：命中可读的源码语义（表达式、字符串常量、CSS 类名），而非仅 mangle 后的短函数名。  
   - 记录：chunk **完整文件名**（含 content hash）、文件长度、LastWriteTime（仅作辅助）。

3. **对齐「dist 文件名」与「浏览器实际加载名」**  
   - 首选在已打开目标页的浏览器上下文中执行（`agent-browser` `--session <id>`）：  
     ```javascript
     JSON.stringify(
       performance.getEntriesByType('resource')
         .map(e => e.name)
         .filter(n => /\.(js|css)(\?|$)/.test(n))
         .map(n => n.split('/').pop().replace(/\?.*$/, ''))
     )
     ```  
   - 入口 chunk 可辅以：  
     `[...document.querySelectorAll('script[src]')].map(s => s.src.split('/').pop())`  
   - 将上述列表与步骤 2 的 `dist/assets` 文件名**逐项比对**；hash 段不同即 **版本错配**（典型：缓存或旧 tab）。  
   - 可选：对当前提供的 `index.html` 用 `Invoke-WebRequest` 取 `src="./assets/..."` 与 dist 中 `index.html` 一致，确认 **nginx/root 指向的 dist** 与正在构建的目录同一棵。

4. **破缓存后重跑同一行为断言**  
   - 在确认错配或怀疑缓存后：整页带查询参数打开或 reload，例如  
     `agent-browser open 'http://localhost:<port>/?cb=<yyyyMMddHHmmss>#/<route>'`  
     或 `location.reload(true)` 前先 `open` 根 URL。  
   - **再次**执行步骤 3，直到加载的 chunk 名与 dist 一致。  
   - 然后重跑 eval / 测量脚本（列宽、`blank`、表单回填等）；**仅在加载名对齐后**才对「修复无效」下结论。

5. **build-info 与「未提交进包」**（仅当页面含 `#build-info` 或类似注入）  
   - 读 dist 与服务端 `index.html` 中 `build-time`、`commit-id`。  
   - 在构建配置中定位 `commit-id` 来源（常见：`git rev-parse --short HEAD` 在**构建时刻**的 HEAD）。  
   - 对比：**build-time / dist mtime** 与**修复提交时间**；若构建早于提交但包内已有修复语义片段 → 工作区未提交改动已被打进包体，**commit-id 可落后于包内行为**。  
   - 结论模板：**包体含/不含修复**（以步骤 2 片段为准）+ **build-info 为何对不上**（时间线三件套）。

6. **被占用的 nginx `access.log` 尾部取证**（可选，大文件且 Sharing violation 时）  
   详见 [references/nginx-access-log-tail.md](references/nginx-access-log-tail.md)。要点：  
   - `FileStream(..., FileShare::ReadWrite)` + 从文件末尾 `Seek` 只读最后 N MB（如 60MB）。  
   - 正则筛时间窗 + `GET /assets/*.js`；与当前 `dist/assets` 文件名集合比对 **stale**（日志有、dist 无）。  
   - 按 User-Agent 区分 headless 与真实浏览器后再归因。

7. **收口**  
   输出：dist 命中证据、加载名 vs 产物名表、破缓存前后对比、最终行为断言结果；明确区分「未进包 / 未部署 / 浏览器缓存 / 测错路由（非 hash）」。

## Pitfalls

- **构建成功 ≠ 浏览器跑新包**：常见是入口或 lazy chunk 仍用旧 hash（证据：resource 列表为 `CWoTFPKP.js`，dist 为 `CeG0zzjk.js`）。  
- **勿单靠 dist mtime**：可能与源码 mtime 接近却仍加载旧 chunk。  
- **勿用 mangle 后函数名**（如 `tf`）作为唯一判据；用 `min-width`/`ensureLastColumnFlex`/业务字符串等语义片段。  
- **路由错误**：SPA 若走 `/#/path`，直连无 hash 的 path 可能一直「加载中」；应从根 hash 进入再导航。  
- **直接 `StreamReader(path)` 读正在写的 access.log** 会报 *being used by another process*；必须 `FileShare::ReadWrite` 或复制到其他路径。  
- **扫整个 git 根 glob**：易被 agent-guard 拒绝；改为具体子目录 + 扩展名。  
- **token 未就绪**：sessionStorage 登录态下过早 open 深链会假失败；先确认 token 再测目标页。

## Verification

- [ ] 在目标 dist chunk 中列出至少一处改动语义标记及所在文件名。  
- [ ] `performance.getEntriesByType('resource')`（或等价）输出的页面/入口 chunk 名与 `dist/assets` 当前文件一致。  
- [ ] 破缓存后二次取样文件名不变且与 dist 一致，且行为断言与预期一致。  
- [ ] 若走 nginx 日志：无共享冲突错误，且只读了尾部区间；stale 列表可复核。  
- [ ] 若争议 build-info：同时给出包体语义判定 + build-time / mtime / 提交时间比较说明。
