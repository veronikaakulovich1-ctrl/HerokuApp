import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class InputsTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void checkInputsField() {
        driver.get("https://the-internet.herokuapp.com/inputs");
        driver.findElement(By.tagName("input")).sendKeys("message");
        Assert.assertEquals(driver.findElement(By.tagName("input")).getAttribute("value"), "");
        driver.findElement(By.tagName("input")).clear();
        driver.findElement(By.tagName("input")).sendKeys("&(%&$&%");
        Assert.assertEquals(driver.findElement(By.tagName("input")).getAttribute("value"), "");
        driver.findElement(By.tagName("input")).clear();
        driver.findElement(By.tagName("input")).sendKeys("20");
        Assert.assertEquals(driver.findElement(By.tagName("input")).getAttribute("value"), "20");
        driver.findElement(By.tagName("input")).sendKeys(Keys.ARROW_UP);
        Assert.assertEquals(driver.findElement(By.tagName("input")).getAttribute("value"), "21");
        driver.findElement(By.tagName("input")).sendKeys(Keys.ARROW_DOWN);
        Assert.assertEquals(driver.findElement(By.tagName("input")).getAttribute("value"), "20");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
