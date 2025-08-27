package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InteractionsPage extends BasePage {

    private final By header = By.xpath("//div[@class='main-header' and text()='Interactions']");

    public InteractionsPage(WebDriver driver) {
        super(driver);
    }

    public void waitForPage() {
        waitVisible(header);
    }
}
