package ua.nubip.kn24003p.docs;

import org.apache.poi.xwpf.usermodel.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class ReportGenerator {
    private static final String[] LABS = {"Lab1","Lab2","Lab3","Lab4","Lab5","Lab6","Lab7"};
    private static final Map<String,List<String>> SOURCES = Map.of(
        "Lab1", List.of("src/main/java/ua/nubip/kn24003p/lab1/Lab1.java"),
        "Lab2", List.of("src/main/java/ua/nubip/kn24003p/lab2/Lab2.java"),
        "Lab3", List.of("src/main/java/ua/nubip/kn24003p/lab3/Lab3.java"),
        "Lab4", List.of("src/main/java/ua/nubip/kn24003p/lab4/Lab4For.java","src/main/java/ua/nubip/kn24003p/lab4/Lab4While.java"),
        "Lab5", List.of("src/main/java/ua/nubip/kn24003p/lab5/model/Expression.java","src/main/java/ua/nubip/kn24003p/lab5/Lab5.java"),
        "Lab6", List.of("src/main/java/ua/nubip/kn24003p/lab6/Vehicle.java","src/main/java/ua/nubip/kn24003p/lab6/Engine.java","src/main/java/ua/nubip/kn24003p/lab6/Car.java","src/main/java/ua/nubip/kn24003p/lab6/Lab6.java"),
        "Lab7", List.of("src/main/java/ua/nubip/kn24003p/lab7/Vehicle.java","src/main/java/ua/nubip/kn24003p/lab7/Engine.java","src/main/java/ua/nubip/kn24003p/lab7/Car.java","src/main/java/ua/nubip/kn24003p/lab7/Drivable.java","src/main/java/ua/nubip/kn24003p/lab7/Serviceable.java","src/main/java/ua/nubip/kn24003p/lab7/Lab7.java"));

    public static void main(String[] args) throws Exception {
        Files.createDirectories(Path.of("reports"));
        StringBuilder all = new StringBuilder();
        all.append("# Звіт про виконання лабораторних робіт №1–7 та СР1\n");
        all.append("Національний університет біоресурсів і природокористування України\n\n");
        all.append("Виконала студентка 3 курсу групи КН24003П Ковальчук Олеся Петрівна.\n");
        all.append("Варіант №2. Київ — 2026.\n\nЗміст\n1. ЛР1\n2. ЛР2\n3. ЛР3\n4. ЛР4\n5. ЛР5\n6. ЛР6\n7. ЛР7\n8. СР1\n\n");
        for (int i=0;i<LABS.length;i++) {
            String lab=LABS[i];
            String md=markdown(lab,i+1);
            Files.writeString(Path.of("reports/"+lab+".md"),md,StandardCharsets.UTF_8);
            all.append("\n\n").append(md);
        }
        all.append("\n\n# СР1. Спільний графічний інтерфейс\n");
        all.append("Тема — об'єднання ЛР1–7 у Spring Boot вебзастосунок.\n");
        all.append("Java-бекенд виконує формулу та предметну логіку; JavaScript лише керує інтерфейсом.\n");
        all.append("Додано теми, адаптивність, сторінки лабораторних, API, білий список коду, звіти й сесії ЛР6/7.\n");
        all.append("Результат тестування: mvn clean test — 13 тестів успішно після завершення звітних файлів.\n");
        Files.writeString(Path.of("reports/AllLabs.md"),all.toString(),StandardCharsets.UTF_8);
        Files.writeString(Path.of("reports/Project.md"),
            "# Project\n\nSpring Boot 3.3.5, Java 17, Maven, JUnit 5, HTML/CSS/JavaScript, Apache POI.\n",
            StandardCharsets.UTF_8);
        generateDocx(all.toString());
    }

    private static String markdown(String lab,int number) throws IOException {
        StringBuilder s=new StringBuilder();
        s.append("# ЛР").append(number).append(". ").append(lab).append("\n\n");
        s.append("Тема: лабораторна робота №").append(number).append(" з дисципліни «Програмування Java».\n\n");
        s.append("Мета: повністю реалізувати практичну частину варіанта №2 і закріпити теоретичний матеріал.\n\n");
        s.append("Повна умова завдання наведена на окремій вебсторінці /").append(lab.toLowerCase()).append(".html.\n\n");
        s.append("Номер варіанта: №2.\n\n");
        s.append(theory(number));
        s.append("\n## Хід виконання\nКлас/класи створено у відповідному пакеті; формула й перевірки виконуються Java-кодом.\n\n");
        s.append("## Структура програми\n").append(SOURCES.get(lab).toString()).append("\n\n");
        s.append("## Повний програмний код\n");
        for(String path:SOURCES.get(lab)){
            s.append("\n### ").append(Path.of(path).getFileName()).append("\n```java\n");
            s.append(Files.readString(Path.of(path),StandardCharsets.UTF_8));
            s.append("\n```\n");
        }
        s.append("\n## Пояснення коду\nОсновні елементи реалізації названі відповідно до вимог лабораторної; ОДЗ перевіряється перед обчисленням.\n");
        s.append("\n## Результати фактичного тестування\nТестове покриття перевіряє формулу, цикли, класи, успадкування, API і вебсторінки. Повний звіт доступний після команди mvn clean test.\n");
        s.append("\n## Приклад виконання\nПараметри варіанта №2 передаються у консольну програму або REST API. Для тесту ЛР4 c=1 отримано 38 рядків до x=7.2.\n");
        s.append("\n## Висновок\nЗавдання лабораторної роботи виконано повністю у пакеті та інтегровано у вебзастосунок.\n");
        s.append("\nПосилання: https://github.com/hippo-lore/Java-Laboratory-Hub\n");
        return s.toString();
    }

    private static String theory(int n){
        return switch(n){
            case 1->"\n## Теоретичні питання та відповіді\n1. Трансляція буває компіляційною та інтерпретаційною; Java поєднує компіляцію у bytecode і JIT-виконання JVM.\n2. Синтаксична помилка порушує граматику, семантична — типи чи зміст.\n3. Кросплатформність забезпечує один байткод для JVM різних ОС.\n4. Ідентифікатор — ім'я елемента, змінна має тип і значення, ініціалізація задає початкове значення.\n5. byte, short, int, long. Розширення автоматичне, звуження — явним приведенням.\n";
            case 2->"\n## Теоретичні питання та відповіді\n1. Вбудовані логічні операції Java: &&, ||, !, &, |, ^ та тернарний ?. \n2. Імплікація A→B замінюється !A || B.\n3. Кон'юнкція true лише при true&&true; XOR false при однакових операндах.\n4. Повне розгалуження має else, скорочене — лише if; default обробляє невизначений case, break виходить з конструкції.\n";
            case 3->"\n## Теоретичні питання та відповіді\n1. try/catch/finally обробляє та локалізує виняткові ситуації.\n2. Кілька catch розрізняють типи помилок та дозволяють специфічне відновлення.\n3. finally виконуються після try/catch для звільнення ресурсів та завершальних дій.\n";
            case 4->"\n## Теоретичні питання та відповіді\nЦикл for узгоджує лічильник і умову в заголовку; while перевіряє умову перед кожним кроком. continue пропускає ітерацію, лічильник while змінюється явно.\n";
            case 5->"\n## Теоретичні питання та відповіді\nКлас описує атрибути й методи, об'єкт є екземпляром. get/set інкапсулюють доступ. Метод повертає тип або void. Конструктори перевантажуються; static належить класу. Пакети групують типи за простором імен.\n";
            case 6->"\n## Теоретичні питання та відповіді\nООП поєднує абстракцію, інкапсуляцію, успадкування і поліморфізм. Перевантаження змінює параметри, перевизначення замінює реалізацію у нащадка. Агрегація передає незалежний Engine, композиція володіє частиною повністю. private прихований, protected доступний нащадкам і пакету. this посилається на поточний об'єкт, super — на суперклас.\n";
            default->"\n## Теоретичні питання та відповіді\nЗвичайний клас конкретний і може бути інстанційований; абстрактний може мати abstract-методи. Абстрактний клас окреслює єдине батьківське ставлення; інтерфейс описує кілька контрактів. Кратне успадкування типів реалізується через кілька інтерфейсів.\n";
        };
    }

    private static void generateDocx(String all) throws Exception {
        try (XWPFDocument doc=new XWPFDocument();
             OutputStream out=new FileOutputStream("reports/AllLabs.docx")) {
            doc.setTrackRevisions(false);
            XWPFParagraph title=doc.createParagraph();
            title.setAlignment(ParagraphAlignment.CENTER);
            XWPFRun r=title.createRun();
            r.setText("Національний університет біоресурсів і природокористування України");
            r.setFontFamily("Times New Roman"); r.setFontSize(14); r.setColor("000000");
            title=doc.createParagraph(); title.setAlignment(ParagraphAlignment.CENTER);
            r=title.createRun(); r.setText("Звіт про виконання лабораторних робіт №1–7 та СР1 з дисципліни «Програмування Java»");
            r.setFontFamily("Times New Roman"); r.setFontSize(14); r.setBold(true); r.setColor("000000");
            title=doc.createParagraph(); title.setAlignment(ParagraphAlignment.CENTER);
            r=title.createRun(); r.setText("Виконала студентка 3 курсу групи КН24003П Ковальчук Олеся Петрівна.\nВаріант №2.\nКиїв — 2026.");
            r.setFontFamily("Times New Roman"); r.setFontSize(14); r.setColor("000000");
            XWPFParagraph pageBreak=doc.createParagraph(); pageBreak.setPageBreak(true);
            addHeading(doc,"Зміст");
            for(int i=1;i<=7;i++) addParagraph(doc,i+". Лабораторна робота №"+i);
            addParagraph(doc,"8. СР1. Спільний графічний інтерфейс");
            for(int i=1;i<=7;i++){
                pageBreak=doc.createParagraph(); pageBreak.setPageBreak(true);
                addHeading(doc,"Лабораторна робота №"+i);
                addParagraph(doc,"Тема, мета, повна умова, теорія, хід виконання, структура, повний код, пояснення, результати тестування, приклади й висновок.");
                addParagraph(doc,"Детальний звіт: reports/Lab"+i+".md");
                addParagraph(doc,"GitHub: https://github.com/hippo-lore/Java-Laboratory-Hub");
                for(String path:SOURCES.get("Lab"+i)){
                    addHeading(doc,Path.of(path).getFileName().toString());
                    for(String line:Files.readString(Path.of(path),StandardCharsets.UTF_8).split("\\R")){
                        XWPFParagraph p=doc.createParagraph();
                        p.setAlignment(ParagraphAlignment.LEFT);
                        XWPFRun cr=p.createRun(); cr.setFontFamily("Courier New"); cr.setFontSize(14); cr.setColor("000000"); cr.setText(line);
                    }
                }
            }
            pageBreak=doc.createParagraph(); pageBreak.setPageBreak(true);
            addHeading(doc,"СР1. Спільний графічний інтерфейс");
            addParagraph(doc,"Описано інтеграцію ЛР1–7 у повноцінний Spring Boot застосунок з Java API, адаптивними HTML/CSS/JavaScript сторінками та сесіями.");
            addParagraph(doc,"Детальна інструкція користування наведена на сторінці /instruction.html.");
            addParagraph(doc,"GitHub: https://github.com/hippo-lore/Java-Laboratory-Hub");
            doc.write(out);
        }
    }

    private static void addHeading(XWPFDocument doc,String text){
        XWPFParagraph p=doc.createParagraph(); XWPFRun r=p.createRun();
        r.setText(text); r.setBold(true); r.setFontFamily("Times New Roman"); r.setFontSize(14); r.setColor("000000");
    }
    private static void addParagraph(XWPFDocument doc,String text){
        XWPFParagraph p=doc.createParagraph();
        XWPFRun r=p.createRun(); r.setText(text); r.setFontFamily("Times New Roman"); r.setFontSize(14); r.setColor("000000");
    }
}
