package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckboxesPage extends BaseTest {

    public CheckboxesPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "/html/body/div[2]/div/div/form/input[1]")
    public WebElement checkbox1;

    @FindBy(xpath = "/html/body/div[2]/div/div/form/input[2]")
    public WebElement checkbox2;

    //---------------------------------------

    public void clickOnCheckbox1() {
        checkbox1.click();
    }

    public void clickOnCheckbox2() {
        checkbox2.click();
    }
}
