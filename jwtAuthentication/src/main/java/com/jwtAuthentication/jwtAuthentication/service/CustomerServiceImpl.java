package com.jwtAuthentication.jwtAuthentication.service;

import com.jwtAuthentication.jwtAuthentication.entity.Customer;
import com.jwtAuthentication.jwtAuthentication.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService, UserDetailsService {

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    PasswordEncoder  passwordEncoder;

    @Override
    public Customer add(Customer customer) {
        customer.setPassword(passwordEncoder.encode(customer.getPassword()));
        return customerRepository.save(customer);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Customer  customer = customerRepository.findByUsername(username)
                .orElseThrow(()->new UsernameNotFoundException("No user found by that username"));



        return User.builder()
                .username(customer.getUsername())
                .password(customer.getPassword())
                .build();
    }
}
