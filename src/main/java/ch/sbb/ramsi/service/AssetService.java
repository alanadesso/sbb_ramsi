package ch.sbb.ramsi.service;

import ch.sbb.ramsi.dto.AssetCreateRequest;
import ch.sbb.ramsi.dto.AssetResponse;
import ch.sbb.ramsi.entity.Asset;
import ch.sbb.ramsi.entity.AssetStatus;
import ch.sbb.ramsi.repository.AssetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service class providing business logic for asset management operations.
 * 
 * This service handles all business logic related to railway infrastructure assets,
 * including CRUD operations, maintenance scheduling, status management, and
 * statistical reporting. It implements caching for improved performance and
 * transactional behavior for data consistency.
 * 
 * Key responsibilities:
 * - Asset lifecycle management
 * - Maintenance date calculations
 * - Status tracking and updates
 * - Performance optimization through caching
 * - Data validation and business rules
 * 
 * @author SBB RAMSI Team
 * @version 1.0
 * @since 2024
 */
@Service
@Transactional
public class AssetService {

    @Autowired
    private AssetRepository assetRepository;

    /**
     * Retrieves all assets in the system with caching.
     * 
     * This method returns all assets converted to response DTOs for API consumption.
     * Results are cached to improve performance for frequent requests.
     * 
     * @return List of all assets as AssetResponse DTOs
     */
    @Cacheable("assets")
    public List<AssetResponse> getAllAssets() {
        return assetRepository.findAll()
                .stream()
                .map(AssetResponse::new)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves a specific asset by its unique identifier with caching.
     * 
     * Individual asset lookups are cached with the asset ID as the cache key
     * to optimize repeated access to the same asset data.
     * 
     * @param id the unique identifier of the asset
     * @return Optional containing the asset if found, empty if not found
     */
    @Cacheable(value = "asset", key = "#id")
    public Optional<AssetResponse> getAssetById(Long id) {
        return assetRepository.findById(id).map(AssetResponse::new);
    }

    /**
     * Retrieves an asset by its unique business asset number.
     * 
     * Asset numbers are human-readable identifiers used in operations
     * (e.g., "SW-ZUR-001" for switches, "SIG-BAS-003" for signals).
     * 
     * @param assetNumber the unique business identifier of the asset
     * @return Optional containing the asset if found, empty if not found
     */
    public Optional<AssetResponse> getAssetByNumber(String assetNumber) {
        return assetRepository.findByAssetNumber(assetNumber).map(AssetResponse::new);
    }

    /**
     * Retrieves all assets of a specific type.
     * 
     * Common asset types include Switch, Signal, Track Sensor, and Power System.
     * The search is case-sensitive and matches exactly.
     * 
     * @param assetType the type of assets to retrieve
     * @return List of assets matching the specified type
     */
    public List<AssetResponse> getAssetsByType(String assetType) {
        return assetRepository.findByAssetType(assetType)
                .stream()
                .map(AssetResponse::new)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves all assets with a specific operational status.
     * 
     * Status filtering is useful for maintenance planning and operational
     * monitoring to identify assets in various states of service.
     * 
     * @param status the operational status to filter by
     * @return List of assets with the specified status
     */
    public List<AssetResponse> getAssetsByStatus(AssetStatus status) {
        return assetRepository.findByStatus(status)
                .stream()
                .map(AssetResponse::new)
                .collect(Collectors.toList());
    }

    /**
     * Identifies assets that require maintenance based on current date.
     * 
     * This method finds assets whose next maintenance date is on or before
     * the current date, indicating they are due for scheduled maintenance.
     * Critical for preventive maintenance scheduling and compliance.
     * 
     * @return List of assets requiring maintenance
     */
    public List<AssetResponse> getAssetsRequiringMaintenance() {
        LocalDateTime now = LocalDateTime.now();
        return assetRepository.findAssetsRequiringMaintenance(now)
                .stream()
                .map(AssetResponse::new)
                .collect(Collectors.toList());
    }

    /**
     * Creates a new asset in the system with automatic maintenance scheduling.
     * 
     * This method processes the creation request, performs business logic
     * including next maintenance date calculation (default: 6 months),
     * and persists the new asset to the database.
     * 
     * @param request the asset creation request with all required information
     * @return AssetResponse representing the newly created asset
     */
    public AssetResponse createAsset(AssetCreateRequest request) {
        Asset asset = new Asset(
                request.getAssetNumber(),
                request.getAssetType(),
                request.getLocation(),
                request.getStatus(),
                request.getLastMaintenanceDate()
        );
        asset.setDescription(request.getDescription());

        // Calculate next maintenance date (example: 6 months after last)
        asset.setNextMaintenanceDate(request.getLastMaintenanceDate().plusMonths(6));

        Asset savedAsset = assetRepository.save(asset);
        return new AssetResponse(savedAsset);
    }

    /**
     * Updates the operational status of an existing asset.
     * 
     * This method allows changing asset status for workflow management,
     * such as marking assets for maintenance or returning them to service.
     * The update is performed transactionally to ensure data consistency.
     * 
     * @param id the unique identifier of the asset to update
     * @param newStatus the new operational status to assign
     * @return Optional containing the updated asset if found, empty if not found
     */
    public Optional<AssetResponse> updateAssetStatus(Long id, AssetStatus newStatus) {
        return assetRepository.findById(id).map(asset -> {
            asset.setStatus(newStatus);
            Asset updatedAsset = assetRepository.save(asset);
            return new AssetResponse(updatedAsset);
        });
    }

    /**
     * Permanently deletes an asset from the system.
     * 
     * This operation removes all asset data and cannot be undone.
     * Use with caution in production environments. Consider soft deletion
     * for audit trail preservation.
     * 
     * @param id the unique identifier of the asset to delete
     */
    public void deleteAsset(Long id) {
        assetRepository.deleteById(id);
    }

    /**
     * Generates comprehensive asset statistics with caching.
     * 
     * Provides aggregate data including total asset count and breakdown
     * by operational status. Results are cached for dashboard performance
     * and reporting efficiency.
     * 
     * @return AssetStatistics containing aggregate asset data
     */
    @Cacheable("asset-stats")
    public AssetStatistics getAssetStatistics() {
        long total = assetRepository.count();
        long operational = assetRepository.countByStatus(AssetStatus.OPERATIONAL);
        long maintenanceRequired = assetRepository.countByStatus(AssetStatus.MAINTENANCE_REQUIRED);
        long underMaintenance = assetRepository.countByStatus(AssetStatus.UNDER_MAINTENANCE);

        return new AssetStatistics(total, operational, maintenanceRequired, underMaintenance);
    }

    /**
     * Data class containing aggregate statistics about asset distribution.
     * 
     * This immutable class provides a snapshot of asset counts across
     * different operational states for dashboard and reporting purposes.
     * All fields are final to ensure data integrity.
     */
    public static class AssetStatistics {
        /** Total number of assets in the system */
        public final long total;
        
        /** Number of assets in operational status */
        public final long operational;
        
        /** Number of assets requiring maintenance */
        public final long maintenanceRequired;
        
        /** Number of assets currently under maintenance */
        public final long underMaintenance;

        /**
         * Constructs asset statistics with count values.
         * 
         * @param total total number of assets
         * @param operational number of operational assets
         * @param maintenanceRequired number of assets requiring maintenance
         * @param underMaintenance number of assets under maintenance
         */
        public AssetStatistics(long total, long operational, long maintenanceRequired, long underMaintenance) {
            this.total = total;
            this.operational = operational;
            this.maintenanceRequired = maintenanceRequired;
            this.underMaintenance = underMaintenance;
        }
    }
}
