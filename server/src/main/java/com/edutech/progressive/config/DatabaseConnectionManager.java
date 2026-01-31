package com.edutech.progressive.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class DatabaseConnectionManager {
private static final Properties properties = new Properties();


@Autowired
private static Environment environment;
private static void loadProperties(){
    String url= environment.getProperty("spring.datasource.url");
    String username= environment.getProperty("spring.datasource.username");
    String password= environment.getProperty("spring.datasource.password");
    properties.put("url", url);
    properties.put("username", username);
    properties.put("password", password);
}
public static Connection getConnection() throws SQLException{
    return DriverManager.getConnection((String)properties.get("url"), (String)properties.get("username"), (String)properties.get("password"));
}





}