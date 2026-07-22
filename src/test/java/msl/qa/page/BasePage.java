package msl.qa.page;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;

public class BasePage {

  @Step("Получить заголовок окна")
  public String windowTitle() {
    return Selenide.title();
  }
}
