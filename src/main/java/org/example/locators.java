package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class locators {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://github.com/login");
        Thread.sleep(3000);
        hightLight(driver, driver.findElement(By.id("login_field")));
        Thread.sleep(3000);
        hightLight(driver, driver.findElement(By.name("password")));
        Thread.sleep(3000);
        hightLight(driver, driver.findElement(By.className("authFormHeaderTitle__oGeDKl")));
        Thread.sleep(3000);

        hightLight(driver, driver.findElement(By.partialLinkText("Create an")));
        Thread.sleep(3000);
        hightLight(driver, driver.findElement(By.tagName("label")));
        Thread.sleep(3000);
        hightLight(driver, driver.findElement(By.xpath("//label[contains(text(), 'Password')]")));
        Thread.sleep(3000);



    }

    public static void hightLight(WebDriver driver, WebElement element){
        JavascriptExecutor jsExecutor= (JavascriptExecutor) driver;
        jsExecutor.executeScript("arguments[0].setAttribute('style', 'background-color:red');", element);
    }
}
