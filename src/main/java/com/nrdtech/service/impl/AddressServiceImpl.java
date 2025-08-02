package com.nrdtech.service.impl;

import com.nrdtech.config.AddressConfig;
import com.nrdtech.entity.AddressEntity;
import com.nrdtech.model.Address;
import com.nrdtech.repository.AddressRepository;
import com.nrdtech.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AddressServiceImpl implements AddressService {

    @Autowired
    public AddressRepository addRepo;

    @Override
    public Address saveAddress(Address add) {

       // AddressEntity entity=new AddressEntity();
        //converting address(model) object to entity object using modelMapper
        AddressEntity entity= AddressConfig.getModelMapper().map(add, AddressEntity.class);
//calling entity method to save aobject and get result as AddressEntity Object
        entity= addRepo.save(entity);

    //now againg coverting entity object to model object using modelMapper
       add= AddressConfig.getModelMapper().map(entity, Address.class);

        return add;
    }

    @Override
    public Address getAddress(int id) {
       Optional<AddressEntity> result=addRepo.findById(id);
        Address add=new Address();
       if(result.isPresent()){
           AddressEntity entity= result.get();
           add= AddressConfig.getModelMapper().map(entity, Address.class);
       }
        return add;
    }
}
