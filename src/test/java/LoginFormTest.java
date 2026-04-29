
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import org.testng.Assert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.By;


public class LoginFormTest {

    public String waitForMessage(WebDriver driver){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement flashMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
        return flashMessage.getText();
    }

    public boolean preCheck(WebDriver driver){
        String text = driver.findElement(By.tagName("h2")).getText();
        // assert text.equals("Login Page");
        Assert.assertTrue(text.equals("Login Page"),"Page not loaded yet.");

        // If all the required element is present ?
        boolean userNameVisible = driver.findElement(By.id("username")).isDisplayed();
        // Assert.assertTrue(userNameVisible, "user name input is not displayed");

        boolean passInputVisible = driver.findElement(By.id("password")).isDisplayed();
        // Assert.assertTrue(passInputVisible, "password input is not displayed");

        boolean buttonPresent = driver.findElement(By.xpath("//button/i")).isDisplayed();
        // Assert.assertTrue(buttonPresent, "Button is not visible");
        return userNameVisible && passInputVisible && buttonPresent;
    }
    
    @Test(groups = "corrUserPass")
    public void correctUserPass(){
        WebDriver driver = new ChromeDriver();
        String user_name = "tomsmith";
        String password = "SuperSecretPassword!";
        driver.get("https://the-internet.herokuapp.com/login");

        boolean pre_check = preCheck(driver);
        Assert.assertTrue(pre_check, " Precheck check failed");

        // check if can login with correct username and password
        WebElement user = driver.findElement(By.id("username"));
        WebElement pass = driver.findElement(By.id("password"));

        user.sendKeys(user_name);
        pass.sendKeys(password);

        // click on button
        driver.findElement(By.className("radius")).click();
        String flash_msg = waitForMessage(driver);

        Assert.assertTrue(flash_msg.contains("You logged into a secure area!"));
        driver.quit();
    }

     @Test(groups = "corrUserPass")
    public void wrongUserCorrPass(){
        WebDriver driver = new ChromeDriver();
        String user_name = "username";
        String password = "SuperSecretPassword!";
        driver.get("https://the-internet.herokuapp.com/login");

        boolean pre_check = preCheck(driver);
        Assert.assertTrue(pre_check, " Precheck check failed");

        // check if can login with correct username and password

        WebElement user = driver.findElement(By.id("username"));
        WebElement pass = driver.findElement(By.id("password"));

        user.sendKeys(user_name);
        pass.sendKeys(password);

        // click on button
        driver.findElement(By.className("radius")).click();
        String flash_msg = waitForMessage(driver);

        // String flash_msg = driver.findElement(By.id("flash")).getText();
        Assert.assertTrue(flash_msg.contains("Your username is invalid!"));
        driver.quit();
    }

    @Test
    public void CorrUserWrongPass(){
        WebDriver driver = new ChromeDriver();
        String user_name = "tomsmith";
        String password = "password";
        driver.get("https://the-internet.herokuapp.com/login");

        boolean pre_check = preCheck(driver);
        Assert.assertTrue(pre_check, " Precheck check failed");

        // check if can login with correct username and password

       WebElement user = driver.findElement(By.id("username"));
        WebElement pass = driver.findElement(By.id("password"));

        user.sendKeys(user_name);
        pass.sendKeys(password);

        // click on button
        driver.findElement(By.className("radius")).click();
        String flash_msg = waitForMessage(driver);

        // String flash_msg = driver.findElement(By.id("flash")).getText();
        Assert.assertTrue(flash_msg.contains("Your password is invalid!"));
        driver.quit();
    }

    @Test 
    public void wrongUserWrongPass(){
        WebDriver driver = new ChromeDriver();
        String user_name = "abcde";
        String password = "abcde";
        driver.get("https://the-internet.herokuapp.com/login");

        boolean pre_check = preCheck(driver);
        Assert.assertTrue(pre_check, " Precheck check failed");

        // check if can login with correct username and password

        WebElement user = driver.findElement(By.id("username"));
        WebElement pass = driver.findElement(By.id("password"));

        user.sendKeys(user_name);
        pass.sendKeys(password);

        // click on button
        driver.findElement(By.className("radius")).click();
        String flash_msg = waitForMessage(driver);

        // String flash_msg = driver.findElement(By.id("flash")).getText();
        Assert.assertTrue(flash_msg.contains("Your username is invalid!"));
        driver.quit();
    }

    @Test
    public void emptyUserPass(){
        WebDriver driver = new ChromeDriver();
        String user_name = "";
        String password = "";
        driver.get("https://the-internet.herokuapp.com/login");

        boolean pre_check = preCheck(driver);
        Assert.assertTrue(pre_check, " Precheck check failed");

        // click on button
        driver.findElement(By.className("radius")).click();
        String flash_msg = waitForMessage(driver);

        //String flash_msg = driver.findElement(By.id("flash")).getText();
        Assert.assertTrue(flash_msg.contains("Your username is invalid!"));
        driver.quit();
    }
}
