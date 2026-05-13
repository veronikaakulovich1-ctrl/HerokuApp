import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class HoversTest {

    WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-infobars");

        driver = new ChromeDriver(options);
    }

    @Test
    public void checkHoversElements() {
        SoftAssert softAssert = new SoftAssert();
        Actions actions = new Actions(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/hovers");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Hovers']")));
        List<WebElement> figures = driver.findElements(By.cssSelector(".figure"));
        for (int i = 0; i < figures.size(); i++) {
            WebElement figure = figures.get(i);
            actions.moveToElement(figure).perform();
            String name = figure.findElement(By.tagName("h5")).getText();
            softAssert.assertTrue(name.contains("user" + (i + 1)));
            WebElement link = figure.findElement(By.tagName("a"));
            link.click();
            String pageSource = driver.getPageSource();
            softAssert.assertFalse(pageSource.contains("404"));
            driver.navigate().back();
        }
        softAssert.assertAll();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
