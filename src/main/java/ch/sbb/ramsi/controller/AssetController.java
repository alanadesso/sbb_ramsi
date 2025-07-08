package ch.sbb.ramsi.controller;

import ch.sbb.ramsi.dto.AssetCreateRequest;
import ch.sbb.ramsi.dto.AssetResponse;
import ch.sbb.ramsi.entity.AssetStatus;
import ch.sbb.ramsi.service.AssetService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Asset Management operations.
 * 
 * This controller provides comprehensive RESTful API endpoints for managing
 * railway infrastructure assets. It supports CRUD operations, filtering,
 * status updates, and statistical reporting.
 * 
 * Base URL: /api/v1/assets
 * 
 * All endpoints return JSON responses and support cross-origin requests
 * for frontend integration.
 * 
 * @author SBB RAMSI Team
 * @version 1.0
 * @since 2024
 */
@RestController
@RequestMapping("/api/v1/assets")
@CrossOrigin(origins = "*")
public class AssetController {

    @Autowired
    private AssetService assetService;

    /**
     * Retrieves all assets in the system.
     * 
     * @return ResponseEntity containing a list of all assets with HTTP 200 OK status
     */
    @GetMapping
    public ResponseEntity<List<AssetResponse>> getAllAssets() {
        List<AssetResponse> assets = assetService.getAllAssets();
        return ResponseEntity.ok(assets);
    }

    /**
     * Retrieves a specific asset by its unique identifier.
     * 
     * @param id the unique identifier of the asset
     * @return ResponseEntity containing the asset if found (HTTP 200) or HTTP 404 if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<AssetResponse> getAssetById(@PathVariable Long id) {
        return assetService.getAssetById(id)
                .map(asset -> ResponseEntity.ok(asset))
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Retrieves an asset by its unique asset number.
     * 
     * Asset numbers are business identifiers like "SW-ZUR-001" that are 
     * human-readable and used for operational purposes.
     * 
     * @param assetNumber the unique business identifier of the asset
     * @return ResponseEntity containing the asset if found (HTTP 200) or HTTP 404 if not found
     */
    @GetMapping("/number/{assetNumber}")
    public ResponseEntity<AssetResponse> getAssetByNumber(@PathVariable String assetNumber) {
        return assetService.getAssetByNumber(assetNumber)
                .map(asset -> ResponseEntity.ok(asset))
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Retrieves all assets of a specific type.
     * 
     * Common asset types include: Switch, Signal, Track Sensor, Power System
     * 
     * @param assetType the type of assets to retrieve (case-sensitive)
     * @return ResponseEntity containing a list of matching assets with HTTP 200 OK status
     */
    @GetMapping("/type/{assetType}")
    public ResponseEntity<List<AssetResponse>> getAssetsByType(@PathVariable String assetType) {
        List<AssetResponse> assets = assetService.getAssetsByType(assetType);
        return ResponseEntity.ok(assets);
    }

    /**
     * Retrieves all assets with a specific operational status.
     * 
     * @param status the asset status to filter by (OPERATIONAL, MAINTENANCE_REQUIRED, etc.)
     * @return ResponseEntity containing a list of matching assets with HTTP 200 OK status
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<AssetResponse>> getAssetsByStatus(@PathVariable AssetStatus status) {
        List<AssetResponse> assets = assetService.getAssetsByStatus(status);
        return ResponseEntity.ok(assets);
    }

    /**
     * Retrieves all assets that require maintenance.
     * 
     * This endpoint identifies assets that are due for maintenance based on
     * their next maintenance date being in the past or present.
     * 
     * @return ResponseEntity containing a list of assets requiring maintenance with HTTP 200 OK status
     */
    @GetMapping("/maintenance-required")
    public ResponseEntity<List<AssetResponse>> getAssetsRequiringMaintenance() {
        List<AssetResponse> assets = assetService.getAssetsRequiringMaintenance();
        return ResponseEntity.ok(assets);
    }

    /**
     * Retrieves statistical information about all assets.
     * 
     * Provides aggregate data including total count and breakdown by status
     * for dashboard and reporting purposes.
     * 
     * @return ResponseEntity containing asset statistics with HTTP 200 OK status
     */
    @GetMapping("/statistics")
    public ResponseEntity<AssetService.AssetStatistics> getAssetStatistics() {
        AssetService.AssetStatistics stats = assetService.getAssetStatistics();
        return ResponseEntity.ok(stats);
    }

    /**
     * Creates a new asset in the system.
     * 
     * The request body is validated to ensure all required fields are present
     * and properly formatted before creating the asset.
     * 
     * @param request the asset creation request containing all required asset information
     * @return ResponseEntity containing the created asset with HTTP 201 Created status
     */
    @PostMapping
    public ResponseEntity<AssetResponse> createAsset(@Valid @RequestBody AssetCreateRequest request) {
        AssetResponse createdAsset = assetService.createAsset(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAsset);
    }

    /**
     * Updates the operational status of an existing asset.
     * 
     * This endpoint allows changing asset status for maintenance workflows,
     * such as marking assets as under maintenance or returning them to service.
     * 
     * @param id the unique identifier of the asset to update
     * @param status the new status to assign to the asset
     * @return ResponseEntity containing the updated asset (HTTP 200) or HTTP 404 if asset not found
     */
    @PutMapping("/{id}/status")
    public ResponseEntity<AssetResponse> updateAssetStatus(
            @PathVariable Long id,
            @RequestParam AssetStatus status) {
        return assetService.updateAssetStatus(id, status)
                .map(asset -> ResponseEntity.ok(asset))
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Deletes an asset from the system.
     * 
     * This operation permanently removes the asset and cannot be undone.
     * Use with caution in production environments.
     * 
     * @param id the unique identifier of the asset to delete
     * @return ResponseEntity with HTTP 204 No Content status indicating successful deletion
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAsset(@PathVariable Long id) {
        assetService.deleteAsset(id);
        return ResponseEntity.noContent().build();
    }
}
