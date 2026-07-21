package msl.qa.config;

import org.aeonbits.owner.Config;

@Config.Sources({
        "classpath:config/${env}.properties",
        "classpath:config/local.properties",
        "system:properties"
})//  ./gradlew clean test -Denv=remote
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
  @DefaultValue("1920x1080")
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
