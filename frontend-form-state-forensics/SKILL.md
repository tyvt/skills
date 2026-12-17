---
name: frontend-form-state-forensics
description: 本技能在用户排查 Vue 表单加载值不一致、Pinia 状态残留、草稿缓存掩盖、watch immediate 清空标志，或需要临时状态复测、造数验证、Vue2 组件 state 读值与下拉联动/路由定位取证及证据清理时使用，固化浏览器内读态、整页 reload、store patch、接口回读和截图留证流程。
whenToUse: |
  当问题只在首次加载、流程切换、残留状态或编辑页回显时出现，且必须区分接口真值、组件状态、sessionStorage 草稿和测试手法造成的假阴性时加载。也用于 Vue2 + Element Plus 后台页要读下拉 option 数组、判断联动/禁用态，或要拿到真实 hash 路由时。不要用它替代 agent-browser 的通用导航、点击和截图说明，只在运行态取证与结论口径上使用。
---

# Frontend Form State Forensics

## Steps

1. 固定取证靶点，再动页面：写清目标 URL、目标 store 名或组件字段、相关 sessionStorage key、接口地址、接口真值字段、页面文案或元素断言、最终要恢复的状态。不要从页面文案反推状态；文案只作为渲染断言，状态与接口才是证据。

2. 打开页面后先记录首次状态；若首次读到空对象、旧值或 extension 等目标字段缺失，执行整页 reload 并再次读取，结论只用 reload 后的结果。

```
agent-browser open '<DETAIL_URL>'
agent-browser eval '(function(){var app=document.querySelector('#app');var p=app&&app.__vue_app__&&app.__vue_app__.config.globalProperties.$pinia;var d=p&&p.state.value.draft;return JSON.stringify({url:location.href,pinia:!!p,draft:d||null});})()'
agent-browser reload
agent-browser eval '(function(){var app=document.querySelector('#app');var p=app&&app.__vue_app__&&app.__vue_app__.config.globalProperties.$pinia;var d=p&&p.state.value.draft;return JSON.stringify({url:location.href,pinia:!!p,draft:d||null,text:document.body.innerText.slice(0,300)});})()'
```

Vue2 详情页若状态不在 Pinia，从表单组件向上找含目标 form 的实例：

```
agent-browser eval '(function(){var el=document.querySelector('.el-form');var vm=el&&el.__vue__;var n=0;while(vm&&!(vm.form&&vm.form.publicityFlag!==undefined)&&n<8){vm=vm.$parent;n++;}return vm?JSON.stringify(vm.form):'no-vm';})()'
```

3. 单独取接口真值与 DOM 当前值，做逐项比对；token 用站点实际登录态，不要用裸 Cookie fetch。凭据位置必须来自当前应用，不要硬猜键名。

```
agent-browser eval '(async()=>{const tk=JSON.parse(localStorage.getItem('identity')||'{}').token||sessionStorage.getItem('Admin-Token')||'';const h={'Content-Type':'application/json','Authorization':'Bearer '+tk,'zs-method':'get'};const r=await fetch('<DETAIL_API>',{headers:h});const j=await r.json();return JSON.stringify({status:r.status,data:j.data||j});})()'
agent-browser eval '(function(){var out=[];document.querySelectorAll('.el-form-item').forEach(function(it){var lb=it.querySelector('.el-form-item__label');var c=it.querySelector('.el-form-item__content');if(lb&&c)out.push(lb.textContent.trim()+'='+c.textContent.trim().slice(0,80));});return out.join(' | ');})()'
```

4. 怀疑草稿缓存掩盖真实加载值时，先读再清再复测。检查以路由路径为 key 的 sessionStorage 快照，读出目标字段；删除该 key 后用整页 reload 或直接打开 URL 重进，不靠 hash 直达。

```
agent-browser eval '(function(){var k='<ROUTE_DRAFT_KEY>';var raw=sessionStorage.getItem(k);return JSON.stringify({key:k,raw:raw});})()'
agent-browser eval '(function(){sessionStorage.removeItem('<ROUTE_DRAFT_KEY>');return 'cleared';})()'
agent-browser open '<DETAIL_URL>'
agent-browser eval '(function(){var app=document.querySelector('#app');var p=app&&app.__vue_app__&&app.__vue_app__.config.globalProperties.$pinia;var d=p&&p.state.value.draft;return JSON.stringify({draft:d||null,text:document.body.innerText.slice(0,300)});})()'
agent-browser screenshot --full '<EVIDENCE_DIR>/<CASE>-after-draft-clear.png'
```

