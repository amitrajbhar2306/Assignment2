package com.example.Assignment2.controller;

import com.example.Assignment2.entity.Address;
import com.example.Assignment2.service.AddressService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/address")
public class AddressController {

    private final AddressService service;

    public AddressController(AddressService service) {
        this.service = service;
    }

    @PostMapping
    public Address addAddress(@RequestBody Address address) {

        return service.addAddress(address);
    }

    @GetMapping("/{userId}")
    public List<Address> getAddresses(@PathVariable Long userId) {

        return service.getAddresses(userId);
    }
}
