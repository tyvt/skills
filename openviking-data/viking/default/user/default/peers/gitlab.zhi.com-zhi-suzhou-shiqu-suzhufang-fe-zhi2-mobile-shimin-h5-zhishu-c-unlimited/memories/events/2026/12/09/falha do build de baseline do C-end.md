# falha do build de baseline do C-end（记录）
Em 2026-12-09, o build de baseline do C-end (`build-baseline-c`, iniciado às 09:13:11+08:00) falhou após 49s com exitCode `-2147483645` durante o `uni build`; por ser anterior a qualquer alteração de código, é um problema pré-existente e o assistente passou a investigar o log completo.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: [watchdog] build-baseline-c started at 2026-12-09T09:13:11.0655506+08:00 (pid=3884, log=D:\repository\苏住房C\zhi2-mobile-shimin\.task-state\build-baseline-c.log)
[watchdog 09:13:41] build-baseline-c running 30s

> uni-preset-vue@0.0.0 build
> uni build --outDir ../dist

Compiling...

欢迎将web站点部署到uniCloud前端网页托管平台，高速、免费、安全、省心，详见：https://uniapp.dcloud.io/uniCloud/hosting
[watchdog 09:13:59] build-baseline-c failed exitCode=-2147483645 elapsed=49s
[status: completed, exit code: 2147483651]

<!-- MEMORY_FIELDS
{
  "event_name": "falha do build de baseline do C-end",
  "goal": "registrar falha do baseline",
  "summary": "Em 2026-12-09, o build de baseline do C-end (`build-baseline-c`, iniciado às 09:13:11+08:00) falhou após 49s com exitCode `-2147483645` durante o `uni build`; por ser anterior a qualquer alteração de código, é um problema pré-existente e o assistente passou a investigar o log completo.",
  "ranges": "100-103",
  "source_extraction_id": "5214e6d383ad4a9eb42594f955e5076f",
  "version": 1,
  "memory_type": "events"
}
-->