package msl.qa.page;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.sleep;
import static msl.qa.tests.TestData.SEARCH_MESSAGE;

public class EducationPage extends BasePage {
  private final SelenideElement searchBtn = $(".header__search-btn");
  private final SelenideElement searchInput = $(".search-header__input");//2-500
  private final ElementsCollection searchItems = $$(".search-item");
  private final SelenideElement emptyMessage = $(".notfound__text");
  private final SelenideElement searchErrorText = $(".errortext");//2-500

  private final SelenideElement materialsMenu = $(byText("Материалы"));
  private final SelenideElement itemRedOs = $("a[href='https://redos.red-soft.ru/base/']");
  //private final SelenideElement itemRedOs = $(byLinkText("База знаний РЕД ОС"));

  @Step("Выполнить поиск по строке '{query}'")
  public EducationPage performSearch(String query) {
    searchBtn.click();
    searchInput.shouldBe(visible).clear();
    searchInput.shouldBe(visible).setValue(query).pressEnter();
    return this;
  }

  @Step("Проверить, что результат поиска содержит '{query}' или ничего не найдено")
  public void checkSearchResults(String query) {
    // Проверяем, есть ли результаты
    if (searchItems.isEmpty()) {
      emptyMessage.shouldHave(text(SEARCH_MESSAGE));
    } else {
      searchItems.first().shouldHave(text(query));
    }
  }

  @Step("Проверить, что результат содержит сообщение об ошибке")
  public String errorMessageSearchResults() {
    return searchErrorText.shouldBe(visible).getOwnText();
  }

  @Step("Проверить браузерное сообщение об ошибке на пустом поле поиска с нажатием Enter")
  public String checkEmptyFieldValidation() {
    searchBtn.click();
    searchInput.shouldHave(visible).click();
    searchInput.pressEnter();

    // Получаем сообщение валидации через JavaScript
    return executeJavaScript(
            "return arguments[0].validationMessage;", searchInput
    ).toString();
  }

  @Step("Открыть пункт 'База знаний РЕД ОС' меню 'МАТЕРИАЛЫ'")
  public void clickRedOsKnowledgeBaseInMenu() {
    materialsMenu.hover();
    itemRedOs.shouldBe(Condition.visible).click();
  }

  @Step("Кликнуть по пункту 'База знаний РЕД ОС' меню 'МАТЕРИАЛЫ' и переключиться на новую вкладку и получить заголовок окна")
  public String getNewWindowTitle() {

    String currentHandle = WebDriverRunner.getWebDriver().getWindowHandle();
    clickRedOsKnowledgeBaseInMenu();

    sleep(500);

    String newHandle = WebDriverRunner.getWebDriver().getWindowHandles()
            .stream()
            .filter(handle -> !handle.equals(currentHandle))
            .findFirst()
            .orElseThrow(() -> new AssertionError("Новая вкладка не открылась"));

    WebDriverRunner.getWebDriver().switchTo().window(newHandle);
    return Selenide.title();
  }


}
