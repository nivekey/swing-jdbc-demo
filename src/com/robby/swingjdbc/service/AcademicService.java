package com.robby.swingjdbc.service;

import com.robby.swingjdbc.dao.DepartmentDao;
import com.robby.swingjdbc.dao.StudentDao;
import com.robby.swingjdbc.entity.Department;
import com.robby.swingjdbc.entity.Student;

import java.sql.SQLException;
import java.util.List;

public final class AcademicService {
    private final DepartmentDao departmentDao;
    private final StudentDao studentDao;

    public AcademicService(DepartmentDao departmentDao, StudentDao studentDao) {
        this.departmentDao = departmentDao;
        this.studentDao = studentDao;
    }

    public List<Department> getAllDepartments() {
        try {
            return departmentDao.getAll();
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Student> getAllStudents()  {
        try {
            return studentDao.getAll();
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public int registerNewStudent(String id, String name, String address, boolean male, Department department)  {
        if (id == null || id.isEmpty() || name == null || name.isEmpty() || address == null || address.isEmpty() || department == null) {
            return 0;
        } else if (id.length() > 9 || name.length() > 100 || address.length() > 300) {
            return 2;
        } else {
            Student student = new Student.Builder()
                    .setId(id)
                    .setName(name)
                    .setAddress(address)
                    .setMale(male)
                    .setDepartment(department)
                    .build();
            try {
                return studentDao.add(student);
            } catch (ClassNotFoundException | SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
