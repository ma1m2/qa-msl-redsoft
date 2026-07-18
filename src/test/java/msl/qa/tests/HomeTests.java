package msl.qa.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static msl.qa.tests.TestData.*;
import static org.assertj.core.api.Assertions.assertThat;

@Feature("Home Page")
@Tag("ui")
@Owner("SvetaQa")
public class HomeTests extends TestBase {

  @Test
  @DisplayName("Открыть домашнюю страницу и проверить Лого и Главное меню")
  public void openHomePageTest(){
    home.openHomePage()
            .checkLogo()
            .checkMainMenu();
  }

  @Test
  @DisplayName("Открыть домашнюю страницу и проверить заголовок окна")
  public void checkWindowTitleHomePageTest() {
    String title = home
            .openHomePage()
            .windowTitle();
    assertThat(title).isEqualTo(TITLE);
  }

  @Test
  @DisplayName("Открыть страницу Продукты и проверить заголовок страницы")
  public void openProductsTest() {
    String pageTitle = home.openHomePage()
            .mainMenu()
            .openProductInMainMenu()
            .pageTitle()
            .getText();
    assertThat(pageTitle).isEqualTo(PRODUCTS);
  }

  @Test
  @DisplayName("Открыть страницу Новости и проверить заголовок страницы")
  public void openNewsTest() {
    String pageTitle = home.openHomePage()
            .mainMenu()
            .openNewsInMainMenu()
            .pageTitle()
            .getText();
    assertThat(pageTitle).isEqualTo(NEWS);
  }

  @Test
  @DisplayName("Open About Company page and verify page title")
  public void openAboutCompanyPageTest() {
    String pageTitle = home.openHomePage()
            .mainMenu()
            .openAboutCompanyInMainMenu()
            .pageTitle()
            .getText();
    assertThat(pageTitle).isEqualTo(ABOUT_COMPANY);
  }

}
