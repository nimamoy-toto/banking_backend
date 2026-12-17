
package com.example.banking1.service.impl;

import com.example.banking1.dto.CustomerRequest;
import com.example.banking1.dto.CustomerResponse;
import com.example.banking1.entity.Customer;
import com.example.banking1.repository.CustomerRepository;
import com.example.banking1.service.CustomerService;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    // Constructor
    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // Create Customer
    @Override
    public CustomerResponse createCustomer(CustomerRequest customerRequest) {

        Customer customer = new Customer();

        customer.setFullName(customerRequest.fullName());
        customer.setEmail(customerRequest.email());
        customer.setPhoneNumber(customerRequest.phoneNumber());

        return CustomerResponse.fromCustomerEntity(
                customerRepository.save(customer)
        );
    }

    // Get All Customers
    @Override
    public List<CustomerResponse> getAllCustomer() {

        return customerRepository.findAll()
                .stream()
                .map(CustomerResponse::fromCustomerEntity)
                .toList();
    }

    // Get Customer By ID
    @Override
    public CustomerResponse getCustomerById(Long id) {

        return CustomerResponse.fromCustomerEntity(
                findCustomerById(id)
        );
    }

    // Update Customer
    @Override
    public CustomerResponse updateCustomer(Long id, CustomerRequest customerRequest) {

        Customer existingCustomer = findCustomerById(id);

        existingCustomer.setFullName(customerRequest.fullName());
        existingCustomer.setEmail(customerRequest.email());
        existingCustomer.setPhoneNumber(customerRequest.phoneNumber());

        return CustomerResponse.fromCustomerEntity(
                customerRepository.save(existingCustomer)
        );
    }

    // Delete Customer
    @Override
    public void deleteCustomer(Long id) {

        customerRepository.delete(findCustomerById(id));
    }

    // Find Customer By ID
    private Customer findCustomerById(Long id) {

        return customerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer not found with id: " + id
                ));
    }
}
