package com.fintrack;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest(properties={"spring.datasource.url=jdbc:h2:mem:test;DB_CLOSE_DELAY=-1","spring.jpa.hibernate.ddl-auto=create-drop"}) @AutoConfigureMockMvc
class TransactionControllerTest{
 @Autowired MockMvc mvc; @Autowired ObjectMapper json; @Autowired TransactionRepository repo;
 @BeforeEach void reset(){repo.deleteAll();}
 @Test void crud() throws Exception{
  String body="{\"description\":\"Train ticket\",\"type\":\"EXPENSE\",\"amountCents\":2400,\"category\":\"Transport\",\"date\":\"2026-01-03\"}";
  String created=mvc.perform(post("/api/transactions").contentType(MediaType.APPLICATION_JSON).content(body)).andExpect(status().isCreated()).andExpect(jsonPath("$.amountCents").value(2400)).andReturn().getResponse().getContentAsString();
  long id=json.readTree(created).get("id").asLong();
  mvc.perform(get("/api/transactions")).andExpect(status().isOk()).andExpect(jsonPath("$[0].description").value("Train ticket"));
  mvc.perform(put("/api/transactions/"+id).contentType(MediaType.APPLICATION_JSON).content(body.replace("2400","3500"))).andExpect(status().isOk()).andExpect(jsonPath("$.amountCents").value(3500));
  mvc.perform(delete("/api/transactions/"+id)).andExpect(status().isNoContent());
  mvc.perform(delete("/api/transactions/"+id)).andExpect(status().isNotFound());
 }
 @Test void rejectsInvalidInput() throws Exception{mvc.perform(post("/api/transactions").contentType(MediaType.APPLICATION_JSON).content("{\"description\":\"\",\"type\":\"OTHER\",\"amountCents\":-1}")).andExpect(status().isBadRequest());}
}
