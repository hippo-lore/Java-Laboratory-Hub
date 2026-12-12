package ua.nubip.kn24003p.api;

import jakarta.servlet.http.HttpSession;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ua.nubip.kn24003p.lab1.Lab1;
import ua.nubip.kn24003p.lab2.Lab2;
import ua.nubip.kn24003p.lab3.Lab3;
import ua.nubip.kn24003p.lab4.Lab4For;
import ua.nubip.kn24003p.lab4.Lab4While;
import ua.nubip.kn24003p.lab5.model.Expression;
import ua.nubip.kn24003p.lab6.Car;
import ua.nubip.kn24003p.lab6.Engine;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api")
public class LabController {
    private static final Set<String> ALLOWED_SOURCES = Set.of(
        "src/main/java/ua/nubip/kn24003p/lab1/Lab1.java",
        "src/main/java/ua/nubip/kn24003p/lab2/Lab2.java",
        "src/main/java/ua/nubip/kn24003p/lab3/Lab3.java",
        "src/main/java/ua/nubip/kn24003p/lab4/Lab4For.java",
        "src/main/java/ua/nubip/kn24003p/lab4/Lab4While.java",
        "src/main/java/ua/nubip/kn24003p/lab5/Lab5.java",
        "src/main/java/ua/nubip/kn24003p/lab5/model/Expression.java",
        "src/main/java/ua/nubip/kn24003p/lab6/Vehicle.java",
        "src/main/java/ua/nubip/kn24003p/lab6/Engine.java",
        "src/main/java/ua/nubip/kn24003p/lab6/Car.java",
        "src/main/java/ua/nubip/kn24003p/lab6/Lab6.java",
        "src/main/java/ua/nubip/kn24003p/lab7/Vehicle.java",
        "src/main/java/ua/nubip/kn24003p/lab7/Engine.java",
        "src/main/java/ua/nubip/kn24003p/lab7/Car.java",
        "src/main/java/ua/nubip/kn24003p/lab7/Drivable.java",
        "src/main/java/ua/nubip/kn24003p/lab7/Serviceable.java",
        "src/main/java/ua/nubip/kn24003p/lab7/Lab7.java"
        ,
        "src/main/java/ua/nubip/kn24003p/lab8/Vehicle.java",
        "src/main/java/ua/nubip/kn24003p/lab8/VehicleCollection.java",
        "src/main/java/ua/nubip/kn24003p/lab8/Lab8.java",
        "src/main/java/ua/nubip/kn24003p/lab9/VehicleOperations.java",
        "src/main/java/ua/nubip/kn24003p/lab9/Lab9.java",
        "src/main/java/ua/nubip/kn24003p/lab10/VehicleFileService.java",
        "src/main/java/ua/nubip/kn24003p/lab10/Lab10.java",
        "src/main/java/ua/nubip/kn24003p/lab11/VehicleRepository.java",
        "src/main/java/ua/nubip/kn24003p/lab11/VehicleService.java",
        "src/main/java/ua/nubip/kn24003p/lab11/Lab11.java",
        "src/main/java/ua/nubip/kn24003p/api/Module2Controller.java"
    );

    @PostMapping("/lab1")
    public Map<String, Object> lab1(@RequestBody Map<String, String> body) {
        double x = Double.parseDouble(body.get("x"));
        double c = 1.0;
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("x", x);
        out.put("c", c);
        out.put("result", Lab1.calculate(x, c));
        return out;
    }

    @PostMapping("/lab2")
    public Map<String, Object> lab2(@RequestBody Map<String, String> body) {
        double x = Double.parseDouble(body.get("x"));
        double c = Double.parseDouble(body.get("c"));
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("x", x);
        out.put("c", c);
        String error = Lab2.validate(x, c);
        if (error != null) throw new IllegalArgumentException(error);
        out.put("result", Lab2.calculate(x, c));
        return out;
    }

    @PostMapping("/lab3")
    public Map<String, Object> lab3(@RequestBody Map<String, String> body) {
        String x = body.get("x");
        String c = body.get("c");
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("result", Lab3.calculate(x, c));
        return out;
    }

