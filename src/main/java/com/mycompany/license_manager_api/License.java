package com.mycompany.license_manager_api;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class License {
    @Id
    private String entityId;
    private String hash;
    private boolean active;
    private LocalDateTime deactivationDate;

    public License() {} 
    public License(String entityId, String hash, boolean active, LocalDateTime deactivationDate) {
        this.entityId = entityId;
        this.hash = hash;
        this.active = active;
        this.deactivationDate = deactivationDate;
    }
    public String getEntityId() { return entityId; }
    public void setEntityId(String entityId) { this.entityId = entityId; }
    public String getHash() { return hash; }
    public void setHash(String hash) { this.hash = hash; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public LocalDateTime getDeactivationDate() { return deactivationDate; }
    public void setDeactivationDate(LocalDateTime deactivationDate) { this.deactivationDate = deactivationDate; }
}