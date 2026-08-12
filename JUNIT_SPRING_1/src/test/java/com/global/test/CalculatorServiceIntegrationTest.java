package com.global.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.ContextHierarchy;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import com.global.test.service.CalculatorService;

@ExtendWith(SpringExtension.class)
@ContextHierarchy({
    @ContextConfiguration(locations = "classpath:spring/root-context.xml"),
    @ContextConfiguration(locations = "classpath:spring/appServlet/servlet-context.xml")
})
class CalculatorServiceIntegrationTest {

    @Autowired
    private CalculatorService calculatorService;

    @Test
    void contextLoadsAndAddWorks() {
        assertEquals(5, calculatorService.add(2, 3));
    }
}
