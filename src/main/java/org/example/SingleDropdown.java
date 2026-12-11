package org.example;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class SingleDropdown {

        public static void main(String[] args) throws InterruptedException {

            WebDriverManager.chromedriver().setup();
            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
            Thread.sleep(2000);
            Select CourseList =new Select(driver.findElement(By.id("course")));
            CourseList.selectByIndex(2);
            Thread.sleep(2000);
            CourseList.selectByValue("js");
            Thread.sleep(2000);
            CourseList.selectByVisibleText("Python");
            Thread.sleep(2000);

            List<WebElement> courses= CourseList.getOptions();
            for(WebElement course : courses){
                System.out.println(course.getText());
            }

            driver.quit();



    }
}