结论口径：清缓存前页面值等于草稿、清缓存后页面值等于接口值，判为草稿快照掩盖；清缓存后仍与接口不一致，再查组件 watch 或初载逻辑覆盖。

5. 用 store 实例改 Pinia，不对裸 state 调 patch。先确认实例可用，再显式设置目标字段，复测后恢复原状态，并同时记录最终状态和页面渲染断言。

```
agent-browser eval '(function(){var p=document.querySelector('#app').__vue_app__.config.globalProperties.$pinia;var s=p._s.get('draft');return JSON.stringify({hasDraft:!!s,patchType:typeof (s||{}).patch,state:p.state.value.draft});})()'
agent-browser eval '(function(){var p=document.querySelector('#app').__vue_app__.config.globalProperties.$pinia;var s=p._s.get('draft');if(!s||typeof s.patch!=='function')return 'no-draft-store';window.__stateOriginal=JSON.parse(JSON.stringify(p.state.value.draft));s.patch({<TARGET_FIELD>:<TARGET_VALUE>});return JSON.stringify(p.state.value.draft);})()'
agent-browser eval '(function(){var k='<ASSERT_TEXT>';var t=document.body.innerText;var p=document.querySelector('#app').__vue_app__.config.globalProperties.$pinia;return JSON.stringify({state:p.state.value.draft,text:t.slice(0,300),assertion:t.includes(k)});})()'
agent-browser eval '(function(){var p=document.querySelector('#app').__vue_app__.config.globalProperties.$pinia;var s=p._s.get('draft');if(!s||typeof s.patch!=='function')return 'no-draft-store';if(window.__stateOriginal)s.patch(window.__stateOriginal);return JSON.stringify(p.state.value.draft);})()'
```

内存中的 patch 会在整页 reload 后丢失；只有落盘到 sessionStorage、localStorage 或接口的状态才适合用 reload 复现。纯视图分支复测可在当前文档内 patch 后走应用路由；首次挂载证据必须用整页 reload 或直接打开 URL。

6. 验证残留状态导致走错分支时，做干净基线与残留态两组对照。两组都要真实挂载：优先用实际 UI 点击路径；必须直接打开 URL 或 reload 才能证明 onLoad/onMounted 执行。仅修改 location.hash 直达目标页不会重新执行 onMounted，不能据此判定页面缺陷或接口无数据。

```
agent-browser eval '(function(){var s=document.querySelector('#app').__vue_app__.config.globalProperties.$pinia._s.get('draft');s.patch({<STATE_FIELD>:null});return 'cleared';})()'
agent-browser open '<TARGET_URL>'
agent-browser eval '(function(){var p=document.querySelector('#app').__vue_app__.config.globalProperties.$pinia;var d=p.state.value.draft;var t=document.body.innerText;return JSON.stringify({state:d,text:t.slice(0,400),assertion:t.includes('<ASSERT_TEXT>')});})()'

agent-browser eval '(function(){var s=document.querySelector('#app').__vue_app__.config.globalProperties.$pinia._s.get('draft');s.patch({<STATE_FIELD>:<RESIDUAL_VALUE>});return 'injected';})()'
agent-browser open '<TARGET_URL>'
agent-browser eval '(function(){var p=document.querySelector('#app').__vue_app__.config.globalProperties.$pinia;var d=p.state.value.draft;var t=document.body.innerText;return JSON.stringify({state:d,text:t.slice(0,400),assertion:t.includes('<ASSERT_TEXT>')});})()'
```

用接口请求计数区分页面是否真的发了请求，不要只看 fetch 钩子；很多页面的请求走 XHR。

```
agent-browser eval '(function(){window.__resBefore=performance.getEntriesByType('resource').filter(function(e){return e.name.includes('<TARGET_API_FRAGMENT>')}).length;return String(window.__resBefore);})()'
[用真实 UI 点击或 hash 导航触发目标页]
agent-browser eval '(function(){var es=performance.getEntriesByType('resource').filter(function(e){return e.name.includes('<TARGET_API_FRAGMENT>')});return JSON.stringify({before:window.__resBefore,after:es.length,last:es.slice(-5).map(function(e){return e.name})});})()'
```

如果触发方式是整页 reload，window 上的 __resBefore 会清空：把 before 记录到外部输出，reload 后只统计本次 document 的资源条目。导航前后计数不变时，说明该触发方式没有产生真实挂载请求，这组数据不得用于定级。

7. 造测试数据验证保存不被阈值 watch 覆盖时，按备份、造数、复测、清理四段做，避免污染真实记录。

   a. 先备份原记录全量字段到临时文件。

