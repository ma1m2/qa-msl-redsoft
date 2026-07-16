package msl.qa.page.component;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Step;

import java.util.HashMap;
import java.util.Map;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class FooterComponent {

  private final SelenideElement telegram = $("social-networks a[href*='t.me']");
  private final SelenideElement vk = $("#social-networks a[href*='vk.com']");

  private final Map<String, SelenideElement> socialLinks = new HashMap<>();
  private final ElementsCollection allLinks = $$("#social-networks a");

  public FooterComponent() {
    // Инициализация ссылок
    socialLinks.put("telegram", $("#social-networks a[href*='t.me']"));
    socialLinks.put("vk", $("#social-networks a[href*='vk.com']"));
  }

  @Step("Проверить ссылку {network}")
  public FooterComponent checkLink(String network, String expectedUrl) {
    SelenideElement link = socialLinks.get(network);
    if (link == null) {
      throw new IllegalArgumentException("Неизвестная социальная сеть: " + network);
    }

    link.shouldBe(visible)
            .shouldHave(attribute("href", expectedUrl))
            .shouldHave(attribute("target", "_blank"))
            .shouldHave(attribute("rel", "noopener noreferrer"));

    return this;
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

  @Step("Проверить все ссылки социальных сетей")
  public FooterComponent checkAllLinks() {
    allLinks.shouldHave(size(2));
    allLinks.forEach(link -> {
      link.shouldHave(attribute("target", "_blank"))
              .shouldHave(attribute("rel", "noopener noreferrer"));
    });
    return this;
  }


}
