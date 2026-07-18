package msl.qa.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import msl.qa.allure.Attach;
import msl.qa.config.WebConfig;
import msl.qa.page.HomePage;
import org.aeonbits.owner.ConfigFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import java.util.HashMap;
import java.util.Map;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.webdriver;

public class TestBase {

  protected HomePage home = new HomePage();
  private static final WebConfig WEB_CONFIG = ConfigFactory.create(WebConfig.class, System.getProperties());

  @BeforeAll
  static void setUp(){
    Configuration.baseUrl = WEB_CONFIG.uiBaseUrl();
    Configuration.browser = WEB_CONFIG.browser();
    //Configuration.browserSize = WEB_CONFIG.browserSize();
    Configuration.browserVersion = WEB_CONFIG.browserVersion();
    Configuration.timeout = 6000;

    String env = WEB_CONFIG.env();
    System.out.println("ENV from config: " + env);
    System.out.println("### enableVNC from config: " + WEB_CONFIG.enableVNC());
    System.out.println("### enableLog from config: " + WEB_CONFIG.enableLog());
    System.out.println("### enableVideo from config: " + WEB_CONFIG.enableVideo());

    if ("remote".equalsIgnoreCase(env)) {
      Configuration.remote = WEB_CONFIG.remoteUrl();

      Map<String, Object> selenoidOptions = new HashMap<>();
      selenoidOptions.put("enableVNC", WEB_CONFIG.enableVNC());
      selenoidOptions.put("enableLog", WEB_CONFIG.enableLog());
      selenoidOptions.put("enableVideo", WEB_CONFIG.enableVideo());

      Configuration.browserCapabilities.setCapability("selenoid:options", selenoidOptions);
    }
  }

  @BeforeEach
  public void addListener() {
    SelenideLogger.addListener("allureSelenide", new AllureSelenide());
  }

  @AfterEach
  void addAttachments() {
    if(webdriver().driver().hasWebDriverStarted()) {
      Attach.screenshotAs("Last screenshot");
      Attach.pageSource();
      Attach.browserConsoleLogs();

      // Проверяем, что в remote
      String env = WEB_CONFIG.env();
      if ("remote".equalsIgnoreCase(env)) {
        Attach.addVideo();
      }

      closeWebDriver();
    }
  }
}
