- Usa apenas a ferramenta read com offset/limit para ler arquivos-fonte; proíbe pwsh Get-Content para arquivos-fonte porque contorna a poda do read e o spill enche o contexto.
- Usa grep para localizar tags-chave em HTML/JSON, continua lendo arquivos de spill com read e não usa pwsh para transferência secundária.
- Ao localizar caminhos desconhecidos, primeiro usa um único glob (como **/.env* e **/permission.js); proíbe mais de 3 Get-ChildItem consecutivos para adivinhar diretórios.
- Quando linhas-chave de código são mascaradas por ferramentas (token/senha), não constrói old_string de edit a partir da máscara; em vez disso, reconstrói por número de linha com script e valida âncoras com asserções.
- Quando a leitura de caminho preciso é bloqueada pelo gate de exploração, aplica a isenção "direct 窄化 read by main controller", mudando de read para pwsh nesse arquivo único, sem exploração de diretório inteiro e sem desistir de ler o documento.
- Quando glob é rejeitado em raízes de contêiner protegidas (como D:\repository ou C:\Users\Administrator\.dsh), usa pwsh com busca de nome de escopo estreito e profundidade limitada, sem varrer a raiz do workspace.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "source_file_reading",
  "source_抽取ion_id": "1bcf45a51b84461c9a9ef39b061b0794",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->