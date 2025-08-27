package com.demoqa.pages;

/*
  Não foi possivel obter os dados faker pela dependencia -> com.github.javafaker, com isso estou utilizando os dados mokados entro dos metodos conforme o cenário!!!
*/

import org.openqa.selenium.*;

import java.io.File;
import java.util.*;
import static org.testng.Assert.*;

public class FormsPage extends BasePage {

    private final By text = By.xpath("//*[text()='Please select an item from left to start practice.']");
    private final By optionMenuPracticeForm = By.xpath("//span[text()='Practice Form']");

    private final By inputFirstName = By.id("firstName");
    private final By inputLastName = By.id("lastName");
    private final By inputUserEmail = By.id("userEmail");
    private final By inputUserNumber = By.id("userNumber");

    private final By inputDateOfBirth = By.id("dateOfBirthInput");
    private final By inputDateOfBirthMonth = By.xpath("//*[@id='dateOfBirth']//select[@class='react-datepicker__month-select']");
    private final By inputDateOfBirthYear =  By.xpath("//*[@id='dateOfBirth']//select[@class='react-datepicker__year-select']");
    private final By labelDateOfBirthWeek = By.xpath("//div[text()='Mo' and @class='react-datepicker__day-name']");

    private final By inputSubjects = By.id("subjectsInput");

    private final By stateContainer = By.id("state");
    private final By cityContainer = By.xpath("//div[normalize-space(text())='Select City'][1]");

    private final By textAreaCurrentAddress = By.id("currentAddress");

    private final By btnUploadFile = By.id("uploadPicture");

    private final By btnSubmit = By.id("submit");
    private final By popup = By.id("example-modal-sizes-title-lg");
    private final By btnClosePopup = By.id("closeLargeModal");


    public FormsPage(WebDriver driver) {
        super(driver);
    }

    public void waitForPage() {
        waitVisible(text);
    }

    public void goToOptionMenuForm(){
        click(optionMenuPracticeForm);
        System.out.println("Iniciando preenchimento do formulário");
    }

    public void selectRandomFirstNameLastNameEmail(){

        // Listas de nomes e sobrenomes para serem usados
        List<String> firstNames = Arrays.asList(
                "João", "Maria", "Pedro", "Ana", "Carlos", "Juliana", "Felipe", "Bruna", "Rafael", "Camila"
        );
        List<String> lastNames = Arrays.asList(
                "Silva", "Santos", "Oliveira", "Souza", "Lima", "Pereira", "Ferreira", "Almeida", "Rocha", "Martins"
        );

        // Obter uma instância de Random
        Random random = new Random();

        // 1. Selecionar um nome e um sobrenome aleatoriamente das listas
        String randomFirstName = firstNames.get(random.nextInt(firstNames.size()));
        String randomLastName = lastNames.get(random.nextInt(lastNames.size()));

        // 2. Encontrar os elementos e preenchê-los
        // Inserir a nova data aleatória

        click(inputFirstName);
        driver.findElement(inputFirstName).clear();
        driver.findElement(inputFirstName).sendKeys(randomFirstName);

        click(inputLastName);
        driver.findElement(inputLastName).clear();
        driver.findElement(inputLastName).sendKeys(randomLastName);

        click(inputUserEmail);
        driver.findElement(inputUserEmail).clear();
        driver.findElement(inputUserEmail).sendKeys(randomFirstName+"_"+randomLastName+"@QaTeste.com.br");

    }

    public void selectRandomNumberMobile(){

        Random random = new Random();
        StringBuilder numberSequence = new StringBuilder();

        // 1. Gerar os 10 números e construir a string
        for (int i = 0; i < 10; i++) {
            // Gera um dígito aleatório de 0 a 9
            int randomNumber = random.nextInt(10);
            numberSequence.append(randomNumber);
        }

        // 2. Encontrar o elemento e inserir a string completa
        String finalNumber = numberSequence.toString();
        click(inputUserNumber);
        driver.findElement(inputUserNumber).clear();
        driver.findElement(inputUserNumber).sendKeys(finalNumber);

    }

