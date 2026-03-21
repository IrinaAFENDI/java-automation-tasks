package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class GoogleMainPage {
    private WebDriver driver;

    private By searchBoxLocator = By.name("q");
    public GoogleMainPage(WebDriver driver) {
        this.driver = driver;
    }
    public void open() {
        driver.get("https://www.google.com");
    }
    public GoogleResultPage search(String query) {
        WebElement searchBox = driver.findElement(searchBoxLocator);
        searchBox.sendKeys(query);
        searchBox.sendKeys(Keys.RETURN);
        return new GoogleResultPage(driver);
    }
}
