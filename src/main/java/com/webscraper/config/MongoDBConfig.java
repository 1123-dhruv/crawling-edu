package com.webscraper.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * MongoDB configuration and connection management
 */
public class MongoDBConfig {
    private static final Logger logger = LoggerFactory.getLogger(MongoDBConfig.class);
    
    // MongoDB connection settings
    private static final String DEFAULT_CONNECTION_STRING = "mongodb+srv://drp51911026_db_user:drp51911026_db_user@cluster0.6y0yfzx.mongodb.net/";
    private static final String DEFAULT_DATABASE_NAME = "course_scraper_db";
    private static final String DEFAULT_COLLECTION_NAME = "courses";
    
    private final String connectionString;
    private final String databaseName;
    private final String collectionName;
    
    /**
     * Constructor with default settings
     */
    public MongoDBConfig() {
        this(DEFAULT_CONNECTION_STRING, DEFAULT_DATABASE_NAME, DEFAULT_COLLECTION_NAME);
    }
    
    /**
     * Constructor with custom settings
     */
    public MongoDBConfig(String connectionString, String databaseName, String collectionName) {
        this.connectionString = connectionString;
        this.databaseName = databaseName;
        this.collectionName = collectionName;
    }
    
    /**
     * Create MongoDB client connection
     */
    public MongoClient createClient() {
        try {
            logger.info("Connecting to MongoDB at: {}", connectionString);
            MongoClient client = MongoClients.create(connectionString);
            logger.info("Successfully connected to MongoDB");
            return client;
        } catch (Exception e) {
            logger.error("Failed to connect to MongoDB: {}", e.getMessage(), e);
            throw new RuntimeException("MongoDB connection failed", e);
        }
    }
    
    /**
     * Get database instance
     */
    public MongoDatabase getDatabase(MongoClient client) {
        return client.getDatabase(databaseName);
    }
    
    public String getConnectionString() {
        return connectionString;
    }
    
    public String getDatabaseName() {
        return databaseName;
    }
    
    public String getCollectionName() {
        return collectionName;
    }
}
