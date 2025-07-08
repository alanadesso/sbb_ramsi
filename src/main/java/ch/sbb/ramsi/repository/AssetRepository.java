package ch.sbb.ramsi.repository;

import ch.sbb.ramsi.entity.Asset;
import ch.sbb.ramsi.entity.AssetStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Asset entity data access operations.
 * 
 * This repository extends JpaRepository to provide standard CRUD operations
 * and defines custom query methods for asset-specific business requirements.
 * It includes both derived query methods and custom JPQL queries for
 * complex filtering and aggregation operations.
 * 
 * All methods return either single results (Optional) or collections (List)
 * to handle cases where no matching records are found.
 * 
 * @author SBB RAMSI Team
 * @version 1.0
 * @since 2024
 */
@Repository
public interface AssetRepository extends JpaRepository<Asset, Long> {

    /**
     * Finds an asset by its unique business asset number.
     * 
     * Asset numbers are unique business identifiers used for operational
     * purposes (e.g., "SW-ZUR-001", "SIG-BAS-003").
     * 
     * @param assetNumber the unique asset number to search for
     * @return Optional containing the asset if found, empty if not found
     */
    Optional<Asset> findByAssetNumber(String assetNumber);

    /**
     * Finds all assets of a specific type.
     * 
     * Asset types include categories like "Switch", "Signal", "Track Sensor",
     * and "Power System". The search is case-sensitive.
     * 
     * @param assetType the type of assets to retrieve
     * @return List of assets matching the specified type, empty list if none found
     */
    List<Asset> findByAssetType(String assetType);

    /**
     * Finds all assets with a specific operational status.
     * 
     * Status values are defined in the AssetStatus enum and include
     * OPERATIONAL, MAINTENANCE_REQUIRED, UNDER_MAINTENANCE, etc.
     * 
     * @param status the operational status to filter by
     * @return List of assets with the specified status, empty list if none found
     */
    List<Asset> findByStatus(AssetStatus status);

    /**
     * Finds all assets at a specific location.
     * 
     * Location matching is exact and case-sensitive. For partial matching,
     * consider using custom queries with LIKE operators.
     * 
     * @param location the exact location string to match
     * @return List of assets at the specified location, empty list if none found
     */
    List<Asset> findByLocation(String location);

    /**
     * Finds all assets that require maintenance by a specified date.
     * 
     * This custom JPQL query identifies assets whose next maintenance date
     * is on or before the given date, indicating they are due for service.
     * 
     * @param date the cutoff date for maintenance requirements
     * @return List of assets requiring maintenance by the specified date
     */
    @Query("SELECT a FROM Asset a WHERE a.nextMaintenanceDate <= :date")
    List<Asset> findAssetsRequiringMaintenance(@Param("date") LocalDateTime date);

    /**
     * Finds assets by both type and status using a custom query.
     * 
     * This method combines type and status filtering in a single operation
     * for more efficient querying when both criteria are needed.
     * 
     * @param assetType the type of asset to filter by
     * @param status the operational status to filter by
     * @return List of assets matching both criteria, empty list if none found
     */
    @Query("SELECT a FROM Asset a WHERE a.assetType = :type AND a.status = :status")
    List<Asset> findByAssetTypeAndStatus(@Param("type") String assetType, @Param("status") AssetStatus status);

    /**
     * Counts the number of assets with a specific status.
     * 
     * This aggregation query is useful for generating statistics
     * and dashboard metrics about asset distribution by status.
     * 
     * @param status the status to count assets for
     * @return the number of assets with the specified status
     */
    @Query("SELECT COUNT(a) FROM Asset a WHERE a.status = :status")
    Long countByStatus(@Param("status") AssetStatus status);
}