package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.Set;

public class AlertsFrameWindowsPage extends BasePage {

    private final By text = By.xpath("//*[text()='Please select an item from left to start practice.']");
    private final By optionMenuBrowserWindows = By.xpath("//span[contains(text(),'Browser Windows')]");
    private final By btnWindow = By.id("windowButton");


    public AlertsFrameWindowsPage(WebDriver driver) {
        super(driver);
    }

    public void goToOptionMenuBrowserWindows() {
        waitForClickable(optionMenuBrowserWindows).click();
        System.out.println("Acessando a opção do menu - Browser Windows");
    }

    public void goToWindows() {
        waitForClickable(btnWindow).click();
        System.out.println("Clicando no botão New Windows");
    }

    public void validateWindows() {

        try {
            //Chamando metodo privado para Troca de Janela!!!
            changeWindows();
            System.out.println("Realizando a troca do foco para a nova janela");

            //Validar o texto ou elemento na nova janela
            WebElement heading = driver.findElement(By.id("sampleHeading"));
            String textoValidacao = heading.getText();

            // Usando uma asserção para verificar o texto
            Assert.assertEquals(textoValidacao, "This is a sample page");
            System.out.println("Texto validado com sucesso na nova Janela -> This is a sample page");

            // Pausa para visualização
            Thread.sleep(2000);

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }

    public void closeWindows(){

        try{
            // Fechar a nova janela e voltar para a principal
            driver.close();
            System.out.println("Nova Janela fechada!");

            // Pausa para visualização
            Thread.sleep(2000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }


    }


    public void waitForPage() {
        waitVisible(text);
    }
    public void documentBodySyleZoom() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.body.style.zoom = '75%'");
    }

    private void changeWindows(){
        //Mudar de janela!!!
        String janelaPrincipal = driver.getWindowHandle();
        Set<String> todasJanelas = driver.getWindowHandles();

        for (String handle : todasJanelas) {
            if (!handle.equals(janelaPrincipal)) {
                driver.switchTo().window(handle);
                break;
            }
        }
    }
    private void returnFocusToWindow(){
        String janelaPrincipal = driver.getWindowHandle();
        driver.switchTo().window(janelaPrincipal);
    }


}
