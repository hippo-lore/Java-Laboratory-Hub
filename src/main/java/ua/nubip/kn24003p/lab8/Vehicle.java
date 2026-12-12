package ua.nubip.kn24003p.lab8;

import java.io.Serializable;
import java.util.Objects;

/**
 * Модель транспортного засобу для лабораторних робіт другого модуля.
 * Клас містить марку, модель, рік випуску та максимальну швидкість.
 */
public class Vehicle implements Serializable {
    private Long id;
    private String brand;
    private String model;
    private int productionYear;
    private int maxSpeed;

    /** Створює порожній об'єкт для редагування та введення даних. */
    public Vehicle() {}

    /**
     * Створює транспортний засіб із усіма основними полями.
     * @param brand марка транспортного засобу
     * @param model модель транспортного засобу
     * @param productionYear рік випуску
     * @param maxSpeed максимальна швидкість у км/год
     * @throws IllegalArgumentException якщо числові поля виходять за допустимі межі
     */
    public Vehicle(String brand, String model, int productionYear, int maxSpeed) {
        setBrand(brand);
        setModel(model);
        setProductionYear(productionYear);
        setMaxSpeed(maxSpeed);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) {
        if (brand == null || brand.trim().isEmpty()) throw new IllegalArgumentException("Марка не може бути порожньою.");
        this.brand = brand.trim();
    }
    public String getModel() { return model; }
    public void setModel(String model) {
        if (model == null || model.trim().isEmpty()) throw new IllegalArgumentException("Модель не може бути порожньою.");
        this.model = model.trim();
    }
    public int getProductionYear() { return productionYear; }
    public void setProductionYear(int productionYear) {
        if (productionYear < 1886 || productionYear > 2100) throw new IllegalArgumentException("Рік має бути від 1886 до 2100.");
        this.productionYear = productionYear;
    }
    public int getMaxSpeed() { return maxSpeed; }
    public void setMaxSpeed(int maxSpeed) {
        if (maxSpeed < 1 || maxSpeed > 1000) throw new IllegalArgumentException("Максимальна швидкість має бути від 1 до 1000 км/год.");
        this.maxSpeed = maxSpeed;
    }

    @Override
    public String toString() {
        return brand + " " + model + " (" + productionYear + "), " + maxSpeed + " км/год";
    }
    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof Vehicle vehicle)) return false;
        return Objects.equals(id, vehicle.id) && Objects.equals(brand, vehicle.brand)
            && Objects.equals(model, vehicle.model) && productionYear == vehicle.productionYear
            && maxSpeed == vehicle.maxSpeed;
    }
    @Override
    public int hashCode() { return Objects.hash(id, brand, model, productionYear, maxSpeed); }
}
