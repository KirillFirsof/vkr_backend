package ru.ulstu.vkr.domain.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Test;

class TestEntityTest {
    
    @Test
    void createTestEntity_ShouldSetMessageAndDate() {
        // Given
        String message = "Тестовое сообщение";
        
        // When
        TestEntity entity = new TestEntity(message);
        
        // Then
        assertEquals(message, entity.getMessage());
        assertNotNull(entity.getCreatedAt());
        assertNull(entity.getId()); // id ещё не присвоен
    }
    
    @Test
    void testEntityWithId_ShouldHaveAllFields() {
        // Given
        Long id = 1L;
        String message = "Тест";
        var createdAt = java.time.LocalDateTime.now();
        
        // When
        TestEntity entity = new TestEntity(id, message, createdAt);
        
        // Then
        assertEquals(id, entity.getId());
        assertEquals(message, entity.getMessage());
        assertEquals(createdAt, entity.getCreatedAt());
    }
}