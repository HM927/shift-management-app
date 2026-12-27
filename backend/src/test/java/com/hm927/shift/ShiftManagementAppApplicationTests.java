package com.hm927.shift;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
class ShiftManagementAppApplicationTests {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void executesSqlAgainstPostgres() {
        Integer result = jdbcTemplate.queryForObject("SELECT 1", Integer.class);

        assertEquals(Integer.valueOf(1), result);
    }
}