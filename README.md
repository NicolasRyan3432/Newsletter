# NEWSLETTER

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![GPLv3](https://img.shields.io/badge/License-GPLv3-blue?style=for-the-badge)

Trabalho de conclusão da disciplina de Padrões de Projeto.
Um sistema em linha de comando (CLI) desenvolvido para simular o funcionamento e a distribuição de uma newsletter.

--- 

## ⚒️ Tecnologias e Padrões Utilizados

- **Java 21 & Maven** &rarr; como linguagem principal e gerenciador de dependências e build. 
- **Padrões de Projeto (GoF)**:
  - **Factory Method**: Define a interface de criação objetos, delegando às subclasses a instanciação concreta das publicações.
  - **Composite**: Permite compor publicações simples e compostas em árvores hierárquicas, tratando-as de forma uniforme.
  - **Observer** &rarr; Notifica automaticamente todos os assinantes cadastrados sempre que uma nova publicação é lançada.

---

## 🚀 Como executar

### Pré-requisitos

- Java Development Kit (JDK) 21 instalado
- Apache Maven (ou utilize o `mvnw` incluso)

### Passos
1. Clone o repositório: 
```shell
git clone https://github.com/NicolasRyan3432/Newsletter.git
cd newsletter
```
2. Compile o projeto:
```shell
mvn clean compile    
```
3. Execute a aplicação
```shell
mvn exec:java -Dexec.mainClass="com.seuprojeto.Main"
```
(Ou execute o arquivo .jar gerado em `target/` após `mvn package`)

## 📋 Licença
- Este projeto está sob a licença [GNU GPLv3](https://www.gnu.org/licenses/gpl-3.0.en.html#license-text).