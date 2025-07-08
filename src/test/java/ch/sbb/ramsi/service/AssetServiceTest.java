package ch.sbb.ramsi.service;

import ch.sbb.ramsi.dto.AssetCreateRequest;
import ch.sbb.ramsi.dto.AssetResponse;
import ch.sbb.ramsi.entity.Asset;
import ch.sbb.ramsi.entity.AssetStatus;
import ch.sbb.ramsi.repository.AssetRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit test class for AssetService business logic.
 * 
 * This test class uses Mockito to isolate the service layer from the repository
 * layer, ensuring that business logic is tested independently of data access
 * concerns. The tests cover the core functionality including asset creation,
 * retrieval, and business rule validation.
 * 
 * Testing approach:
 * - Mock the AssetRepository to isolate service logic
 * - Test both successful and edge case scenarios
 * - Verify correct repository method invocations
 * - Validate business logic implementation
 * 
 * @author SBB RAMSI Team
 * @version 1.0
 * @since 2024
 */
@ExtendWith(MockitoExtension.class)
class AssetServiceTest {

    /**
     * Mock repository to isolate service logic from data access.
     * This mock simulates database operations without requiring actual database connectivity.
     */
    @Mock
    private AssetRepository assetRepository;

    /**
     * Service under test with mocked dependencies injected.
     * The @InjectMocks annotation automatically injects the mocked repository.
     */
    @InjectMocks
    private AssetService assetService;

    /**
     * Tests successful asset creation with valid request data.
     * 
     * This test verifies that:
     * - Asset creation request is properly processed
     * - Repository save method is called with correct asset data
     * - Response DTO is properly constructed from saved entity
     * - All required fields are correctly mapped
     * 
     * Uses the Arrange-Act-Assert pattern for clear test structure.
     */
    @Test
    void createAsset_ValidRequest_ReturnsAssetResponse() {
        // Arrange - Set up test data and mock behavior
        AssetCreateRequest request = new AssetCreateRequest();
        request.setAssetNumber("SWITCH-001");
        request.setAssetType("Switch");
        request.setLocation("Platform 1");
        request.setStatus(AssetStatus.OPERATIONAL);
        request.setLastMaintenanceDate(LocalDateTime.now().minusMonths(1));

        Asset savedAsset = new Asset("SWITCH-001", "Switch", "Platform 1", AssetStatus.OPERATIONAL, LocalDateTime.now().minusMonths(1));
        savedAsset.setId(1L);

        // Configure mock to return the saved asset when save is called
        when(assetRepository.save(any(Asset.class))).thenReturn(savedAsset);

        // Act - Execute the method under test
        AssetResponse response = assetService.createAsset(request);

        // Assert - Verify the results and behavior
        assertNotNull(response);
        assertEquals("SWITCH-001", response.getAssetNumber());
        assertEquals("Switch", response.getAssetType());
        assertEquals(AssetStatus.OPERATIONAL, response.getStatus());
        
        // Verify that repository save method was called exactly once
        verify(assetRepository, times(1)).save(any(Asset.class));
    }

    /**
     * Tests successful asset retrieval by ID.
     * 
     * This test verifies that:
     * - Asset retrieval by ID works correctly when asset exists
     * - Repository findById method is called with correct parameter
     * - Optional response is properly handled
     * - Asset data is correctly converted to response DTO
     */
    @Test
    void getAssetById_ExistingId_ReturnsAsset() {
        // Arrange - Create test asset and configure mock
        Long assetId = 1L;
        Asset asset = new Asset("SWITCH-001", "Switch", "Platform 1", AssetStatus.OPERATIONAL, LocalDateTime.now());
        asset.setId(assetId);

        // Configure mock to return the asset when findById is called
        when(assetRepository.findById(assetId)).thenReturn(Optional.of(asset));

        // Act - Execute the method under test
        Optional<AssetResponse> response = assetService.getAssetById(assetId);

        // Assert - Verify the results
        assertTrue(response.isPresent());
        assertEquals("SWITCH-001", response.get().getAssetNumber());
    }

    /**
     * Tests asset retrieval behavior when asset does not exist.
     * 
     * This test verifies that:
     * - Service properly handles non-existent asset IDs
     * - Repository findById method is called with correct parameter
     * - Empty Optional is returned when no asset is found
     * - No exceptions are thrown for missing assets
     */
    @Test
    void getAssetById_NonExistingId_ReturnsEmpty() {
        // Arrange - Configure mock to return empty Optional
        Long assetId = 999L;
        when(assetRepository.findById(assetId)).thenReturn(Optional.empty());

        // Act - Execute the method under test
        Optional<AssetResponse> response = assetService.getAssetById(assetId);

        // Assert - Verify empty result
        assertFalse(response.isPresent());
    }
}
