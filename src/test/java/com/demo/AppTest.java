
package com.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {

    @Test
    void shouldReturnCorrectMessage() {

        String result = App.getMessage();

        assertEquals(
            "HelloCI/CD! My Java application is working.",
            result
        );
    }
}
