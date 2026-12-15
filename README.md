<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/imagens/uda/logo-sabor-e-cia-escuro.png">
  <img src="docs/imagens/uda/logo-sabor-e-cia.png" alt="Logotipo da Sabor & Cia Restaurantes" width="320">
</picture>

# Cardápio Digital

> Projeto de apoio da **UDA – Arquitetura de Software para sistemas monolíticos organizados em camadas utilizando o padrão MVC**  
> Engenharia de Software · PUC Minas

![Java 21](https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white)
![Spring Boot 4.2.0](https://img.shields.io/badge/Spring%20Boot-4.2.0-6DB33F?logo=springboot&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-SSR-005F0F?logo=thymeleaf&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-18-4169E1?logo=postgresql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-wrapper-C71A36?logo=apachemaven&logoColor=white)

Este repositório guarda o código que construímos, aula a aula, ao longo da UDA. É um sistema **monolítico organizado em camadas**, no padrão **MVC**, que gerencia o cardápio de um restaurante fictício, a **Sabor & Cia**.

A ideia não é só "fazer funcionar": é **entender por que o código está dividido assim** e como essa divisão ajuda (ou limita) o sistema quando ele precisa crescer.

---

## Sumário

1. [A história: a Sabor & Cia](#1-a-história-a-sabor--cia)
2. [O que você vai aprender](#2-o-que-você-vai-aprender)
3. [Roteiro da UDA](#3-roteiro-da-uda)
4. [O sistema em funcionamento](#4-o-sistema-em-funcionamento)
5. [A arquitetura](#5-a-arquitetura)
6. [Mapa do código](#6-mapa-do-código)
7. [Regras de negócio](#7-regras-de-negócio)
8. [Como executar](#8-como-executar)
9. [Aplicação Prática: a promoção do dia](#9-aplicação-prática-a-promoção-do-dia)
10. [Decisões arquiteturais](#10-decisões-arquiteturais)
11. [Perguntas para reflexão](#11-perguntas-para-reflexão)
12. [Problemas comuns](#12-problemas-comuns)
13. [Autoria](#13-autoria)

---

## 1. A história: a Sabor & Cia

<p align="center">
  <img src="docs/imagens/uda/fernando.png" alt="Fernando, arquiteto de software da Sabor & Cia" width="420">
</p>

Quem acompanha essa história é o **Fernando**, arquiteto de software da Sabor & Cia, personagem que aparece nos vídeos da UDA.

A **Sabor & Cia** começou com 3 unidades e uma planilha de cardápio. Hoje tem 12 unidades, meta de 30, e um cardápio que muda toda semana. O sistema que você constrói aqui nasce simples: um cadastro de pratos. Mas, seis meses depois, chegam três pedidos que testam a arquitetura:

| Pedido | Quem pediu | O que exige |
|---|---|---|
| Promoção do dia, com desconto máximo de 30% | Diretoria | Regras de negócio novas |
| "Nas noites de promoção, os acessos triplicam. O sistema não pode ficar lento." | Marketing | Desempenho e escalabilidade |
| "Cada gerente só pode alterar os dados da própria unidade." | Segurança | Controle de acesso |

A arquitetura em camadas que você aprende nesta UDA é o que permite incluir o primeiro pedido **sem quebrar nada do que já funcionava**. Os outros dois mostram onde essa arquitetura começa a ter limites.

---

## 2. O que você vai aprender

- Diferenciar **decisões arquiteturais** de decisões de implementação.
- Identificar **requisitos arquiteturalmente significativos** e os **atributos de qualidade** envolvidos.
- Transformar um requisito vago ("não pode ficar lento") em um **cenário de qualidade mensurável**.
- Reconhecer os **estilos arquiteturais** monolíticos e distribuídos, e quando cada um faz sentido.
- Organizar um sistema em **camadas** (apresentação, negócio e persistência) e explicar o que são **camadas fechadas**.
- Aplicar o padrão **MVC** em uma aplicação web e dizer qual classe é Model, View ou Controller.
- Registrar uma decisão em um **ADR** (Architecture Decision Record).
- Perceber como as regras de negócio, quando ficam na camada certa, ficam **testáveis**.

### Os conceitos em figuras

As figuras abaixo aparecem nos vídeos da UDA. Guarde-as como material de consulta.

**As três casas.** A analogia da motivação: construir sem projeto, projetar só para o presente ou projetar para crescer, e o que cada caminho equivale em software.

![As três casas e o equivalente no software](docs/imagens/uda/tres-casas-tres-destinos.png)

*Fonte: Elaborado pelo autor (2026) com auxílio de inteligência artificial (CLAUDE, 2026).*

**Atributos de qualidade.** As características que, além das funcionalidades, determinam se o sistema é bom: desempenho, segurança, disponibilidade e outras.

![Atributos de qualidade](docs/imagens/uda/atributos-de-qualidade.png)

*Fonte: Elaborado pelo autor (2026) com auxílio de inteligência artificial (CLAUDE, 2026).*

**Estilos arquiteturais.** Os estilos monolíticos e distribuídos. Esta UDA trabalha com um monolito organizado em camadas.

![Estilos arquiteturais monolíticos e distribuídos](docs/imagens/uda/estilos-arquiteturais.png)

*Fonte: Elaborado pelo autor (2026) com auxílio de inteligência artificial (CLAUDE, 2026).*

**As responsabilidades do arquiteto de software.**

![As seis responsabilidades do arquiteto de software](docs/imagens/uda/responsabilidades-do-arquiteto.png)

*Fonte: Elaborado pelo autor (2026) com auxílio de inteligência artificial (CLAUDE, 2026).*

---

## 3. Roteiro da UDA

| Etapa | Tema | O que fazemos no projeto |
|---|---|---|
| **Motivação** | As três casas | Sem código. A analogia que motiva a necessidade de arquitetura. |
| **Aula 1** | Decisões arquiteturais | Apresentação do projeto e das primeiras decisões. |
| **Aula 2** | O papel do arquiteto | Decisão do banco de dados (ADR). |
| **Aula 3** | Requisitos e atributos de qualidade | Cenário de qualidade. |
| **Aula 4** | Estilos arquiteturais e arquitetura em camadas | Divisão em camadas. |
| **Aula 5** | Model, View, Controller | Cadastro e listagem de pratos. |
| **Aula 6** | CRUD completo | Edição e exclusão de pratos. |
| **Aplicação Prática** | A Sabor & Cia cresceu | Os três pedidos novos (veja a [seção 9](#9-aplicação-prática-a-promoção-do-dia)). |
| **Resolução** | Tutorial no projeto | Remoção do código problemático e implementação da promoção. |
| **Encerramento** | Fechamento | Síntese e próximos passos. |

---

## 4. O sistema em funcionamento

O sistema é uma aplicação web, renderizada no servidor (*Server-Side Rendering*), acessada pelo navegador.

### 4.1 Funcionalidades

- **Cardápio:** listar, cadastrar, editar e excluir pratos.
- **Disponibilidade:** marcar um prato como disponível ou esgotado.
- **Promoção do dia:** cadastrar uma promoção para um prato, com percentual e período; o preço promocional aparece no cardápio, e a promoção pode ser encerrada.

### 4.2 Telas


| Tela | Endereço | Imagem |
|---|---|---|
| Listagem do cardápio | `/pratos` | ![Listagem do cardápio](docs/imagens/01-lista-pratos.png) |
| Cadastro de prato | `/pratos/novo` | ![Formulário de prato](docs/imagens/02-formulario-prato.png) |
| Validação de formulário | `/pratos/novo` | ![Erros de validação](docs/imagens/03-validacao-formulario.png) |
| Regra de negócio recusando o cadastro | `/pratos/novo` | ![Regra de negócio](docs/imagens/04-regra-de-negocio.png) |
| Lista de promoções | `/promocoes` | ![Lista de promoções](docs/imagens/05-lista-promocoes.png) |
| Nova promoção | `/promocoes/nova` | ![Formulário de promoção](docs/imagens/06-formulario-promocao.png) |
| Cardápio com preço promocional | `/pratos` | ![Cardápio com promoção](docs/imagens/07-cardapio-com-promocao.png) |

---

## 5. A arquitetura

### 5.1 Visão geral: monolito em camadas

Tudo roda em **uma única aplicação** (um único processo, um único *deploy*), mas o código é organizado em **três camadas** com responsabilidades distintas. Cada camada só conversa com a camada imediatamente abaixo dela: são as **camadas fechadas**.

```mermaid
flowchart TB
    U(["Navegador (cliente)"])

    subgraph APR["Camada de apresentação"]
        direction LR
        C["Controller<br/>PratoController · PromocaoController"]
        V["View<br/>templates Thymeleaf"]
    end

    subgraph NEG["Camada de negócio"]
        S["Service<br/>PratoService · PromocaoService"]
    end

    subgraph PER["Camada de persistência"]
        R["Repository<br/>PratoRepository · PromocaoRepository"]
    end

    DB[("PostgreSQL")]

    U -->|"requisição HTTP"| C
    C -->|"escolhe a view"| V
    C -->|"aciona"| S
    S -->|"consulta e grava"| R
    R -->|"JPA / Hibernate"| DB
```

O **Model** (`Prato`, `Categoria`, `Promocao`) não pertence a uma única camada: os objetos do domínio **trafegam** entre o Controller, o Service e o Repository.

### 5.2 O padrão MVC dentro das camadas

O MVC organiza principalmente a **camada de apresentação**, mas o *Model* é compartilhado por todas as camadas.

| Papel no MVC | O que faz | Onde está |
|---|---|---|
| **Model** | Representa os dados e o conceito do negócio | `model/` (`Prato`, `Categoria`, `Promocao`) |
| **View** | Monta o HTML que o usuário vê | `templates/` (Thymeleaf) |
| **Controller** | Recebe a requisição, aciona o negócio e escolhe a view | `controller/` |

### 5.3 O caminho de uma requisição

Exemplo: cadastrar um prato com um nome que já existe (a regra de negócio recusa).

```mermaid
sequenceDiagram
    autonumber
    actor U as Usuário
    participant C as PratoController
    participant S as PratoService
    participant R as PratoRepository
    participant DB as PostgreSQL
    participant V as View (formulario.html)

    U->>C: POST /pratos (dados do formulário)
    C->>C: valida o formato (@Valid)
    C->>S: salvar(prato)
    S->>R: existsByNomeIgnoreCase(nome)
    R->>DB: SELECT ...
    DB-->>R: já existe
    R-->>S: true
    S-->>C: RegraNegocioException("nome", ...)
    C->>C: result.rejectValue("nome", ...)
    C->>V: volta ao formulário com o erro
    V-->>U: HTML com a mensagem de erro
```

Repare na divisão de trabalho:

- **Formato do dado** (campo vazio, tamanho máximo) → validação por anotações, no Model.
- **Regra de negócio** (nome repetido, desconto máximo) → no **Service**.
- O Controller só **traduz** o erro de negócio em mensagem para a tela.

### 5.4 Camadas fechadas e o problema do atalho

Em camadas fechadas, ninguém "pula" uma camada. Quando alguém pula, a arquitetura deixa de proteger o sistema. É exatamente o que o *desenvolvedor novo* faz na Aplicação Prática:

```mermaid
flowchart LR
    subgraph OK["Como deve ser"]
        direction LR
        C1[Controller] --> S1[Service] --> R1[Repository] --> D1[("Banco")]
    end

    subgraph RUIM["O que o desenvolvedor novo fez"]
        direction LR
        C2[Controller] -. "JdbcTemplate + SQL concatenado<br/>(pula Service e Repository)" .-> D2[("Banco")]
    end
```

Consequências do atalho: nenhuma regra de negócio é aplicada, o SQL por concatenação abre risco de injeção de SQL, e o preço original do prato é sobrescrito.

### 5.5 Modelo de classes

```mermaid
classDiagram
    direction LR
    class Prato {
        Long id
        String nome
        String descricao
        BigDecimal preco
        Categoria categoria
        boolean disponivel
    }
    class Categoria {
        <<enumeration>>
        ENTRADA
        PRATO_PRINCIPAL
        SOBREMESA
        BEBIDA
    }
    class Promocao {
        Long id
        Integer percentual
        LocalDate dataInicio
        LocalDate dataFim
        BigDecimal precoPromocional
        String situacao
    }
    class PratoController
    class PromocaoController
    class PratoService
    class PromocaoService
    class PratoRepository {
        <<interface>>
    }
    class PromocaoRepository {
        <<interface>>
    }

    Prato --> Categoria
    Promocao "*" --> "1" Prato
    PratoController --> PratoService
    PratoController --> PromocaoService
    PromocaoController --> PromocaoService
    PromocaoController --> PratoService
    PratoService --> PratoRepository
    PromocaoService --> PromocaoRepository
    PromocaoService --> PratoRepository
```

> `precoPromocional` e `situacao` são atributos **calculados** (`@Transient`): não são gravados no banco. Assim o preço original do prato **nunca é alterado** pela promoção.

### 5.6 Modelo de dados

```mermaid
erDiagram
    PRATOS ||--o{ PROMOCOES : "recebe"
    PRATOS {
        bigint id PK
        varchar nome UK
        varchar descricao
        numeric preco
        varchar categoria
        boolean disponivel
    }
    PROMOCOES {
        bigint id PK
        bigint prato_id FK
        int percentual
        date data_inicio
        date data_fim
    }
```

As tabelas são criadas automaticamente pelo Hibernate (`ddl-auto=update`), uma escolha **didática**. Em um sistema real, usaríamos ferramentas de migração de banco de dados.

---

## 6. Mapa do código

```text
sabor_e_cia_web_java/
├── README.md
├── docs/
│   └── imagens/                       # prints de tela usados neste README
└── cardapio/                          # projeto Maven
    ├── pom.xml
    ├── docs/
    │   ├── cenario-qualidade-desempenho.md
    │   └── adr-002-promocao-do-dia.md
    └── src/
        ├── main/
        │   ├── java/br/com/saborecia/cardapio/
        │   │   ├── CardapioApplication.java
        │   │   ├── controller/        # apresentação: PratoController, PromocaoController
        │   │   ├── service/           # negócio: PratoService, PromocaoService e exceções
        │   │   ├── repository/        # persistência: PratoRepository, PromocaoRepository
        │   │   └── model/             # Prato, Categoria, Promocao
        │   └── resources/
        │       ├── application.properties
        │       ├── messages.properties        # mensagens de erro em português
        │       ├── static/css/estilo.css
        │       └── templates/
        │           ├── pratos/        # lista.html, formulario.html
        │           └── promocoes/     # lista.html, formulario.html
        └── test/java/br/com/saborecia/cardapio/
            ├── PratoServiceTests.java
            └── PromocaoServiceTests.java
```

> Os arquivos de `Promocao*` e a pasta `promocoes/` surgem na **Resolução** da Aplicação Prática.

---

## 7. Regras de negócio

| # | Regra | Onde fica | Campo da tela |
|---|---|---|---|
| 1 | O preço do prato deve ser maior que zero | `PratoService` | preço |
| 2 | Não pode haver dois pratos com o mesmo nome (sem diferenciar maiúsculas) | `PratoService` | nome |
| 3 | O desconto da promoção deve estar entre 1% e 30% | `PromocaoService` | desconto |
| 4 | Prato esgotado não pode entrar em promoção | `PromocaoService` | prato |
| 5 | A data de término não pode ser anterior à de início | `PromocaoService` | término |

**Como as regras são testadas:** os testes de `PratoServiceTests` e `PromocaoServiceTests` usam **Mockito** para substituir os repositórios. Eles verificam as regras **sem banco de dados e sem navegador**. Isso só é possível porque as regras estão no Service.

---

## 8. Como executar

### 8.1 Pré-requisitos

| Ferramenta | Versão | Observação |
|---|---|---|
| JDK | 21 (LTS) | Distribuição Temurin, por exemplo |
| PostgreSQL | 18 | Instalado localmente, porta 5432 |
| pgAdmin 4 | qualquer | Para consultar as tabelas |
| VS Code | recente | Extension Pack for Java e Spring Boot Extension Pack |
| Git | recente | |

O Maven não precisa ser instalado: o projeto traz o **Maven Wrapper** (`mvnw`).

### 8.2 Criar o banco de dados

No pgAdmin (Query Tool, conectado como `postgres`), execute:

```sql
CREATE USER saborecia WITH PASSWORD 'saborecia';
CREATE DATABASE saborecia OWNER saborecia;
```

> A senha `saborecia` é **apenas didática**, para ambiente local. Nunca use credenciais assim em um sistema real.

### 8.3 Rodar a aplicação

```bash
git clone <endereço-do-repositório>
cd sabor_e_cia_web_java/cardapio
```

No **Windows (PowerShell)**:

```powershell
.\mvnw.cmd spring-boot:run
```

No **Linux ou macOS**:

```bash
./mvnw spring-boot:run
```

Abra no navegador: <http://localhost:8080/pratos>

Na primeira execução o Hibernate cria as tabelas. No terminal você verá os comandos SQL (`show-sql` está ligado, para fins didáticos).

### 8.4 Rodar os testes

```powershell
.\mvnw.cmd test
```

### 8.5 Configuração

As configurações ficam em `src/main/resources/application.properties`:

| Propriedade | Valor | Para que serve |
|---|---|---|
| `spring.datasource.url` | `jdbc:postgresql://localhost:5432/saborecia` | Endereço do banco |
| `spring.jpa.hibernate.ddl-auto` | `update` | Cria/atualiza as tabelas (uso didático) |
| `spring.jpa.show-sql` | `true` | Mostra o SQL gerado no terminal |
| `spring.jpa.open-in-view` | `false` | Evita acesso ao banco a partir da view |
| `spring.thymeleaf.cache` | `false` | Atualiza as páginas sem reiniciar |

---

## 9. Aplicação Prática: a promoção do dia

Após a Aula 6, o projeto está pronto para a **Aplicação Prática**. Você recebe os três pedidos da [seção 1](#1-a-história-a-sabor--cia) e um *pull request* de um desenvolvedor novo, que implementou a promoção de um jeito problemático.

Para refletir antes de assistir à **Resolução**:

1. Quais pedidos são **arquiteturalmente significativos**? Quais atributos de qualidade estão envolvidos em cada um?
2. Como transformar o pedido do marketing em um **cenário de qualidade** mensurável?
3. Como a organização em camadas ajuda a incluir a promoção? Quais as vantagens e as limitações? Como registrar a decisão em um **ADR**?
4. Quais classes e páginas criar? Em qual camada e componente do MVC? Onde ficam as regras de desconto máximo e de prato esgotado?
5. **O que há de errado** nas alterações do desenvolvedor novo? Quais as consequências e como corrigir?

> Dica: tente responder antes de ver a resolução. Anote o que você faria e compare depois.

---

## 10. Decisões arquiteturais

As decisões do projeto ficam registradas como **ADRs** (Architecture Decision Records) e como **cenários de qualidade**:

| Documento | Assunto |
|---|---|
| [`cardapio/docs/cenario-qualidade-desempenho.md`](cardapio/docs/cenario-qualidade-desempenho.md) | Desempenho do cardápio em noite de promoção |
| [`cardapio/docs/adr-002-promocao-do-dia.md`](cardapio/docs/adr-002-promocao-do-dia.md) | Promoção do dia na arquitetura em camadas |

Cenário de qualidade de desempenho, resumido:

| Elemento | Descrição |
|---|---|
| Fonte | Clientes da Sabor & Cia |
| Estímulo | Acessam o cardápio |
| Ambiente | Noite de promoção, com o triplo do volume habitual de acessos |
| Artefato | Módulo de cardápio |
| Resposta | O cardápio é exibido com os preços promocionais |
| Medida | Em até 2 segundos, em 95% dos acessos |

### Limitações assumidas

Toda decisão tem custo. Em nossa arquitetura:

- A aplicação continua sendo **uma só**: não dá para escalar apenas o módulo de cardápio.
- O pico de acessos do marketing continua sendo um **requisito a acompanhar**.
- O controle de acesso por unidade (pedido da Segurança) **não foi implementado** nesta UDA: ele foi analisado, e pede decisões de arquitetura além do código.

---

## 11. Perguntas para reflexão

1. Se o cardápio passasse a ser consultado por um aplicativo de celular, o que mudaria na camada de apresentação? E nas outras duas?
2. Por que a validação do desconto máximo ficou no `PromocaoService` e não em um atributo `max="30"` do campo HTML?
3. O que aconteceria com os testes se a regra do desconto máximo estivesse dentro do Controller?
4. Qual a vantagem de **calcular** o preço promocional em vez de gravá-lo no prato? Qual o custo?
5. Em que situação você consideraria separar o módulo de cardápio em um serviço independente? O que se ganharia e o que se perderia?
6. Camadas fechadas aumentam ou reduzem o número de classes? Isso é bom ou ruim?

---

## 12. Problemas comuns

| Sintoma | Causa provável | O que fazer |
|---|---|---|
| `Connection refused` ou falha de autenticação ao subir | PostgreSQL parado, ou usuário/banco não criados | Inicie o serviço do PostgreSQL e execute os comandos da [seção 8.2](#82-criar-o-banco-de-dados) |
| `Port 8080 was already in use` | Outra aplicação usa a porta | Encerre-a, ou use `--server.port=8081` |
| `Found 0 JPA repository interfaces` | Interface do repositório fora do pacote da aplicação, ou arquivo sem extensão `.java` | Confira o pacote e o nome do arquivo |
| `No default constructor for entity` | A entidade não tem construtor sem argumentos | Adicione `public Prato() {}` |
| `UnsatisfiedDependencyException` em `PratoController` | O `PratoService` não existe ou não está anotado com `@Service` | Confira a classe e a anotação |
| Tabelas não foram criadas | Entidade sem `@Entity`, ou banco errado | Confira a entidade e a URL do banco |
| Erro de versão do Java | JDK diferente de 21 | Verifique com `java -version` e ajuste o `JAVA_HOME` |
| Página mostra `500` com erro do Thymeleaf | Erro em uma expressão `th:` (variável nula, por exemplo) | Leia a linha `Caused by:` no terminal: ela diz o motivo exato |

---

## 13. Autoria

Material produzido pelo **Prof. Filipe Nhimi**, para a disciplina de Arquitetura de Software, curso de Engenharia de Software da PUC Minas (2026).

As figuras e diagramas desta UDA foram elaboradas pelo autor com o auxílio de inteligência artificial, e devem ser usadas apenas no contexto desta UDA.

> **Fonte:** Elaborado pelo autor (2026) com auxílio de inteligência artificial (CLAUDE, 2026).
