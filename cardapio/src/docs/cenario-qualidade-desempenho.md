# Cenário de qualidade – Desempenho do cardápio em noite de promoção

**Origem:** pedido do marketing da Sabor & Cia: "nas noites de promoção, os acessos devem triplicar e o sistema não pode ficar lento".

**Requisito vago:** "O sistema não pode ficar lento."
Lento para quem? Em que situação? Quanto é lento?

**Requisito mensurável (cenário de qualidade):**

| Elemento  | Descrição                                                    |
|-----------|--------------------------------------------------------------|
| Fonte     | Clientes da Sabor & Cia                                      |
| Estímulo  | Acessam o cardápio                                           |
| Ambiente  | Noite de promoção, com o triplo do volume habitual de acessos |
| Artefato  | Módulo de cardápio                                           |
| Resposta  | O cardápio é exibido com os preços promocionais              |
| Medida    | Em até 2 segundos, em 95% dos acessos                        |

**Atributos de qualidade envolvidos:** desempenho, escalabilidade e disponibilidade.
