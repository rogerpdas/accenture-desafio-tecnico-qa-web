package com.demoqa.core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;
import java.time.Duration;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> TL_DRIVER = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return TL_DRIVER.get();
    }

    public static void setDriver(WebDriver driver) {
        TL_DRIVER.set(driver);
    }

    public static void quitDriver() {
        WebDriver driver = TL_DRIVER.get();
        if (driver != null) {
            driver.quit();
            TL_DRIVER.remove();
        }
    }

    public static WebDriver createDriver() {
        String browser = System.getenv().getOrDefault("BROWSER", "chrome").toLowerCase();
        String gridUrl = System.getenv("GRID_URL");
//        boolean headless = Boolean.parseBoolean(System.getenv().getOrDefault("HEADLESS", "false"));
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        Capabilities options;
        switch (browser) {
            case "firefox":
                FirefoxOptions ff = new FirefoxOptions();
                if (headless) ff.addArguments("-headless");
                options = ff;
                break;
            case "edge":
                EdgeOptions edge = new EdgeOptions();
                if (headless) edge.addArguments("--headless=new");
                options = edge;
                break;
            case "chrome":
            default:
                ChromeOptions chrome = new ChromeOptions();
                if (headless) chrome.addArguments("--headless=new");
                chrome.addArguments("--window-size=1920,1080");
                chrome.addArguments("--disable-gpu");
                chrome.addArguments("--no-sandbox");
                options = chrome;
        }

        WebDriver driver;
        try {
            if (gridUrl != null && !gridUrl.isBlank()) {
                driver = new RemoteWebDriver(new URL(gridUrl), options);
            } else {
                // Local using Selenium Manager (no manual binaries)
                if (options instanceof ChromeOptions) {
                    driver = new org.openqa.selenium.chrome.ChromeDriver((ChromeOptions) options);
                } else if (options instanceof FirefoxOptions) {
                    driver = new org.openqa.selenium.firefox.FirefoxDriver((FirefoxOptions) options);
                } else if (options instanceof EdgeOptions) {
                    driver = new org.openqa.selenium.edge.EdgeDriver((EdgeOptions) options);
                } else {
                    driver = new org.openqa.selenium.chrome.ChromeDriver();
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to create WebDriver: " + e.getMessage(), e);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();

        return driver;
    }
}
