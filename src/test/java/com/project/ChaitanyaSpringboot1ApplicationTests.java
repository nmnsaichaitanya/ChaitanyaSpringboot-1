package com.project;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.mockito.MockedStatic;
import org.springframework.boot.SpringApplication;

@SpringBootTest
class ChaitanyaSpringboot1ApplicationTests {

    @Test
    void contextLoads() {
        // Verifies that the Spring context loads successfully
    }
    
//    @Test
//    void testMain() {
//        try (MockedStatic<SpringApplication> mocked = mockStatic(SpringApplication.class)) {
//            String[] args = {};
//            ChaitanyaSpringboot1Application.main(args);
//            mocked.verify(() -> SpringApplication.run(ChaitanyaSpringboot1Application.class, args));
//        }
//    }

}
