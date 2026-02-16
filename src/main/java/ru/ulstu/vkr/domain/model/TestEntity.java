package ru.ulstu.vkr.domain.model;

import java.time.LocalDateTime;

public class TestEntity {
    private Long id;
    private String message;
    private LocalDateTime createdAt;
    
    public TestEntity(String message) {
        this.message = message;
        this.createdAt = LocalDateTime.now();
    }
    
    public TestEntity(Long id, String message, LocalDateTime createdAt) {
        this.id = id;
        this.message = message;
        this.createdAt = createdAt;
    }
    
    // Геттеры
    public Long getId() { return id; }
    public String getMessage() { return message; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    
    // Сеттеры (если нужны)
    public void setId(Long id) { this.id = id; }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}