
- 被实际调用的确定性符号优先于"行为已被注释掉或隐藏"的记忆断言；要核对调用点，而不只是定义。
- 对最后几个不确定项，定位确切的目标文件并核对精确字符串或具体断言，而不是依赖宽泛计数。
- 当跳过了隐藏目录或项目归属可能不同时，把验证 MISS 结果视为不确定；下结论前对精确路径再跑一次定向检查。
- 在严格的"有效性证明"标准下，确定性符号和引用路径要有真实代码证据；证据无法确认时把候选标为不可验证。
- INVALID 判定的三个典型原因是：数值或描述与当前代码冲突、目标文件在仓库中根本不存在、以及没有任何可验证稳定代码证据的纯过程记录。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "audit_validity_standards",
  "source_extraction_id": "fdb9cab523a34fb1809f072cfb3d408d",
  "version": 1,
  "memory_type": "preferences"
}
-->