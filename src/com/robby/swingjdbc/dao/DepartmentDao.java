package com.robby.swingjdbc.dao;

import com.robby.swingjdbc.entity.Department;
import com.robby.swingjdbc.util.MySQLUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public final class DepartmentDao implements DaoService<Department> {

    @Override
    public List<Department> getAll() throws ClassNotFoundException, SQLException {
        List<Department> departments = new ArrayList<>();
        String sql = "SELECT id, name FROM department";
        try (Connection connection = MySQLUtil.createConnection()) {
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    while(resultSet.next()) {
                        Department department = new Department.Builder()
                                .setId(resultSet.getInt("id"))
                                .setName(resultSet.getString("name"))
                                .build();
                        departments.add(department);
                    }
                }
            }
        }
        return departments;
    }

    @Override
    public int add(Department department) throws ClassNotFoundException, SQLException {
        int result = 0;
        String sql = "INSERT INTO department (name) VALUES (?)";
        try (Connection connection = MySQLUtil.createConnection()) {
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setString(1, department.getName());
                if(preparedStatement .executeUpdate() != 0) {
                    connection.commit();
                    result = 1;
                } else {
                    connection.rollback();

                }
            }
        }
        return result;
    }
}
