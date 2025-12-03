package com.mycompany.license_manager_api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/licenses")
public class LicenseController {
    @Autowired
    private LicenseService service;

    @GetMapping("/{entityId}")
    public License getLicense(@PathVariable String entityId) {
        return service.getOrCreateLicense(entityId);
    }
    @GetMapping("/deactivate/{entityId}")
    public License deactivate(@PathVariable String entityId) {
        return service.deactivateLicense(entityId);
    }
    @GetMapping("/simulate/{entityId}/{days}")
    public License simulate(@PathVariable String entityId, @PathVariable int days) {
        return service.simulatePastDeactivation(entityId, days);
    }
}