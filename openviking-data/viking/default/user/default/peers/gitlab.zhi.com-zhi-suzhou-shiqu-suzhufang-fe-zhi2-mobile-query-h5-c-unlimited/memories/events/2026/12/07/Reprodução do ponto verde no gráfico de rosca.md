# Reprodução do ponto verde no gráfico de rosca（记录）
Em 2026-12-07, o bug do gráfico de rosca foi reproduzido e confirmado na página inicial: com zero por cento, o anel aparece cinza claro e oco, sem progresso verde, mas com um pequeno ponto verde sólido no topo, às 12 horas, e o texto 0% em verde escuro no centro. A causa raiz identificada foi stroke-dasharray 0, 100 combinado com stroke-linecap round, que desenha o ponto arredondado mesmo com comprimento zero. O usuário confirmou visualmente o sintoma.
# 2026-12-07 (Monday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
"双晒idx=912 完成率idx=977 donutSegs=10\n双晒公示\n历史累计\n当月数据\n物业服务(条)\n0\n公共收益(条)\n0\n维修资金(条)\n0\n排名\n行政区划\n应晒小区数\n已晒小区数\n完成率\nNO.1\n昆山市\n1,526\n0\n0%\nNO.2\n吴中区\n564\n0\n0%\nNO.3\n张家港市\n503\n0\n0%\nNO.4\n常熟市\n475\n0\n0%\nNO.5\n姑苏区\n465\n0\n0%\nNO.6\n吴江区\n458\n0\n0%\nNO.7\n太仓市\n447\n0\n0%\nNO.8\n工业园区\n437\n0\n0%\nNO.9\n相城区\n329\n0\n0%\nNO.10\n高新区\n324\n0\n0%\n首页\n工作台\n住房服务\n我的"

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: The bug is reproduced — 10 donut segments at 0% showing green dots. Let me capture reproduction evidence and inspect the dash values.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
    "da": "0, 100",
    "linecap": "round",
    "stroke": "rgb(5, 150, 105)"
  }
]
✓ Screenshot saved to C:\Users\ADMINI~1\AppData\Local\Temp/zentao-7319/repro-before.png

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: Reproduction confirmed: `stroke-dasharray="0, 100"` + `stroke-linecap: round` renders a green dot at 0%. Let me verify the screenshot and check the plan directory.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: 是的，环形图里有小绿点。0%的环是一个浅灰色的空心圆环，环内没有绿色进度，环的正上方（12点位置）有一个小的实心绿点，圆环中心写着深绿色的“0%”。

<!-- MEMORY_FIELDS
{
  "event_name": "Reprodução do ponto verde no gráfico de rosca",
  "goal": "Confirmar causa do bug",
  "summary": "Em 2026-12-07, o bug do gráfico de rosca foi reproduzido e confirmado na página inicial: com zero por cento, o anel aparece cinza claro e oco, sem progresso verde, mas com um pequeno ponto verde sólido no topo, às 12 horas, e o texto 0% em verde escuro no centro. A causa raiz identificada foi stroke-dasharray 0, 100 combinado com stroke-linecap round, que desenha o ponto arredondado mesmo com comprimento zero. O usuário confirmou visualmente o sintoma.",
  "ranges": "15-20",
  "source_extraction_id": "79b6ed698c7748339717dad123de02e1",
  "version": 1,
  "memory_type": "events"
}
-->