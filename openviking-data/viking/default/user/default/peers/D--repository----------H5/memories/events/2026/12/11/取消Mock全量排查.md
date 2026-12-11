# Summary
2026-12-11，用户要求取消 Mock 状态、所有页面都对接真实接口；对 src 全量检索 mock/MOCK/useMock/VITE_*MOCK/假数据 得到 0 命中，确认 request.js 经 VITE_BASE_API 调用 uni.request、leaseContract.js 各 API 均走 /leaseContract/c 真实路径，项目无 Mock 层需移除。
# 2026-12-11 (Friday) ChatLog:
**user [peer=D--repository----------H5]**: 取消Mock状态，所有页面都对接真实接口
...
**user [peer=D--repository----------H5]**: src\api\leaseContract.js
src\api\request.js
...
**user [peer=D--repository----------H5]**: <path>D:\repository\苏州市区租赁一件事H5\src\api\request.js</path>
<type>file</type>
<content>
1: /**
2:  * 统一请求封装(Story1546 C端 H5)
3:  * 后端返回 JsonResult<T>: { code, msg, data };code=200 视为成功。
4:  * 基址走环境变量 VITE_BASE_API,联调时按部署面板配置注入。
5:  */
6: const BASE_URL = import.meta.env.VITE_BASE_API || ''
7:
8: export function request(options) {
9:   const { url, method = 'POST', data, header = {} } = options
10:   // Spring @RequestBody 需要合法 JSON；uni H5 在 data 缺省时易发空体 → 1104
11:   const body = method === 'GET' ? data : (data ?? {})
12:   return new Promise((resolve, reject) => {
13:     uni.request({
14:       url: BASE_URL + url,
15:       method,
16:       data: body,
17:       header: { 'Content-Type': 'application/json', ...header },
18:       success: (res) => {
19:         const body = res.data || {}
20:         if (res.statusCode === 200 && (body.code === 200 || body.code === undefined)) {
21:           resolve(body.data !== undefined ? body.data : body)
22:         } else {
23:           uni.showToast({ icon: 'none', title: body.msg || '请求失败' })
24:           reject(body)
25:         }
26:       },
27:       fail: (err) => {
28:         uni.showToast({ icon: 'none', title: '网络异常' })
29:         reject(err)
30:       }
31:     })
32:   })
33: }

(End of file - total 33 lines)
</content>
**user [peer=D--repository----------H5]**: <path>D:\repository\苏州市区租赁一件事H5\src\api\leaseContract.js</path>
<type>file</type>
<content>
1: /**
2:  * C端租赁备案接口(Story1546 3.1–3.11)
3:  * 路径前缀 /leaseContract/c,数据按登录态隔离,前端不传 userId。
4:  */
5: import { request } from './request'
6:
7: const P = '/leaseContract/c'
8:
9: export const loginByTicket = (data) => request({ url: `${P}/user/loginByTicket`, data })
10: export const propertyRightVerification = (data) => request({ url: `${P}/propertyRightVerification`, data })
11: export const verificationInfo = (data) => request({ url: `${P}/verificationInfo`, data })
12: export const save = (data) => request({ url: `${P}/save`, data })
13: export const detail = (data) => request({ url: `${P}/detail`, data })
14: export const mine = (data) => request({ url: `${P}/mine`, data })
15: export const submit = (data) => request({ url: `${P}/submit`, data })
16: export const certificate = (data) => request({ url: `${P}/certificate`, data })
17: export const extensionSave = (data) => request({ url: `${P}/extensionSave`, data })
18:
19: export const lessee = {
20:   list: (data) => request({ url: `${P}/lessee/list`, data }),
21:   add: (data) => request({ url: `${P}/lessee/add`, data }),
22:   update: (data) => request({ url: `${P}/lessee/update`, data }),
23:   delete: (data) => request({ url: `${P}/lessee/delete`, data })
24: }
25: export const lessor = {
26:   list: (data) => request({ url: `${P}/lessor/list`, data }),
27:   add: (data) => request({ url: `${P}/lessor/add`, data }),
28:   update: (data) => request({ url: `${P}/lessor/update`, data }),
29:   delete: (data) => request({ url: `${P}/lessor/delete`, data })
30: }
31: export const coOwner = {
32:   save: (data) => request({ url: `${P}/coOwner/save`, data }),
33:   list: (data) => request({ url: `${P}/coOwner/list`, data })
34: }

(End of file - total 34 lines)
</content>
...
**user [peer=D--repository----------H5]**: <path>D:\repository\苏州市区租赁一件事H5\.env</path>
<type>file</type>
<content>
1: # Story1546：8202 同源，nginx /leaseContract/ → 9213；本地 dev 可临时写 http://127.0.0.1:9213
2: VITE_BASE_API=

(End of file - total 2 lines)
</content>
**user [peer=D--repository----------H5]**: <path>D:\repository\苏州市区租赁一件事H5\vite.config.js</path>
<type>file</type>
<content>
1: import { defineConfig } from 'vite'
2: import uni from '@dcloudio/vite-plugin-uni'
3: import tailwindcss from 'tailwindcss'
4: import autoprefixer from 'autoprefixer'
5:
6: export default defineConfig({
7:   plugins: [uni()],
8:   css: {
9:     postcss: {
10:       plugins: [
11:         tailwindcss(),
12:         autoprefixer(),
13:       ],
14:     },
15:   },
16: })

(End of file - total 16 lines)
</content>

<!-- MEMORY_FIELDS
{
  "event_name": "取消Mock全量排查",
  "goal": "取消Mock接真实接口",
  "summary": "2026-12-11，用户要求取消 Mock 状态、所有页面都对接真实接口；对 src 全量检索 mock/MOCK/useMock/VITE_*MOCK/假数据 得到 0 命中，确认 request.js 经 VITE_BASE_API 调用 uni.request、leaseContract.js 各 API 均走 /leaseContract/c 真实路径，项目无 Mock 层需移除。",
  "ranges": "0,52,58-81,111-115",
  "source_extraction_id": "bba4cc5dd3e6413abb4cb59a0eb595f7",
  "version": 1,
  "memory_type": "events"
}
-->