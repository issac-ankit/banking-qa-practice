package day27testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class ParaBankLoginTest {
    WebDriver driver;

    @DataProvider(name = "badLogins")              // the name the test will ask for
    public Object[][] badLoginData() {             // returns a table
        return new Object[][]{
                {"issac", "wrong1"},                 // row 0 → run 1
                {"Ankit", "wrong2"},                 // row 1 → run 2
                {"AnkitIssac", "wrong3"}                  // row 2 → run 3
        };
    }

    @BeforeMethod
    public void beforeMethod() {
        driver = new ChromeDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        System.out.println(driver.getTitle());
    }

    @Test(priority = 1)
    public void homeTitleTest() {
//        Assert.assertEquals(driver.getTitle(), "ParaBank | Welcome | Online Banking", "Home page title is wrong");
        Assert.assertEquals(driver.getTitle(), "ParaBank");

    }

    @Test(priority = 2, dataProvider = "badLogins")
    public void invalidLoginTest(String username, String password) {
        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.cssSelector("input[value='Log In']")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement errorElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("error")));
        String message = errorElement.getText();
        System.out.println("Error message: " + message);
        Assert.assertEquals(driver.getTitle(), "ParaBank | Error", "Invalid login should show the error page");
    }

    @AfterMethod
    public void afterMethod() {
        driver.quit();
    }
}
