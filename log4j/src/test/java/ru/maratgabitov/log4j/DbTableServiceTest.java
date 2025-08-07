package ru.maratgabitov.log4j;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DbTableServiceTest {
    private final DbTableService dbTableService = new DbTableService();

    @Test
    void truncateTableExample1()  {
        assertDoesNotThrow(() -> dbTableService.truncateTableExample1("example"));
    }

    @Test
    void truncateTableExample2() {
        assertDoesNotThrow(() -> dbTableService.truncateTableExample2("example"));
    }
}