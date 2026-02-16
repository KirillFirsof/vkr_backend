package ru.ulstu.vkr.domain.repository;

import ru.ulstu.vkr.domain.model.TestEntity;
import java.util.List;
import java.util.Optional;

public interface TestRepository {
    TestEntity save(TestEntity entity);
    Optional<TestEntity> findById(Long id);
    List<TestEntity> findAll();
    long count();
    void deleteAll();
}