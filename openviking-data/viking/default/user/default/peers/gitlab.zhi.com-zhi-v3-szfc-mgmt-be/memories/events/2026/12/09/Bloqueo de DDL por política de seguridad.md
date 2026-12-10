# Bloqueo de DDL por política de seguridad（记录）
El 2026-12-09, el intento de ejecutar el DDL para añadir la columna (VARCHAR(128), nullable, alineado con campos similares y porque el lado administrativo no envía el campo) fue rechazado por dbx_execute_query con SQL_BLOCKED: la configuración de DBX MCP deshabilita el SQL de alto riesgo (DDL). Con el coste agotado (157k > 150k), el asistente indicó que no podía continuar probando y debía empaquetar el estado para la transferencia hop36.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: 用户已授权补列。执行达梦库 DDL（列类型对齐同类字段 `VARCHAR(128)`，可空，因管理端不传该字段）。
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: Error: dbx/dbx_execute_query reported an error:
Error [SQL_BLOCKED]: High-risk SQL is disabled in DBX MCP settings.
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: 补列被 DBX MCP 的 SQL_BLOCKED 安全策略拦截（DDL 被禁用），且本会话成本已触顶（157k > 150k）。按交接链规则我不能再在此跳继续试错，需要打包状态交接 hop36。先加载交接 skill。

<!-- MEMORY_FIELDS
{
  "event_name": "Bloqueo de DDL por política de seguridad",
  "goal": "Registrar bloqueo de DDL",
  "summary": "El 2026-12-09, el intento de ejecutar el DDL para añadir la columna (VARCHAR(128), nullable, alineado con campos similares y porque el lado administrativo no envía el campo) fue rechazado por dbx_execute_query con SQL_BLOCKED: la configuración de DBX MCP deshabilita el SQL de alto riesgo (DDL). Con el coste agotado (157k > 150k), el asistente indicó que no podía continuar probando y debía empaquetar el estado para la transferencia hop36.",
  "ranges": "54-56",
  "source_extraction_id": "f6b727e6b3184fc391c5c192e90690f8",
  "version": 1,
  "memory_type": "events"
}
-->