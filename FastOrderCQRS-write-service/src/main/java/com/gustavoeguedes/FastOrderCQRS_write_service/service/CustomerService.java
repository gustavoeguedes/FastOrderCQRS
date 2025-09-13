package com.gustavoeguedes.FastOrderCQRS_write_service.service;

import com.gustavoeguedes.FastOrderCQRS_write_service.dto.RequestCustomerDTO;
import com.gustavoeguedes.FastOrderCQRS_write_service.dto.ResponseCustomerDTO;
import com.gustavoeguedes.FastOrderCQRS_write_service.entity.CustomerEntity;
import com.gustavoeguedes.FastOrderCQRS_write_service.exceptions.ResourceAlreadyExistsException;
import com.gustavoeguedes.FastOrderCQRS_write_service.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public ResponseCustomerDTO createCustomer(RequestCustomerDTO requestCustomerDTO) {
        if (customerRepository.existsByEmail(requestCustomerDTO.email())) {
            throw new ResourceAlreadyExistsException("Email already exists");
        }

        if (customerRepository.existsByCpf(requestCustomerDTO.cpf())) {
            throw new ResourceAlreadyExistsException("CPF already exists");
        }




        CustomerEntity customerSaved = customerRepository.save(requestCustomerDTO.toEntity());

        return new ResponseCustomerDTO(
                customerSaved.getId().toString(),
                customerSaved.getName(),
                customerSaved.getEmail(),
                customerSaved.getPhone(),
                customerSaved.getCpf()
        );
    }
}
