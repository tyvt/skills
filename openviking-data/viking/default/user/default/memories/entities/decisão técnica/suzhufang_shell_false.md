# suzhufang-spawn-sync-shell-false（实体记录）
Decisão técnica do repositório 苏住房G de usar shell=false na chamada spawnSync ao gerar o sprite de ícones.

## Contexto
- Registrada em 2026-12-10 como decisão suzhufang-spawn-sync-shell-false em viking://user/default/memories/entities/decisions/.
- Origem: commit 4af9b6c46246da4cc64d2b0e04489c69dfa15210 (fix(pm): 修复生成图标 sprite 时路径空格问题), arquivo scripts/pm.mjs.

## Decisão
- A chamada spawnSync(process.execPath, [spriteGenerator], ...) passou a usar shell: false em vez de shell: WIN.
- Motivo: process.execPath costuma ser "C:\Program Files\nodejs\node.exe" (com espaço); com shell habilitado, o cmd.exe divide a linha de comando nos espaços e trunca o caminho para "C:\Program".
- Passar o executável diretamente e os argumentos em array faz o Node tratar as aspas, sendo multiplataforma e imune a espaços no caminho.

## Detalhes
- stdio permanece 'inherit' para facilitar a depuração da geração do sprite.
- A verificação de escrita terminou com WRITE_EXIT=0.

<!-- MEMORY_FIELDS
{
  "category": "decisão técnica",
  "name": "suzhufang_shell_false",
  "source_extraction_id": "907b64f7129a4bd28e72ed1ec53748d4",
  "version": 1,
  "memory_type": "entities"
}
-->