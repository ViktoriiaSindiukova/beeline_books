

# 📚 Beeline Books — UI Automation

<p align="center">
  <img src="images/banner.png" alt="Beeline Books UI Automation" width="100%">
</p>

<p align="center">
  <a href="https://books.beeline.ru/">Beeline Books</a> · UI Automation Project
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?logo=openjdk" alt="Java 21">
  <img src="https://img.shields.io/badge/Selenide-7.14.0-4B9CD3" alt="Selenide">
  <img src="https://img.shields.io/badge/JUnit-5-25A162?logo=junit5" alt="JUnit 5">
  <img src="https://img.shields.io/badge/Gradle-Build-02303A?logo=gradle" alt="Gradle">
  <img src="https://img.shields.io/badge/Jenkins-CI-D24939?logo=jenkins" alt="Jenkins">
</p>

## ✨ О проекте  
Проект автоматизации тестирования пользовательского интерфейса сервиса [Книги Билайн](https://books.beeline.ru/).

В центре внимания — реальные пользовательские сценарии: поиск книг, AI-рекомендации и возрастные ограничения. Тесты можно запускать локально и на удалённом браузере через Selenoid.

Отдельный акцент сделан на параметризации: тестовые данные и настройки запуска можно менять без редактирования исходного кода.

## 🛠 Технологии

- Java 21
- Selenide
- JUnit 5
- Gradle
- Allure
- Jenkins
- Selenoid

## 🧪 Реализованные тесты

### 🔎 Поиск книг
- Поиск книги по названию.
- Поиск книг по автору.

### 🤖 AI-рекомендации
- Получение рекомендаций по запросу пользователя.
- Проверка отсутствия дублирующихся книг.
- Проверка ссылок на рекомендованные книги.

###  🔞 Возрастные ограничения
- Проверка ограничения доступа для несовершеннолетних пользователей.

## ⚙️ Параметризация тестов

Тестовые данные передаются через системные свойства Java. Это позволяет проверять разные книги и авторов, не меняя код тестов.

Например:

```bash
./gradlew clean test \
  "-Dbook=Мечтают ли андроиды об электроовцах" \
  "-Dauthor=Филип К. Дик"
```

## 🚀 Запуск

**Локально:**

```bash
./gradlew clean test
```

**С передачей тестовых данных:**

```bash
./gradlew clean test \
  "-Dbook=Дюна" \
  "-Dauthor=Фрэнк Герберт"
```

Для удалённого запуска предусмотрена конфигурация браузера и подключения к Selenoid.


## 🔄 CI — Jenkins

Тесты интегрированы в Jenkins и запускаются на удалённом браузере через Selenoid. Параметры сборки позволяют выбирать тестовые данные и настройки браузера без изменения кода.

<p align="center">
  <img src="images/jenkins.png" alt="Jenkins build parameters" width="90%">
</p>

<p align="center">
  <img src="images/Jenkins_parameters.png" alt="Jenkins build parameters" width="90%">
</p>

После запуска сборки автоматически выполняются:

- 🧪 UI-тесты;
- 📊 формирование Allure Report;
- 📈 передача результатов в Allure TestOps;
- 📩 отправка уведомления о результатах сборки в Telegram.

Таким образом, весь процесс — от запуска тестов до получения результатов — автоматизирован.

## 📊 Allure Report

Результаты тестирования доступны в наглядном Allure Report: статистика запуска, статусы тестов, шаги выполнения и диагностические материалы.

<p align="center">
  <img src="images/Allure_dashboards.png" alt="Allure Report overview" width="90%">
</p>

<p align="center">
  <img src="images/Allure_steps.png" alt="Allure test details" width="90%">
</p>

## 📈 Allure TestOps

Результаты автоматизированных проверок передаются в Allure TestOps, где их можно анализировать и отслеживать историю запусков.

<p align="center">
  <img src="images/TestOps_faile.png" alt="Allure TestOps dashboard" width="90%">
</p>


## 📩 Telegram Notifications

После завершения Jenkins-сборки в Telegram автоматически отправляется уведомление с результатами тестирования.

<p align="center">
  <img src="images/telegram.png" alt="Telegram build notification" width="70%">
</p>
