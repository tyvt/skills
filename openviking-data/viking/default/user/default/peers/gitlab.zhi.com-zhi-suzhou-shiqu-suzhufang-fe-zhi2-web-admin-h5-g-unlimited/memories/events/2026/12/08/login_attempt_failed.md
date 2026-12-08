# Summary
On 2026-12-08, the zhi2-web-admin verification login at http://localhost:8299/#/login used captcha 21; after the covered login button was clicked through native DOM, the token remained null and a backend interface connection error dialog appeared.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: 21
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: 验证码识别结果 `21`。填入并登录。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
✓ Done
✗ Element '@e68' is covered by <span inside div#app> at its click point, so the input would land on that element instead. Dismiss or interact with the covering element first (it is often a dialog, banner, or sticky header)....
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: 按已知坑：按钮被覆盖层拦截，用原生 DOM `.click()`。
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
"CLICKED"
--- after login ---
http://localhost:8299/#/login
"{\"token\":null,\"url\":\"http://localhost:8299/#/login\",\"body\":\"ST苏住房智慧物业管理平台ST\\n用户登录\\n机构登录\\n点击刷新\\n忘记密码？\\n机构注册\\n登 录\\n主办方：苏州市住房和城乡建设局 / 苏州市物业管理中心 | 服务热线：0512-67422386\\n异常提示\\n\\n后端接口连接异常\\n\\n关闭\"}"

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: 登录报"后端接口连接异常"，且验证码变为"点击刷新"（已刷新）。需判断是验证码识别错还是接口代理问题。先重新获取当前验证码图识别，同时看是否有网络错误细节。

<!-- MEMORY_FIELDS
{
  "event_name": "login_attempt_failed",
  "goal": "record login failure",
  "summary": "On 2026-12-08, the zhi2-web-admin verification login at http://localhost:8299/#/login used captcha 21; after the covered login button was clicked through native DOM, the token remained null and a backend interface connection error dialog appeared.",
  "ranges": "28-31,33,43-46",
  "source_extraction_id": "1096c9177f364960b6f0beb63429e0b5",
  "version": 1,
  "memory_type": "events"
}
-->