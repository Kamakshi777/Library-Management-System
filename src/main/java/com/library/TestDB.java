package com.library;

import java.sql.Connection;
import java.sql.SQLException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class TestDB {
    private static final Logger logger = LoggerFactory.getLogger(TestDB.class);

    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn != null) {
                logger.info("Connected successfully!!");
            } else {
                logger.warn("Connection object is null.");
            }
        } catch (SQLException e) {
            logger.error("Failed to connect to the database", e);
        }
    }
}

