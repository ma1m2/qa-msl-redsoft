package msl.qa.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static io.qameta.allure.Allure.step;
import static msl.qa.tests.TestData.*;
import static org.assertj.core.api.Assertions.assertThat;

@Feature("EducationPage Search")
@Story("Валидация длины строки")
@Tag("ui")
@Owner("SvetaQa")
@DisplayName("Тесты поисковой строки на EducationPage")
public class SearchTests extends TestBase{

  @Test
  @DisplayName("Проверка поиска с минимальной длиной (2 символа)")
  public void minLengthTest() {
    String query = "re";
    home.openHomePage()
            .mainMenu()
            .openEduCentersInEducationMenu()
            .performSearch(query)
            .checkSearchResults(query);
  }

  @Test
  @DisplayName("Ввод 13 символов - сайт должен выполнить поиск")
  void searchWithThirteenSymbols() {
    String query = "автоматизации";

    home.openHomePage()
            .mainMenu()
            .openEduCentersInEducationMenu()
            .performSearch(query)
            .checkSearchResults(query);
  }

  @Test
  @DisplayName("Ввод 500 символов - сайт должен выполнить поиск")
  void searchWithFiveHundredSymbols() {
    String query = "a".repeat(500);

    home.openHomePage()
            .mainMenu()
            .openEduCentersInEducationMenu()
            .performSearch(query)
            .checkSearchResults(query);
  }

  @Test
  @DisplayName("Ввод 501 символа - сайт должен обрезать")
  @Tag("negative")
  void searchWithFiveHundredOneSymbols() {
    String query = "a".repeat(501);

    home.openHomePage()
            .mainMenu()
            .openEduCentersInEducationMenu()
            .performSearch(query)
            .checkSearchResults(query);
  }

  @Test
  @DisplayName("В пустой строке поиска нажать Enter - браузер должен показать ошибку")
  @Tag("negative")
  void searchWithEmptyString() {
    String error = home.openHomePage()
            .mainMenu()
            .openEduCentersInEducationMenu()
                    .checkEmptyFieldValidation();

    step("Проверка, что ошибка = " + BROSER_ERROR_TEXT,
            () -> assertThat(error).isEqualTo(BROSER_ERROR_TEXT));
  }

  @Test
  @DisplayName("Только пробелы - сайт должен показать ошибку")
  @Tag("negative")
  void searchWithOnlySpaces() {
    String query = "   ";
    String error = home.openHomePage()
            .mainMenu()
            .openEduCentersInEducationMenu()
            .performSearch(query)
            .errorMessageSearchResults();

    step("Проверка, что ошибка = " + SEARCH_ERROR_TEXT,
            () -> assertThat(error).isEqualTo(SEARCH_ERROR_TEXT));
  }



}
