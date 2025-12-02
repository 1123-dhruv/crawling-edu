package com.webscraper;

import com.webscraper.config.MongoDBConfig;
import com.webscraper.utils.CSVToMongoImporter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main application for importing CSV data into MongoDB
 */
public class ImportMain {
    private static final Logger logger = LoggerFactory.getLogger(ImportMain.class);

    public static void main(String[] args) {
        logger.info("=================================================");
        logger.info("  CSV to MongoDB Import Utility");
        logger.info("=================================================");
        
        try {
            // Create MongoDB configuration
            MongoDBConfig config = new MongoDBConfig();
            logger.info("Database: {}", config.getDatabaseName());
            logger.info("Collection: {}", config.getCollectionName());
            logger.info("=================================================");
            
            // Create importer and run import
            CSVToMongoImporter importer = new CSVToMongoImporter(config);
            
            long startTime = System.currentTimeMillis();
            importer.importData();
            long endTime = System.currentTimeMillis();
            
            long durationSeconds = (endTime - startTime) / 1000;
            logger.info("=================================================");
            logger.info("Import completed successfully!");
            logger.info("Total time: {} seconds", durationSeconds);
            logger.info("=================================================");
            
        } catch (Exception e) {
            logger.error("Fatal error during import: {}", e.getMessage(), e);
            System.exit(1);
        }
    }
}
