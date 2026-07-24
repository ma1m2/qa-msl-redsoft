# Демо-проект автоматизации UI-тестирования для [ООО "Ред Софт"](https://www.red-soft.ru/ru/)

<p align="center">
<img src="media/screen/RedSoft.png"  >
</p>

> ООО «Ред Софт» — отечественный поставщик решений и услуг в области информационных технологий.  
> Компания реализует комплексные проекты в сфере хранения и управления данными на основе собственного промышленного программного обеспечения, включая операционную систему, СУБД и другие системные компоненты.

## **Содержание:**
____
* <a href="#tools">Технологии и инструменты</a>

* <a href="#cases">Примеры автоматизированных тест-кейсов</a>

* <a href="#структура-проекта">Структура проекта</a>

* <a href="#jenkins">Сборка в Jenkins</a>

* <a href="#console">Запуск из терминала</a>

* <a href="#allure">Allure отчет</a>

* <a href="#allure-testops">Интеграция с Allure TestOps</a>

* <a href="#jira">Интеграция с Jira</a>

* <a href="#tg">Уведомление в Telegram с использованием бота</a>

* <a href="#video">Примеры видео выполнения тестов на Selenoid</a>
____
<a id="tools"></a>
## <a name="Технологии и инструменты">**Технологии и инструменты:**</a>

<p align="center">  
<a href="https://www.jetbrains.com/idea/"><img src="media/logo/intellij-original.svg" width="50" height="50"  alt="IDEA"/></a>  
<a href="https://www.java.com/"><img src="media/logo/Java.svg" width="50" height="50"  alt="Java"/></a>  
<a href="https://github.com/"><img src="media/logo/GitHub.svg" width="50" height="50"  alt="Github"/></a>  
<a href="https://junit.org/junit5/"><img src="media/logo/JUnit5.svg" width="50" height="50"  alt="JUnit 5"/></a>  
<a href="https://gradle.org/"><img src="media/logo/Gradle.svg" width="50" height="50"  alt="Gradle"/></a>  
<a href="https://selenide.org/"><img src="media/logo/Selenide.svg" width="50" height="50"  alt="Selenide"/></a>  
<a href="https://aerokube.com/selenoid/"><img src="media/logo/Selenoid.svg" width="50" height="50"  alt="Selenoid"/></a>  
<a href="ht[images](images)tps://github.com/allure-framework/allure2"><img src="media/logo/allure.svg" width="50" height="50"  alt="Allure"/></a> 
<a href="https://qameta.io/"><img src="media/logo/AllureTestOps.svg" width="50" height="50"  alt="Allure TestOps"/></a>   
<a href="https://www.jenkins.io/"><img src="media/logo/Jenkins.svg" width="50" height="50"  alt="Jenkins"/></a>  
<a href="https://www.atlassian.com/ru/software/jira/"><img src="media/logo/Jira.svg" width="50" height="50"  alt="Jira"/></a>  
</p>

