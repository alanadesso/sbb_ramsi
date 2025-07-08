package ch.sbb.ramsi.dto;

import ch.sbb.ramsi.entity.AssetStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * Data Transfer Object for creating new assets in the system.
 * 
 * This class encapsulates all the required and optional information needed
 * to create a new asset. It includes validation annotations to ensure data
 * integrity and proper formatting before persistence.
 * 
 * All required fields must be provided and non-empty, while optional fields
 * like description can be omitted or left blank.
 * 
 * @author SBB RAMSI Team
 * @version 1.0
 * @since 2024
 */
public class AssetCreateRequest {
    
    /**
     * Unique business identifier for the asset.
     * Format typically follows pattern: [TYPE]-[LOCATION]-[NUMBER]
     * Example: "SW-ZUR-001" for Switch at Zurich, number 001
     */
    @NotBlank
    private String assetNumber;

    /**
     * Classification of the asset type.
     * Common types: Switch, Signal, Track Sensor, Power System
     */
    @NotBlank
    private String assetType;

    /**
     * Physical location where the asset is installed.
     * Should include enough detail for field technicians to locate the asset.
     * Example: "Zurich HB Platform 1" or "Basel SBB Entry Signal"
     */
    @NotBlank
    private String location;

    /**
     * Current operational status of the asset.
     * Must be one of the predefined AssetStatus enum values.
     */
    @NotNull
    private AssetStatus status;

    /**
     * Date and time when the asset was last serviced or maintained.
     * Used for calculating next maintenance schedules and tracking maintenance history.
     */
    @NotNull
    private LocalDateTime lastMaintenanceDate;

    /**
     * Optional detailed description or additional notes about the asset.
     * Can include technical specifications, installation notes, or special considerations.
     */
    private String description;

    // Constructors, getters, setters
    
    /**
     * Default constructor for JSON deserialization and framework usage.
     */
    public AssetCreateRequest() {}

    /**
     * Gets the unique asset number.
     * @return the asset number
     */
    public String getAssetNumber() { return assetNumber; }
    
    /**
     * Sets the unique asset number.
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
     * Gets the physical location of the asset.
     * @return the location description
     */
    public String getLocation() { return location; }
    
    /**
     * Sets the physical location of the asset.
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
     * Gets the last maintenance date.
     * @return the date and time of last maintenance
     */
    public LocalDateTime getLastMaintenanceDate() { return lastMaintenanceDate; }
    
    /**
     * Sets the last maintenance date.
     * @param lastMaintenanceDate the maintenance date to set
     */
    public void setLastMaintenanceDate(LocalDateTime lastMaintenanceDate) {
        this.lastMaintenanceDate = lastMaintenanceDate;
    }

    /**
     * Gets the optional description.
     * @return the description or null if not provided
     */
    public String getDescription() { return description; }
    
    /**
     * Sets the optional description.
     * @param description the description to set
     */
    public void setDescription(String description) { this.description = description; }
}
