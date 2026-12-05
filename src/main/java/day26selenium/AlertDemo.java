package day26selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertDemo {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://the-internet.herokuapp.com/javascript_alerts");

            WebElement jsAlert = driver.findElement(By.xpath(" //button[contains(text(),'Click for JS Alert')]"));
            jsAlert.click();
            Alert alert = driver.switchTo().alert();     // move into the popup
            System.out.println(alert.getText());          // print its message
            alert.accept();                             // then click OK

            String result = driver.findElement(By.id("result")).getText();
            System.out.println(result);

            WebElement jsConfirm = driver.findElement(By.xpath(" //button[contains(text(),'Click for JS Confirm')]"));
            jsConfirm.click();
            alert = driver.switchTo().alert();
            System.out.println(alert.getText());
            alert.dismiss();
            String result1 = driver.findElement(By.id("result")).getText();
            System.out.println(result1);

            WebElement jsPrompt = driver.findElement(By.xpath(" //button[contains(text(),'Click for JS Prompt')]"));
            jsPrompt.click();
            alert = driver.switchTo().alert();
            alert.sendKeys("Issac");
            alert.accept();
            String result2 = driver.findElement(By.id("result")).getText();
            System.out.println(result2);


        } finally {
            driver.quit();
        }

    }
}
