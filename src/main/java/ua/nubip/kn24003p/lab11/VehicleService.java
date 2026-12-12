package ua.nubip.kn24003p.lab11;

import ua.nubip.kn24003p.lab8.Vehicle;
import org.springframework.stereotype.Service;
import java.util.List;

/** Бізнес-рівень CRUD-операцій реляційної бази транспортних засобів. */
@Service
public class VehicleService {
    private final VehicleRepository repository;

    /** @param repository JDBC-сховище */
    public VehicleService(VehicleRepository repository){this.repository=repository;}
    /** @return усі записи */
    public List<Vehicle> findAll(){return repository.findAll();}
    /** Пошук за рядком марки або моделі. */
    public List<Vehicle> search(String text){return repository.search(text);}
    /** Вибірка за мінімальною швидкістю. */
    public List<Vehicle> minimumSpeed(int minimumSpeed){
        if(minimumSpeed<1||minimumSpeed>1000) throw new IllegalArgumentException("Швидкість має бути від 1 до 1000.");
        return repository.findByMinimumSpeed(minimumSpeed);
    }
    /** Додає валідований запис. */
    public Vehicle create(Vehicle vehicle){return repository.create(vehicle);}
    /** Редагує існуючий запис. @throws IllegalArgumentException якщо запис не знайдено */
    public Vehicle update(long id,Vehicle vehicle){
        if(!repository.update(id,vehicle)) throw new IllegalArgumentException("Запис із id="+id+" не знайдено.");
        vehicle.setId(id);return vehicle;
    }
    /** Видаляє запис. @throws IllegalArgumentException якщо запис не знайдено */
    public void delete(long id){
        if(!repository.delete(id)) throw new IllegalArgumentException("Запис із id="+id+" не знайдено.");
    }
}
