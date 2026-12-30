![Java](https://img.shields.io/badge/Java-25-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-4.x-43B02A?style=for-the-badge&logo=selenium&logoColor=white)
![JUnit 5](https://img.shields.io/badge/JUnit-5-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![Cucumber](https://img.shields.io/badge/Cucumber-BDD-23D96C?style=for-the-badge&logo=cucumber&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ_IDEA-IDE-000000?style=for-the-badge&logo=intellijidea&logoColor=white)
![Testes](https://img.shields.io/badge/Testes-Passando-brightgreen?style=for-the-badge&logo=checkmarx&logoColor=white)

# 🧪 selenium-northwind

Automação de testes web com **Selenium 4**, **Java** e **JUnit 5**, aplicada a uma aplicação real de gestão de produtos: frontend e API Node hospedados na **Vercel**, com banco de dados **Supabase**.

---

## 📑 Índice

- [Sobre o projeto](#-sobre-o-projeto)
- [Cobertura de testes](#-cobertura-de-testes)
- [Stack](#-stack)
- [Estrutura do projeto](#-estrutura-do-projeto)
- [Como executar](#-como-executar)
- [Evidências](#-evidências)
- [Relatório](#-relatório)
- [IA aplicada aos testes](#-ia-aplicada-aos-testes)
- [Aprendizados](#-aprendizados)
- [Autor](#-autor)

---

## 🎯 Sobre o projeto

Este projeto nasceu da vontade de sair da teoria e **testar uma aplicação de verdade**, não apenas páginas de exemplo. A aplicação alvo é um sistema de gestão de produtos com fluxo completo: login, cadastro, listagem, exclusão e categorias, com comunicação entre frontend, API em Node e persistência no Supabase.

Isso trouxe desafios próximos do dia a dia de um QA: dados reais sendo gravados e removidos, tempos de resposta de rede, sincronização de elementos na tela e a necessidade de **registrar evidências** quando algo falha.

**Por que foi feito assim?**

- **Selenium 4 + Selenium Manager:** dispensa o download manual de drivers e deixa o setup mais simples para quem clona o projeto.
- **JUnit 5:** estrutura de testes moderna, com ciclo de vida claro (`@BeforeEach`, `@AfterEach`) e boa integração com o Maven.
- **BaseTest sem Page Object:** escolhi concentrar a configuração do navegador e o reuso em uma classe base, mantendo os testes diretos e fáceis de ler. É uma decisão consciente de simplicidade para este escopo.
- **Evidências automáticas:** toda falha gera um screenshot, o que facilita a análise sem precisar reexecutar o teste.

[⬆ Voltar ao topo](#-selenium-northwind)

---

## ✅ Cobertura de testes

| Módulo | O que é validado |
|---|---|
| **Login** | Cenários positivos (credenciais válidas) e negativos (credenciais inválidas, campos vazios) |
| **Produtos** | Cadastro, listagem e exclusão de produtos |
| **Categorias** | Fluxos relacionados às categorias de produtos |

**Recursos transversais**

- 📸 Screenshot automático em caso de falha
- 📊 Relatórios HTML gerados pelo Maven Surefire
- ♻️ `BaseTest` para reaproveitar setup e teardown
- 🤖 IA usada na geração e revisão dos testes
- 🪵 Logs com Logback

[⬆ Voltar ao topo](#-selenium-northwind)

---

## 🛠️ Stack

| Tecnologia | Badge | Uso no projeto |
|---|---|---|
| **Java JDK 25** | ![Java](https://img.shields.io/badge/Java-25-orange?style=flat-square&logo=openjdk&logoColor=white) | Linguagem principal |
| **Selenium 4.x** | ![Selenium](https://img.shields.io/badge/Selenium-4.x-43B02A?style=flat-square&logo=selenium&logoColor=white) | Automação do navegador (com Selenium Manager) |
| **JUnit 5** | ![JUnit5](https://img.shields.io/badge/JUnit-5-25A162?style=flat-square&logo=junit5&logoColor=white) | Framework de testes e asserções |
| **Cucumber** | ![Cucumber](https://img.shields.io/badge/Cucumber-BDD-23D96C?style=flat-square&logo=cucumber&logoColor=white) | Cenários BDD em Gherkin e execução pelo JUnit Platform |
| **Maven + Surefire** | ![Maven](https://img.shields.io/badge/Maven-Surefire-C71A36?style=flat-square&logo=apachemaven&logoColor=white) | Build, dependências e relatórios |
| **IntelliJ IDEA** | ![IntelliJ](https://img.shields.io/badge/IntelliJ_IDEA-000000?style=flat-square&logo=intellijidea&logoColor=white) | IDE de desenvolvimento |
| **Git e GitHub** | ![GitHub](https://img.shields.io/badge/Git_&_GitHub-181717?style=flat-square&logo=github&logoColor=white) | Versionamento e portfólio |
| **Katalon Recorder** | ![Katalon](https://img.shields.io/badge/Katalon_Recorder-Prototipação-1CBF73?style=flat-square&logo=katalon&logoColor=white) | Gravação inicial dos fluxos para apoiar os seletores |
| **Azure DevOps** | ![Azure DevOps](https://img.shields.io/badge/Azure_DevOps-Gestão-0078D7?style=flat-square&logo=azuredevops&logoColor=white) | Organização e acompanhamento das atividades |
| **Logback** | ![Logback](https://img.shields.io/badge/Logback-Logs-4A4A4A?style=flat-square&logo=apache&logoColor=white) | Registro de logs da execução |

**Aplicação testada:** Vercel (frontend + API Node) e Supabase (banco de dados).

[⬆ Voltar ao topo](#-selenium-northwind)

---

## 📁 Estrutura do projeto

```
selenium-northwind/
├── src/
│   └── test/
│       ├── java/app/vercel/northwind/tests/login/
│       │   ├── base/BaseTest.java
│       │   ├── category/
│       │   │   ├── CategoryStepDefinitions.java
│       │   │   ├── CategoryTest.java
│       │   │   └── RunCucumberTest.java
│       │   └── utils/
│       └── resources/features/
│           └── categorias.feature
├── evidencias/              ← screenshots de falha
├── docs/
│   └── report/              ← print do relatório Surefire
├── target/
│   └── surefire-reports/    ← relatórios HTML gerados pelo Maven
└── pom.xml
```

| Arquivo | Responsabilidade |
|---|---|
| `BaseTest.java` | Inicializa e encerra o navegador |
| `CategoryStepDefinitions.java` | Implementa os passos Cucumber dos cenários de categorias |
| `categorias.feature` | Especificação Gherkin dos cenários de categorias |
| `RunCucumberTest.java` | Runner Cucumber para o JUnit Platform |

[⬆ Voltar ao topo](#-selenium-northwind)

---

## ▶️ Como executar

### Pré-requisitos

- [Java JDK 25](https://jdk.java.net/) instalado e configurado no `PATH`
- [Maven](https://maven.apache.org/download.cgi) instalado (ou o Maven embutido do IntelliJ)
- Navegador **Google Chrome** atualizado
- [Git](https://git-scm.com/) para clonar o repositório
- Conexão com a internet (a aplicação testada está hospedada na nuvem)

> 💡 Não é necessário baixar o ChromeDriver manualmente: o **Selenium Manager** cuida disso automaticamente.

### Passo a passo

**1. Clone o repositório**

```bash
git clone https://github.com/dczeferino/selenium-northwind
cd selenium-northwind
```

**2. Verifique as versões instaladas**

```bash
java -version
mvn -version
```

**3. Baixe as dependências e compile**

```bash
mvn clean compile
```

**4. Execute todos os testes**

```bash
mvn clean test
```

**5. Execute apenas uma classe de teste**

```bash
mvn test -Dtest=LoginTest
mvn test -Dtest=ProdutosTest
mvn test -Dtest=CategoriaTest
```

**6. Execute um método específico**

```bash
mvn test -Dtest=LoginTest#nomeDoMetodo
```

### Executando cenários Cucumber

Os cenários Gherkin ficam em `src/test/resources/features/`. Para executar as features:

```bash
mvn test -Dtest=RunCucumberTest
```

O relatório HTML do Cucumber é gerado em `target/cucumber-reports/cucumber.html`.
O cenário marcado com `@ignore` é excluído da execução pelo runner.

### Executando pelo IntelliJ IDEA

1. Abra o projeto (`File > Open` e selecione a pasta).
2. Aguarde o Maven importar as dependências.
3. Clique com o botão direito em uma classe de teste ou na pasta `src/test/java`.
4. Selecione **Run**.

[⬆ Voltar ao topo](#-selenium-northwind)

---

## 📸 Evidências

Quando um teste falha, o projeto salva automaticamente um **screenshot** na pasta `evidencias/`. Isso permite entender o estado da tela no momento do erro sem precisar reexecutar o teste.

**Como adicionar suas evidências ao README**

1. Execute os testes e, se houver falhas, localize os arquivos em `evidencias/`.
2. Confira se os prints estão na pasta `evidencias/` do repositório.
3. Referencie as imagens aqui, seguindo o modelo:

```markdown
![Falha no login](evidencias/nome-do-print.png)
```

**Exemplo de como ficará:**

<!-- Substitua pelos nomes reais dos seus arquivos -->
<!-- ![Falha no login](evidencias/login_falha.png) -->
<!-- ![Falha no cadastro de produto](evidencias/produto_falha.png) -->

> 📌 Dica: use nomes descritivos nos arquivos (por exemplo, `login_senha_invalida.png`) para facilitar a leitura do portfólio.

[⬆ Voltar ao topo](#-selenium-northwind)

---

## 📊 Relatório

O **Maven Surefire** gera os relatórios brutos em `target/surefire-reports/` (arquivos XML e TXT). O relatório HTML é gerado automaticamente ao executar a fase `verify`.

**Como gerar e visualizar**

```bash
mvn clean verify
```

Abra `target/site/surefire-report.html` no navegador. Se você já executou os testes e quiser gerar apenas o HTML, use:

```bash
mvn surefire-report:report
```

Esse comando também grava o resultado em `target/site/surefire-report.html`.

**Como adicionar o print ao README**

1. Abra o relatório no navegador e tire um print da tela.
2. Salve a imagem em `docs/report/` (por exemplo, `docs/report/surefire-report.png`).
3. Referencie aqui:

```markdown
![Relatório Surefire](docs/report/surefire-report.png)
```

**Exemplo de como ficará:**

<!-- ![Relatório Surefire](docs/report/surefire-report.png) -->

[⬆ Voltar ao topo](#-selenium-northwind)

---

## 🤖 IA aplicada aos testes

Usei inteligência artificial como **apoio** ao desenvolvimento dos testes, sempre com revisão minha:

- **Geração:** sugestão de cenários e estrutura inicial de testes
- **Revisão:** análise de seletores, esperas e legibilidade do código
- **Melhoria contínua:** ideias de casos negativos e de borda

A IA acelera o trabalho, mas a responsabilidade pela qualidade continua sendo do QA: cada teste foi lido, executado e validado antes de entrar no projeto.

[⬆ Voltar ao topo](#-selenium-northwind)

---

## 💡 Aprendizados

- Como estruturar um projeto Selenium com Maven e JUnit 5 do zero
- Uso do Selenium Manager para simplificar o setup do driver
- Importância de esperas bem planejadas em aplicações com API e banco na nuvem
- Captura automática de evidências para facilitar a análise de falhas
- Reuso de código com `BaseTest`, sem depender de Page Object
- Geração e leitura de relatórios com Maven Surefire
- Uso responsável de IA como ferramenta de produtividade em testes

[⬆ Voltar ao topo](#-selenium-northwind)

---

## 👤 Autor

Desenvolvido por **Seu Nome** como parte da minha jornada em QA e automação de testes.

[![LinkedIn](https://img.shields.io/badge/LinkedIn-Conectar-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/seu-perfil)
[![GitHub](https://img.shields.io/badge/GitHub-Seguir-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/SEU-USUARIO)

[⬆ Voltar ao topo](#-selenium-northwind)
