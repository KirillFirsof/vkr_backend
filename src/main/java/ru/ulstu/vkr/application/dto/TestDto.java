package ru.ulstu.vkr.application.dto;

import java.time.LocalDateTime;

import ru.ulstu.vkr.domain.model.TestEntity;

public class TestDto {
    private Long id;
    private String message;
    private LocalDateTime createdAt;
    
    public TestDto() {}
    
    public TestDto(Long id, String message, LocalDateTime createdAt) {
        this.id = id;
        this.message = message;
        this.createdAt = createdAt;
    }
    
    public static TestDto from(TestEntity entity) {
        return new TestDto(
            entity.getId(),
            entity.getMessage(),
            entity.getCreatedAt()
        );
    }
    
    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}