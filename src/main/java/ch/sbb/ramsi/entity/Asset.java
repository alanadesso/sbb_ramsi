package ch.sbb.ramsi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * JPA Entity representing a railway infrastructure asset.
 * 
 * This entity maps to the 'assets' database table and represents physical
 * infrastructure components that require tracking and maintenance within
 * the railway system. Assets include switches, signals, sensors, and
 * power systems with their operational status and maintenance schedules.
 * 
 * The entity enforces data integrity through validation constraints and
 * provides automatic ID generation for primary key management.
 * 
 * @author SBB RAMSI Team
 * @version 1.0
 * @since 2024
 */
@Entity
@Table(name = "assets")
public class Asset {
    
    /** Primary key with auto-generation strategy */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Unique business identifier for the asset.
     * Must be unique across all assets in the system.
     * Typically follows format: [TYPE]-[LOCATION]-[NUMBER]
     */
    @NotBlank
    @Column(unique = true)
    private String assetNumber;

    /**
     * Classification of the asset type.
     * Common types: Switch, Signal, Track Sensor, Power System
     */
    @NotBlank
    private String assetType;

    /**
     * Physical location where the asset is installed.
     * Should provide sufficient detail for maintenance teams to locate the asset.
     */
    @NotBlank
    private String location;

    /**
     * Current operational status of the asset.
     * Stored as string in database for flexibility and readability.
     */
    @NotNull
    @Enumerated(EnumType.STRING)
    private AssetStatus status;

    /**
     * Date and time when the asset was last serviced or maintained.
     * Critical for maintenance scheduling and compliance tracking.
     */
    @NotNull
    private LocalDateTime lastMaintenanceDate;

    /**
     * Calculated date when the next maintenance is scheduled.
     * May be null if not yet calculated or for new assets.
     */
    private LocalDateTime nextMaintenanceDate;

    /**
     * Optional detailed description, technical specifications, or notes.
     * Stored as TEXT for longer content support.
     */
    @Column(columnDefinition = "TEXT")
    private String description;

    // Constructors
    
    /**
     * Default constructor required by JPA.
     */
    public Asset() {}

    /**
     * Constructor for creating new assets with required fields.
     * 
     * This constructor initializes an asset with all mandatory information
     * needed for basic asset management operations.
     * 
     * @param assetNumber unique business identifier for the asset
     * @param assetType classification of the asset (Switch, Signal, etc.)
     * @param location physical location description
     * @param status current operational status
     * @param lastMaintenanceDate when the asset was last maintained
     */
    public Asset(String assetNumber, String assetType, String location, AssetStatus status,
                 LocalDateTime lastMaintenanceDate) {
        this.assetNumber = assetNumber;
        this.assetType = assetType;
        this.location = location;
        this.status = status;
        this.lastMaintenanceDate = lastMaintenanceDate;
    }

    // Getters and Setters
    
    /**
     * Gets the unique database identifier.
     * @return the primary key ID
     */
    public Long getId() { return id; }
    
    /**
     * Sets the unique database identifier.
     * @param id the primary key ID to set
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
     * @return the next maintenance date and time, or null if not calculated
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