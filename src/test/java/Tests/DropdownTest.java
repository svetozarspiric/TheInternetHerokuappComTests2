package Tests;

import Base.BaseTest;
import Pages.DropdownPage;
import Pages.HomePage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DropdownTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://the-internet.herokuapp.com/");

        homePage = new HomePage();
        dropdownPage = new DropdownPage();
    }

    @Test
    public void userCanSelectFromDropdownMenu() {
        String testExemple = "Dropdown";
        homePage.clickOnTestText(testExemple);
        dropdownPage.clickOnDropdownMenu();
        dropdownPage.clickOnOption1();

        Assert.assertTrue(dropdownPage.option1.isSelected());

        dropdownPage.clickOnOption2();
        Assert.assertTrue(dropdownPage.option2.isSelected());
    }
}