    public void selectRandomGender(){
        Random random = new Random();
        int opcaoAleatoria = random.nextInt(3) + 1; // nextInt(3) gera de 0 a 2. Somamos 1 para obter de 1 a 3.
        By radioGender = By.xpath("//*[@id='genterWrapper']/div[2]/div[" + opcaoAleatoria + "]/label");
        click(radioGender);
    }

    public void insertDateOfBirth(){
        // 1. Gerar valores aleatórios
        Random random = new Random();

        // Gerar dia aleatório (1 a 28 para evitar erros com fevereiro)
        int day = random.nextInt(28) + 1;
        String formattedDay = String.format("%02d", day);

        // Lista de meses
        List<String> months = Arrays.asList("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec");
        // Gerar mês aleatório
        String month = months.get(random.nextInt(months.size()));

        // Gerar ano aleatório (1970 a 2025)
        int minYear = 1970;
        int maxYear = 2024;
        int year = random.nextInt(maxYear - minYear + 1) + minYear;
        String yearRandom = String.valueOf(year);

        // 3. Executar ações no campo de input

            waitForVisibility(inputDateOfBirth).click();
            waitForVisibility(inputDateOfBirthMonth).click();
            driver.findElement(inputDateOfBirthMonth).sendKeys(month);

            waitForVisibility(inputDateOfBirthYear).click();
            driver.findElement(inputDateOfBirthYear).sendKeys(yearRandom);
            waitForVisibility(labelDateOfBirthWeek).click();
            waitForVisibility(inputDateOfBirthYear).sendKeys(Keys.TAB);
            // Inserir a nova data aleatória
            By labelDateOfBirthDay = By.xpath("//div[text()='"+formattedDay+"'][1]");
            waitForVisibility(labelDateOfBirthDay).click();
//            click(labelDateOfBirthDay);





    }

    public void insertSubjects(){

        click(inputSubjects);
        driver.findElement(inputSubjects).sendKeys("Inserindo um texto qualquer para preenchimento desse input - Teste QA");

    }

    public void selectCheckBoxHobbies(){

        Random random = new Random();

        int check1 = random.nextInt(2);
        int check2 = random.nextInt(2);
        int check3 = random.nextInt(2);

        if(check1 > 0){
            driver.findElement(By.xpath("//label[@for='hobbies-checkbox-1']")).click();
        }
        if (check2 > 0){
            driver.findElement(By.xpath("//label[@for='hobbies-checkbox-2']")).click();
        }
        if (check3 > 0){
            driver.findElement(By.xpath("//label[@for='hobbies-checkbox-3']")).click();
        }
    }

