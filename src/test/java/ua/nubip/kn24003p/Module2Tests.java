package ua.nubip.kn24003p;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import ua.nubip.kn24003p.lab8.Vehicle;
import ua.nubip.kn24003p.lab8.VehicleCollection;
import ua.nubip.kn24003p.lab9.VehicleOperations;
import ua.nubip.kn24003p.lab10.VehicleFileService;
import ua.nubip.kn24003p.lab11.VehicleRepository;
import ua.nubip.kn24003p.lab11.VehicleService;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class Module2Tests {
    @Autowired VehicleRepository repository;
    @Autowired VehicleService service;
    @Autowired JdbcTemplate jdbc;

    @Test void lab8ArrayHasTenAndOperationsWork(){
        Vehicle[] vehicles=VehicleCollection.demoVehicles();
        assertEquals(10,vehicles.length);
        VehicleCollection collection=new VehicleCollection(vehicles);
        collection.sortByMaxSpeed(true);
        assertEquals(180,collection.getVehicles()[0].getMaxSpeed());
        collection.sortByMaxSpeed(false);
        assertEquals(250,collection.getVehicles()[0].getMaxSpeed());
        assertEquals(6,collection.filterByMaxSpeed(220).length);
        collection.edit(0,new Vehicle("Test","Model",2026,200));
        assertEquals("Test",collection.getVehicles()[0].getBrand());
    }
    @Test void lab9SortingSearchRegexAndExtremes(){
        Vehicle[] vehicles=VehicleCollection.demoVehicles();
        VehicleOperations.sortByBrand(vehicles,true);
        assertEquals("Audi",vehicles[0].getBrand());
        assertTrue(VehicleOperations.search(vehicles,"T").length>0);
        Vehicle[] regex=VehicleOperations.filterByRegex(vehicles,"Tesla|BMW");
        assertEquals(2,regex.length);
        assertThrows(IllegalArgumentException.class,()->VehicleOperations.filterByRegex(vehicles,"["));
        Vehicle[] empty=new Vehicle[0];
        assertNull(VehicleOperations.findMinimumSpeed(empty));
        assertNull(VehicleOperations.findMaximumSpeed(empty));
        assertTrue(VehicleOperations.minimumMessage(empty).contains("порожній"));
        assertEquals(250,VehicleOperations.findMaximumSpeed(VehicleCollection.demoVehicles()).getMaxSpeed());
    }
    @Test void lab9EqualExtremeValuesAreHandled(){
        Vehicle[] vehicles={
            new Vehicle("A","One",2020,200),
            new Vehicle("B","Two",2021,200)
        };
        assertEquals(200,VehicleOperations.findMinimumSpeed(vehicles).getMaxSpeed());
        assertEquals(200,VehicleOperations.findMaximumSpeed(vehicles).getMaxSpeed());
    }
    @Test void lab10TextAndBinaryRoundTrip() throws Exception{
        Vehicle[] vehicles=VehicleFileService.readExample();
        assertEquals(10,vehicles.length);
        VehicleFileService.sortBySpeed(vehicles);
        assertEquals(180,vehicles[0].getMaxSpeed());
        Path path=Files.createTempFile("vehicles-test",".dat");
        try{
            VehicleFileService.writeBinary(vehicles,path);
            Vehicle[] restored=VehicleFileService.readBinary(path);
            assertArrayEquals(vehicles,restored);
        }finally{Files.deleteIfExists(path);}
    }
    @Test void lab10RejectsInvalidStructureAndNumber(){
        assertThrows(IllegalArgumentException.class,()->VehicleFileService.readText("Toyota|Corolla|2022"));
        assertThrows(IllegalArgumentException.class,()->VehicleFileService.readText("Toyota|Corolla|year|180"));
        assertThrows(IllegalArgumentException.class,()->VehicleFileService.readText(""));
    }
    @Test void lab11JdbcCrudAndConstraints(){
        jdbc.update("DELETE FROM vehicles");
        Vehicle vehicle=new Vehicle("TestBrand","TestModel",2026,220);
        Vehicle created=service.create(vehicle);
        assertNotNull(created.getId());
        assertEquals(1,service.findAll().size());
        Vehicle update=new Vehicle("Updated","UpdatedModel",2025,230);
        service.update(created.getId(),update);
        assertEquals(1,service.search("Updated").size());
        assertEquals(1,service.minimumSpeed(230).size());
        service.delete(created.getId());
        assertTrue(service.findAll().isEmpty());
        assertThrows(IllegalArgumentException.class,()->new Vehicle("Test","Model",1800,220));
    }
}
