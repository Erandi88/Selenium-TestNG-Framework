package Tests;
import Pages.HomePage;
import Pages.LoginPage;
import Pages.TMPage;
import Utilities.CommonDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class TMTests extends CommonDriver
{
    @BeforeTest //[SetUp]
    public void SetUpSteps() throws InterruptedException {
        // Open Chrome Browser
        driver = new ChromeDriver();
        // Login page object initialization and definition
        LoginPage loginPageObj = new LoginPage();
        loginPageObj.LoginActions(driver);

        // Home page object initialization and definition
        HomePage homePageObj = new HomePage();
        homePageObj.NavigateToTMPage(driver);
    }

    @Test
    public void CreateTime_Test() throws InterruptedException {
        // TM page object initialization and definition
        TMPage tMPageObj = new TMPage();
        tMPageObj.CreateTimeRecord(driver);
    }

    @AfterTest //TearDown
    public void CloseTestRun()
    {
        driver.quit();
    }
}
