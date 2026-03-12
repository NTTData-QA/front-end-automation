package scripts;

import org.junit.jupiter.api.Test;
import pages.SauceLabs;

import static org.hamcrest.Matchers.is;
import static utilities.FrontEndOperation.checkThat;

public class SauceLabsTest extends GenericTest<SauceLabs> {
  @Test
  public void buyBackpack() {
    controller.buyBackPack();
    controller.login();
    controller.checkOut();
  }

  // TO-DO: testing navigation to 'about' section
  @Test
  public void navigateToAboutSection() {
    
  }

  // TO-DO: test with login and changing the products order
  @Test
  public void changeProductOrder() {

  }
}
