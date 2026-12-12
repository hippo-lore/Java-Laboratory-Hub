package ua.nubip.kn24003p;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.http.MediaType.APPLICATION_JSON;

@SpringBootTest
@AutoConfigureMockMvc
class ApiAndWebTests {
    @Autowired MockMvc mockMvc;

    @Test void labApisWork() throws Exception {
        mockMvc.perform(post("/api/lab1").contentType(APPLICATION_JSON).content("{\"x\":\"2\"}"))
            .andExpect(status().isOk()).andExpect(jsonPath("$.result").exists());
        mockMvc.perform(post("/api/lab2").contentType(APPLICATION_JSON).content("{\"x\":\"2\",\"c\":\"1\"}"))
            .andExpect(status().isOk()).andExpect(jsonPath("$.result").exists());
        mockMvc.perform(post("/api/lab4").contentType(APPLICATION_JSON).content("{\"c\":\"1\"}"))
            .andExpect(status().isOk()).andExpect(jsonPath("$.iterations").value(38));
    }
    @Test void invalidDomainIsBadRequest() throws Exception {
        mockMvc.perform(post("/api/lab2").contentType(APPLICATION_JSON).content("{\"x\":\"1\",\"c\":\"-7\"}"))
            .andExpect(status().isBadRequest()).andExpect(jsonPath("$.error").exists());
    }
    @Test void pagesExist() throws Exception {
        for (String page : new String[]{"index","lab1","lab2","lab3","lab4","lab5","lab6","lab7","author","instruction","reports"}) {
            mockMvc.perform(get("/"+page+".html")).andExpect(status().isOk());
        }
    }
    @Test void sourceWhitelistIsEnforced() throws Exception {
        mockMvc.perform(get("/api/source").param("path","src/main/java/ua/nubip/kn24003p/lab1/Lab1.java"))
            .andExpect(status().isOk()).andExpect(content().string(org.hamcrest.Matchers.containsString("class Lab1")));
        mockMvc.perform(get("/api/source").param("path","/etc/passwd")).andExpect(status().isBadRequest());
    }
    @Test void allLaboratorySourceFilesAreAvailable() throws Exception {
        String[] paths={
            "src/main/java/ua/nubip/kn24003p/lab1/Lab1.java",
            "src/main/java/ua/nubip/kn24003p/lab2/Lab2.java",
            "src/main/java/ua/nubip/kn24003p/lab3/Lab3.java",
            "src/main/java/ua/nubip/kn24003p/lab4/Lab4For.java",
            "src/main/java/ua/nubip/kn24003p/lab4/Lab4While.java",
            "src/main/java/ua/nubip/kn24003p/lab5/model/Expression.java",
            "src/main/java/ua/nubip/kn24003p/lab5/Lab5.java",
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
        };
        for(String path:paths){
            mockMvc.perform(get("/api/source").param("path",path))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("package ")));
        }
    }
    @Test void reportsAreAvailable() throws Exception {
        mockMvc.perform(get("/api/report").param("name","Lab1.md")).andExpect(status().isOk());
    }
}
