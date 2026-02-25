package com;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;

class LineIntersectionAppTest {

    @Test
    @DisplayName("Тест 1 - Перевірка діапазону: мінімальне значення -133 (прийнято)")
    void testCheckRange_min() {
        java.io.InputStream dummyInput = new java.io.ByteArrayInputStream("".getBytes());
        Scanner scanner = new Scanner(dummyInput);
        ParameterInputService service = new ParameterInputService(scanner);

        assertDoesNotThrow(() -> {
            service.checkRange(-133, "test");
        });
        scanner.close();
    }

    @Test
    @DisplayName("Тест 2 - Перевірка діапазону: максимальне значення 133 (прийнято)")
    void testCheckRange_max() {
        java.io.InputStream dummyInput = new java.io.ByteArrayInputStream("".getBytes());
        Scanner scanner = new Scanner(dummyInput);
        ParameterInputService service = new ParameterInputService(scanner);

        assertDoesNotThrow(() -> {
            service.checkRange(133, "test");
        });
        scanner.close();
    }

    @Test
    @DisplayName("Тест 3 - Перевірка діапазону: типове значення 0 (прийнято)")
    void testCheckRange_typical() {
        java.io.InputStream dummyInput = new java.io.ByteArrayInputStream("".getBytes());
        Scanner scanner = new Scanner(dummyInput);
        ParameterInputService service = new ParameterInputService(scanner);

        assertDoesNotThrow(() -> {
            service.checkRange(0, "test");
        });
        scanner.close();
    }

    @Test
    @DisplayName("Деякоректні дані - Тест 1: діапазон, значення -134 (менше мінімального)")
    void testCheckRange_belowMin() {
        java.io.InputStream dummyInput = new java.io.ByteArrayInputStream("".getBytes());
        Scanner scanner = new Scanner(dummyInput);
        ParameterInputService service = new ParameterInputService(scanner);

        Exception e = assertThrows(java.util.InputMismatchException.class, () -> {
            service.checkRange(-134, "test");
        });
        assertTrue(e.getMessage().contains("знаходиться поза допустимим діапазоном"));
        scanner.close();
    }

    @Test
    @DisplayName("Деякоректні дані - Тест 2: діапазон, значення 134 (більше максимального)")
    void testCheckRange_aboveMax() {
        java.io.InputStream dummyInput = new java.io.ByteArrayInputStream("".getBytes());
        Scanner scanner = new Scanner(dummyInput);
        ParameterInputService service = new ParameterInputService(scanner);

        Exception e = assertThrows(java.util.InputMismatchException.class, () -> {
            service.checkRange(134, "test");
        });
        assertTrue(e.getMessage().contains("знаходиться поза допустимим діапазоном"));
        scanner.close();
    }
}
