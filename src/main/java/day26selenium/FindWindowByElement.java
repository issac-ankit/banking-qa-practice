package day26selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindWindowByElement {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://the-internet.herokuapp.com/windows");
            System.out.println(" Main Title : " + driver.getTitle());

            String mainId = driver.getWindowHandle();

            driver.findElement(By.linkText("Click Here")).click();

            driver.switchTo().window(mainId);

            driver.switchTo().newWindow(WindowType.TAB);
            driver.switchTo().window(mainId);

            driver.switchTo().newWindow(WindowType.TAB);
            driver.switchTo().window(mainId);

            for (String id : driver.getWindowHandles()) {
                if (id.equals(mainId)) continue;
                driver.switchTo().window(id);
                if (driver.findElements(By.tagName("h3")).size() > 0) {
                    System.out.println("Found: " + driver.findElement(By.tagName("h3")).getText());
                    break;
                }

            }
            driver.switchTo().window(mainId);
            System.out.println(driver.getTitle());
        } finally {
            driver.quit();

        }
    }
}
