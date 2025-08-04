package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class OpenBankHomeEs extends GenericPage{

    //TopBar elements
    @FindBy(css = "[data-testid='passport-topbar']")
    WebElement topBarContainer;

    @FindBy(css = "[data-testid='HomeLineBannerWrapper'] [data-testid='gatsbyLink']")
    WebElement goToSolidaryOpenBtn;

    //Accounts services
    @FindBy(css = "[data-testid='itemsWrapper'] p:nth-child(2)")
    List<WebElement> textsOfItemsWrapper;

    public void clickSolidaryOpenBtn(){
        waitForVisibility(topBarContainer);
        clickWhenVisible(goToSolidaryOpenBtn);
    }

    public boolean checkVisibilityTextsItemsWrapper(){
        return textsOfItemsWrapper.stream().allMatch(WebElement::isDisplayed);
    }

}
