package day26selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameDemo {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://the-internet.herokuapp.com/iframe");
            System.out.println(driver.findElement(By.tagName("h3")).getText());


            driver.switchTo().frame("mce_0_ifr");
            System.out.println(driver.findElement(By.id("tinymce")).getText());

            driver.switchTo().defaultContent();
            System.out.println(driver.findElement(By.tagName("h3")).getText());
        } finally {
            {
                driver.quit();
            }
        }


    }
}
