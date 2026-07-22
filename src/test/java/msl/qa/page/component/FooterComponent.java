package msl.qa.page.component;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Step;

import java.util.HashMap;
import java.util.Map;

import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.sleep;

public class FooterComponent {

  private final SelenideElement telegram = $("#social-networks a[href*='t.me']");
  private final SelenideElement vk = $("#social-networks a[href*='vk.com']");
  private final SelenideElement socialNetworks = $("#social-networks");

  @Step("Проверка отображения блока социальных сетей")
  public void checkSocialNetwork() {
    socialNetworks.shouldBe(visible);
  }

  //target="_blank" rel="noopener noreferrer" для всех внешних ссылок
  @Step("Проверка, что ссылка на ВКонтакте имеет атрибуты 'target=\"_blank\"'")
  public void vkLinkShouldOpenInNewTab() {
    vk.shouldBe(visible)
            .shouldHave(attribute("target", "_blank"));
  }

  //target="_blank" rel="noopener noreferrer" для всех внешних ссылок
  @Step("Проверка, что ссылка на Telegram имеет атрибуты 'target=\"_blank\"'")
  public void telegramLinkShouldOpenInNewTab() {
    telegram.shouldBe(visible)
            .shouldHave(attribute("target", "_blank"));
  }

}
