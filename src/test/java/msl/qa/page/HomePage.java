package msl.qa.page;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import msl.qa.page.component.FooterComponent;
import msl.qa.page.component.MainMenu;
import org.junit.jupiter.api.DisplayName;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;


public class HomePage extends BasePage{
  private final SelenideElement logo = $(".logo");
  private final SelenideElement footer_section = $("#footer-section");

  private final FooterComponent footer = new FooterComponent();
  private final MainMenu mainMenu = new MainMenu();

  public FooterComponent footer() {
    footer_section.scrollTo().shouldBe(visible);
    return footer;
  }

  public MainMenu mainMenu() {
    return mainMenu;
  }

  @Step("Открыть главную страницу сайта")
  public HomePage openHomePage() {
    open("/");
    return this;
  }

  @Step("Проверить отображение логотипа")
  public HomePage checkLogo() {
    logo.shouldBe(visible);
    return this;
  }

  @Step("Проверить отображение главного меню")
  public void checkMainMenu() {
    mainMenu.checkMainMenuVisible();
  }

  @Step("Вернуться на главную страницу сайта")
  public HomePage goToHomePage() {
    logo.shouldBe(visible).click();
    return this;
  }

}
