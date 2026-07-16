package msl.qa.tests;

import msl.qa.page.HomePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class HomeTests extends TestBase {
  HomePage home = new HomePage();

  @Test
  @DisplayName("Open home page and verify logo and main menu")
  public void openHomePageTest(){
    home.openHomePage()
            .checkLogo()
            .checkMainMenu();
  }

}
