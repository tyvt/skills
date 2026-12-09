# 物业手持B端
物业手持B端 é uma aplicação B-side portátil para gestão de imóveis, baseada em uni-app (Vue), com o repositório em D:\repository\物业手持B端.

## Tecnologia
- Usa uni-app 3.0.0-3080720230703001 com @dcloudio/uni-app, uni-components, uni-h5 e uni-ui 1.4.28.
- Scripts npm: development, dev:h5, build:h5 (`uni build --outDir ./dist`), test, build, lint:fix e type-check; instalação de dependências com `npm i -f`.
- Os estilos globais importam uni.scss, virtual:uno.css e styles/index.css.

## Tipos de registro
- Chaves e rótulos: inspect=巡检, maintain=维保, annualCheck=年检; o tipo padrão é inspect (巡检).
- Mapeamento das categorias de procedimento: 维保=1, 巡检=2, 年检=3.
- A página de novo registro de instalações é src/pages_facility/record/add.vue, com rótulos dinâmicos via typeLabel.

## Planos e verificação
- Os planos de implementação ficam em D:\plan\物业手持B端\, com o modelo em D:\plan\TEMPLATE.md.
- O site costuma ficar inacessível porque o nginx não está rodando; é necessário iniciar o nginx antes da verificação de UI para não confundir falha de ambiente com sucesso.

<!-- MEMORY_FIELDS
{
  "category": "Projeto de software",
  "name": "物业手持B端",
  "source_extraction_id": "23dece05e8844e13a7091874ba6dfc92",
  "version": 1,
  "memory_type": "entities"
}
-->