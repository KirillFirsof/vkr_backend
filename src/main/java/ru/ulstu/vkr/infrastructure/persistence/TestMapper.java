package ru.ulstu.vkr.infrastructure.persistence;

import org.springframework.stereotype.Component;

import ru.ulstu.vkr.domain.model.TestEntity;
import ru.ulstu.vkr.infrastructure.persistence.jpa.TestJpaEntity;

@Component
public class TestMapper {
    
    public TestJpaEntity toJpaEntity(TestEntity domain) {
        return new TestJpaEntity(
            domain.getMessage(),
            domain.getCreatedAt()
        );
    }
    
    public TestEntity toDomain(TestJpaEntity jpa) {
        return new TestEntity(
            jpa.getId(),
            jpa.getMessage(),
            jpa.getCreatedAt()
        );
    }
}