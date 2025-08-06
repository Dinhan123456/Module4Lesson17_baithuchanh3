package com.codegym.module4lesson17_baithuchanh3.repository;


import com.codegym.module4lesson17_baithuchanh3.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICustomerRepository extends JpaRepository<Customer, Long> {

}
