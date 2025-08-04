package scripts;

import org.junit.jupiter.api.Test;
import pages.OpenBankHomeEs;

public class OpenBankHomeTest extends GenericTest<OpenBankHomeEs>{
    @Test
    /*
    @Country()
    @TestCase(
    ids = {}, //Pondríamos el id de jira correspondiente a este test
    country = ,
    language = ,
    checksList = {
        @Check(assertionName = "", jiraTestId=""),//jiraTestId es el id correspondiente al check
        })
     */
    public void verifyOpenBankHome(){
        /*checkThat("All texts of items wrapper are visible", "Visibility text items wrapper",
         controller.checkVisibilityTextsItemsWrapper, is (true));*/
        controller.clickSolidaryOpenBtn();
    }
}
