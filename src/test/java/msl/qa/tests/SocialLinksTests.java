package msl.qa.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import msl.qa.page.HomePage;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Feature("Social network")
@Tag("ui")
@Owner("SvetaQa")
@DisplayName("Тесты на ссылки для социальных сетей")
public class SocialLinksTests extends TestBase{
  HomePage home = new HomePage();

  @Test
  @DisplayName("Проверка, что блок социальных сетей отображается в футоре")
  public void socialNetworkVisibleInFooterTest(){
    home.openHomePage()
            .footer()
            .checkSocialNetwork();
  }

  @Test
  @DisplayName("Проверка, что ссылка на ВКонтакте открывается в новой вкладке")
  public void vkLinkShouldOpenInNewTabTest(){
    home.openHomePage()
            .footer()
            .vkLinkShouldOpenInNewTab();
  }

  @Test
  @Disabled
  @DisplayName("Проверка, что ссылка на Telegram открывается в новой вкладке")
  public void telegramLinkShouldOpenInNewTabTest(){
    home.openHomePage()
            .footer()
            .telegramLinkShouldOpenInNewTab();
  }
}