    @PostMapping("/lab4")
    public Map<String, Object> lab4(@RequestBody Map<String, String> body) {
        double c = Double.parseDouble(body.get("c"));
        if (!Double.isFinite(c)) throw new IllegalArgumentException("c має бути скінченним.");
        List<Lab4For.Row> forRows = Lab4For.calculate(c);
        List<Lab4While.Row> whileRows = Lab4While.calculate(c);
        int executed = (int) forRows.stream().filter(r -> "ВИКОНАНО".equals(r.status())).count();
        int skipped = forRows.size() - executed;
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("forRows", forRows);
        out.put("whileRows", whileRows);
        out.put("iterations", forRows.size());
        out.put("executed", executed);
        out.put("skipped", skipped);
        out.put("lastX", Lab4For.START + (Lab4For.ITERATIONS - 1) * Lab4For.STEP);
        return out;
    }

    @PostMapping("/lab5")
    public Map<String, Object> lab5(@RequestBody Map<String, String> body) {
        double x = Double.parseDouble(body.get("x"));
        double c = Double.parseDouble(body.get("c"));
        Expression expression = new Expression(x, c);
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("x", expression.getX());
        out.put("c", expression.getC());
        out.put("instanceResult", expression.calculate());
        out.put("staticResult", Expression.calculate(x, c));
        out.put("objectCount", Expression.getObjectCount());
        return out;
    }

    @PostMapping("/lab6/action")
    public Map<String, Object> lab6(HttpSession session, @RequestBody Map<String, Object> body) {
        Car car = (Car) session.getAttribute("lab6-car");
        Engine engine = (Engine) session.getAttribute("lab6-engine");
        if (car == null) {
            engine = new Engine(
                String.valueOf(body.getOrDefault("engineType", "Бензиновий")),
                Double.parseDouble(String.valueOf(body.getOrDefault("power", "150"))),
                Double.parseDouble(String.valueOf(body.getOrDefault("volume", "2.0"))));
            car = new Car(
                "Автомобіль",
                String.valueOf(body.getOrDefault("brand", "Без бренду")),
                Integer.parseInt(String.valueOf(body.getOrDefault("year", "2026"))),
                0.0,
                Integer.parseInt(String.valueOf(body.getOrDefault("doors", "5"))),
                engine);
            session.setAttribute("lab6-car", car);
            session.setAttribute("lab6-engine", engine);
        }
        String action = String.valueOf(body.getOrDefault("action", "info"));
        if ("start".equals(action)) car.startEngine();
        if ("stop".equals(action)) car.stopEngine();
        if ("accelerate".equals(action)) car.accelerate(Double.parseDouble(String.valueOf(body.getOrDefault("value", "10"))));
        if ("brake".equals(action)) car.brake();
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("brand", car.getBrand());
        out.put("year", car.getYear());
        out.put("doors", car.getDoors());
        out.put("speed", car.getSpeed());
        out.put("engineRunning", engine.isRunning());
        out.put("engineType", engine.getType());
        out.put("power", engine.getPower());
        out.put("volume", engine.getVolume());
        return out;
    }

