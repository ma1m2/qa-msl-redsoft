package msl.qa.page;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;

public class BasePage {

  @Step("Get browser tab title of home page")
  public String windowTitle() {
    return Selenide.title();
  }
}
