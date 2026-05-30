package com.example.demo;

import com.example.demo.model.enums.TrainerSpecialization;
import com.example.demo.service.TrainerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

@SpringBootTest
public class TrainerIntegrationTest {

    @Autowired
    private TrainerService trainerService;

    @Test
    public void testCreateDuplicateSpecialization() {
        trainerService.create("Trainer 1", TrainerSpecialization.YOGA);
        // This should NO LONGER fail because we removed unique = true
        assertDoesNotThrow(() -> {
            trainerService.create("Trainer 2", TrainerSpecialization.YOGA);
        });
    }
}
