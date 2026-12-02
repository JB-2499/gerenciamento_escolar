# Gerenciamento Escolar

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)
![Versão](https://img.shields.io/badge/vers%C3%A3o-3.0.0-blue?style=for-the-badge)

## 📝 Descrição do Projeto

Este repositório contém o projeto desenvolvido na disciplina de **Padrões de Projeto** do curso de Engenharia de Software da Universidade de Pernambuco (UPE), que consiste em um sistema para o **Gerenciamento de uma Escola**.

O sistema foi desenvolvido para facilitar a administração de dados essenciais, oferecendo uma plataforma para o cadastro e controle das principais entidades de um ambiente educacional: **Turmas**, **Alunos** e **Professores**.

A versão 3.0.0 consolida a arquitetura da aplicação em torno de padrões de projeto: as operações da secretaria passaram a ser expostas por uma **Facade**, as regras de matrícula são validadas por uma **Chain of Responsibility**, as camadas de serviço foram separadas em interface e implementação, as entidades foram padronizadas e a aplicação ganhou configuração explícita do banco PostgreSQL, carga de dados de demonstração e uma suíte de testes automatizados mais ampla.

<br><br>
## ✨ Funcionalidades Principais

O sistema permite a gestão das seguintes entidades:

* **Turmas:** Cadastro e manutenção das turmas da escola, com cálculo da média da turma e consulta de um aluno dentro da turma. Uma turma que ainda possui alunos não pode ser excluída.
* **Alunos:** Registro e gerenciamento dos estudantes, incluindo sua alocação em turmas.
* **Professores:** Cadastro e gerenciamento das informações dos docentes. Ao excluir um professor, suas turmas ficam sem professor atribuído.
* **Secretaria:** Operações administrativas centralizadas: matricular aluno, transferir aluno entre turmas e atribuir, trocar ou remover o professor de uma turma.
* **Matrículas:** Aplicação de regras de negócio para controlar a matrícula de alunos nas turmas (aluno sem turma e turma com vaga, com limite de 40 alunos por turma).
* **Tratamento de Exceções:** Respostas padronizadas para erros e situações excepcionais da aplicação, incluindo erros de validação, conflitos e violações de integridade.

<br><br>
### 🆕 Novidades da versão 3.0.0

* **Padrão Facade na Secretaria:** `SecretariaFacade` passa a ser a porta de entrada para as operações de matrícula, transferência e gestão de professores das turmas.
* **Camada de serviço desacoplada:** `AlunoService`, `ProfessorService` e `TurmaService` agora são interfaces, com implementações separadas (`*ServiceImpl`).
* **Entidades padronizadas:** `Aluno`, `Professor` e `Turma` deixam de usar `@Data`, a anotação `@JsonIdentityInfo` é removida, e as entidades passam a usar `equals`/`hashCode` baseados apenas no `id` e relacionamentos `LAZY`.
* **Endpoints da secretaria padronizados:** as rotas passam a seguir o formato `kebab-case` (por exemplo, `/secretaria/atribuir-professor/{turmaId}/{professorId}`).
* **Nova regra de negócio:** remover o professor de uma turma que não possui professor atribuído agora retorna um erro de regra de negócio.
* **Tratamento de exceções ampliado:** inclusão do tratamento de `ConstraintViolationException`, mantendo o mesmo formato de resposta de erro.
* **Configuração explícita do banco:** o `DataSource` do PostgreSQL é montado a partir de variáveis de ambiente (arquivo `.env`).
* **Carga de dados iniciais:** na primeira execução com o banco vazio, a aplicação cadastra professores, turmas e alunos de demonstração.
* **Mais testes automatizados:** testes unitários de service e de controller para Professor e Turma, somando 34 testes no projeto.

<br><br>
## 🛠️ Tecnologias Utilizadas

* **Linguagem de Programação:** Java 21
* **Framework:** Spring Boot 3.5.7 (Spring Web, Spring Data JPA, Bean Validation e Actuator)
* **Sistema de Build:** Gradle
* **Banco de Dados:** PostgreSQL
* **Produtividade:** Lombok
* **Testes:** JUnit 5, Mockito e MockMvc (Spring Boot Test)
* **Integração Contínua:** GitHub Actions

<br><br>
## 🚀 Como Executar o Projeto

Para rodar este projeto localmente, siga os passos abaixo:

### Pré-requisitos

Certifique-se de ter os seguintes componentes instalados em sua máquina:

* **Java Development Kit (JDK) 21**
* **PostgreSQL**
* **Git**

### Passos

1. **Clone o repositório:**

   ```bash
   git clone https://github.com/JB-2499/gerenciamento_escolar.git
   ```

2. **Navegue até o diretório do projeto:**

   ```bash
   cd gerenciamento_escolar
   ```

3. **Configure o banco de dados PostgreSQL:**

   Certifique-se de que o PostgreSQL esteja instalado e em execução, e crie um banco de dados vazio para a aplicação. Em seguida, crie um arquivo `.env` na raiz do projeto com as credenciais de conexão (o arquivo já está no `.gitignore`):

   ```properties
   DB_NAME=nome_do_banco
   DB_USER=seu_usuario
   DB_PASSWORD=sua_senha
   DB_PORT=5432
   ```

   A variável `DB_PORT` é opcional (o padrão é `5432`) e a aplicação se conecta ao PostgreSQL em `localhost`. As tabelas são criadas automaticamente na primeira execução.

4. **Compile e execute o sistema usando o Gradle:**

   **Em sistemas Linux/macOS:**

   ```bash
   ./gradlew bootRun
   ```

   **Em sistemas Windows:**

   ```bash
   .\gradlew.bat bootRun
   ```

   Se o banco estiver vazio, a aplicação cadastra automaticamente dados de demonstração (3 professores, 4 turmas e 5 alunos).

5. **Para executar os testes:**

   **Em sistemas Linux/macOS:**

   ```bash
   ./gradlew test
   ```

   **Em sistemas Windows:**

   ```bash
   .\gradlew.bat test
   ```
<br><br>
## 🧩 Padrões de Projeto Utilizados

Os padrões abaixo, do catálogo **GoF (Gang of Four)**, foram aplicados durante a disciplina de **Padrões de Projeto**, e a versão 3.0.0 reúne todos eles. Esta seção explica **qual é a função** de cada padrão, **por que ele foi escolhido** e **onde ele está no código**.

### Visão geral da arquitetura

```
src/main/java/projeto_prog_ii
├── config/        # DatabaseConfig (DataSource via .env) e DadosIniciais (carga de demonstração)
├── controller/    # Camada REST: Aluno, Professor, Turma e Secretaria
├── dto/           # Records de entrada, saída e resumo
├── exception/     # ApiException e subclasses, ErrorResponse e GlobalExceptionHandler
├── facade/        # SecretariaFacade e SecretariaFacadeImpl
├── mapper/        # Conversão entre entidades e DTOs
├── matricula/     # Cadeia de regras de matrícula (Chain of Responsibility)
├── model/         # Entidades JPA: Aluno, Professor e Turma
├── repository/    # Interfaces Spring Data JPA
└── service/       # Interfaces e implementações das regras de negócio
```

```mermaid
flowchart LR
    C["Controller"] --> F["Facade (Secretaria)"]
    C --> S["Service"]
    F --> S
    F --> R["RegrasMatricula<br/>(Chain of Responsibility)"]
    S --> M["Mapper"]
    S --> Repo["Repository"]
    Repo --> DB[("PostgreSQL")]
```

### Resumo dos padrões GoF

| Padrão | Categoria (GoF) | Onde está no projeto |
| --- | --- | --- |
| Chain of Responsibility | Comportamental | `matricula/` |
| Template Method | Comportamental | `MatriculaHandler.validar()` |
| Facade | Estrutural | `facade/` |

### Padrões GoF implementados

#### 1. Chain of Responsibility

* **Onde:** pacote `matricula` — `MatriculaHandler` (elo abstrato), `AlunoSemTurmaHandler` e `TurmaComVagaHandler` (elos concretos), montados em `RegrasMatricula`.
* **Função:** passar a requisição por uma cadeia de objetos, em que cada elo verifica uma regra e delega ao próximo. Se alguma regra for violada, o elo lança uma exceção e a cadeia é interrompida.
* **Por que foi utilizado:** a matrícula depende de várias regras independentes (o aluno não pode já estar matriculado e a turma precisa ter vaga) que tendem a crescer. Sem o padrão, essas regras virariam uma sequência de `if` dentro do serviço. Com ele, cada regra é uma classe com uma única responsabilidade, e uma nova regra entra como um novo elo sem alterar os existentes. Os elos também são reaproveitados: a cadeia de **matrícula** é `AlunoSemTurmaHandler → TurmaComVagaHandler`, enquanto a de **transferência** reutiliza apenas `TurmaComVagaHandler`, já que o aluno obrigatoriamente possui turma. As regras podem ser testadas isoladamente (`RegrasMatriculaTest`).

```
Matrícula:      AlunoSemTurmaHandler ──▶ TurmaComVagaHandler
Transferência:  TurmaComVagaHandler
```

#### 2. Template Method

* **Onde:** `MatriculaHandler.validar()`, que define o esqueleto do algoritmo, e o método `verificar()`, implementado por cada elo concreto.
* **Função:** fixar na classe base a sequência de passos (executar a verificação do elo atual e, em seguida, chamar o próximo) e deixar para as subclasses apenas o passo que varia.
* **Por que foi utilizado:** evita que cada elo repita a lógica de encaminhar a chamada ao próximo, o que poderia causar uma cadeia quebrada por esquecimento. Cada elo concreto fica restrito à sua regra.

#### 3. Facade

* **Onde:** `SecretariaFacade` (interface) e `SecretariaFacadeImpl`, usados por `SecretariaController`.
* **Função:** oferecer uma interface única e simples para operações que envolvem vários subsistemas: `matricularAluno`, `transferirAluno`, `atribuirProfessor`, `trocarProfessor` e `removerProfessor`. Por trás dela, a fachada coordena `TurmaService`, `AlunoService`, `ProfessorService`, `RegrasMatricula` e `TurmaMapper`.
* **Por que foi utilizado:** as operações da secretaria são fluxos que atravessam várias entidades e regras. Na versão 2.0.0 elas ficavam em uma classe concreta (`SecretariaService`) que devolvia entidades. Com a fachada, o controller fica enxuto e conhece apenas um contrato, a orquestração fica em um único lugar, cada operação roda dentro de uma transação (`@Transactional`), o retorno é feito por DTOs e a camada fica fácil de testar com mocks.

<br><br>
## 📈 Evolução do Projeto

O projeto evoluiu em três versões, partindo de um CRUD básico até uma aplicação organizada em torno de padrões de projeto. Cada versão está marcada por uma *tag* no repositório.

| Versão | Tag | Período | Foco |
| --- | --- | --- | --- |
| **1.0.0** | `inicio` | Nov–Dez/2025 | Fundação: CRUD das entidades |
| **2.0.0** | `funcional` | Nov/2026 | Aplicação funcional: DTOs, exceções, regras de matrícula e PostgreSQL |
| **3.0.0** | `completo` | Nov/2026 | Arquitetura consolidada: Facade, camadas desacopladas e testes |

### Versão 1.0.0 — Fundação

A base do sistema nasceu na disciplina de Programação II, com o cadastro de **Turmas**, **Alunos** e **Professores** organizado em `controller`, `service` e `repository`.

* Banco de dados H2 em memória.
* Entidades anotadas com `@Data` e `@JsonIdentityInfo`, e controllers que devolviam as próprias entidades.
* Primeira versão de uma `SecretariaService` para matrícula e transferência de alunos.
* Tratamento de erros inicial, com `ResourceNotFoundException` e `GlobalExceptionHandler`.
* Sem testes automatizados.

### Versão 2.0.0 — Aplicação funcional

Primeira aplicação de padrões de projeto: a aplicação foi reorganizada para ficar funcional e com regras de negócio explícitas.

* Migração do H2 para o **PostgreSQL**.
* Criação dos **DTOs** (requisição, resposta e resumo) com validação, e dos **Mappers**.
* Hierarquia de exceções (`ApiException`, `ConflictException`, `BusinessRuleException`) e `ErrorResponse` padronizado.
* Regras de matrícula implementadas com **Chain of Responsibility** (e **Template Method** na classe base dos elos), com testes unitários em `RegrasMatriculaTest`.
* **Integração contínua** com GitHub Actions (build e testes em *pushes* e *pull requests* para a `main`).

### Versão 3.0.0 — Arquitetura consolidada

Refatoração por módulo (aluno, professor, turma e secretaria) e fechamento do projeto.

* Aplicação do padrão **Facade** na secretaria (`SecretariaFacade`), com retorno por DTOs.
* Separação dos serviços em **interface e implementação**.
* Padronização das entidades (Lombok sem `@Data`, remoção de `@JsonIdentityInfo`, `equals`/`hashCode` pelo `id` e relacionamentos `LAZY`).
* Endpoints da secretaria padronizados e nova regra para remoção de professor.
* Tratamento de exceções ampliado com `ConstraintViolationException`.
* Configuração explícita do `DataSource` a partir do `.env` e carga de dados iniciais para demonstração.
* Testes unitários de service e controller para Professor e Turma, totalizando **34 testes**.

<br><br>
## 🤝 Contribuição

Sinta-se à vontade para sugerir melhorias, reportar *bugs* ou contribuir com código.

1. Faça um *fork* do projeto.
2. Crie uma nova *branch* para sua funcionalidade (`git checkout -b feature/minha-nova-feature`).
3. Faça o *commit* das suas alterações (`git commit -m 'feat: Adiciona nova funcionalidade X'`).
4. Faça o *push* para a *branch* (`git push origin feature/minha-nova-feature`).
5. Abra um *Pull Request*.

<br><br>
## 🧑‍💻 Autores

Este projeto foi desenvolvido por:

* **[João Barreto](https://github.com/JB-2499)**
* **[Felipe Feliciano](https://github.com/FelipeFelicianoLopes)**
* **[Ediene Gomes](https://github.com/edienegomes)**
* **[Lucas Albuquerque](https://github.com/lucas-allb)** (Trabalhou no desenvolvimento da versão 1.0.0)

<br><br>
## 📄 Licença

Este projeto está licenciado sob a Licença MIT. Consulte o arquivo [LICENSE](LICENSE) para mais detalhes.
