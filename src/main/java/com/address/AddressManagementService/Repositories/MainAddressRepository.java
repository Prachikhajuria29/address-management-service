package com.address.AddressManagementService.Repositories;

import com.address.AddressManagementService.Entities.MainAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository 
public interface MainAddressRepository extends JpaRepository<MainAddress, Long> {
    List<MainAddress> findByCityContainingIgnoreCase(String city);
}
