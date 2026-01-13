package com.address.AddressManagementService.Controller;

import com.address.AddressManagementService.Entities.MainAddress;
import com.address.AddressManagementService.Entities.VersionAddress;
import com.address.AddressManagementService.Service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/address")
public class AddressController {

    @Autowired
    private AddressService service;

    // ✅ Create main address
    @PostMapping("/main")
    public ResponseEntity<MainAddress> createMain(@RequestBody MainAddress address) {
        return ResponseEntity.ok(service.createMainAddress(address));
    }

    // ✅ Get all main addresses
    @GetMapping("/main")
    public ResponseEntity<List<MainAddress>> getAllMain() {
        return ResponseEntity.ok(service.getAllMainAddresses());
    }

    // ✅ Create version address linked with main
    @PostMapping("/version/{mainId}")
    public ResponseEntity<VersionAddress> createVersion(
            @PathVariable Long mainId,
            @RequestBody VersionAddress version
    ) {
        return ResponseEntity.ok(service.createVersionAddress(mainId, version));
    }

    // ✅ Search addresses (main + versions) by city
    @GetMapping("/search")
    public ResponseEntity<List<MainAddress>> search(@RequestParam String city) {
        return ResponseEntity.ok(service.searchByCity(city));
    }

    // ✅ Delete by ID (main or version)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return ResponseEntity.ok(service.deleteAddress(id));
    }
}