    public void selectStateAndCity(){

        // Mapa que relaciona o nome do estado com um mapa de cidades e seus IDs.
        Map<String, Map<String, String>> stateCityIdMap = Map.of(
                "NCR", Map.of(
                        "Delhi", "react-select-4-option-0",
                        "Gurgaon", "react-select-4-option-1",
                        "Noida", "react-select-4-option-2"
                ),
                "Uttar Pradesh", Map.of(
                        "Agra", "react-select-4-option-0",
                        "Lucknow", "react-select-4-option-1",
                        "Merrut", "react-select-4-option-2"
                ),
                "Haryana", Map.of(
                        "Karnal", "react-select-4-option-0",
                        "Panipat", "react-select-4-option-1"
                ),
                "Rajasthan", Map.of(
                        "Jaipur", "react-select-4-option-0",
                        "Jaiselmer", "react-select-4-option-1"
                )
        );

        // Mapa que relaciona o nome do estado com o ID de sua opção de seleção.
        Map<String, String> stateIds = Map.of(
                "NCR", "react-select-3-option-0",
                "Uttar Pradesh", "react-select-3-option-1",
                "Haryana", "react-select-3-option-2",
                "Rajasthan", "react-select-3-option-3"
        );

        /*
         * Seleciona um estado e uma cidade de forma aleatória usando os IDs.
         */
        // Pega a lista de nomes de estados para a seleção aleatória
        List<String> availableStates = stateIds.keySet().stream().toList();

        // 1. Seleciona um estado aleatório
        Random random = new Random();
        String selectedState = availableStates.get(random.nextInt(availableStates.size()));
        String stateId = stateIds.get(selectedState);
//        System.out.println("Selecionando o estado: " + selectedState);

        // Clica no campo principal de Estado para abrir o dropdown
        waitForVisibility(stateContainer).click();

        try {
            // Clica no elemento de estado usando o ID
            WebElement stateElement =  driver.findElement(By.id(stateId));
            stateElement.click();
//            System.out.println("Estado '" + selectedState + "' clicado com sucesso usando ID: " + stateId);
        } catch (Exception e) {
            System.err.println("Erro ao encontrar ou clicar no estado '" + selectedState + "'. Detalhes: " + e.getMessage());
            return;
        }

        // 2. Seleciona uma cidade aleatória com base no estado escolhido
        Map<String, String> citiesForSelectedState = stateCityIdMap.get(selectedState);
        List<String> cityNames = citiesForSelectedState.keySet().stream().toList();
        String selectedCity = cityNames.get(random.nextInt(cityNames.size()));
        String cityId = citiesForSelectedState.get(selectedCity);
//        System.out.println("Selecionando a cidade: " + selectedCity);
        // Clica no campo principal de Cidade para abrir o dropdown
        driver.findElement(cityContainer).click();

        try {
            // Clica no elemento de cidade usando o ID
            Thread.sleep(2);
            WebElement cityElement = driver.findElement(By.id(cityId));
            cityElement.click();
//            System.out.println("Cidade '" + selectedCity + "' clicada com sucesso usando ID: " + cityId);
        } catch (Exception e) {
            System.err.println("Erro ao encontrar ou clicar na cidade '" + selectedCity + "'. Detalhes: " + e.getMessage());
        }

    }

    public void insertCurrentAddress(){

        List<String> listaEnderecos = Arrays.asList(
                "11741-542 Baltazar Eusébio de Souza - r - Verde Mar",
                "11756-708 Barra Funda - r - Jamaica (Interior)",
                "11755-022 Barretos - r - Gaivota (Interior)",
                "11747-038 Bartira - r - Sabaúna",
                "11755-018 Bastos - r - Gaivota (Interior)",
                "11747-776 Batatais - r - Jd Coronel",
                "11746-712 Batista da Costa - r - Belas Artes",
                "11741-070 Loureiro Júnior, Professor - r - Cpos Eliseos",
                "11750-540 Juriti - r - Cibratel (Chácaras)",
                "11750-468 Juriti - r - S Fernando (Chácaras)",
                "11744-056 Odil Vasques Martinez - r - Aguapeú",
                "11746-188 Odila de Camargo Moreira - r - Cibratel I",
                "11747-110 Neme Silveira Leonel - r - Sabaúna",
                "11742-580 Nerval Leal - r - N Itanhaém (Interior)"
        );

        Random random = new Random();

        int indiceAleatorio = random.nextInt(listaEnderecos.size());

        waitForClickable(textAreaCurrentAddress).click();
        driver.findElement(textAreaCurrentAddress).sendKeys(listaEnderecos.get(indiceAleatorio));

    }

    public void uploadTxt(){

        try {

            String caminhoArquivo = System.getProperty("user.dir") + File.separator + "src" + File.separator + "test" + File.separator + "resources" + File.separator + "teste_qa.txt";
            File arquivo = new File(caminhoArquivo);
            if (!arquivo.exists()) {
                throw new RuntimeException("Arquivo de upload não encontrado: " + caminhoArquivo);
            }

            driver.findElement(btnUploadFile).sendKeys(caminhoArquivo);
            Thread.sleep(3000);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void submitForm(){

    waitForClickable(btnSubmit).click();
    List<WebElement> elemento = driver.findElements(popup);
    assertFalse(elemento.isEmpty(), "❌ PopUp não localizado na pagina");

    waitForClickable(btnClosePopup).sendKeys(Keys.ESCAPE);
        System.out.println("Formulario preenchimento com sucesso");

    }

    public void documentBodySyleZoom(){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.body.style.zoom = '75%'");
    }
    public void scrollHalfPage(int n) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight/"+n+");");
    }

}
