package com.soumith.producthub;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ProductApiIntegrationTest {
    @Autowired
    private MockMvc mvc;

    @Test
    void createThenReadProduct() throws Exception {
        String json = """
                {"title":"Desk Lamp","price":899.00,"category":"home",
                 "description":"LED desk lamp","imageUrl":"https://example.com/lamp.jpg"}
                """;
        String response = mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andReturn().getResponse().getContentAsString();

        Object idValue = com.jayway.jsonpath.JsonPath.read(response, "$.id");
        String id = String.valueOf(idValue);
        mvc.perform(get("/api/products/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Desk Lamp"));
    }

    @Test
    void updatesExistingProduct() throws Exception {
        String created = mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"title":"Mouse","price":500,"category":"electronics","description":"Optical mouse"}
                                """))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        Object idValue = com.jayway.jsonpath.JsonPath.read(created, "$.id");
        String id = String.valueOf(idValue);
        mvc.perform(put("/api/products/{id}", id).contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"title":"Gaming Mouse","price":1200,"category":"electronics","description":"Updated mouse"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Gaming Mouse"));
    }

    @Test
    void deletesExistingProduct() throws Exception {
        String created = mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"title":"Bottle","price":150,"category":"home","description":"Steel bottle"}
                                """))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        Object idValue = com.jayway.jsonpath.JsonPath.read(created, "$.id");
        String id = String.valueOf(idValue);
        mvc.perform(delete("/api/products/{id}", id)).andExpect(status().isNoContent());
        mvc.perform(get("/api/products/{id}", id)).andExpect(status().isNotFound());
    }

    @Test
    void listsProductsWithPagination() throws Exception {
        mvc.perform(get("/api/products").param("page", "0").param("size", "5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.size").value(5));
    }

    @Test
    void rejectsInvalidProductInput() throws Exception {
        mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"title":" ","price":-2,"category":"","description":"","imageUrl":"bad"}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.validationErrors").exists());
    }

    @Test
    void returnsNotFoundForUnknownProduct() throws Exception {
        mvc.perform(get("/api/products/987654321"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void rejectsInvalidPaginationParameters() throws Exception {
        mvc.perform(get("/api/products").param("page", "-1").param("size", "200"))
                .andExpect(status().isBadRequest());
    }
}
