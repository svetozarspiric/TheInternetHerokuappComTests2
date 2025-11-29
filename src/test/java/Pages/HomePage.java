package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class HomePage extends BaseTest {

    public HomePage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "#content a")
    public List<WebElement> listOfTestsTexts;

    //-----------------------------------

    public void clickOnTestText(String testText) {
        for (int i = 0; i < listOfTestsTexts.size(); i++) {
            if (listOfTestsTexts.get(i).getText().equals(testText)) {
                listOfTestsTexts.get(i).click();
            }
        }
    }
}
