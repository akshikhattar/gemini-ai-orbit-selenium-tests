package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.Assert;

public class LoginSteps {

    WebDriver driver;

    @Given("user is on login page")
    public void openPage() {
        driver = new ChromeDriver();
        driver.get("http://localhost:8000");
    }

    @When("user enters valid username and valid password")
    public void validLogin() {
        driver.findElement(By.id("username")).sendKeys("GeminiUser");
        driver.findElement(By.id("password")).sendKeys("Password1234");
        driver.findElement(By.xpath("//button[type()='Login'")).click();
    }

    @When("user enters invalid username and valid password")
    public void invalidUsername() {
        driver.findElement(By.id("username")).sendKeys("User123");
        driver.findElement(By.id("password")).sendKeys("Password1234");
        driver.findElement(By.tagName("button")).click();
    }

    @When("user enters valid username and short password")
    public void shortPassword() {
        driver.findElement(By.id("username")).sendKeys("GeminiUser");
        driver.findElement(By.id("password")).sendKeys("Pass12");
        driver.findElement(By.tagName("button")).click();
    }

    @When("user enters valid username and password without number")
    public void passwordWithoutNumber() {
        driver.findElement(By.id("username")).sendKeys("GeminiUser");
        driver.findElement(By.id("password")).sendKeys("PasswordOnly");
        driver.findElement(By.tagName("button")).click();
    }

    @Then("login is successful")
    public void success() {
        Alert alert = driver.switchTo().alert();
        Assert.assertTrue(alert.getText().contains("Login Successful"));
        alert.accept();
        driver.quit();
    }

    @Then("username validation error shown")
    public void usernameError() {
        Assert.assertTrue(driver.findElement(By.id("usernameError")).isDisplayed());
        driver.quit();
    }

    @Then("password validation error shown")
    public void passwordError() {
        Assert.assertTrue(driver.findElement(By.id("passwordError")).isDisplayed());
        driver.quit();
    }
}
