package com.ctbe.productservice.controller;

import com.ctbe.productservice.dto.ProductRequest;
import com.ctbe.productservice.dto.ProductResponse;
import com.ctbe.productservice.exception.ResourceNotFoundException;
import com.ctbe.productservice.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
public class ProductControllerTest {

    @Autowired private MockMvc mockMvc;
    @MockBean private ProductService productService;
    @Autowired private ObjectMapper objectMapper;

    private ProductRequest createValidRequest() {
        ProductRequest request = new ProductRequest();
        request.setName("Test Product");
        request.setPrice(10.0);
        request.setStockQty(5);
        request.setCategory("Test Category");
        return request;
    }

    @Test
    void testGetAllProducts() throws Exception {
        when(productService.getAllProducts()).thenReturn(List.of(new ProductResponse(1L, "Test", 10.0, 5, "Cat")));
        mockMvc.perform(get("/api/v1/products")).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void testGetProductById_Success() throws Exception {
        when(productService.getProductById(1L)).thenReturn(new ProductResponse(1L, "Test", 10.0, 5, "Cat"));
        mockMvc.perform(get("/api/v1/products/1")).andExpect(status().isOk());
    }

    @Test
    void testGetProductById_NotFound() throws Exception {
        when(productService.getProductById(99L)).thenThrow(new ResourceNotFoundException(99L));
        mockMvc.perform(get("/api/v1/products/99")).andExpect(status().isNotFound());
    }

    @Test
    void testCreateProduct_Success() throws Exception {
        ProductResponse response = new ProductResponse(1L, "Monitor", 199.99, 10, "Electronics");
        when(productService.createProduct(any())).thenReturn(response);
        mockMvc.perform(post("/api/v1/products").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(createValidRequest())))
                .andExpect(status().isCreated()).andExpect(header().exists("Location"));
    }

    @Test
    void testCreateProduct_ValidationFails() throws Exception {
        mockMvc.perform(post("/api/v1/products").contentType(MediaType.APPLICATION_JSON).content("{\"name\": \"\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testUpdateProduct_Success() throws Exception {
        when(productService.updateProduct(eq(1L), any())).thenReturn(new ProductResponse(1L, "Updated", 20.0, 5, "Cat"));
        mockMvc.perform(put("/api/v1/products/1").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(createValidRequest())))
                .andExpect(status().isOk());
    }

    @Test
    void testUpdateProduct_NotFound() throws Exception {
        when(productService.updateProduct(eq(99L), any())).thenThrow(new ResourceNotFoundException(99L));
        mockMvc.perform(put("/api/v1/products/99").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(createValidRequest())))
                .andExpect(status().isNotFound());
    }

    @Test
    void testDeleteProduct_Success() throws Exception {
        doNothing().when(productService).deleteProduct(1L);
        mockMvc.perform(delete("/api/v1/products/1")).andExpect(status().isNoContent());
    }
}
