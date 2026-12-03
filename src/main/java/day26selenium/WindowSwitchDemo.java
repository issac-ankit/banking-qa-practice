package day26selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowSwitchDemo {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://the-internet.herokuapp.com/windows");
            System.out.println(" Main Title : " + driver.getTitle());

            String mainId = driver.getWindowHandle();

            driver.findElement(By.linkText("Click Here")).click();

            for (String id : driver.getWindowHandles()) {
                if (!id.equals(mainId)) {
                    driver.switchTo().window(id);
                    System.out.println(driver.findElement(By.tagName("h3")).getText());
                    System.out.println(" Child window : " + driver.getTitle());
                    driver.close();

                }
            }

            driver.switchTo().window(mainId);
            System.out.println("Back to main title: " + driver.getTitle());
        } finally {
            driver.quit();
        }

    }

}

