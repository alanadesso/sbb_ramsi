package ch.sbb.ramsi;

import ch.sbb.ramsi.entity.Asset;
import ch.sbb.ramsi.entity.AssetStatus;
import ch.sbb.ramsi.repository.AssetRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

/**
 * Main application class for the SBB RAMSI Asset Management System.
 * 
 * This Spring Boot application provides a comprehensive asset management solution
 * for railway infrastructure components including switches, signals, track sensors,
 * and power systems. The application features RESTful APIs, caching capabilities,
 * and automated database initialization with sample data.
 * 
 * Key features:
 * - Asset lifecycle management
 * - Maintenance tracking and scheduling
 * - Status monitoring and reporting
 * - RESTful API endpoints for integration
 * - Caching for improved performance
 * 
 * @author SBB RAMSI Team
 * @version 1.0
 * @since 2024
 */
@SpringBootApplication
@EnableCaching
public class AssetManagementApplication {
    
    /**
     * Main entry point for the Asset Management Application.
     * 
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(AssetManagementApplication.class, args);
    }

    /**
     * Initializes the database with sample asset data on application startup.
     * 
     * This CommandLineRunner creates representative railway infrastructure assets
     * across different Swiss locations with various maintenance states to demonstrate
     * the system's capabilities.
     * 
     * Sample data includes:
     * - Railway switches from major stations
     * - Signal systems at key junctions
     * - Track sensors for monitoring
     * - Power distribution systems
     * 
     * @param repository the asset repository for data persistence
     * @return CommandLineRunner that executes database initialization
     */
    @Bean
    CommandLineRunner initDatabase(AssetRepository repository) {
        return args -> {
            // Railway switches - Critical infrastructure for train routing
            repository.save(new Asset("SW-ZUR-001", "Switch", "Zurich HB Platform 1",
                    AssetStatus.OPERATIONAL, LocalDateTime.now().minusMonths(2)));
            repository.save(new Asset("SW-GEN-002", "Switch", "Geneva Airport Platform 3",
                    AssetStatus.MAINTENANCE_REQUIRED, LocalDateTime.now().minusMonths(6)));

            // Signals - Safety-critical systems for train control
            repository.save(new Asset("SIG-BAS-003", "Signal", "Basel SBB Entry Signal",
                    AssetStatus.OPERATIONAL, LocalDateTime.now().minusWeeks(3)));
            repository.save(new Asset("SIG-BER-004", "Signal", "Bern Main Exit Signal",
                    AssetStatus.UNDER_MAINTENANCE, LocalDateTime.now().minusDays(1)));

            // Track sensors - Monitoring systems for track conditions
            repository.save(new Asset("TS-LAU-005", "Track Sensor", "Lausanne Junction km 45.2",
                    AssetStatus.OPERATIONAL, LocalDateTime.now().minusMonths(1)));
            repository.save(new Asset("TS-LUZ-006", "Track Sensor", "Lucerne Bridge km 120.8",
                    AssetStatus.OUT_OF_SERVICE, LocalDateTime.now().minusMonths(8)));

            // Power systems - Electrical infrastructure for operations
            repository.save(new Asset("PS-STG-007", "Power System", "St. Gallen Substation A",
                    AssetStatus.OPERATIONAL, LocalDateTime.now().minusWeeks(2)));
            repository.save(new Asset("PS-INT-008", "Power System", "Interlaken Distribution Hub",
                    AssetStatus.MAINTENANCE_REQUIRED, LocalDateTime.now().minusMonths(5)));
        };
    }
}