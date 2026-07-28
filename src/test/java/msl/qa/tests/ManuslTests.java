package msl.qa.tests;

import io.qameta.allure.AllureId;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import msl.qa.allure.Manual;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Tags;
import org.junit.jupiter.api.Test;
import static io.qameta.allure.Allure.step;

@Feature("Return on home page")
@Tags({@Tag("ui"), @Tag("regress")})
@Owner("SvetaQa")
@DisplayName("Тесты на возврат на главную страницу через логотип")
public class ManuslTests extends TestBase{

  @Test
  @AllureId("47344")
  @Manual
  @DisplayName("Возврат на главную страницу со страницы Услуги->Консалтинг")
  public void testManusl() {
    step("Открыть главную страницу");
    step("Навести мышку на пункт главного меню 'Услуги' клик на пункт 'Консалтинг'");
    step("Проверить отображение страницы 'Консалтинг'");
    step("Вернуться на главную страницу через клик на логотип в левом верхнем углу хэдера");
    step("Проверить что находимся на главной странице");
  }
}
