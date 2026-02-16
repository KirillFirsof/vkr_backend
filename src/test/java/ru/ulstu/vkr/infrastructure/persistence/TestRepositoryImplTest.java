package ru.ulstu.vkr.infrastructure.persistence;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import ru.ulstu.vkr.domain.model.TestEntity;
import ru.ulstu.vkr.domain.repository.TestRepository;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class TestRepositoryImplTest {
    
    @Autowired
    private TestRepository testRepository;
    
    @Test
    void save_ShouldPersistEntity() {
        // Given
        TestEntity entity = new TestEntity("Тестовая запись");
        
        // When
        TestEntity saved = testRepository.save(entity);
        
        // Then
        assertNotNull(saved.getId());
        assertEquals("Тестовая запись", saved.getMessage());
    }
    
    @Test
    void findAll_ShouldReturnAllEntities() {
        // Given
        testRepository.save(new TestEntity("Запись 1"));
        testRepository.save(new TestEntity("Запись 2"));
        
        // When
        List<TestEntity> all = testRepository.findAll();
        
        // Then
        assertEquals(2, all.size());
    }
    
    @Test
    void findById_ShouldReturnEntity() {
        // Given
        TestEntity saved = testRepository.save(new TestEntity("Найти меня"));
        
        // When
        var found = testRepository.findById(saved.getId());
        
        // Then
        assertTrue(found.isPresent());
        assertEquals("Найти меня", found.get().getMessage());
    }
    
    @Test
    void deleteAll_ShouldRemoveAllEntities() {
        // Given
        testRepository.save(new TestEntity("Запись 1"));
        testRepository.save(new TestEntity("Запись 2"));
        
        // When
        testRepository.deleteAll();
        
        // Then
        assertEquals(0, testRepository.count());
    }
}