package ch.sbb.ramsi.dto;

import ch.sbb.ramsi.entity.Asset;
import ch.sbb.ramsi.entity.AssetStatus;
import java.time.LocalDateTime;

/**
 * Data Transfer Object for returning asset information to clients.
 * 
 * This class represents the complete view of an asset as returned by API endpoints.
 * It includes all asset properties including calculated fields like next maintenance date.
 * 
 * The class provides automatic mapping from Asset entities to ensure consistent
 * data representation across all API responses.
 * 
 * @author SBB RAMSI Team
 * @version 1.0
 * @since 2024
 */
public class AssetResponse {
    
    /** Unique database identifier for the asset */
    private Long id;
    
    /** Unique business identifier for operational use */
    private String assetNumber;
    
    /** Classification type of the asset */
    private String assetType;
    
    /** Physical location where the asset is installed */
    private String location;
    
    /** Current operational status */
    private AssetStatus status;
    
    /** Date and time of the last maintenance performed */
    private LocalDateTime lastMaintenanceDate;
    
    /** Calculated date when next maintenance is due */
    private LocalDateTime nextMaintenanceDate;
    
    /** Optional detailed description or notes */
    private String description;

    /**
     * Default constructor for JSON serialization.
     */
    public AssetResponse() {}

    /**
     * Constructor that creates a response DTO from an Asset entity.
     * 
     * This constructor automatically maps all fields from the entity to the DTO,
     * ensuring consistent data representation in API responses.
     * 
     * @param asset the Asset entity to convert to response format
     */
    public AssetResponse(Asset asset) {
        this.id = asset.getId();
        this.assetNumber = asset.getAssetNumber();
        this.assetType = asset.getAssetType();
        this.location = asset.getLocation();
        this.status = asset.getStatus();
        this.lastMaintenanceDate = asset.getLastMaintenanceDate();
        this.nextMaintenanceDate = asset.getNextMaintenanceDate();
        this.description = asset.getDescription();
    }

    // Getters and setters
    
    /**
     * Gets the unique database identifier.
     * @return the asset ID
     */
    public Long getId() { return id; }
    
    /**
     * Sets the unique database identifier.
     * @param id the asset ID to set
     */
    public void setId(Long id) { this.id = id; }

    /**
     * Gets the unique business asset number.
     * @return the asset number
     */
    public String getAssetNumber() { return assetNumber; }
    
    /**
     * Sets the unique business asset number.
     * @param assetNumber the asset number to set
     */
    public void setAssetNumber(String assetNumber) { this.assetNumber = assetNumber; }

    /**
     * Gets the asset type classification.
     * @return the asset type
     */
    public String getAssetType() { return assetType; }
    
    /**
     * Sets the asset type classification.
     * @param assetType the asset type to set
     */
    public void setAssetType(String assetType) { this.assetType = assetType; }

    /**
     * Gets the physical location description.
     * @return the location
     */
    public String getLocation() { return location; }
    
    /**
     * Sets the physical location description.
     * @param location the location to set
     */
    public void setLocation(String location) { this.location = location; }

    /**
     * Gets the current operational status.
     * @return the asset status
     */
    public AssetStatus getStatus() { return status; }
    
    /**
     * Sets the current operational status.
     * @param status the status to set
     */
    public void setStatus(AssetStatus status) { this.status = status; }

    /**
     * Gets the date of last maintenance.
     * @return the last maintenance date and time
     */
    public LocalDateTime getLastMaintenanceDate() { return lastMaintenanceDate; }
    
    /**
     * Sets the date of last maintenance.
     * @param lastMaintenanceDate the maintenance date to set
     */
    public void setLastMaintenanceDate(LocalDateTime lastMaintenanceDate) {
        this.lastMaintenanceDate = lastMaintenanceDate;
    }

    /**
     * Gets the calculated next maintenance due date.
     * @return the next maintenance date and time
     */
    public LocalDateTime getNextMaintenanceDate() { return nextMaintenanceDate; }
    
    /**
     * Sets the calculated next maintenance due date.
     * @param nextMaintenanceDate the next maintenance date to set
     */
    public void setNextMaintenanceDate(LocalDateTime nextMaintenanceDate) {
        this.nextMaintenanceDate = nextMaintenanceDate;
    }

    /**
     * Gets the optional description or notes.
     * @return the description or null if not provided
     */
    public String getDescription() { return description; }
    
    /**
     * Sets the optional description or notes.
     * @param description the description to set
     */
    public void setDescription(String description) { this.description = description; }
}
