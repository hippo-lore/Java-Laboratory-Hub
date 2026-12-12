# Java Laboratory Hub

Навчальний вебзастосунок ЛР1–7 і СР1 з дисципліни «Програмування Java» для Ковальчук Олесі Петрівни, НУБіП України, група КН24003П, 3 курс, варіант №2.

## Технології
- Java 17
- Spring Boot 3.3.5
- Maven
- JUnit 5 і Spring MockMvc
- HTML5, CSS3, JavaScript
- Apache POI

## Структура
- `src/main/java/ua/nubip/kn24003p/lab1` — ЛР1
- `lab2` — ЛР2
- `lab3` — ЛР3
- `lab4` — ЛР4: `Lab4For.java`, `Lab4While.java`
- `lab5` і `lab5/model` — ЛР5
- `lab6` — ЛР6
- `lab7` — ЛР7
- `api` — REST контролер
- `docs` — генерація звітів і DOCX
- `src/main/resources/static` — вебсторінки, CSS, JS, UML
- `src/test/java` — JUnit-тести
- `reports` — Markdown і AllLabs.docx

## Запуск
```bash
java -version
mvn -version
mvn clean test
mvn clean package
mvn spring-boot:run
```
Застосунок доступний на `http://localhost:8080/`. Порт змінюється змінною `PORT`:
```bash
PORT=8081 mvn spring-boot:run
```

## Незалежний консольний запуск
```bash
mvn -q compile
java -cp target/classes ua.nubip.kn24003p.lab1.Lab1
java -cp target/classes ua.nubip.kn24003p.lab2.Lab2
java -cp target/classes ua.nubip.kn24003p.lab3.Lab3
java -cp target/classes ua.nubip.kn24003p.lab4.Lab4For
java -cp target/classes ua.nubip.kn24003p.lab4.Lab4While
java -cp target/classes ua.nubip.kn24003p.lab5.Lab5
java -cp target/classes ua.nubip.kn24003p.lab6.Lab6
java -cp target/classes ua.nubip.kn24003p.lab7.Lab7
```

## Інтерфейс
Головна `/`, лабораторні `/lab1.html`–`/lab7.html`, інструкція `/instruction.html`, звіти `/reports.html`, автор `/author.html`.
Вебзапити викликають REST-методи Java; JavaScript тільки керує формами і відображенням.
Білий список `/api/source` дозволяє читати тільки перелічені Java-файли.

## Фотографія
Помістіть справжню фотографію у `src/main/resources/static/images/author.jpg`. За відсутності файла показується нейтральний аватар.

## Звіти
`reports/Lab1.md`–`reports/Lab7.md`, `reports/Project.md`, `reports/AllLabs.md`, реальний `reports/AllLabs.docx`.
Повторно створити звіти:
```bash
mvn -q compile exec:java -Dexec.mainClass=ua.nubip.kn24003p.docs.ReportGenerator
```

## Docker і Render
```bash
mvn clean package
docker build -t java-laboratory-hub .
docker run -e PORT=8080 -p 8080:8080 java-laboratory-hub
```
На Render використайте `Dockerfile` або `render.yaml`. Порт береться зі змінної `PORT`, типове значення `8080`.

## Модуль 2
Другий модуль знаходиться у пакетах `lab8`–`lab11` і на сторінках `/lab8.html`–`/lab11.html`.

- ЛР8 — масив транспортних засобів, редагування, фільтрація і сортування.
- ЛР9 — рядковий пошук, regex, мінімум і максимум швидкості.
- ЛР10 — читання текстового `vehicles.txt`, сортування і власний бінарний `.dat` формат.
- ЛР11 — Spring JDBC CRUD з H2; PostgreSQL-профіль доступний через `application-postgres.properties`.

Основна H2-база знаходиться в пам'яті і може скидатися після перезапуску Render. Для PostgreSQL задайте змінні `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASSWORD` і запустіть профіль `postgres`.

Генерація звітів другого модуля:
```bash
mvn -q compile exec:java -Dexec.mainClass=ua.nubip.kn24003p.docs.Module2ReportGenerator
```
Генерація API-документації:
```bash
mvn javadoc:javadoc
```
Згенерована документація вбудована у JAR за адресою `/api-docs/index.html`.
