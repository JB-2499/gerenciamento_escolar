# Gerenciamento Escolar

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)

## 📝 Descrição do Projeto

Este repositório contém o projeto final da disciplina de Programação II, que consiste em um sistema para o **Gerenciamento de uma Escola**.

O sistema foi desenvolvido para facilitar a administração de dados essenciais, oferecendo uma plataforma para o cadastro e controle das principais entidades de um ambiente educacional: **Turmas**, **Alunos** e **Professores**.

A versão 2.0.0 apresenta melhorias na organização da aplicação, incluindo a utilização de DTOs, tratamento global de exceções, regras de negócio para matrículas e integração com o banco de dados PostgreSQL.

## ✨ Funcionalidades Principais

O sistema permite a gestão das seguintes entidades:

* **Turmas:** Cadastro e manutenção das turmas da escola.
* **Alunos:** Registro e gerenciamento dos estudantes, incluindo sua alocação em turmas.
* **Professores:** Cadastro e gerenciamento das informações dos docentes.
* **Matrículas:** Aplicação de regras de negócio para controlar a matrícula de alunos nas turmas.
* **Tratamento de Exceções:** Respostas padronizadas para erros e situações excepcionais da aplicação.

## 🛠️ Tecnologias Utilizadas

* **Linguagem de Programação:** Java 21
* **Framework:** Spring Boot 3.5.7
* **Sistema de Build:** Gradle
* **Banco de Dados:** PostgreSQL
* **Testes:** JUnit
* **Integração Contínua:** GitHub Actions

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

   Certifique-se de que o PostgreSQL esteja instalado e em execução. Crie o banco de dados e configure as credenciais de conexão de acordo com as propriedades de configuração da aplicação.

4. **Compile e execute o sistema usando o Gradle:**

   **Em sistemas Linux/macOS:**

   ```bash
   ./gradlew bootRun
   ```

   **Em sistemas Windows:**

   ```bash
   .\gradlew.bat bootRun
   ```

5. **Para executar os testes:**

   **Em sistemas Linux/macOS:**

   ```bash
   ./gradlew test
   ```

   **Em sistemas Windows:**

   ```bash
   .\gradlew.bat test
   ```

## 🤝 Contribuição

Sinta-se à vontade para sugerir melhorias, reportar *bugs* ou contribuir com código.

1. Faça um *fork* do projeto.
2. Crie uma nova *branch* para sua funcionalidade (`git checkout -b feature/minha-nova-feature`).
3. Faça o *commit* das suas alterações (`git commit -m 'feat: Adiciona nova funcionalidade X'`).
4. Faça o *push* para a *branch* (`git push origin feature/minha-nova-feature`).
5. Abra um *Pull Request*.

## 🧑‍💻 Autores

Este projeto foi desenvolvido por:

* **[João Barreto](https://github.com/JB-2499)**
* **[Felipe Feliciano](https://github.com/FelipeFelicianoLopes)**
* **[Ediene Gomes](https://github.com/edienegomes)**
* **[Lucas Albuquerque](https://github.com/lucas-allb)** (Trabalhou no desenvolvimento da versão 1.0.0)

## 📄 Licença

Este projeto está licenciado sob a Licença MIT. Consulte o arquivo [LICENSE](LICENSE) para mais detalhes.
