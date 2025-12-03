package com.mycompany.license_manager_api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Service
public class LicenseService {
    @Autowired
    private LicenseRepository repository;

    public License getOrCreateLicense(String entityId) {
        License license = repository.findById(entityId).orElse(null);
        if (license == null) return createNewLicense(entityId);
        if (license.isActive()) return license;

        LocalDateTime dateToCheck = license.getDeactivationDate();
        if (dateToCheck == null) dateToCheck = LocalDateTime.now();
        long days = ChronoUnit.DAYS.between(dateToCheck, LocalDateTime.now());

        if (days <= 7) {
            license.setActive(true);
            license.setDeactivationDate(null);
            return repository.save(license);
        } else {
            return createNewLicense(entityId);
        }
    }

    private License createNewLicense(String entityId) {
        String newHash = HashGenerator.generateHash(entityId);
        License newLicense = new License(entityId, newHash, true, null);
        return repository.save(newLicense);
    }

    public License deactivateLicense(String entityId) {
        License license = repository.findById(entityId).orElse(null);
        if (license != null && license.isActive()) {
            license.setActive(false);
            license.setDeactivationDate(LocalDateTime.now());
            return repository.save(license);
        }
        return license;
    }

    public License simulatePastDeactivation(String entityId, int daysAgo) {
        License license = repository.findById(entityId).orElse(null);
        if (license != null) {
            license.setActive(false);
            license.setDeactivationDate(LocalDateTime.now().minusDays(daysAgo));
            return repository.save(license);
        }
        return null;
    }
}