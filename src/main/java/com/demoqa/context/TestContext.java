package com.demoqa.context;

import com.demoqa.core.DriverFactory;
import org.openqa.selenium.WebDriver;

public class TestContext {

    private WebDriver driver;
    private final PageObjectManager pageObjectManager;

    public TestContext() {
        // Driver will be created in Hooks @Before to isolate per-scenario
        this.pageObjectManager = new PageObjectManager(this);
    }

    public WebDriver getDriver() {
        if (driver == null) {
            driver = DriverFactory.createDriver();
            DriverFactory.setDriver(driver);
        }
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
        DriverFactory.setDriver(driver);
    }

    public PageObjectManager getPageObjectManager() {
        return pageObjectManager;
    }

    public void cleanup() {
        DriverFactory.quitDriver();
        driver = null;
    }
}
