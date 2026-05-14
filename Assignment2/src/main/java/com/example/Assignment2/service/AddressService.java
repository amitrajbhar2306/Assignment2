package com.example.Assignment2.service;

import com.example.Assignment2.entity.Address;
import com.example.Assignment2.repository.AddressRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressService {

    private final AddressRepository repository;

    public AddressService(AddressRepository repository) {
        this.repository = repository;
    }

    public Address addAddress(Address address) {

        return repository.save(address);
    }

    public List<Address> getAddresses(Long userId) {

        return repository.findByUserId(userId);
    }
}
