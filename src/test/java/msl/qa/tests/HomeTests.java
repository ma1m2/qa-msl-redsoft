package msl.qa.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static msl.qa.tests.TestData.*;
import static org.assertj.core.api.Assertions.assertThat;

@Feature("Home Page")
@Tag("ui")
@Owner("SvetaQa")
@DisplayName("Тесты для HomePage")
public class HomeTests extends TestBase {

  @Test
  @Severity(SeverityLevel.CRITICAL)
  @DisplayName("Открыть домашнюю страницу и проверить Лого и Главное меню")
  public void openHomePageTest(){
    home.openHomePage()
            .checkLogo()
            .checkMainMenu();
  }

  @Test
  @DisplayName("Открыть домашнюю страницу и проверить заголовок окна")
  @Severity(SeverityLevel.MINOR)
  public void checkWindowTitleHomePageTest() {
    String title = home
            .openHomePage()
            .windowTitle();
    assertThat(title).isEqualTo(TITLE);
  }

  @Test
  @DisplayName("Открыть страницу Продукты и проверить заголовок страницы")
  @Severity(SeverityLevel.CRITICAL)
  public void openProductsTest() {
    String pageTitle = home.openHomePage()
            .mainMenu()
            .openProductInMainMenu()
            .pageTitle();
    assertThat(pageTitle).isEqualTo(PRODUCTS);
  }

  @Test
  @DisplayName("Открыть страницу Новости и проверить заголовок страницы")
  public void openNewsTest() {
    String pageTitle = home.openHomePage()
            .mainMenu()
            .openNewsInMainMenu()
            .pageTitle();
    assertThat(pageTitle).isEqualTo(NEWS);
  }

  @Test
  @DisplayName("Открыть страницу О Компании и проверить заголовок страницы")
  @Severity(SeverityLevel.CRITICAL)
  public void openAboutCompanyPageTest() {
    String pageTitle = home.openHomePage()
            .mainMenu()
            .openAboutCompanyInMainMenu()
            .pageTitle();
    assertThat(pageTitle).isEqualTo(ABOUT_COMPANY);
  }

  @Test
  @DisplayName("Открыть Учебные Центры и проверить заголовок окна")
  @Severity(SeverityLevel.CRITICAL)
  public void openEduCentersPageTest() {
    String title = home
            .openHomePage()
            .mainMenu()
            .openEduCentersInEducationMenu()
            .windowTitle();

    assertThat(title).isEqualTo(TITLE_EDU_CENTERS);
  }
}