- Язык программирования: [Java](https://www.java.com/ru/)
- UI-автоматизация: [Selenide](https://selenide.org/)
- Тестовый фреймворк: [JUnit5](https://github.com/junit-team/junit5)
- Система сборки: [Gradle](https://gradle.org/)
- CI/CD: [Jenkins](https://www.jenkins.io/)
- Формирование отчётов: [Allure](https://github.com/allure-framework)
- Уведомления о результатах прогона: Telegram-бот
- Интеграция с [Allure TestOps](https://qameta.io/)
- Интеграция с [Jira Software](https://www.atlassian.com/software/jira) 

<img src="media/logo/allure.svg" style="vertical-align:middle" width="25" height="25"  alt="Allure"/></a>
Содержание Allure-отчета для каждого кейса:
* Шаги теста и результат их выполнения
* Скриншот страницы на последнем шаге (возможность визуально проанализировать, почему упал тест)
* Page Source (возможность открыть source страницы в новой вкладке и посмотреть причину падения теста)
* Логи консоли браузера
* Видео выполнения автотеста.
____
<a id="cases"></a>
## <a name="Примеры автоматизированных тест-кейсов">**Примеры автоматизированных тест-кейсов:**</a>
____
- ✓ *Проверка открытия главной страницы*
- ✓ *Отображение лого и главного меню*
- ✓ *Проверка открытия страниц при переходе по ссылкам в главном меню*
- ✓ *Переход на страницу Учебные Центры*
- ✓ *Поиск на странице Учебные Центры*
- ✓ *Проверка ссылок на социальные сети в футоре*
____
<a id="структура-проекта"></a>
## 📁 Структура проекта

```text
src/test/java/msl/qa/
├── allure/
│   ├── Attach.java     # вложения для Allure Report (скриншот, видео, логи)
├── config/
│   ├── WebConfig.java  # настройки (ключи, url)
├── page/
│   ├── BasePage.java       # базовая страница
│   ├── EducationPage.java  # page object для сля страницы Образование
│   ├── HomePage.java       # page object для главной страницы
│   └── component/
│       ├── FooterComponent.java # компоненты для page object'ов в UI
│       └── MainMenu.java        # компоненты для page object'ов в UI
└── tests/
    ├── HomeTests.java        # тесты для главной страницы
    ├── SearchTests.java      # тесты для поисковой строки на EducationPage
    ├── SocialLinksTests.java # тесты на ссылки для социальных сетей
    ├── SwitchTests.java      # тесты на открытие страницы в новой вкладке браузера
    ├── TestBase.java         # с методами @BeforeAll, @BeforeEach, @AfterEach
    └── TestData.java         # статические тестовые данные для проверки строк на сайте
        
src/test/resources/
└── config/
    ├── local.properties   # файл конфигурации для локального запуска
    └── remote.properties  # файл конфигурации для удаленного запуска
```
____
<a id="jenkins"></a>
## <img width="25" style="vertical-align:middle" title="Jenkins" src="media/logo/Jenkins.svg"> </a> Сборка в <a target="_blank" href="https://jenkins.qa.guru/job/C40-ma1m2-redsoft/"> Jenkins </a>
Для доступа в Jenkins необходима регистрация на ресурсе [Jenkins](https://jenkins.autotests.cloud/)
Для запуска сборки необходимо перейти в раздел <code>Build with parameters</code>, выбрать необходимые параметры и нажать кнопку <code>Build</code>.
____
<p align="center">  
<a href="https://jenkins.qa.guru/job/C40-ma1m2-redsoft/" target="_blank" rel="noopener noreferrer"><img src="media/screen/Jenkins.png" alt="Jenkins" width="950"/></a>  
</p>


### **Параметры сборки в Jenkins:**

- *browser (браузер, по умолчанию chrome)*
- *browserVersion (версия браузера, по умолчанию пустая строка = последняя версия)*
- *browserSize (размер окна браузера, по умолчанию 1366x768)*
- *uiBaseUrl (адрес тестируемого веб-сайта)*
- *env (файл с конфигурацией, по умолчанию local)*

<a id="console"></a>
## Команды для запуска из терминала
___
***Локальный запуск:***
```bash  
./gradlew clean test -Denv=local
```

***Удалённый запуск в Selenoid:***
```bash  
./gradlew clean test -Denv=remote
```
___
<a id="allure"></a>
## <img alt="Allure" height="20" src="media/logo/allure.svg" width="20"/></a> <a name="Allure"></a>Allure [отчет](https://jenkins.qa.guru/job/C40-ma1m2-redsoft/11/allure/)</a>
___

### *Основная страница отчёта*

<p align="center">  
<img title="Allure Overview Dashboard" src="media/screen/Allure Overview.png" width="850">  
</p>  

### *Тест-кейсы*

<p align="center">  
<img title="Allure Tests" src="media/screen/Allure Tests.png" width="850">  
</p>

### *Графики*

  <p align="center">  
<img title="Allure Graphics" src="media/screen/Graphs.png" width="850">
</p>

___
<a id="allure-testops"></a>
## <img alt="Allure" height="25" src="media/logo/AllureTestOps.svg" width="25"/></a>Интеграция с <a target="_blank" href="https://allure.autotests.cloud/project/4065/dashboards">Allure TestOps</a>
____
### *Allure TestOps Dashboard*

<p align="center">  
<img title="Allure TestOps Dashboard" src="media/screen/testops-overview.png" width="850">  
</p>  

### *Ручные тест-кейсы*

<p align="center">  
<img title="Allure Tests" src="media/screen/manual-test-cases.png" width="850">  
</p>

### *Авто тест-кейсы*

<p align="center">  
<img title="Allure TestOps Tests" src="media/screen/XXXXX.png" width="850">  
</p>

___
<a id="jira"></a>
## <img alt="Jira" height="25" src="media/logo/Jira.svg" width="25"/></a> Интеграция с <a target="_blank" href="https://jira.autotests.cloud/browse/HOMEWORK-1116">Jira</a>
____
<p align="center">  
<img title="Jira" src="media/screen/jira.png" width="850">  
</p>

____
<a id="tg"></a>   

## <img width="30" style="vertical-align:middle" title="Telegram" src="media/logo/Telegram.svg">Уведомления в Telegram с использованием бота

После завершения сборки, бот, созданный в <code>Telegram</code>, автоматически обрабатывает и отправляет сообщение с отчетом о прогоне тестов в специально настроенный чат.

____  
<p align="center">  
<img title="Telegram" src="media/screen/WhiteRed tg-bot.png" width="550">  
</p>

____
<a id="video"></a>
## <img alt="Selenoid" height="25" src="media/logo/Selenoid.svg" width="25"/></a> Пример видео с запуском теста на Selenoid
____
<p align="center">
<img title="Selenoid Video" src="media/video/SearchLine13.gif" width="550" height="350"  alt="video">   
</p>
