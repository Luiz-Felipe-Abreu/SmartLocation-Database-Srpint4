package com.example.app.db;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;

@Component
public class OracleConnectionFactory {

    @Value("${oracle.url}")
    private String url;

    @Value("${oracle.user}")
    private String user;

    @Value("${oracle.pass}")
    private String pass;

    public Connection getConnection() throws Exception {
        return DriverManager.getConnection(url, user, pass);
    }
}
