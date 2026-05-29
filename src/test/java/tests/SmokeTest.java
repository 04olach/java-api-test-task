package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SmokeTest {

    @Test
    @DisplayName("Проверка, что тестовый проект успешно запускает JUnit 5")
    void shouldRunJUnitTest() {
        assertTrue(true);
    }
}
