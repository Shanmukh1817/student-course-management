package com.shanmukh.scms;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("local")
class ScmsApplicationTests {

    @Test
    void contextLoads() {
        // Verifies the Spring application context (including JPA/Hibernate
        // entity mappings and Spring Security config) starts successfully.
    }
}
