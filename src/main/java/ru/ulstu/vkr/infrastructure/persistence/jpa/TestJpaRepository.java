package ru.ulstu.vkr.infrastructure.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TestJpaRepository extends JpaRepository<TestJpaEntity, Long> {
}