
# 分析实时行情并渲染建议卡片_advice_engine_js

技术记忆（分析实时行情并渲染建议卡片_advice_engine_js）。

# advice_engine.js
Script JavaScript que analisa cotações em tempo real da Tencent e renderiza o cartão de recomendações, sendo embutido pelo backtest_html.py no HTML de backtest gerado.

## Descrição
- Localizado em D:\repository\fund\web\advice_engine.js, é lido pelo backtest_html.py e embutido no primeiro bloco <script> do HTML gerado.
- Responsável por analisar cotações em tempo real da Tencent e atualizar a advice-live-line (linha ao vivo) e o cartão de recomendações.

## Funções principais
- parseTencentLine (linhas 46-55) analisa a string de cotação v_..., divide por ~ e extrai f[3] preço, f[4] fechamento anterior e f[30] hora.
- setLiveLine (linha cerca de 187) escreve preço, variação percentual e hora na advice-live-line.

## Relações
- backtest_html.py:406 lê este arquivo e o embute no primeiro bloco <script> do HTML gerado; alterações exigem regenerar o HTML para surtirem efeito.
- backtest_html.py (linhas cerca de 1034-1037) contém outra função de mesmo nome parseTencentLine, com formatação de hora de 14 dígitos (YYYY-MM-DD HH:MM:SS), usada pelo motor de recálculo do cartão de recomendações — cadeia de chamada diferente desta.
- Em 2026-12-07, a depuração confirmou que a advice-live-line usa o parseTencentLine deste arquivo, que retorna f[30] diretamente, exibindo a string de 14 dígitos sem formatação para o índice A-share 930955; ponto de correção sugerido: linhas 46-55.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "Arquivo de código",
  "name": "advice_engine_js",
  "source_extraction_id": "63d9ad9d10214afba007c71c99eb6aa5",
  "version": 1,
  "memory_type": "entities"
}
-->
