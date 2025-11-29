package Tests;

import Base.BaseTest;
import Pages.CheckboxesPage;
import Pages.HomePage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckboxesTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://the-internet.herokuapp.com/");

        homePage = new HomePage();
        checkboxesPage = new CheckboxesPage();
    }

    @Test
    public void userCanCheckBoxes() {
        String testExemple = "Checkboxes";
        homePage.clickOnTestText(testExemple);
        checkboxesPage.clickOnCheckbox1();

        Assert.assertTrue(checkboxesPage.checkbox1.isSelected());

        checkboxesPage.clickOnCheckbox1();
        checkboxesPage.clickOnCheckbox2();

        boolean isBox1Checked = false;
        boolean isBox2Checked = false;

        try {
             isBox1Checked = checkboxesPage.checkbox1.isSelected();
             isBox2Checked = checkboxesPage.checkbox2.isSelected();
        } catch (Exception e) {

        }
        Assert.assertFalse(isBox1Checked);
        Assert.assertFalse(isBox2Checked);
    }
}