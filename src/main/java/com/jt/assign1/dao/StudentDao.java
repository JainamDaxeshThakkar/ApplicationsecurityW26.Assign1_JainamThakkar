package com.jt.assign1.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import com.jt.assign1.model.Student;

public class StudentDao {

    
    private final String DB_URL = "jdbc:mysql://localhost:3306/jt_assign1_database";
    private final String DB_USER = "root";
    private final String DB_PASS = "DarkJoy_28"; 

    
    private static final String STUDENT_INSERT_QUERY =
            "INSERT INTO registrationtable " +
            "(userid, pass, fullname, address, country, zip, email, sex, language, about) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    public int registerStudent(Student student) throws Exception {

        int rowsAffected = 0;

        
        Class.forName("com.mysql.cj.jdbc.Driver");

        try (
            Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            PreparedStatement statement = connection.prepareStatement(STUDENT_INSERT_QUERY)
        ) {

            statement.setString(1, student.getUserid());
            statement.setString(2, student.getPassword());
            statement.setString(3, student.getName());
            statement.setString(4, student.getAddress());
            statement.setString(5, student.getCountry());
            statement.setString(6, student.getZip());
            statement.setString(7, student.getEmail());
            statement.setString(8, student.getSex());
            statement.setString(9, student.getLanguage());
            statement.setString(10, student.getAbout());

            rowsAffected = statement.executeUpdate();
        }

        return rowsAffected;
    }
}