```
$path = Join-Path $env:TEMP 'orig-<ID>.json'
$script = @'
(async()=>{const tk=sessionStorage.getItem('Admin-Token')||'';const h={'Content-Type':'application/json','Authorization':'Bearer '+tk,'zs-method':'get'};const r=await fetch('<DETAIL_API>',{headers:h});const t=await r.text();return JSON.stringify({status:r.status,body:t});})()
'@
agent-browser eval $script | Set-Content $path -Encoding UTF8
```

   b. 由备份生成 payload：名称加 TEST 标记，移除主键和会触发合同额度校验的合同类字段，金额压到合法范围，POST 建单并保存响应 data 作为测试 ID。

```
$src = Get-Content $path -Raw -Encoding UTF8 | ConvertFrom-Json
$payload = $src.data
$payload.<NAME_FIELD> = 'TEST-' + $payload.<NAME_FIELD>
$payload.<AMOUNT_FIELD> = <SAFE_AMOUNT>
@('<PRIMARY_KEY_FIELD>','<CONTRACT_FIELD_1>','<CONTRACT_FIELD_2>') | ForEach-Object { $payload.PSObject.Properties.Remove($_) }
$body = $payload | ConvertTo-Json -Depth 20 -Compress
$script = @'
(async()=>{const tk=sessionStorage.getItem('Admin-Token')||'';const body=BODY_JSON_PLACEHOLDER;const r=await fetch('<CREATE_API>',{method:'POST',headers:{'Content-Type':'application/json','Authorization':'Bearer '+tk,'zs-method':'post'},body:body});window.__add=r.status+'|'+await r.text();return window.__add;})()
'@
$script = $script -replace 'BODY_JSON_PLACEHOLDER',$body
agent-browser eval $script
agent-browser eval '(function(){var s=String(window.__add||'');var i=s.indexOf('|');var j=i>=0?s.slice(i+1):s;try{var o=JSON.parse(j);return String(o.data||'');}catch(e){return s;}})()'
```

   c. 清掉测试 ID 的路由草稿后进入编辑页，通过真实控件把标志改为否并保存；若必须脚本改输入值，用原生 setter 加 input 事件，不要直接赋 value。

```
agent-browser eval '(function(){sessionStorage.removeItem('<TEST_ROUTE_DRAFT_KEY>');return 'cleared';})()'
agent-browser open '<TEST_DETAIL_URL>'
agent-browser eval '(function(){var input=<TARGET_INPUT>;var setter=Object.getOwnPropertyDescriptor(HTMLInputElement.prototype,'value').set;setter.call(input,'0');input.dispatchEvent(new Event('input',{bubbles:true}));return 'set';})()'
agent-browser eval '(function(){var b=[].slice.call(document.querySelectorAll('button')).find(function(x){return x.offsetParent!==null&&x.textContent.includes('保存');});if(!b)return 'no-btn';b.click();return 'clicked-save';})()'
```

   d. 保存后必须接口回读标志字段，不只看页面提示或 DOM。

```
agent-browser eval '(async()=>{const tk=sessionStorage.getItem('Admin-Token')||'';const h={'Content-Type':'application/json','Authorization':'Bearer '+tk,'zs-method':'get'};const r=await fetch('<TEST_DETAIL_API>',{headers:h});const j=await r.json();return JSON.stringify({status:r.status,flags:<FLAG_ASSERTIONS>,data:j.data});})()'
agent-browser screenshot --full '<EVIDENCE_DIR>/<CASE>-test-record-saved.png'
```

   e. 清理走列表行内删除并确认；不要依赖页内 fetch DELETE，证据中应用网关可能拒绝该 HTTP 方法。删除后用列表和接口双重复核。

```
agent-browser open '<LIST_URL>'
agent-browser eval '(function(){var rows=[].slice.call(document.querySelectorAll('.el-table__body tr,tbody tr'));var r=rows.find(function(x){return x.textContent.includes('TEST-')});if(!r)return 'nf';var b=[].slice.call(r.querySelectorAll('button,.el-button,a')).find(function(x){return x.offsetParent!==null&&x.textContent.includes('删除');});if(!b)return 'no-del';b.click();return 'clicked-del';})()'
agent-browser eval '(function(){var b=[].slice.call(document.querySelectorAll('.el-message-box__btns button')).find(function(x){return x.offsetParent!==null&&x.textContent.trim()==='确定';});if(!b)return 'nf';b.click();return 'confirmed';})()'
agent-browser eval '(function(){var n=[].slice.call(document.querySelectorAll('.el-table__body tr,tbody tr')).filter(function(x){return x.textContent.includes('TEST-')}).length;return JSON.stringify({testRows:n});})()'
agent-browser eval '(async()=>{const tk=sessionStorage.getItem('Admin-Token')||'';const h={'Content-Type':'application/json','Authorization':'Bearer '+tk,'zs-method':'get'};const r=await fetch('<TEST_DETAIL_API>',{headers:h});const j=await r.json();return JSON.stringify({status:r.status,hasData:!!(j.data&&Object.keys(j.data).some(function(k){return j.data[k]!==null})),data:j.data});})()'
```

