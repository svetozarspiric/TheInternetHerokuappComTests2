package Tests;

import Base.BaseTest;
import Pages.AddRemoveElementsPage;
import Pages.HomePage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AddRemoveElementsTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://the-internet.herokuapp.com/");

        homePage = new HomePage();
        addRemoveElementsPage = new AddRemoveElementsPage();
    }

    @Test
    public void userCanAddRemoveElements() {
        String testExample = "Add/Remove Elements";
        homePage.clickOnTestText(testExample);
        addRemoveElementsPage.cliclkOnAddButton();

        Assert.assertTrue(addRemoveElementsPage.deleteButton.isDisplayed());

        addRemoveElementsPage.clickOnDeleteButton();

        boolean isDeleteButtonVisible = false;

        try {
            isDeleteButtonVisible = addRemoveElementsPage.deleteButton.isDisplayed();
        } catch (Exception e) {

        }
        Assert.assertFalse(isDeleteButtonVisible);

    }
}
