package com.robby.swingjdbc.dao;

import com.robby.swingjdbc.entity.Department;
import com.robby.swingjdbc.entity.Student;
import com.robby.swingjdbc.util.MySQLUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public final class StudentDao implements DaoService<Student> {
    @Override
    public List<Student> getAll() throws ClassNotFoundException, SQLException {
        List<Student> students = new ArrayList<>();
            String sql = "SELECT s.id, s.name, s.address, s.male, s.department_id, d.name AS departmentName FROM student s JOIN department d ON s.department_id = d.id";
        try (Connection connection = MySQLUtil.createConnection()) {
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    while(resultSet.next()) {
                        Department department = new Department.Builder()
                                .setId(resultSet.getInt("department_id"))
                                .setName(resultSet.getString("departmentName"))
                                .build();

                        Student student = new Student.Builder()
                                .setId(resultSet.getString("id"))
                                .setName(resultSet.getString("name"))
                                .setAddress(resultSet.getString("address"))
                                .setMale(resultSet.getBoolean("male"))
                                .setDepartment(department)
                                .build();
                        students.add(student);
                    }
                }
            }
        }
        return students;
    }

    @Override
    public int add(Student student) throws ClassNotFoundException, SQLException {
        int result = 0;
        String sql = "INSERT INTO student (id, name, address, male, department_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = MySQLUtil.createConnection()) {
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setString(1, student.getId());
                preparedStatement.setString(2, student.getName());
                preparedStatement.setString(3, student.getAddress());
                preparedStatement.setBoolean(4, student.isMale());
                preparedStatement.setInt(5, student.getDepartment().getId());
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
