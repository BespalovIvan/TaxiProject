package com.bespalov.taxi.config;

import com.bespalov.taxi.exceptions.DbException;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnectDb {
    Properties properties = new Properties();

    public ConnectDb() {
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("application.properties")) {
            properties.load(input);
        } catch (IOException e) {
            throw new DbException(e.getMessage());
        }
    }

    public Connection getConnection() {
        try {
            return DriverManager.getConnection(properties.getProperty("db.url"),
                    properties.getProperty("db.user"),
                    properties.getProperty("db.password"));
        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        }

    }

}
