package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;

public class HomePage extends BasePage {

    private static final String BASE_URL = System.getenv().getOrDefault("BASE_URL", "https://demoqa.com");

    private final By elementsCard = By.xpath("//h5[text()='Elements']");
    private final By formsCard = By.xpath("//h5[text()='Forms']");
    private final By alertsFrameWindowsCard = By.xpath("//h5[text()='Alerts, Frame & Windows']");
    private final By widgetsCard = By.xpath("//h5[text()='Widgets']");
    private final By interactionsCard = By.xpath("//h5[text()='Interactions']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get(BASE_URL);
        return this;
    }

    public void goToElements() {
        click(elementsCard);
        System.out.println("Escolhendo a opção de Elementos");
    }

    public void goToForms() {
        click(formsCard);
        System.out.println("Escolhendo a opção de Forms");
    }

    public void goToAlertsFrameWindows() {
        click(alertsFrameWindowsCard);
        System.out.println("Escolhendo a opção de alertsFrameWindowsCard");
    }

    public void goToWidgets() {
        waitForVisibility(widgetsCard).click();
        System.out.println("Escolhendo a opção de Widgets");

    }

    public void goToInteractions() {
        click(interactionsCard);
        System.out.println("Escolhendo a opção de InteractionsCard");
    }

    public void scrollHalfPage() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight/2);");
    }

    public void documentBodySyleZoom(){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.body.style.zoom = '75%'");
    }



}
