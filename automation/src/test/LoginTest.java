import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.Test;
import org.junit.After;
import org.junit.Before;

public class LoginTest {

    WebDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void validLoginTest() {
        driver.get("https://example-login-page.demo");

        WebElement username = driver.findElement(By.id("user"));
        WebElement password = driver.findElement(By.id("pass"));
        WebElement loginBtn = driver.findElement(By.id("loginButton"));

        username.sendKeys("testuser");
        password.sendKeys("password123");
        loginBtn.click();
    }

    @Test
    public void invalidLoginTest() {
        driver.get("https://example-login-page.demo");

        WebElement username = driver.findElement(By.id("user"));
        WebElement password = driver.findElement(By.id("pass"));
        WebElement loginBtn = driver.findElement(By.id("loginButton"));

        username.sendKeys("wronguser");
        password.sendKeys("wrongpass");
        loginBtn.click();

        WebElement errorMsg = driver.findElement(By.id("error"));
        System.out.println("Error message displayed: " + errorMsg.getText());
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}