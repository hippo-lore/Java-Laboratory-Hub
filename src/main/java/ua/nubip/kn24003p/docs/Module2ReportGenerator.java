package ua.nubip.kn24003p.docs;

import org.apache.poi.xwpf.usermodel.*;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Генератор звітів другого модуля та справжнього Module2.docx. */
public class Module2ReportGenerator {
    private static final List<String> LABS=List.of("Lab8","Lab9","Lab10","Lab11");

    public static void main(String[] args) throws Exception{
        Files.createDirectories(Path.of("reports"));
        StringBuilder all=new StringBuilder();
        all.append("# Модуль 2. ЛР8–11 та СР2\n\n");
        all.append("Національний університет біоресурсів і природокористування України\n");
        all.append("Ковальчук Олеся Петрівна, КН24003П, варіант №2.\n\n");
        for(int i=0;i<LABS.size();i++){
            String name=LABS.get(i);String md=markdown(name,8+i);
            Files.writeString(Path.of("reports/"+name+".md"),md,StandardCharsets.UTF_8);
            all.append("\n\n").append(md);
        }
        String sr2="# СР2. Проєкт другого модуля\n\n";
        sr2+="Мета: об'єднати ЛР8–11 у єдиний вебзастосунок Java Laboratory Hub.\n";
        sr2+="Реалізовано масиви, рядки, безпечні текстові і бінарні файли та JDBC CRUD у H2. ";
        sr2+="PostgreSQL-конфігурація є бонусним профілем і не перевірена на сервері PostgreSQL.\n";
        sr2+="Фактична перевірка проекту відбувається командами mvn clean test, mvn clean package і запуском JAR.\n";
        Files.writeString(Path.of("reports/SR2.md"),sr2,StandardCharsets.UTF_8);
        all.append("\n\n").append(sr2);
        Files.writeString(Path.of("reports/Module2.md"),all.toString(),StandardCharsets.UTF_8);
        generateDocx(all.toString());
    }

    private static String markdown(String name,int number) throws Exception{
        StringBuilder md=new StringBuilder("# ЛР"+number+". ");
        md.append(switch(number){case 8->"Масиви";case 9->"Робота з рядками";case 10->"Робота з файлами";default->"Бази даних";}).append("\n\n");
        md.append("Тема: лабораторна робота №").append(number).append(" другого модуля, варіант №2 — Транспортний засіб.\n\n");
        md.append("Мета: реалізувати практичну частину ЛР").append(number).append(" з повною Java-логікою та вебінтерфейсом.\n\n");
        md.append("Повна умова наведена на окремій сторінці /lab").append(number).append(".html.\n\n");
        md.append(theory(number));
        md.append("\n## Хід виконання\n");
        for(String path:sources(number)){
            md.append("- `").append(path).append("`\n");
        }
        md.append("\n## Повний програмний код\n");
        for(String path:sources(number)){
            md.append("\n### ").append(Path.of(path).getFileName()).append("\n```java\n");
            md.append(Files.readString(Path.of(path),StandardCharsets.UTF_8));
            md.append("\n```\n");
        }
        md.append("\n## Пояснення коду\n\nКожна операція виконується Java-класами і REST-контролером, а JavaScript лише відображає дані у таблиці.");
        md.append("\n\n## Результати фактичного тестування\n\nПокриття перевіряє масиви, сортування, пошук, regex, файли, H2 CRUD і доступність API.");
        md.append("\n\n## Приклад виконання\n\nДля ЛР10 приклад містить 10 записів формату марка|модель|рік|максимальна швидкість.");
        md.append("\n\n## Висновок\n\nЛабораторна ЛР").append(number).append(" реалізована в окремому пакеті та інтегрована у загальний застосунок.\n");
        md.append("\nПосилання на GitHub: https://github.com/hippo-lore/Java-Laboratory-Hub\n");
        return md.toString();
    }

