package ru.ulstu.vkr.infrastructure.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import ru.ulstu.vkr.domain.model.TestEntity;
import ru.ulstu.vkr.domain.repository.TestRepository;
import ru.ulstu.vkr.infrastructure.persistence.jpa.TestJpaEntity;
import ru.ulstu.vkr.infrastructure.persistence.jpa.TestJpaRepository;

@Repository
public class TestRepositoryImpl implements TestRepository {
    
    private final TestJpaRepository jpaRepository;
    private final TestMapper mapper;
    
    public TestRepositoryImpl(TestJpaRepository jpaRepository, TestMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }
    
    @Override
    public TestEntity save(TestEntity entity) {
        TestJpaEntity jpaEntity = mapper.toJpaEntity(entity);
        TestJpaEntity saved = jpaRepository.save(jpaEntity);
        return mapper.toDomain(saved);
    }
    
    @Override
    public Optional<TestEntity> findById(Long id) {
        return jpaRepository.findById(id)
            .map(mapper::toDomain);
    }
    
    @Override
    public List<TestEntity> findAll() {
        return jpaRepository.findAll()
            .stream()
            .map(mapper::toDomain)
            .toList();
    }
    
    @Override
    public long count() {
        return jpaRepository.count();
    }
    
    @Override
    public void deleteAll() {
        jpaRepository.deleteAll();
    }
}