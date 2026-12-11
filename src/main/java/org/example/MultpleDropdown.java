package org.example;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class MultpleDropdown {


        public static void main(String args[]) throws InterruptedException
        {
            WebDriverManager.chromedriver().setup();;
            WebDriver driver = new ChromeDriver();

            driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
            Thread.sleep(2000);
            WebElement IdeElement = driver.findElement(By.id("ide"));
            Select dropdown = new Select(IdeElement);
            dropdown.selectByIndex(0);
            Thread.sleep(2000);
            dropdown.selectByValue("ij");
            Thread.sleep(2000);
            dropdown.selectByVisibleText("NetBeans");
            Thread.sleep(2000);
            dropdown.deselectByVisibleText("NetBeans");
            Thread.sleep(2000);

            List<WebElement> Options= dropdown.getOptions();
            for(WebElement opt: Options)
            {
                System.out.println(opt.getText());
            }

            List<WebElement> SelectedOptions= dropdown.getAllSelectedOptions();
            for(WebElement opt: SelectedOptions){
                System.out.println("Selected Options: "+opt.getText());
            }

            driver.quit();

        }


}
