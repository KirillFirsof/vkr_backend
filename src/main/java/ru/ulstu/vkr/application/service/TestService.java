package ru.ulstu.vkr.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import ru.ulstu.vkr.application.dto.TestDto;
import ru.ulstu.vkr.domain.model.TestEntity;
import ru.ulstu.vkr.domain.repository.TestRepository;

@Service
public class TestService {
    
    private final TestRepository testRepository;
    
    public TestService(TestRepository testRepository) {
        this.testRepository = testRepository;
    }
    
    public TestDto createMessage(String message) {
        TestEntity entity = new TestEntity(message);
        TestEntity saved = testRepository.save(entity);
        return TestDto.from(saved);
    }
    
    public List<TestDto> getAllMessages() {
        return testRepository.findAll()
            .stream()
            .map(TestDto::from)
            .toList();
    }
    
    public long getCount() {
        return testRepository.count();
    }
    
    public void deleteAll() {
        testRepository.deleteAll();
    }
}