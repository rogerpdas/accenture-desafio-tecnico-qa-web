package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ElementsPage extends BasePage {

    private final By header = By.xpath("//div[@class='main-header' and text()='Elements']");

    public ElementsPage(WebDriver driver) {
        super(driver);
    }

    public void waitForPage() {
        waitVisible(header);
    }
}