    @PostMapping("/lab7/action")
    public Map<String, Object> lab7(HttpSession session, @RequestBody Map<String, Object> body) {
        ua.nubip.kn24003p.lab7.Car car = (ua.nubip.kn24003p.lab7.Car) session.getAttribute("lab7-car");
        ua.nubip.kn24003p.lab7.Engine engine = (ua.nubip.kn24003p.lab7.Engine) session.getAttribute("lab7-engine");
        if (car == null) {
            engine = new ua.nubip.kn24003p.lab7.Engine(
                String.valueOf(body.getOrDefault("engineType", "Гібридний")),
                Double.parseDouble(String.valueOf(body.getOrDefault("power", "180"))),
                Double.parseDouble(String.valueOf(body.getOrDefault("volume", "1.8"))));
            car = new ua.nubip.kn24003p.lab7.Car(
                "Седан",
                String.valueOf(body.getOrDefault("brand", "Toyota")),
                Integer.parseInt(String.valueOf(body.getOrDefault("year", "2025"))),
                0.0,
                Integer.parseInt(String.valueOf(body.getOrDefault("doors", "4"))),
                engine);
            session.setAttribute("lab7-car", car);
            session.setAttribute("lab7-engine", engine);
        }
        ua.nubip.kn24003p.lab7.Drivable drivable = car;
        ua.nubip.kn24003p.lab7.Serviceable serviceable = car;
        String action = String.valueOf(body.getOrDefault("action", "info"));
        if ("start".equals(action)) drivable.startEngine();
        if ("stop".equals(action)) drivable.stopEngine();
        if ("accelerate".equals(action)) drivable.accelerate(Double.parseDouble(String.valueOf(body.getOrDefault("value", "10"))));
        if ("brake".equals(action)) drivable.brake();
        if ("inspect".equals(action)) serviceable.inspect();
        if ("repair".equals(action)) serviceable.repair();
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("speed", car.getSpeed());
        out.put("doors", car.getDoors());
        out.put("engineRunning", engine.isRunning());
        out.put("engineType", engine.getType());
        out.put("serviceStatus", serviceable.getServiceStatus());
        return out;
    }

    @ExceptionHandler({IllegalArgumentException.class, NumberFormatException.class})
    public ResponseEntity<Map<String, Object>> handleBadInput(RuntimeException exception) {
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("error", exception.getMessage());
        return ResponseEntity.badRequest().body(out);
    }

    @GetMapping("/source")
    public ResponseEntity<String> source(@RequestParam String path) throws IOException {
        if (!ALLOWED_SOURCES.contains(path)) return ResponseEntity.badRequest().body("Файл не входить до білої області дозволених джерел.");
        Path file = Path.of(path);
        if (Files.isRegularFile(file)) return ResponseEntity.ok(Files.readString(file, StandardCharsets.UTF_8));
        try (java.io.InputStream input = getClass().getClassLoader().getResourceAsStream(path)) {
            if (input != null) return ResponseEntity.ok(new String(input.readAllBytes(), StandardCharsets.UTF_8));
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/download-source")
    public ResponseEntity<Resource> downloadSource(@RequestParam String path) throws IOException {
        if (!ALLOWED_SOURCES.contains(path)) return ResponseEntity.badRequest().build();
        byte[] bytes;
        Path file = Path.of(path);
        if (Files.isRegularFile(file)) {
            bytes = Files.readAllBytes(file);
        } else {
            try (java.io.InputStream input = getClass().getClassLoader().getResourceAsStream(path)) {
                if (input == null) return ResponseEntity.notFound().build();
                bytes = input.readAllBytes();
            }
        }
        ByteArrayResource resource = new ByteArrayResource(bytes);
        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, ContentDisposition.attachment().filename(Path.of(path).getFileName().toString()).build().toString())
            .contentType(MediaType.parseMediaType("text/x-java-source"))
            .contentLength(bytes.length)
            .body(resource);
    }

    @GetMapping("/report")
    public ResponseEntity<Resource> report(@RequestParam(defaultValue = "Lab1.md") String name) throws IOException {
        if (!name.matches("(Lab[1-7]|Lab8|Lab9|Lab10|Lab11|SR2|Module2|Project|AllLabs)\\.md|AllLabs\\.docx|Module2\\.docx")) return ResponseEntity.badRequest().build();
        Path file = Path.of("reports").resolve(name).normalize();
        byte[] bytes;
        if (Files.isRegularFile(file)) {
            bytes = Files.readAllBytes(file);
        } else {
            try (java.io.InputStream input = getClass().getClassLoader().getResourceAsStream("reports/" + name)) {
                if (input == null) return ResponseEntity.notFound().build();
                bytes = input.readAllBytes();
            }
        }
        MediaType type = name.endsWith(".docx")
            ? MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.wordprocessingml.document")
            : MediaType.TEXT_PLAIN;
        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, ContentDisposition.attachment().filename(name).build().toString())
            .contentType(type)
            .body(new ByteArrayResource(bytes));
    }
}
