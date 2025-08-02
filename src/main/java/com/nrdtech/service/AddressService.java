package com.nrdtech.service;

import com.nrdtech.model.Address;

public interface AddressService {

    public Address saveAddress(Address add);
    public Address getAddress(int id);
}
