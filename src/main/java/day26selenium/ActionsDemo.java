package day26selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class ActionsDemo {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://the-internet.herokuapp.com/hovers");
            Actions actions = new Actions(driver);
            WebElement user = driver.findElement(By.xpath("(//div[@class='figure'])[1]"));

            actions.moveToElement(user).perform();

            System.out.println(driver.findElement(By.xpath("(//div[@class='figcaption'])[1]/h5")).getText());


            driver.get("https://the-internet.herokuapp.com/context_menu");
            actions.contextClick(driver.findElement(By.id("hot-spot"))).perform();

            Alert alert = driver.switchTo().alert();
            System.out.println(alert.getText());
            alert.accept();
        } finally {
            driver.quit();
        }


    }
}
