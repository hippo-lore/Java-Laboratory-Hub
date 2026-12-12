package ua.nubip.kn24003p.lab11;

import ua.nubip.kn24003p.lab8.Vehicle;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

/** JDBC-сховище транспортних засобів для реляційної таблиці vehicles. */
@Repository
public class VehicleRepository {
    private final JdbcTemplate jdbc;

    /** Створює репозиторій із JdbcTemplate Spring. @param jdbc шаблон JDBC */
    public VehicleRepository(JdbcTemplate jdbc) { this.jdbc=jdbc; }

    /** @return усі записи впорядковані за id */
    public List<Vehicle> findAll() {
        return jdbc.query("SELECT id,brand,model,production_year,max_speed FROM vehicles ORDER BY id",
            (rs,n)->map(rs));
    }
    /** Пошук за маркою або моделлю. @param text текст пошуку @return збіг */
    public List<Vehicle> search(String text) {
        String needle="%"+(text==null?"":text.trim())+"%";
        return jdbc.query("SELECT id,brand,model,production_year,max_speed FROM vehicles WHERE LOWER(brand) LIKE LOWER(?) OR LOWER(model) LIKE LOWER(?) ORDER BY id",
            (rs,n)->map(rs),needle,needle);
    }
    /** Вибірка за мінімальною максимальною швидкістю. */
    public List<Vehicle> findByMinimumSpeed(int minimumSpeed) {
        return jdbc.query("SELECT id,brand,model,production_year,max_speed FROM vehicles WHERE max_speed>=? ORDER BY max_speed",
            (rs,n)->map(rs),minimumSpeed);
    }
    /** @return запис за первинним ключем або порожній список */
    public List<Vehicle> findById(long id) {
        return jdbc.query("SELECT id,brand,model,production_year,max_speed FROM vehicles WHERE id=?",(rs,n)->map(rs),id);
    }
    /** Додає новий запис і повертає його з згенерованим id. */
    public Vehicle create(Vehicle vehicle) {
        validate(vehicle);
        KeyHolder holder=new GeneratedKeyHolder();
        jdbc.update(connection->{
            PreparedStatement ps=connection.prepareStatement(
                "INSERT INTO vehicles(brand,model,production_year,max_speed) VALUES(?,?,?,?)",
                Statement.RETURN_GENERATED_KEYS);
            ps.setString(1,vehicle.getBrand());ps.setString(2,vehicle.getModel());
            ps.setInt(3,vehicle.getProductionYear());ps.setInt(4,vehicle.getMaxSpeed());
            return ps;
        },holder);
        Number key=holder.getKey();
        vehicle.setId(key==null?null:key.longValue());
        return vehicle;
    }
    /** Оновлює запис. @return true, якщо рядок оновлено */
    public boolean update(long id,Vehicle vehicle) {
        validate(vehicle);
        return jdbc.update("UPDATE vehicles SET brand=?,model=?,production_year=?,max_speed=? WHERE id=?",
            vehicle.getBrand(),vehicle.getModel(),vehicle.getProductionYear(),vehicle.getMaxSpeed(),id)>0;
    }
    /** Видаляє запис. @return true, якщо рядок видалено */
    public boolean delete(long id) { return jdbc.update("DELETE FROM vehicles WHERE id=?",id)>0; }

    private Vehicle map(java.sql.ResultSet rs) throws java.sql.SQLException {
        Vehicle vehicle=new Vehicle(rs.getString("brand"),rs.getString("model"),
            rs.getInt("production_year"),rs.getInt("max_speed"));
        vehicle.setId(rs.getLong("id"));
        return vehicle;
    }
    private void validate(Vehicle vehicle) {
        if(vehicle==null) throw new IllegalArgumentException("Запис не може бути порожнім.");
        if(vehicle.getBrand()==null||vehicle.getBrand().trim().isEmpty()) throw new IllegalArgumentException("Марка не може бути порожньою.");
        if(vehicle.getModel()==null||vehicle.getModel().trim().isEmpty()) throw new IllegalArgumentException("Модель не може бути порожньою.");
    }
}
