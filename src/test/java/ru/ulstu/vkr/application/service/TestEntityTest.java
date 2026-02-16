package ru.ulstu.vkr.application.service;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import ru.ulstu.vkr.application.dto.TestDto;
import ru.ulstu.vkr.domain.model.TestEntity;
import ru.ulstu.vkr.domain.repository.TestRepository;

@ExtendWith(MockitoExtension.class)
class TestServiceTest {
    
    @Mock
    private TestRepository testRepository;
    
    private TestService testService;
    
    @BeforeEach
    void setUp() {
        testService = new TestService(testRepository);
    }
    
    @Test
    void createMessage_ShouldSaveAndReturnDto() {
        // Given
        String message = "Привет";
        TestEntity savedEntity = new TestEntity(1L, message, java.time.LocalDateTime.now());
        
        when(testRepository.save(any(TestEntity.class))).thenReturn(savedEntity);
        
        // When
        TestDto result = testService.createMessage(message);
        
        // Then
        assertNotNull(result);
        assertEquals(message, result.getMessage());
        assertEquals(1L, result.getId());
        verify(testRepository, times(1)).save(any(TestEntity.class));
    }
    
    @Test
    void getAllMessages_ShouldReturnListOfDtos() {
        // Given
        List<TestEntity> entities = List.of(
            new TestEntity(1L, "Сообщение 1", java.time.LocalDateTime.now()),
            new TestEntity(2L, "Сообщение 2", java.time.LocalDateTime.now())
        );
        
        when(testRepository.findAll()).thenReturn(entities);
        
        // When
        List<TestDto> result = testService.getAllMessages();
        
        // Then
        assertEquals(2, result.size());
        assertEquals("Сообщение 1", result.get(0).getMessage());
        assertEquals(1L, result.get(0).getId());
    }
    
    @Test
    void getCount_ShouldReturnCorrectNumber() {
        // Given
        when(testRepository.count()).thenReturn(5L);
        
        // When
        long count = testService.getCount();
        
        // Then
        assertEquals(5L, count);
    }
    
    @Test
    void deleteAll_ShouldCallRepository() {
        // When
        testService.deleteAll();
        
        // Then
        verify(testRepository, times(1)).deleteAll();
    }
}