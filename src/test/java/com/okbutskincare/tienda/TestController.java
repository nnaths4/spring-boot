package com.okbutskincare.tienda;

import com.okbutskincare.tienda.controller.ProductoController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductoController.class)
public class TestController {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private com.okbutskincare.tienda.service.ProductoService productoService;

    @Test
    public void testListarTodosProductos() throws Exception {
        mockMvc.perform(get("/api/productos"))
               .andExpect(status().isOk()); 
}
