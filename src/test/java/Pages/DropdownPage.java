package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DropdownPage extends BaseTest {

    public DropdownPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "dropdown")
    public WebElement dropdownMenu;

    @FindBy(xpath = "/html/body/div[2]/div/div/select/option[2]")
    public WebElement option1;

    @FindBy(xpath = "/html/body/div[2]/div/div/select/option[3]")
    public WebElement option2;

    //-------------------------------------------------

    public void clickOnDropdownMenu() {
        dropdownMenu.click();
    }

    public void clickOnOption1() {
        option1.click();
    }

    public void clickOnOption2() {
        option2.click();
    }
}
