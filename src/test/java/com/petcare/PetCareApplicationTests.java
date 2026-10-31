package com.petcare;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(
        properties = {
            "spring.datasource.url=jdbc:mysql://${PETCARE_DB_HOST:127.0.0.1}:${PETCARE_DB_PORT:3306}/petcare_simple_verificacion?connectionTimeZone=America/Lima",
            "petcare.datos-ejemplo.enabled=false"
        })
class PetCareApplicationTests {

    @Test
    void contextLoads() {}
}
