package day26selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public class ScreenshotWaitDemo {

    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
            driver.findElement(By.xpath("//button[text()='Start']")).click();
            Wait<WebDriver> wait = new FluentWait<>(driver).
                    withTimeout(Duration.ofSeconds(30)).
                    pollingEvery(Duration.ofSeconds(30)).ignoring(NoSuchElementException.class);

            wait.until(d -> d.findElement(By.id("finish")).isDisplayed());
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(src.toPath(), Paths.get("ScreenShot/login.png"), StandardCopyOption.REPLACE_EXISTING);
        } finally {
            driver.quit();
        }
    }
}
