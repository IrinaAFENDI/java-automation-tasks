package com.example;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class GoogleSearchTest {
    private static final Logger log = LoggerFactory.getLogger(FirstSeleniumTest.class);

    @Test
    public  void searchSeleniumOnGoogle() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");

        WebDriver driver = new ChromeDriver(options);

        try {
            GoogleMainPage mainPage = new GoogleMainPage(driver);
            mainPage.open();
            log.info("открыта главная страница Google");
            GoogleResultPage resultPage = mainPage.search("Selenium");
            log.info("ПОиск выполнен");
            resultPage.waitForResult();
            boolean found = resultPage.containsLink("selenium.dev");
            assertTrue(found, "На странице нет ссылки на selenium.dev");
            log.info("Тест пройден ,ссылка на selenium.dev");
        } finally {
                driver.quit();
                log.info("Браузер закрыт");

        }

//  *код до переделки*      driver.get("https://www.google.com");
//
//
//        log.info("Google Search Page" + driver.getTitle());
//
//
//        WebElement searchBox = driver.findElement(By.name("q"));
//
//        searchBox.sendKeys("Selenium");
//        searchBox.sendKeys(Keys.RETURN);
//        WebDriverWait wait = new WebDriverWait(driver,
//                Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("h3")));
//        String pageSource = driver.getPageSource();
//        assertTrue(pageSource.contains("selenium.dev"),
//                "На странице не ссылке на selenium.dev ");
//        log.info("Закрываем браузер");
//        driver.quit();
//        log.info("Браузер закрыт" );

    }

}