8. 遇到 Vue2 金额阈值 watch 的 immediate 清空问题时，判定与改法固定如下。

   a. 判定：watch 配置 immediate:true 会在初载立刻执行 else 分支，oldVal 为 undefined；老记录金额低于阈值但库中已存公示=是时，会被静默改成否，用户一保存就永久丢数据。

   b. 改法：handler 接 (val, oldVal)，只在 oldVal 大于等于 decisionAmount 且 val 降到阈值以下时回滚标志；oldVal 缺失或原本低于阈值时不回滚。

```
watch: {
  'form.thisApplyAmount': {
    immediate: true,
    handler(val, oldVal) {
      const next = Number(val)
      const prev = Number(oldVal)
      const dec = Number(this.form.decisionAmount)
      if (!Number.isFinite(next) || !Number.isFinite(dec)) return
      if (prev >= dec && next < dec) {
        this.form.publicityFlag = '0'
        this.form.<VOTE_FLAG_FIELD> = '0'
      }
    }
  }
}
```

   c. 两个入口的 detail.vue 要做对称修改，并用低于阈值的已存公示=是记录、真实降阈值改动、手动改否后保存三组场景复验。

9. Vue2 + Element Plus 后台页要读组件 state 或定位 hash 路由时，走页面内实例，不解析 dist bundle 文本，也不数 DOM 下拉项。所有脚本先落盘再执行，避免 pwsh 内联引号/正则转义失败。

   a. 路由发现：从 `#app.__vue__` 向上找到含 `$router` 的实例，用 `$router.getRoutes()` 按 `filePath` 或 path 关键字过滤，拿到真实 hash 路由与页面文件路径。

```
$s='<SESSION>'
$js = @'
(function(){
  var el=document.querySelector('#app');
  var vm=el&&el.__vue__;
  while(vm&&!vm.$router) vm=vm.$parent;
  if(!vm) return 'no router';
  return JSON.stringify(vm.$router.getRoutes().filter(function(r){
    var fp=(r.meta&&r.meta.filePath)||'';
    return (r.path||'').indexOf('<ROUTE_KEYWORD>')>=0 || fp.indexOf('<FILE_PATH_FRAGMENT>')>=0;
  }).map(function(r){
    return {path:r.path,fp:(r.meta&&r.meta.filePath)||'',title:(r.meta&&r.meta.title)||''};
  }));
})()
'@
agent-browser --session $s eval $js
```

   b. 组件 state 读值：把查找脚本落盘为 .js，按 `$options.name` 递归 `$children` 定位目标组件，读其 option 数组、字段当前值和全量候选长度。

```
$code = Get-Content (Join-Path $env:TEMP '<CASE>-vue-state.js') -Raw
agent-browser --session $s eval $code
```

脚本文件内容模板：

```
(function(){
  function find(c){
    if(!c) return null;
    if(c.$options&&c.$options.name==='<COMPONENT_NAME>') return c;
    var ch=c.$children||[];
    for(var i=0;i<ch.length;i++){
      var f=find(ch[i]);
      if(f) return f;
    }
    return null;
  }
  var el=document.querySelector('#app');
  var vm=find(el&&el.__vue__);
  if(!vm) return 'no-component';
  var opts=vm.<OPTION_ARRAY_FIELD>||[];
  return JSON.stringify({
    form:vm.<FORM_VALUE_FIELD>,
    optCount:opts.length,
    optLabels:opts.map(function(o){return (o&&(o.label||o.name))||String(o);}),
    fullLen:(vm.<FULL_OPTION_ARRAY_FIELD>||[]).length
  });
})()
```

   c. 判读口径：`optCount` 等于 `fullLen` 说明未联动或未过滤；`optCount` 小于 `fullLen` 说明联动生效；`optCount=0` 且快照里该字段是 disabled，说明字段被禁用或数据未加载，不能当成「选项全被过滤掉」。读到 0 时先确认接口数据已回填（必要时等待后重读）再定级。这类「禁用/未加载」与「已过滤」的区分只有组件 state 能给，DOM 快照给不了。

