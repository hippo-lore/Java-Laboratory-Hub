package ua.nubip.kn24003p;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class Module2ApiTests {
    @Autowired MockMvc mockMvc;

    @Test void modulePagesAndApiDocsExist() throws Exception{
        for(String page:new String[]{"lab8","lab9","lab10","lab11","sr2"}){
            mockMvc.perform(get("/"+page+".html")).andExpect(status().isOk());
        }
    }
    @Test void lab8Lab9AndLab11ApisWork() throws Exception{
        mockMvc.perform(get("/api/module2/lab8")).andExpect(status().isOk()).andExpect(jsonPath("$.count").value(10));
        mockMvc.perform(post("/api/module2/lab9/action").contentType(MediaType.APPLICATION_JSON)
            .content("{\"action\":\"search\",\"text\":\"Toyota\"}")).andExpect(status().isOk()).andExpect(jsonPath("$.count").value(1));
        mockMvc.perform(post("/api/module2/lab9/action").contentType(MediaType.APPLICATION_JSON)
            .content("{\"action\":\"regex\",\"regex\":\"[\"}")).andExpect(status().isBadRequest());
        mockMvc.perform(get("/api/module2/lab11")).andExpect(status().isOk());
    }
    @Test void lab10TextUploadAndExampleWork() throws Exception{
        MockMultipartFile file=new MockMultipartFile("file","vehicles.txt","text/plain",
            "Toyota|Corolla|2022|180\nBMW|X5|2021|250\n".getBytes());
        mockMvc.perform(multipart("/api/module2/lab10/upload").file(file))
            .andExpect(status().isOk()).andExpect(jsonPath("$.count").value(2));
        mockMvc.perform(get("/api/module2/lab10/example"))
            .andExpect(status().isOk()).andExpect(jsonPath("$.count").value(10));
    }
    @Test void module2SourceAndReportsAvailable() throws Exception{
        mockMvc.perform(get("/api/source").param("path","src/main/java/ua/nubip/kn24003p/lab11/VehicleRepository.java"))
            .andExpect(status().isOk()).andExpect(content().string(org.hamcrest.Matchers.containsString("VehicleRepository")));
        mockMvc.perform(get("/api/report").param("name","Module2.docx"))
            .andExpect(status().isOk());
        mockMvc.perform(get("/api-docs/index.html")).andExpect(status().isOk());
    }
}
