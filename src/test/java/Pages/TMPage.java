package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class TMPage {

    public void CreateTimeRecord(WebDriver driver) throws InterruptedException {

        try
        {
            WebElement createNewButton = driver.findElement(By.xpath("//*[@id=\"container\"]/p/a"));
            createNewButton.click();
        }
        catch (Exception ex)
        {
            Assert.fail("Create New button hasn't been found.");
        }

        // Select Time from dropdown
        WebElement typeCodeDropdown = driver.findElement(By.xpath("//*[@id=\"TimeMaterialEditForm\"]/div/div[1]/div/span[1]/span/span[2]/span"));
        typeCodeDropdown.click();

        Thread.sleep(2000);
        WebElement timeOption = driver.findElement(By.xpath("//*[@id=\"TypeCode_listbox\"]/li[2]"));
        timeOption.click();

        // Type code into Code textbox
        WebElement codeTextbox = driver.findElement(By.id("Code"));
        codeTextbox.sendKeys("TA Programme");

        //Type description into Description textbox
        WebElement descriptionTextbox = driver.findElement(By.id("Description"));
        descriptionTextbox.sendKeys("This is a description");

        // Type price into Price textbox
        WebElement priceTagOverlap = driver.findElement(By.xpath("//*[@id=\"TimeMaterialEditForm\"]/div/div[4]/div/span[1]/span/input[1]"));
        priceTagOverlap.click();

        WebElement priceTextbox = driver.findElement(By.id("Price"));
        priceTextbox.sendKeys("12");

        // Click on Save button
        WebElement saveButton = driver.findElement(By.id("SaveButton"));
        saveButton.click();
        Thread.sleep(3000);

        // Check if Time record has been created successfully
        WebElement goToLastPageButton = driver.findElement(By.xpath("//*[@id=\"tmsGrid\"]/div[4]/a[4]/span"));
        goToLastPageButton.click();
    }
}