## Pitfalls

- 直接 open 后第一次 eval 读到未初始化或旧状态是常见假象；必须先记录首次值，再整页 reload，结论只取 reload 后状态。
- 裸 state 对象没有 patch：`pinia.state.value.draft.patch` 会报 not a function；使用 `pinia._s.get('draft').patch`。`Object.keys(pinia._s)` 可能为空，也不能据此否定 store 存在。
- 内存 patch 只存活于当前 document；整页 reload 会丢失未持久化状态。需要首次挂载证据时，改用持久化状态或直接走真实初始化流程。
- 仅修改 location.hash 直达目标页不能证明 onMounted 执行；请求计数不增长时，所谓空态或无配置可能是测试手法造成的假阴性。
- fetch 钩子抓不到请求不代表页面没发请求，页面可能走 XHR；用 performance resource 条目做计数证据，必要时再挂 XMLHttpRequest 记录细节。
- 不要只靠页面文案推断 Pinia 状态，也不要只靠页面提示断言保存成功；必须同时记录状态、DOM 断言和接口回读。
- 直接给 input.value 赋值不会触发 Vue 联动；用原生 setter 加 input 事件，或走真实控件点击。
- 造数时复制原记录会触发合同额度校验；先移除主键和合同类字段，并压低金额，输出带 TEST 标记。
- 页内 fetch DELETE 可能被应用网关拒绝；优先走列表行内删除与确认框，再双重复核列表和接口。
- 截图必须是目标全页，不能是弹窗或局部；关键结论至少保留清草稿前后、保存后回读、删除后复核的截图或等价证据。
- immediate watch 修复不要写成只要当前金额低于阈值就清空；那是初载丢数据的根因。
- 下拉联动不要用 `.el-select-dropdown:not(.is-hidden)` 之类选择器计数：`:not(...)` 内带样式属性或空格的写法直接触发 querySelectorAll SyntaxError，且点开下拉时页面可能同时存在多个 popper，计数读到的是全量项（例如 7 项）而非目标字段的可选项；改读组件 state 的 option 数组并与全量长度比对。
- pwsh 内联命令里带引号的 JSON / `Authorization` 头（如 `Accept='application/json'`）会触发 ParserError；把探针写成 .mjs 文件再 `node <file>` 执行。
- pwsh 内联正则含 `\'` 这类转义会报 Missing ')'；不要在 pwsh 里解析 dist bundle 文本找路由，改用页面内 `$router.getRoutes()`。
- agent-browser eval 内联表达式含 `&&`、多层引号或复杂条件会报 SyntaxError；脚本落盘 .js 后用 `Get-Content -Raw` 再 eval。
- Vue2 页面没有 Pinia 时，从 `#app.__vue__` 递归 `$children` 按 `$options.name` 定位目标组件；只从 `.el-form` 向上找在多层嵌套下容易找错或找不到。

## Verification

- 首次状态和 reload 后状态都有记录；若首次为空或旧值，结论明确采用 reload 后结果。
- 页面值、Pinia 状态、接口原值三方逐项比对，差异有解释：草稿快照、真实初载逻辑或 watch 覆盖。
- Pinia patch 从 store 实例调用；临时状态复测记录了设置前状态、设置值、最终状态、渲染断言，并已恢复。
- 干净基线与残留态对照都来自真实挂载；location.hash 直达产生的空态未被当作缺陷证据。
- 目标接口的资源计数或等价证据能说明页面是否真的发起请求；fetch 钩子空日志未被误判。
- 测试数据有 TEST 标记，造数前备份存在，保存后接口回读标志字段通过，删除经列表确认且列表与接口均显示不存在。
- watch immediate 场景能说明初载会被清空，修复只在 oldVal 大于等于 decisionAmount 的真实降阈值时回滚，两个 detail.vue 入口已对称检查。
- Vue2 后台页的联动结论基于组件 state 的 option 数组与全量长度比对（optCount vs fullLen），DOM 下拉计数未被当作联动证据；optCount=0 已结合字段禁用态与数据加载状态解释。
- 目标 hash 路由来自页面内 `$router.getRoutes()` 按 filePath/path 过滤，未用 dist bundle 文本 grep 推断。
- 关键截图为全页且对应正确场景；没有用弹窗截图、局部文本或工具提示替代状态与接口证据。
