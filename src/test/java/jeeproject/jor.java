package jeeproject;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(jeeproject.TestListener.class)  // Attach listener
public class jor {

    WebDriver driver;

    @BeforeTest
    public void pre() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.flipkart.com/");
    }

    @Test(priority = 1)
    public void testing() {
        driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']"))
              .sendKeys("mobile");
    }

    @AfterTest
    public void posttest() {
        if (driver != null) {
            driver.quit();
        }
    }

    public WebDriver getDriver() {
        return driver;
    }
}
