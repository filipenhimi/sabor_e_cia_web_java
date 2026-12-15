# ADR 002 – Promoção do dia na arquitetura em camadas

**Status:** Aceita

## Contexto

A Sabor & Cia passou de 3 para 12 unidades, com meta de 30. A diretoria pediu a funcionalidade
"promoção do dia": o desconto não pode passar de 30%, um prato esgotado não pode entrar em promoção
e o preço promocional deve aparecer no cardápio. O marketing prevê o triplo de acessos nas noites de
promoção, e a área de segurança pediu que cada gerente altere apenas os dados da própria unidade.

Na revisão de código, foi encontrado um problema: um desenvolvedor novo colocou o cálculo do desconto
no `PratoController` (camada de apresentação), alterou o preço do prato direto no banco com SQL montado
por concatenação, sem passar pelo Service nem pelo Repository, e sem nenhum limite de desconto.

## Decisão

Manter a arquitetura em camadas e construir a promoção com novas classes em cada camada
(`Promocao`, `PromocaoRepository`, `PromocaoService`, `PromocaoController` e páginas),
sem alterar o preço original do prato. O código do desenvolvedor novo será removido.

## Consequências

**Ganhos**

- Regras de negócio concentradas no `PromocaoService` e testáveis sem banco de dados.
- Nenhuma mudança no que já funcionava (cadastro de pratos).
- O preço original é preservado, e a promoção pode ser encerrada a qualquer momento.
- As camadas fechadas voltam a ser respeitadas, e o risco de injeção de SQL é eliminado.

**Custos**

- Mais classes para manter (uma por camada).
- O pico de acessos continua sendo um requisito a acompanhar (ver o cenário de desempenho).
- A aplicação continua sendo única: não é possível escalar apenas o módulo de cardápio.

## Alternativa descartada

Manter o código do desenvolvedor novo: é mais rápido de entregar, mas mistura regra de negócio na apresentação, ignora camadas e abre risco de segurança.
