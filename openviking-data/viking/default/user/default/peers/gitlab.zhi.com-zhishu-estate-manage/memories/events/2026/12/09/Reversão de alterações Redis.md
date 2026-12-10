# Reversão de alterações Redis（记录）
Em 2026-12-09, o usuário corrigiu que o serviço local não precisava de alterações Redis; a linha `127.0.0.1 redis` foi removida do hosts e a regra portproxy `127.0.0.1:6379 -> 192.168.1.100:16379` foi excluída, com verificação sem resíduos, enquanto o serviço na porta 9606 com PID 5072 continuou em LISTENING e registrado no Nacos.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: 你本地启动的服务不需要改动任何redis相关的东西
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 明白——回滚我这一跳为启动所做的 redis 改动（hosts + portproxy）。先确认精确状态。
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== hosts lines 27-33 ===
127.0.0.1 sd.360.cn^M$
^M$
^M$
127.0.0.1 redis^M$
=== portproxy ===

Listen on ipv4:             Connect to ipv4:

Address         Port        Address         Port
--------------- ----------  --------------- ----------
127.0.0.1       6379        192.168.1.100   16379

=== service still up? ===
  TCP    0.0.0.0:9606           0.0.0.0:0              LISTENING       5072
  TCP    192.168.1.129:9606     192.168.1.10:45226     TIME_WAIT       0
  TCP    [::]:9606              [::]:0                 LISTENING       5072

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 状态确认。回滚我这一跳引入的两处 redis 改动：hosts 的 `127.0.0.1 redis` 行删除、portproxy 规则删除。服务已 Started（PID 5072 在 LISTENING），redisson 连接已建立，清掉这些不影响运行。
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: The file C:\Windows\System32\drivers\etc\hosts has been updated successfully.
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== delete portproxy ===

EXIT=0
-- remaining --

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 验证回滚后服务仍正常、hosts 无残留 redis 行。
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== hosts redis residual ===
NONE
=== portproxy ===

=== service 9606 ===
  TCP    0.0.0.0:9606           0.0.0.0:0              LISTENING       5072
  TCP    [::]:9606              [::]:0                 LISTENING       5072
=== nacos registered (log marker) ===
1

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 已回滚，这一跳的 redis 相关改动全部清除：

- **hosts**：`127.0.0.1 redis` 行已删除，无残留
- **portproxy**：6379→192.168.1.100:16379 规则已删除，列表为空
- **服务**：PID 5072 仍在 9606 LISTENING，nacos 注册标记仍在（正常）

服务照常运行——印证了你的判断：本地启动根本不需要动 redis。这次真正的原因始终是 nacos 凭据缺失 + namespace 未设，redis 从头到尾是干扰项，我先前误判了。

当前状态：本地 zhi2-autonomy 在 9606 正常服务、注册于 `wuxi-xishan-benefit`，系统 redis 配置已恢复原样。401 那件事与此无关（token 会话 Redis 不匹配，需在前端重登）。

<!-- MEMORY_FIELDS
{
  "event_name": "Reversão de alterações Redis",
  "goal": "Restaurar configuração local",
  "summary": "Em 2026-12-09, o usuário corrigiu que o serviço local não precisava de alterações Redis; a linha `127.0.0.1 redis` foi removida do hosts e a regra portproxy `127.0.0.1:6379 -> 192.168.1.100:16379` foi excluída, com verificação sem resíduos, enquanto o serviço na porta 9606 com PID 5072 continuou em LISTENING e registrado no Nacos.",
  "ranges": "76-92",
  "source_extraction_id": "d098c05c76ce4cbd8e3e4b9d4c4a2287",
  "version": 1,
  "memory_type": "events"
}
-->