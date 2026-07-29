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
@Manual
@DisplayName("Тесты на возврат на главную страницу через логотип")
public class ManualTests extends TestBase{

  @Test
  @AllureId("47344")
  @Manual
  @DisplayName("Возврат на главную страницу со страницы Услуги->Консалтинг")
  public void testManual() {
    step("Открыть главную страницу");
    step("Навести мышку на пункт главного меню 'Услуги' клик на пункт 'Консалтинг'");
    step("Проверить отображение страницы 'Консалтинг'");
    step("Вернуться на главную страницу через клик на логотип в левом верхнем углу хэдера");
    step("Проверить что находимся на главной странице");
  }

  @Test
  @AllureId("47954")
  @Manual
  @DisplayName("Возврат на главную страницу со страницы Услуги->Разработка госуслуг в ВКУ")
  public void returnToHomepageFromDevelopmentOfGovernmentServices() {
    step("Открыть главную страницу");
    step("Навести мышку на пункт главного меню 'Услуги' клик на пункт 'Разработка госуслуг в ВКУ'");
    step("Проверить отображение страницы 'Разработка госуслуг в ВКУ'");
    step("Вернуться на главную страницу через клик на логотип в левом верхнем углу хэдера");
    step("Проверить что находимся на главной странице");
  }

  @Test
  @AllureId("47963")
  @Manual
  @DisplayName("Возврат на главную страницу со страницы Услуги->СУБД Ред База Данных")
  public void returnToHomepageFromDbms() {
    step("Открыть главную страницу");
    step("Навести мышку на пункт главного меню 'Услуги' клик на пункт 'СУБД Ред База Данных'");
    step("Проверить отображение страницы 'СУБД Ред База Данных'");
    step("Вернуться на главную страницу через клик на логотип в левом верхнем углу хэдера");
    step("Проверить что находимся на главной странице");
  }
}
