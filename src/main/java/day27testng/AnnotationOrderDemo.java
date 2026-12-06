package day27testng;

import org.testng.annotations.*;

public class AnnotationOrderDemo {

    @BeforeSuite
    public void beforeSuite() {
        System.out.println("1. BeforeSuite  - once, before everything");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("2. BeforeTest");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("3. BeforeClass  - once for this class (open browser)");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("   4. BeforeMethod - before EACH test (go to login page)");
    }

    @Test(priority = 1)
    public void depositTest() {
        System.out.println("      >> TEST: deposit");
    }

    @Test(priority = 2)
    public void withdrawTest() {
        System.out.println("      >> TEST: withdraw");
    }

    @Test(priority = 3)
    public void transferTest() {
        System.out.println("      >> TEST: transfer");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("   5. AfterMethod  - after EACH test (screenshot if failed)");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("6. AfterClass   - once (close browser)");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("7. AfterTest");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("8. AfterSuite   - once, after everything (send report)");
    }
}