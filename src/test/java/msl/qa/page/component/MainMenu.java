package msl.qa.page.component;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import msl.qa.page.EducationPage;
import msl.qa.page.HomePage;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class MainMenu {

  private final SelenideElement logo = $(".logo");
  private final SelenideElement mainMenu = $("#main-list");
  private final SelenideElement products = $(byText("Продукты"));
  private final SelenideElement news = $(byText("Новости"));
  private final SelenideElement aboutCompuny = $(byText("О Компании"));
  private final SelenideElement customers = $(byText("Заказчики"));
  private final SelenideElement education = $("li.dropdown a[href='/ru/education']");
  private final SelenideElement educationCenter =
          $("ul.dropdown-list a[href='https://education.red-soft.ru/learn/']");
  private final SelenideElement pageTitle = $("h1.page-title");

  @Step("Получить заголовок страницы")
  public String pageTitle() {
    return pageTitle.getText();
  }

  @Step("Поверить отображение главного меню")
  public void checkMainMenuVisible() {
    mainMenu.shouldBe(visible);
  }

  @Step("Открыть пункт Продукты главного меню")
  public MainMenu openProductInMainMenu() {
    products.click();
    return this;
  }

  @Step("Открыть пункт Новости главного меню")
  public MainMenu openNewsInMainMenu() {
    news.click();
    return this;
  }

  @Step("Открыть пункт Заказчики главного меню")
  public MainMenu openCustomersInMainMenu() {
    customers.click();
    return this;
  }

  @Step("Открыть пункт О Компании главного меню")
  public MainMenu openAboutCompanyInMainMenu() {
    aboutCompuny.click();
    return this;
  }

  @Step("Открыть пункт Учебные Центры меню Обучение")
  public EducationPage openEduCentersInEducationMenu() {
    education.hover();
    educationCenter.shouldBe(Condition.visible).click();

    return new EducationPage();
  }

  @Step("Вернуться на главную страницу сайта")
  public HomePage goToHomePage() {
    logo.shouldBe(visible).click();
    return new HomePage();
  }
}
