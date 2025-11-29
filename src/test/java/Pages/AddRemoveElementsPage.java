package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddRemoveElementsPage extends BaseTest {

    public AddRemoveElementsPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "button[onclick='addElement()']")
    public WebElement addButton;

    @FindBy(css = "button[onclick='deleteElement()']")
    public WebElement deleteButton;

    //--------------------------------------------------------

    public void cliclkOnAddButton() {
        addButton.click();
    }

    public void clickOnDeleteButton() {
        deleteButton.click();
    }

}

