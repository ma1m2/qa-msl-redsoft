package msl.qa.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Tags;
import org.junit.jupiter.api.Test;

import static io.qameta.allure.Allure.step;
import static msl.qa.tests.TestData.KNOWLEDGE_BASE_TITLE;
import static org.assertj.core.api.Assertions.assertThat;

@Feature("Switch in new browser tab")
@Tags({@Tag("ui"), @Tag("regress")})
@Owner("SvetaQa")
@DisplayName("Тесты на открытие страницы в новой вкладке браузера")
public class SwitchTests extends TestBase {

  @Test
  @DisplayName("Проверка, что ссылка 'База знаний РЕД ОС' из меню 'МАТЕРИАЛЫ' открывается в новой вкладке")
  public void redOsLinkShouldOpenInNewTabTest(){
    String title = home.openHomePage()
            .mainMenu()
            .openEduCentersInEducationMenu()
            .getNewWindowTitle();

    step("Проверка, что заголовок окна = " + KNOWLEDGE_BASE_TITLE,
            () -> assertThat(title).isEqualTo(KNOWLEDGE_BASE_TITLE));

  }
}
