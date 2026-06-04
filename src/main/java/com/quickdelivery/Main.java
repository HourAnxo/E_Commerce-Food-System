package com.quickdelivery;

import com.quickdelivery.database.DBConnection;
import java.sql.Connection;

public class Main {

    public static void main(String[] args) {

        Connection conn = DBConnection.getConnection();

        if (conn != null) {
            System.out.println("Connected to e_commerce_system!");
        } else {
            System.out.println("Connection failed!");
        }
    }
}