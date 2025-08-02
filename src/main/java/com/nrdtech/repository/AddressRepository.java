package com.nrdtech.repository;

import com.nrdtech.entity.AddressEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends JpaRepository<AddressEntity,Integer> {

    // address based on employee Id


//we can customise our query using below query

   /* @Query(nativeQuery = true,value="select ea.id,ea.lan1,ea.lan2,ea.zip,ea.state from address ea join Employees e on e.id=ea.id where e.id=:employeeId;")
    AddressEntity findAddressByEmployeeId(@Param("employeeId") int employeeId);*/
}
