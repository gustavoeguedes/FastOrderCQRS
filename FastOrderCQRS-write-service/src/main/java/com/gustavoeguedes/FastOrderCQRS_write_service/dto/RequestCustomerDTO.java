package com.gustavoeguedes.FastOrderCQRS_write_service.dto;

import com.gustavoeguedes.FastOrderCQRS_write_service.entity.CustomerEntity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.br.CPF;

public record RequestCustomerDTO(
        @Size(min = 1, max = 150)
        @NotBlank
        String name,
        @Size(min = 5, max = 150)
        @NotBlank
        @Email
        String email,
        @Size(min = 10, max = 15)
        @NotBlank
        String phone,
        @CPF
        @NotBlank
        String cpf
        ) {

    public CustomerEntity toEntity() {
        return CustomerEntity.builder()
                .name(this.name)
                .email(this.email)
                .phone(this.phone)
                .cpf(this.cpf)
                .build();
    }
}