    private static String theory(int number){
        return switch(number){
            case 8->"\n## Теоретична частина\n1. Масив — упорядкована структура фіксованої довжини.\n2. П'ятий елемент має індекс 4.\n3. Розмір визначає атрибут length.\n4. Елементи масиву можуть бути primitive або reference типами.\n";
            case 9->"\n## Теоретична частина\nString порівнюється і фільтрується у Java; регекс компілюється Pattern і перевіряється Matcher. Некоректний вираз перехоплюється через PatternSyntaxException.\n";
            case 10->"\n## Теоретична частина\nJava I/O використовує потоки вводу-виводу й try-with-resources. Власний бінарний формат перевіряє заголовок, кількість, довжину полів і розмір. ObjectInputStream довільних об'єктів не використовується.\n";
            default->"\n## Теоретична частина\nРеляційна таблиця vehicles містить первинний ключ і перевірки. Spring JDBC виконує параметризовані CRUD-запити. Основна БД — H2 in-memory; PostgreSQL — додатковий профіль.\n";
        };
    }
    private static List<String> sources(int number){
        return switch(number){
            case 8->List.of("src/main/java/ua/nubip/kn24003p/lab8/Vehicle.java","src/main/java/ua/nubip/kn24003p/lab8/VehicleCollection.java","src/main/java/ua/nubip/kn24003p/lab8/Lab8.java");
            case 9->List.of("src/main/java/ua/nubip/kn24003p/lab9/VehicleOperations.java","src/main/java/ua/nubip/kn24003p/lab9/Lab9.java");
            case 10->List.of("src/main/java/ua/nubip/kn24003p/lab10/VehicleFileService.java","src/main/java/ua/nubip/kn24003p/lab10/Lab10.java");
            default->List.of("src/main/java/ua/nubip/kn24003p/lab11/VehicleRepository.java","src/main/java/ua/nubip/kn24003p/lab11/VehicleService.java","src/main/java/ua/nubip/kn24003p/lab11/Lab11.java","src/main/java/ua/nubip/kn24003p/api/Module2Controller.java");
        };
    }
    private static void generateDocx(String all) throws Exception{
        try(XWPFDocument doc=new XWPFDocument();FileOutputStream out=new FileOutputStream("reports/Module2.docx")){
            XWPFParagraph p=doc.createParagraph();p.setAlignment(ParagraphAlignment.CENTER);
            run(p,"Національний університет біоресурсів і природокористування України",true);
            p=doc.createParagraph();p.setAlignment(ParagraphAlignment.CENTER);
            run(p,"Звіт з другого модуля: ЛР8–11 та СР2 з дисципліни «Програмування Java»",true);
            p=doc.createParagraph();p.setAlignment(ParagraphAlignment.CENTER);
            run(p,"Виконала студентка 3 курсу групи КН24003П Ковальчук Олеся Петрівна.\nВаріант №2.\nКиїв — 2026.",false);
            for(String lab:LABS){
                p=doc.createParagraph();p.setPageBreak(true);run(p,lab+": повна теорія, умова, структура, код, результати та висновок.",true);
                for(String path:sources(Integer.parseInt(lab.substring(3)))) for(String line:Files.readString(Path.of(path),StandardCharsets.UTF_8).split("\\R")){
                    XWPFParagraph code=doc.createParagraph();run(code,line,false);
                }
            }
            p=doc.createParagraph();p.setPageBreak(true);run(p,"СР2. Об'єднання ЛР8–11 у Java Laboratory Hub.",true);
            run(doc.createParagraph(),"Основна база — H2 in-memory. Дані можуть скидатися після перезапуску Render.",false);
            run(doc.createParagraph(),"Бонусний PostgreSQL-профіль існує окремо і не був перевірений на сервері PostgreSQL.",false);
            doc.write(out);
        }
    }
    private static void run(XWPFParagraph p,String text,boolean bold){
        XWPFRun r=p.createRun();r.setText(text);r.setBold(bold);r.setFontFamily("Times New Roman");r.setFontSize(14);r.setColor("000000");
    }
}
