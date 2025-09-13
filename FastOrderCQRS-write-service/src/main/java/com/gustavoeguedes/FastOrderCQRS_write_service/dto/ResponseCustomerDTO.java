package com.gustavoeguedes.FastOrderCQRS_write_service.dto;

public record ResponseCustomerDTO(
        String id,
        String name,
        String email,
        String phone,
        String cpf
) {
}
