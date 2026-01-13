package com.address.AddressManagementService.Service;

import com.address.AddressManagementService.Entities.MainAddress;
import com.address.AddressManagementService.Entities.VersionAddress;
import com.address.AddressManagementService.Repositories.MainAddressRepository;
import com.address.AddressManagementService.Repositories.VersionAddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AddressService {

    @Autowired
    private MainAddressRepository mainRepo;

    @Autowired
    private VersionAddressRepository versionRepo;

    //  Create main address
    public MainAddress createMainAddress(MainAddress address) {
        return mainRepo.save(address);
    }

    //  Get all main addresses
    public List<MainAddress> getAllMainAddresses() {
        return mainRepo.findAll();
    }

    //  Create a version address linked to main address
    public VersionAddress createVersionAddress(Long mainId, VersionAddress version) {
        MainAddress main = mainRepo.findById(mainId)
                .orElseThrow(() -> new RuntimeException("Main address not found"));
        version.setMainAddress(main);
        return versionRepo.save(version);
    }

    //  Search addresses by city (both main + version) — clean and non-duplicate
    public List<MainAddress> searchByCity(String keyword) {
        List<MainAddress> allMain = mainRepo.findAll();
        List<MainAddress> result = new ArrayList<>();

        for (MainAddress main : allMain) {
            boolean matchInMain = main.getCity() != null &&
                    main.getCity().toLowerCase().contains(keyword.toLowerCase());

            boolean matchInVersion = main.getVersions().stream()
                    .anyMatch(v -> v.getCity() != null &&
                            v.getCity().toLowerCase().contains(keyword.toLowerCase()));

            if (matchInMain || matchInVersion) {
                result.add(main);
            }
        }

        return result;
    }

    //  Delete address by ID (either main or version)
    public String deleteAddress(Long id) {
        if (mainRepo.existsById(id)) {
            mainRepo.deleteById(id);
            return " Main address deleted successfully.";
        } else if (versionRepo.existsById(id)) {
            versionRepo.deleteById(id);
            return " Version address deleted successfully.";
        } else {
            return " Address not found.";
        }
    }
}
