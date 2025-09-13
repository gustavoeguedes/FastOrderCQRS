package com.gustavoeguedes.FastOrderCQRS_write_service.controller;

import com.gustavoeguedes.FastOrderCQRS_write_service.dto.RequestCustomerDTO;
import com.gustavoeguedes.FastOrderCQRS_write_service.dto.ResponseCustomerDTO;
import com.gustavoeguedes.FastOrderCQRS_write_service.entity.CustomerEntity;
import com.gustavoeguedes.FastOrderCQRS_write_service.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customers")
public class CustomerController {


    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }


    @PostMapping
    public ResponseEntity<ResponseCustomerDTO> createCustomer(@RequestBody @Valid RequestCustomerDTO requestCustomerDTO) {
        return ResponseEntity.ok(customerService.createCustomer(requestCustomerDTO));
    }
}
