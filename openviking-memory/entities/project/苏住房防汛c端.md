# 苏住房防汛C端 (zhi2-mobile-query-h5-c-unlimited)
苏住房 C 端移动查询 H5 项目，本地工作目录 `D:\repository\苏住房防汛C端`，对应 GitLab 仓库 `zhi/suzhou/shiqu/suzhufang/fe/zhi2-mobile-query-h5-c-unlimited`。

## 构建与代理配置
- `vite.config.ts` 说明 H5 默认走同源 `/api`，由 dev server 或 nginx 反代到苏住房 test 网关，与 main 分支一致。
- `DEFAULT_API_PROXY_TARGET` 为 `http://unlimited.c.h5-zhishu.shimin.mobile.v2.suzhufang.shiqu.suzhou.test.zhi.com`，可被 `env.VITE_API_PROXY_TARGET` 覆盖。
- `/api` 代理设置 `changeOrigin: true`，并在 `proxyRes` 写入 `frontend-proxy` 响应头记录实际目标与请求 URL。
- 文件服务静态资源（附件预览、正文图片）额外代理前缀 `^/(?:zhi2-(?:pro|dev|test)|zs-fym|zhl2-pro)/`：后端 fileSite 形如 `/zhi2-dev/2026/w/i/4/xxx.jpg`，若只代理 `/api` 会被 SPA 的 index.html 兜底接管，返回 200 text/html 导致图裂；前缀清单需与 `utils/richText.ts` 的 `SERVER_MEDIA_PREFIXES` 一致。

## 登录与鉴权
- `src/store/user.ts` 用 Pinia `defineStore('user')`：token 从 `uni.getStorageSync('token')` 读取，`setToken` 写入 `uni.setStorageSync('token', newToken)`，空值则 `uni.removeStorageSync('token')`。
- `UserInfo` 字段含 phone、certificationState（1=实名，0=未实名）、qrCode、userName、idNum/idNumber；`setUserInfo` 写入 `uni.setStorageSync('userInfo', ...)`。
- `src/utils/index.ts` 请求拦截器用 `Authorization: Bearer ${token}`，token 取 store 或 `uni.getStorageSync('token')`。


<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "苏住房防汛C端",
  "source_extraction_id": "6de6c893821a4ef9834e51f6d77bb395",
  "version": 1,
  "memory_type": "entities"
}
-->