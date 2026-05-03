import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class CheckboxTest {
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
    public void checkCheckboxes() {
        driver.get("https://the-internet.herokuapp.com/checkboxes");
        WebElement element = driver.findElements(By.cssSelector("input[type='checkbox']")).get(0);
        Assert.assertFalse(element.isSelected(), "First checkbox is unchecked");
        element.click();
        Assert.assertTrue(element.isSelected(), "First checkbox is selected");
        WebElement secondElement = driver.findElements(By.cssSelector("input[type='checkbox']")).get(1);
        Assert.assertTrue(secondElement.isSelected(), "Second checkbox is selected");
        secondElement.click();
        Assert.assertFalse(secondElement.isSelected(), "Second checkbox is unchecked");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
