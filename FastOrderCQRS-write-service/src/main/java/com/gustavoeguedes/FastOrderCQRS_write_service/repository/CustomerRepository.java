package com.gustavoeguedes.FastOrderCQRS_write_service.repository;

import com.gustavoeguedes.FastOrderCQRS_write_service.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CustomerRepository extends JpaRepository<CustomerEntity, UUID> {
    boolean existsByEmail(String email);
    boolean existsByCpf(String cpf);
}
