package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class WidgetsPage extends BasePage {

    private final By text = By.xpath("//*[text()='Please select an item from left to start practice.']");
    private final By optionMenuProgressBar = By.xpath("//span[text()='Progress Bar']");
    private final By btnStartStopButton = By.xpath("//*[@id='startStopButton']");
    private final By btnReset = By.xpath("//button[text()='Reset']");
    private final By progressBar = By.xpath("//*[@id='progressBar']/div");

    public WidgetsPage(WebDriver driver) {
        super(driver);
    }

    public void waitForPage() {
        waitVisible(text);
    }

    public void goToOptionMenuProgressBar(){
        click(optionMenuProgressBar);
        System.out.println("Iniciando fluxo com ProgressBar");
    }

    public int verifyStatusProgressBar(){

        //Iniciando a barra de progresso
        click(btnStartStopButton);
        int progressValue = 0;

        // Loop para monitorar o progresso
        try {

            while (true) {
                Thread.sleep(100);
                String value = waitForVisibility(progressBar).getAttribute("aria-valuenow");
                progressValue = Integer.parseInt(value);
                if(progressValue >= 10 ){
                    click(btnStartStopButton);
                    break;
                }
            }
            //ThThread.sleep apenas para visualização dos testes.
            Thread.sleep(2500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return progressValue;
    }

    public void verifyStatusProgressBarStartFullPorcent(){

        //Iniciando a barra de progresso
        click(btnStartStopButton);
        int progressValue = 0;

        // Loop para monitorar o progresso, quando chegar 100% clico no botão de reset
        try {

            while (progressValue <= 100) {
                Thread.sleep(250); // Espera 0.25 segundo
                String value = waitForVisibility(progressBar).getAttribute("aria-valuenow");
                progressValue = Integer.parseInt(value);
                if(progressValue == 100 ){
                    click(btnReset);
                    break;
                }
            }
            //ThThread.sleep apenas para visualização dos testes.
            Thread.sleep(1500);
            System.out.println("Fluxo e validações concluido com sucesso - ProgressBar");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void documentBodySyleZoom(){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.body.style.zoom = '75%'");
    }

    public void scrollHalfPage() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight/2);");
    }

}
