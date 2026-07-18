package msl.qa.page.component;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Step;

import java.util.HashMap;
import java.util.Map;

import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.sleep;

public class FooterComponent {

  private final SelenideElement telegram = $("social-networks a[href*='t.me']");
  private final SelenideElement vk = $("#social-networks a[href*='vk.com']");
  private final SelenideElement social_networks = $("#social-networks");

  private final Map<String, SelenideElement> socialLinks = new HashMap<>();

  public FooterComponent() {
    // Инициализация ссылок
    socialLinks.put("telegram", $("#social-networks a[href*='t.me']"));
    socialLinks.put("vk", $("#social-networks a[href*='vk.com']"));
  }

  @Step("Кликнуть по ссылке {network} и переключиться на новую вкладку")
  public String clickAndSwitch(String network) {
    SelenideElement link = socialLinks.get(network);
    if (link == null) {
      throw new IllegalArgumentException("Неизвестная социальная сеть: " + network);
    }

    String currentHandle = WebDriverRunner.getWebDriver().getWindowHandle();
    link.click();

    sleep(500);

    String newHandle = WebDriverRunner.getWebDriver().getWindowHandles()
            .stream()
            .filter(handle -> !handle.equals(currentHandle))
            .findFirst()
            .orElseThrow(() -> new AssertionError("Новая вкладка не открылась"));

    WebDriverRunner.getWebDriver().switchTo().window(newHandle);
    return newHandle;
  }

  @Step("Проверка отображения блока социальных сетей")
  public void checkSocialNetwork() {
    social_networks.shouldBe(visible);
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
