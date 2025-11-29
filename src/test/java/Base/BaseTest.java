package Base;

import Pages.AddRemoveElementsPage;
import Pages.CheckboxesPage;
import Pages.DropdownPage;
import Pages.HomePage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    public static WebDriver driver;
    public HomePage homePage;
    public AddRemoveElementsPage addRemoveElementsPage;
    public CheckboxesPage checkboxesPage;
    public DropdownPage dropdownPage;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
