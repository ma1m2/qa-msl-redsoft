package msl.qa.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Tags;
import org.junit.jupiter.api.Test;

import static io.qameta.allure.Allure.step;
import static msl.qa.tests.TestData.ABOUT_COMPANY;
import static msl.qa.tests.TestData.NEWS;
import static msl.qa.tests.TestData.PRODUCTS;
import static msl.qa.tests.TestData.TITLE;
import static msl.qa.tests.TestData.TITLE_EDU_CENTERS;
import static org.assertj.core.api.Assertions.assertThat;

@Feature("Home Page")
@Tags({@Tag("ui"), @Tag("smoke"), @Tag("regress")})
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
    step("Проверка, что заголовок окна = " + TITLE,
            () -> assertThat(title).isEqualTo(TITLE));
  }

  @Test
  @DisplayName("Открыть страницу Продукты и проверить заголовок страницы")
  @Severity(SeverityLevel.CRITICAL)
  public void openProductsTest() {
    String pageTitle = home.openHomePage()
            .mainMenu()
            .openProductInMainMenu()
            .pageTitle();
    step("Проверка, что заголовок страницы = " + PRODUCTS,
            () -> assertThat(pageTitle).isEqualTo(PRODUCTS));
  }

  @Test
  @DisplayName("Открыть страницу Новости и проверить заголовок страницы")
  public void openNewsTest() {
    String pageTitle = home.openHomePage()
            .mainMenu()
            .openNewsInMainMenu()
            .pageTitle();
    assertThat(pageTitle).isEqualTo(NEWS);
    step("Проверка, что заголовок страницы = " + NEWS,
            () -> assertThat(pageTitle).isEqualTo(NEWS));
  }

  @Test
  @DisplayName("Открыть страницу О Компании и проверить заголовок страницы")
  @Severity(SeverityLevel.CRITICAL)
  public void openAboutCompanyPageTest() {
    String pageTitle = home.openHomePage()
            .mainMenu()
            .openAboutCompanyInMainMenu()
            .pageTitle();

    step("Проверка, что заголовок страницы = " + ABOUT_COMPANY,
            () -> assertThat(pageTitle).isEqualTo(ABOUT_COMPANY));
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

    step("Проверка, что заголовок окна = " + TITLE_EDU_CENTERS,
            () -> assertThat(title).isEqualTo(TITLE_EDU_CENTERS));
  }

  @Test
  @DisplayName("Открыть страницу Заказчики, вернуться на главную через клик по логотипу и проверить заголовок окна")
  @Severity(SeverityLevel.NORMAL)
  public void openCustomersPageAndSwitchToHomePageTest() {
    String windowTitle =home.openHomePage()
            .mainMenu()
            .openCustomersInMainMenu()
            .goToHomePage()
            .windowTitle();

    step("Проверка, что заголовок окна = " + TITLE,
            () -> assertThat(windowTitle).isEqualTo(TITLE));
  }

}
