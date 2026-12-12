package ua.nubip.kn24003p.api;

import jakarta.servlet.http.HttpSession;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ua.nubip.kn24003p.lab8.Vehicle;
import ua.nubip.kn24003p.lab8.VehicleCollection;
import ua.nubip.kn24003p.lab9.VehicleOperations;
import ua.nubip.kn24003p.lab10.VehicleFileService;
import ua.nubip.kn24003p.lab11.VehicleService;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/** REST API другого модуля для ЛР8–ЛР11 та СР2. */
@RestController
@RequestMapping("/api/module2")
public class Module2Controller {
    private final VehicleService vehicleService;
    public Module2Controller(VehicleService vehicleService){this.vehicleService=vehicleService;}

    /** Повертає масив демонстраційних транспортних засобів ЛР8. */
    @GetMapping("/lab8")
    public Map<String,Object> lab8(){
        Vehicle[] vehicles=VehicleCollection.demoVehicles();
        Map<String,Object> out=new LinkedHashMap<>();
        out.put("vehicles",vehicles);out.put("count",vehicles.length);
        return out;
    }
    /** Фільтрує, сортує або редагує масив ЛР8. */
    @PostMapping("/lab8/action")
    public Map<String,Object> lab8Action(@RequestBody Map<String,Object> body){
        VehicleCollection collection=new VehicleCollection(VehicleCollection.demoVehicles());
        String action=String.valueOf(body.getOrDefault("action","list"));
        if("edit".equals(action)){
            int index=Integer.parseInt(String.valueOf(body.get("index")));
            Vehicle vehicle=new Vehicle(String.valueOf(body.get("brand")),String.valueOf(body.get("model")),
                Integer.parseInt(String.valueOf(body.get("year"))),Integer.parseInt(String.valueOf(body.get("speed"))));
            collection.edit(index,vehicle);
        }else if("filter".equals(action)){
            int minimum=Integer.parseInt(String.valueOf(body.getOrDefault("minimum","200")));
            collection=new VehicleCollection(collection.filterByMaxSpeed(minimum));
        }else if("speedAsc".equals(action)){collection.sortByMaxSpeed(true);}
        else if("speedDesc".equals(action)){collection.sortByMaxSpeed(false);}
        else if("yearAsc".equals(action)){collection.sortByYear(true);}
        else if("yearDesc".equals(action)){collection.sortByYear(false);}
        Map<String,Object> out=new LinkedHashMap<>();
        out.put("vehicles",collection.getVehicles());out.put("count",collection.size());out.put("lines",collection.printAll());
        return out;
    }
    /** Виконує пошук і сортування рядкових полів ЛР9. */
    @PostMapping("/lab9/action")
    public Map<String,Object> lab9Action(@RequestBody Map<String,Object> body){
        Vehicle[] vehicles=VehicleCollection.demoVehicles();
        String action=String.valueOf(body.getOrDefault("action","brandAsc"));
        if("brandAsc".equals(action)||"brandDesc".equals(action)){
            VehicleOperations.sortByBrand(vehicles,"brandAsc".equals(action));
        }else if("search".equals(action)){
            vehicles=VehicleOperations.search(vehicles,String.valueOf(body.getOrDefault("text","")));
        }else if("regex".equals(action)){
            vehicles=VehicleOperations.filterByRegex(vehicles,String.valueOf(body.getOrDefault("regex","")));
        }
        Map<String,Object> out=new LinkedHashMap<>();
        out.put("vehicles",vehicles);out.put("count",vehicles.length);
        out.put("minimum",VehicleOperations.minimumMessage(vehicles));
        out.put("maximum",VehicleOperations.maximumMessage(vehicles));
        return out;
    }
    /** Завантажує текстовий файл і зчитує його в масив на сервері Java. */
    @PostMapping("/lab10/upload")
    public Map<String,Object> lab10Upload(@RequestParam("file") MultipartFile file,HttpSession session) throws Exception{
        if(file.isEmpty()) throw new IllegalArgumentException("Файл порожній.");
        if(file.getSize()>5_000_000) throw new IllegalArgumentException("Розмір текстового файлу перевищує 5 МБ.");
        Vehicle[] vehicles=VehicleFileService.readText(new String(file.getBytes(),StandardCharsets.UTF_8));
        session.setAttribute("lab10-vehicles",vehicles);
        return lab10Result(vehicles);
    }
    /** Завантажує приклад текстового файлу з ресурсів JAR. */
    @GetMapping("/lab10/example")
    public Map<String,Object> lab10Example(HttpSession session) throws Exception{
        Vehicle[] vehicles=VehicleFileService.readExample();
        session.setAttribute("lab10-vehicles",vehicles);
        return lab10Result(vehicles);
    }
    /** Завантажує приклад vehicles.txt на комп'ютер користувача. */
    @GetMapping("/lab10/example-file")
    public ResponseEntity<Resource> lab10ExampleFile() throws Exception{
        Vehicle[] vehicles=VehicleFileService.readExample();
        String text=Arrays.stream(vehicles).map(v->v.getBrand()+"|"+v.getModel()+"|"+v.getProductionYear()+"|"+v.getMaxSpeed())
            .collect(java.util.stream.Collectors.joining("\n"))+"\n";
        byte[] bytes=text.getBytes(StandardCharsets.UTF_8);
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,
            ContentDisposition.attachment().filename("vehicles.txt").build().toString())
            .contentType(MediaType.TEXT_PLAIN).body(new ByteArrayResource(bytes));
    }
    /** Читає власний завантажений бінарний .dat-файл без десеріалізації Java-об'єктів. */
    @PostMapping("/lab10/binary-upload")
    public Map<String,Object> lab10BinaryUpload(@RequestParam("file") MultipartFile file,HttpSession session) throws Exception{
        if(file.isEmpty()) throw new IllegalArgumentException("Бінарний файл порожній.");
        if(file.getSize()>10_000_000) throw new IllegalArgumentException("Бінарний файл перевищує 10 МБ.");
        Path path=Files.createTempFile("uploaded",".dat");
        try{
            file.transferTo(path);
            Vehicle[] vehicles=VehicleFileService.readBinary(path);
            session.setAttribute("lab10-vehicles",vehicles);
            return lab10Result(vehicles);
        }finally{Files.deleteIfExists(path);}
    }
    /** Сортує масив ЛР10 за максимальною швидкістю. */
    @PostMapping("/lab10/sort")
    public Map<String,Object> lab10Sort(HttpSession session){
        Vehicle[] vehicles=(Vehicle[])session.getAttribute("lab10-vehicles");
        if(vehicles==null) throw new IllegalArgumentException("Спочатку завантажте текстові дані.");
        VehicleFileService.sortBySpeed(vehicles);
        return lab10Result(vehicles);
    }
    /** Записує поточний масив у бінарний .dat-файл і повертає завантажувані байти. */
    @GetMapping("/lab10/binary")
    public ResponseEntity<Resource> lab10Binary(HttpSession session) throws Exception{
        Vehicle[] vehicles=(Vehicle[])session.getAttribute("lab10-vehicles");
        if(vehicles==null) throw new IllegalArgumentException("Спочатку завантажте текстові дані.");
        Path path=Files.createTempFile("vehicles",".dat");
        try { VehicleFileService.writeBinary(vehicles,path);byte[] bytes=Files.readAllBytes(path);
            return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,
                ContentDisposition.attachment().filename("vehicles.dat").build().toString())
                .contentType(MediaType.APPLICATION_OCTET_STREAM).body(new ByteArrayResource(bytes));
        }finally{Files.deleteIfExists(path);}
    }
    /** Відкриває завантажений у сесію масив або серверний приклад. */
    @PostMapping("/lab10/open")
    public Map<String,Object> lab10Open(HttpSession session){
        Vehicle[] vehicles=(Vehicle[])session.getAttribute("lab10-vehicles");
        if(vehicles==null) throw new IllegalArgumentException("Спочатку завантажте або згенеруйте дані.");
        return lab10Result(vehicles);
    }
    private Map<String,Object> lab10Result(Vehicle[] vehicles){
        Map<String,Object> out=new LinkedHashMap<>();
        out.put("vehicles",vehicles);out.put("count",vehicles.length);
        out.put("text",Arrays.stream(vehicles).map(Vehicle::toString).toList());
        return out;
    }

    /** Перегляд усіх записів таблиці vehicles. */
    @GetMapping("/lab11")
    public List<Vehicle> lab11List(){return vehicleService.findAll();}
    /** Створює запис таблиці vehicles. */
    @PostMapping("/lab11")
    public Vehicle lab11Create(@RequestBody Map<String,Object> body){
        return vehicleService.create(vehicleFromBody(body));
    }
    /** Редагує запис за id. */
    @PutMapping("/lab11/{id}")
    public Vehicle lab11Update(@PathVariable long id,@RequestBody Map<String,Object> body){
        return vehicleService.update(id,vehicleFromBody(body));
    }
    /** Видаляє запис за id. */
    @DeleteMapping("/lab11/{id}")
    public Map<String,Object> lab11Delete(@PathVariable long id){
        vehicleService.delete(id);return Map.of("message","Запис видалено.","id",id);
    }
    /** Пошук записів за маркою або моделлю. */
    @GetMapping("/lab11/search")
    public List<Vehicle> lab11Search(@RequestParam(defaultValue="") String text){return vehicleService.search(text);}
    /** Вибірка записів із мінімальною максимальною швидкістю. */
    @GetMapping("/lab11/min-speed")
    public List<Vehicle> lab11Speed(@RequestParam(defaultValue="200") int speed){return vehicleService.minimumSpeed(speed);}
    private Vehicle vehicleFromBody(Map<String,Object> body){
        Vehicle vehicle=new Vehicle(String.valueOf(body.get("brand")),String.valueOf(body.get("model")),
            Integer.parseInt(String.valueOf(body.get("productionYear"))),
            Integer.parseInt(String.valueOf(body.get("maxSpeed"))));
        if(body.get("id")!=null) vehicle.setId(Long.parseLong(String.valueOf(body.get("id"))));
        return vehicle;
    }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String,Object>> badInput(IllegalArgumentException exception){
        return ResponseEntity.badRequest().body(Map.of("error",exception.getMessage()));
    }
}
