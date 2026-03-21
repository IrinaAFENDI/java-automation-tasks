package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GoogleResultPage {
    private WebDriver driver;
    private By resultTitleLocator = By.cssSelector("h3") ;
    public GoogleResultPage(WebDriver driver) {
        this.driver = driver;
    }
    public void waitForResult(){
        WebDriverWait wait = new WebDriverWait(driver,
                Duration.ofSeconds(10));
        wait.until(ExpectedConditions
                .presenceOfElementLocated(resultTitleLocator));
    }
    public boolean containsLink(String url){
        return driver.getPageSource().contains(url);
    }
}
