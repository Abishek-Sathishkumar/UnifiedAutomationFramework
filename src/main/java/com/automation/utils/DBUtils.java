package com.automation.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBUtils {
    public static ResultSet executeQuery(String query)
    {
        ResultSet resultSet=null;
    try
    {
        Connection connection= DriverManager.getConnection(ConfigReader.get("dbUrl"),
                ConfigReader.get("dbUser"),
                ConfigReader.get("dbPassword"));
        Statement statement=connection.createStatement();
        resultSet=statement.executeQuery(query);
    }catch(Exception e)
    {
        e.printStackTrace();
    }
    return resultSet;

    }
}
