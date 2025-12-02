package com.webscraper.utils;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import com.webscraper.config.MongoDBConfig;
import org.bson.Document;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class to import CSV data into MongoDB
 */
public class CSVToMongoImporter {
    private static final Logger logger = LoggerFactory.getLogger(CSVToMongoImporter.class);
    private static final String CSV_FILE_PATH = "output.csv";
    
    private final MongoDBConfig config;
    
    public CSVToMongoImporter(MongoDBConfig config) {
        this.config = config;
    }
    
    /**
     * Import CSV data into MongoDB
     */
    public void importData() {
        MongoClient mongoClient = null;
        
        try {
            // Connect to MongoDB
            mongoClient = config.createClient();
            MongoDatabase database = config.getDatabase(mongoClient);
            MongoCollection<Document> collection = database.getCollection(config.getCollectionName());
            
            // Clear existing data
            logger.info("Clearing existing data from collection: {}", config.getCollectionName());
            collection.drop();
            
            // Read CSV file
            logger.info("Reading CSV file: {}", CSV_FILE_PATH);
            List<String[]> csvData = readCSV();
            
            if (csvData.isEmpty()) {
                logger.warn("No data found in CSV file");
                return;
            }
            
            // First row is header
            String[] headers = csvData.get(0);
            logger.info("Found {} columns in CSV", headers.length);
            
            // Convert CSV rows to MongoDB documents
            List<Document> documents = new ArrayList<>();
            int successCount = 0;
            int errorCount = 0;
            
            for (int i = 1; i < csvData.size(); i++) {
                try {
                    String[] row = csvData.get(i);
                    Document doc = createDocument(headers, row);
                    documents.add(doc);
                    successCount++;
                    
                    // Batch insert every 100 documents
                    if (documents.size() >= 100) {
                        collection.insertMany(documents);
                        logger.info("Inserted {} documents", documents.size());
                        documents.clear();
                    }
                } catch (Exception e) {
                    errorCount++;
                    logger.error("Error processing row {}: {}", i, e.getMessage());
                }
            }
            
            // Insert remaining documents
            if (!documents.isEmpty()) {
                collection.insertMany(documents);
                logger.info("Inserted final {} documents", documents.size());
            }
            
            logger.info("Import completed successfully!");
            logger.info("Total documents imported: {}", successCount);
            logger.info("Total errors: {}", errorCount);
            
            // Verify count
            long count = collection.countDocuments();
            logger.info("Total documents in collection: {}", count);
            
        } catch (Exception e) {
            logger.error("Error during import: {}", e.getMessage(), e);
            throw new RuntimeException("Import failed", e);
        } finally {
            if (mongoClient != null) {
                mongoClient.close();
                logger.info("MongoDB connection closed");
            }
        }
    }
    
    /**
     * Read CSV file
     */
    private List<String[]> readCSV() throws IOException, CsvException {
        try (CSVReader reader = new CSVReader(new FileReader(CSV_FILE_PATH))) {
            return reader.readAll();
        }
    }
    
    /**
     * Create MongoDB document from CSV row
     */
    private Document createDocument(String[] headers, String[] values) {
        Document doc = new Document();
        
        for (int i = 0; i < headers.length && i < values.length; i++) {
            String fieldName = headers[i].trim(); // Use exact header name
            String value = values[i];
            
            // Don't store "N/A" values
            if (value != null && !value.trim().isEmpty() && !value.equals("N/A")) {
                doc.append(fieldName, value.trim());
            }
        }
        
        return doc;
    }
}
