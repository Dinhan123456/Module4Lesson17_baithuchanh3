
package com.codegym.module4lesson17_baithuchanh3.service;

import com.codegym.module4lesson17_baithuchanh3.model.Customer;
import com.codegym.module4lesson17_baithuchanh3.repository.ICustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomerService implements ICustomerService{
    @Autowired
    private ICustomerRepository iCustomerRepository;

    public Iterable<Customer> findAll() {
        return iCustomerRepository.findAll();
    }

    public Optional<Customer> findById(Long id) {
        return iCustomerRepository.findById(id);
    }

    public void save(Customer customer) {
        iCustomerRepository.save(customer);
    }

    public void remove(Long id) {
        iCustomerRepository.deleteById(id);
    }
}
