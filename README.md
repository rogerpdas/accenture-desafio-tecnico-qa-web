# DemoQA Selenium + Cucumber + PageObject (TestNG)

Projeto exemplo com boas práticas para automatizar **https://demoqa.com/** usando:
- Selenium 4 (local via Selenium Manager **ou** remoto via `RemoteWebDriver`)
- Cucumber JVM + **cucumber**
- TestNG (execução **única** ou **paralela**)

**Arquitetura**
(injeção de dependência e reuso dos PageObjects entre Steps)

## Pré-requisitos
- Java 17+
- Maven 3.8+

## Configuração por variáveis de ambiente
- `BROWSER` = `chrome` (padrão), `firefox`, `edge`
- `GRID_URL` = URL do Selenium Grid/serviço remoto (ex.: `http://localhost:4444/wd/hub`).
  - Se **definido**, os testes usam `RemoteWebDriver`.
  - Se **não definido**, será usado o driver local via **Selenium Manager** (sem download manual).
- `HEADLESS` = `true`/`false` (padrão `false`)
- `BASE_URL` = `https://demoqa.com` (padrão)

## Executar testes (execução única) - Maven
```bash
mvn -Dsurefire.suiteXmlFiles=testng-single.xml test
```

## Executar testes (paralelo por cenário) - Maven
```bash
mvn -Dsurefire.suiteXmlFiles=testng-parallel.xml test
```
## Executar em modo Headless - Maven
```
mvn -Dsurefire.suiteXmlFiles=testng-single.xml -Dheadless=true test
```


## Estrutura
- `src/main/java/com/demoqa/core` → fábrica do WebDriver
- `src/main/java/com/demoqa/context` → contexto de teste e gerenciador de PageObjects
- `src/main/java/com/demoqa/pages` → PageObjects: `HomePage`, `ElementsPage`, `FormsPage`, `AlertsFrameWindowsPage`, `WidgetsPage`, `InteractionsPage`
- `src/test/java/com/demoqa/steps` → Steps separados por PageObject
- `src/test/java/com/demoqa/runners` → Runners TestNG (single e parallel)
- `src/test/resources/features` → Feature files (um por tópico da Home)

> O arquivo para Upload do formulário foi inserido no caminho src/test/resources/teste_qa.txt

## Observações sobre os cenários:
**Os cenários implementados nessa automação, foram**:
* AlertsFrameWindows: ✅
* Widgets: ✅
* Forms: ✅

**Faltou implementar**:
* Interactions: ❌
* Elements: ❌
