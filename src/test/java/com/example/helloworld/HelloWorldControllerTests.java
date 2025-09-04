package com.example.helloworld;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(HelloWorldController.class)
class HelloWorldControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnDefaultMessage() throws Exception {
        this.mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello World! This is a Spring Boot application."));
    }

    @Test
    void shouldReturnCustomMessage() throws Exception {
        this.mockMvc.perform(get("/hello?name=Spring"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello Spring!"));
    }

    @Test
    void shouldReturnGreetings() throws Exception {
        this.mockMvc.perform(get("/greetings"))
                .andExpect(status().isOk())
                .andExpect(content().string("Greetings from Spring Boot HelloWorld Application!"));
    }
}
