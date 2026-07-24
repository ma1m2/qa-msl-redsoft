package msl.qa.config;

import org.aeonbits.owner.Config;

// ./gradlew clean test -Denv=local -Dbrowser=edge --tests "msl.qa.tests.EdgeTests"
//  ./gradlew clean test -Denv=remote -Dbrowser=edge --tests "msl.qa.tests.EdgeTests"
// ./gradlew clean test -Denv=local --tests "msl.qa.tests.HomeTests"
@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "system:properties",
        "classpath:config/${env}.properties",
        "classpath:config/local.properties"
})
public interface WebConfig extends Config {
  @Key("env")
  String env();

  @Key("uiBaseUrl")
  @DefaultValue("https://www.red-soft.ru/ru")
  String uiBaseUrl();

  @Key("remoteUrl")
  String remoteUrl();

  @Key("browser")
  @DefaultValue("chrome")
  String browser();

  @Key("browserVersion")
  @DefaultValue("") // Пустая строка = последняя версия
  String browserVersion();

  @Key("browserSize")
  @DefaultValue("1366x768")
  String browserSize();

  //===========selenoid:options=============
  @Key("enableVNC")
  @DefaultValue("false")
  boolean enableVNC();

  @Key("enableLog")
  @DefaultValue("false")
  boolean enableLog();

  @Key("enableVideo")
  @DefaultValue("false")
  boolean enableVideo();
}
