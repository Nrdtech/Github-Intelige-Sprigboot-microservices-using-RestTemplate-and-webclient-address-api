package com.nrdtech.controller;

import com.nrdtech.model.Address;
import com.nrdtech.service.AddressService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping("/add")
    public class AddressController {

        private static final Logger logger=
                LoggerFactory.getLogger(com.nrdtech.controller.AddressController.class);
        @Autowired
        public AddressService addServ;

        @PostMapping("/save")
        public ResponseEntity<Address> saveAddress(@RequestBody Address add){
            Address addResult=addServ.saveAddress(add);
            return new ResponseEntity<Address>(addResult,HttpStatus.CREATED);
        }

        @GetMapping("/{id}")
        public ResponseEntity<Address> getAddress(@PathVariable int id){
            logger.info("****inside**AddressController****getAllAddress()**start**");
            Address resultAdd= addServ.getAddress(id);

            return new ResponseEntity<>(resultAdd, HttpStatus.OK);
        }
}
