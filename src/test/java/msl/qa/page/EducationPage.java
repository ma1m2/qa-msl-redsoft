package msl.qa.page;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static msl.qa.tests.TestData.SEARCH_MESSAGE;
import static org.assertj.core.api.Assertions.assertThat;

public class EducationPage extends BasePage {
  private final SelenideElement searchBtn = $(".header__search-btn");
  private final SelenideElement searchInput = $(".search-header__input");//2-500
  private final ElementsCollection searchItems = $$(".search-item");
  private final SelenideElement emptyMessage = $(".notfound__text");

  private final SelenideElement searchErrorText = $(".errortext");//2-500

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

}
