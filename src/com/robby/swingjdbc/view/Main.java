package com.robby.swingjdbc.view;

import com.robby.swingjdbc.dao.DepartmentDao;
import com.robby.swingjdbc.dao.StudentDao;
import com.robby.swingjdbc.dao.UserDao;
import com.robby.swingjdbc.entity.Department;
import com.robby.swingjdbc.service.AcademicService;
import com.robby.swingjdbc.service.AuthService;

import javax.swing.*;

public class Main {
    static void main(String[] args) {
        UserDao userDao = new UserDao();
        DepartmentDao departmentDao = new DepartmentDao();
        StudentDao studentDao = new StudentDao();
        AcademicService academicService = new AcademicService(departmentDao, studentDao);
        AuthService authService = new AuthService(userDao);

        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (ClassNotFoundException | InstantiationException | IllegalAccessException |
                     UnsupportedLookAndFeelException e) {
                throw new RuntimeException(e);
            }
            showLoginForm(authService, academicService);
        });

    }

    private static void showLoginForm(AuthService authService, AcademicService academicService) {
        LoginPanel loginPanel = new LoginPanel(authService, success -> {
            showMainForm(academicService);
        });
        JFrame frame = new JFrame("Login Form");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(loginPanel.getContainer());
        frame.setSize(300, 120);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void showMainForm(AcademicService academicService) {
        MainPanel mainPanel = new MainPanel(academicService);
        JFrame frame = new JFrame("Main Form");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(mainPanel.getContainer());
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
