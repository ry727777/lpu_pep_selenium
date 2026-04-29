
import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.By.ById;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.*;
import org.testng.Assert;
import org.openqa.selenium.support.ui.Select;
import java.util.*;


public class DropDownTest {

    WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setup(){
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test(groups = "dropdown")
    public void dropdowntest(){
        // logic part
        driver.get("https://the-internet.herokuapp.com/dropdown");
        String text = driver.findElement(By.tagName("h3")).getText();
        assert text.equals("Dropdown List");

        WebElement drodownElement = driver.findElement(By.id("dropdown"));
        Select dropdown = new Select(drodownElement);

        String text1 = dropdown.getFirstSelectedOption().getText();
        Assert.assertTrue(text1.equals("Please select an option"));

        dropdown.selectByVisibleText("Option 1");
        text1 = dropdown.getFirstSelectedOption().getText();
        Assert.assertTrue(text.equals("Option 1"));

        dropdown.selectByValue("2");
        text1 = dropdown.getFirstSelectedOption().getText();
        Assert.assertTrue(text.equals("Option 2"));
    }

    @Test(groups = "AddRemove")
    public void AddRemoveEle(){
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");

        // verify if the page loaded
        String text = driver.findElement(By.tagName("h3")).getText();
        Assert.assertEquals(text, "Add/Remove Elements", "Page noe loaded yet");

        WebElement button = driver.findElement(By.xpath("//button[text()=\"Add Element\"]"));
        boolean isPre = button.isDisplayed();
        Assert.assertTrue(isPre,"Button is not present");

        // click the button five time
        for(int i=0; i<5; i++){
            button.click();
        }

        // Verify Delete button count is 5 also
        List<WebElement> deleteBtn  = driver.findElements(By.className("added-manually"));
        int  count_DeleBtn = deleteBtn.size();
        assert count_DeleBtn == 5;

        for(int i=0; i<3; i++){
            deleteBtn.get(i).click();
        }

        // Delete count button = 2
        deleteBtn  = driver.findElements(By.className("added-manually"));
        count_DeleBtn = deleteBtn.size();
        assert count_DeleBtn == 2;

    }

    @Test
    public void fileUpload(){
        driver.get("https://the-internet.herokuapp.com/upload");
        String text = driver.findElement(By.tagName("h3")).getText();
        assert text.equals("File Uploader");

        WebElement upload = driver.findElement(By.id("file-upload"));
        Assert.assertTrue(upload.isDisplayed(), "Upload button is not visible");

        String filepath = "C:\\Users\\rahul\\OneDrive\\Desktop\\dsa-practice\\code_force\\Binary_search\\FastSearch";
        // upload the file
        upload.sendKeys(filepath);

        WebElement fileUpload = driver.findElement(By.id("file-submit"));
        assert fileUpload.isDisplayed();

        fileUpload.click();

        // check 
        text = driver.findElement(By.tagName("h3")).getText();
        assert text.equals("File Uploaded!");

        text = driver.findElement(By.id("uploaded-files")).getText();
        assert text.equals("FastSearch");


    }

    @Test(groups = "checkboxes")
    public void checkBox(){
        driver.get("https://the-internet.herokuapp.com/checkboxes");
        String text = driver.findElement(By.tagName("h3")).getText();
        assert text.equals("Checkboxes");

        WebElement checkbox1 = driver.findElement(By.xpath("//form/input[1]"));
        WebElement checkbox2 = driver.findElement(By.xpath("//form/input[2]"));

        // By default check box 2 should be selected
        boolean isSele = checkbox2.isSelected();
        Assert.assertTrue(isSele, "Checkbox 2 is not selected by default");

        checkbox2.click();
        isSele = checkbox2.isSelected();
        Assert.assertFalse(isSele, "Checkbox 2 should unchecked");

        checkbox1.click();
        isSele = checkbox1.isSelected();
        Assert.assertTrue(isSele, "Checkbox 1 is not selected by default");

        checkbox2.click();

        boolean bothSele = checkbox1.isSelected() && checkbox2.isSelected();
        Assert.assertTrue(isSele, "Checkbox 1 and Checkbox 2 both should be selected");

        // uncheck both
        checkbox1.click();
        checkbox2.click();

        bothSele = checkbox1.isSelected() || checkbox2.isSelected();
        Assert.assertFalse(bothSele, "Checkbox 1 and Checkbox 2 both should not be selected");
        
    }

    @Test(groups = "multiwindow")
    public void multipleWindow(){
        driver.get("https://the-internet.herokuapp.com/windows");
        String text = driver.findElement(By.tagName("h3")).getText();
        assert text.equals("Opening a new window");

        String parent = driver.getWindowHandle();
        // System.out.println("Parent: "+ parent);
        driver.findElement(By.linkText("Click Here")).click();

        Set<String> allWindow = driver.getWindowHandles();

        for(String window: allWindow){
            if(!window.equals(parent)){
                driver.switchTo().window(window);
                break;
            }
        }
        String title = driver.getTitle();
        assert title.equals("New Window");

        String new_window = driver.findElement(By.tagName("h3")).getText();
        Assert.assertEquals(new_window,"New Window", "Not in new window");

    }

    @AfterMethod(alwaysRun = true)
    public void ennUp(){
        driver.quit();
    }

}
