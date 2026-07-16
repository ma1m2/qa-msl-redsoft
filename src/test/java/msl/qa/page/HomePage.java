package msl.qa.page;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Tag;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

@Feature("Home Page")
@Tag("ui")
@Owner("SvetaQa")
public class HomePage {
  private final SelenideElement logo = $(".logo");
  private final SelenideElement mainMenu = $("#main-list");

  @Step("Open home page")
  public HomePage openHomePage() {
    open("/");
    return this;
  }

  @Step("Check Logo on home page")
  public HomePage checkLogo() {
    logo.shouldBe(visible);
    return this;
  }

  @Step("Check Main Menu on home page")
  public HomePage checkMainMenu() {
    mainMenu.shouldBe(visible);
    return this;
  }

}
