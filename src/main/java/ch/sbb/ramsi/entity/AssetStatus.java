package ch.sbb.ramsi.entity;

/**
 * Enumeration defining the possible operational states of railway assets.
 * 
 * This enum represents the complete lifecycle of asset operational status,
 * from normal operation through maintenance phases to decommissioning.
 * The status values are used for tracking asset health, scheduling maintenance,
 * and generating operational reports.
 * 
 * Status transitions typically follow the pattern:
 * OPERATIONAL → MAINTENANCE_REQUIRED → UNDER_MAINTENANCE → OPERATIONAL
 * 
 * Assets may also transition to OUT_OF_SERVICE for extended repairs
 * or DECOMMISSIONED when permanently removed from service.
 * 
 * @author SBB RAMSI Team
 * @version 1.0
 * @since 2024
 */
public enum AssetStatus {
    
    /**
     * Asset is functioning normally and available for service.
     * This is the target state for all active infrastructure components.
     */
    OPERATIONAL,
    
    /**
     * Asset is still functional but maintenance is due or overdue.
     * Indicates need for scheduling maintenance work to prevent service disruption.
     */
    MAINTENANCE_REQUIRED,
    
    /**
     * Asset is currently undergoing scheduled or emergency maintenance.
     * The asset is temporarily unavailable but expected to return to service.
     */
    UNDER_MAINTENANCE,
    
    /**
     * Asset is not functioning and unavailable for service.
     * Used for major failures requiring extensive repair or parts replacement.
     */
    OUT_OF_SERVICE,
    
    /**
     * Asset has been permanently removed from active service.
     * Used for assets that have reached end-of-life or are being replaced.
     */
    DECOMMISSIONED
}
