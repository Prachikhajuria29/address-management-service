package com.address.AddressManagementService.Repositories;
import com.address.AddressManagementService.Entities.VersionAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

    @Repository
    public interface VersionAddressRepository extends JpaRepository<VersionAddress, Long> {
        List<VersionAddress> findByCityContainingIgnoreCase(String city);
    }


