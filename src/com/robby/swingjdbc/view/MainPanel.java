package com.robby.swingjdbc.view;

import com.robby.swingjdbc.entity.Department;
import com.robby.swingjdbc.entity.Student;
import com.robby.swingjdbc.service.AcademicService;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

public class MainPanel {
    private JPanel container;
    private JTextField txtId;
    private JTextField txtName;
    private JTextArea txtAddress;
    private JRadioButton maleRadioButton;
    private JRadioButton femaleRadioButton;
    private JComboBox<Department> comboDepartment;
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JTable tableStudent;
    private JPanel JPanel;
    private JScrollPane JScrollPane;
    private JProgressBar progressBar;
    private final AcademicService academicService;
    private List<Department> departments;
    private List<Student> students;
    private StudentTableModel studentTableModel;
    private DefaultComboBoxModel<Department> departmentModel;
    private AtomicInteger counter;

    public JPanel getContainer() {
        return container;
    }

    public MainPanel(AcademicService academicService) {
        this.academicService = academicService;
        counter = new AtomicInteger(0);

        departments = new ArrayList<>();
        departmentModel = new DefaultComboBoxModel<>();
        comboDepartment.setModel(departmentModel);
        this.loadDepartmentDataFromDb();

        students = new ArrayList<>();
        studentTableModel = new StudentTableModel(students);
        tableStudent.setModel(studentTableModel);
        this.loadStudentDataFromDb();

        addButton.addActionListener(e -> {;
            String id = txtId.getText().trim();
            String name = txtName.getText().trim();
            String address = txtAddress.getText().trim();
            boolean male = maleRadioButton.isSelected();
            Department department = comboDepartment.getItemAt(comboDepartment.getSelectedIndex());
            this.createStudent(id, name, address, male, department);
        });
    }

    private void loadDepartmentDataFromDb() {
        counter.incrementAndGet();
        progressBar.setIndeterminate(true);
        progressBar.setString("Loading departments ...");
        SwingWorker<List<Department>, Void> worker = new SwingWorker<>() {

            @Override
            protected List<Department> doInBackground() throws Exception {
                return academicService.getAllDepartments();
            }

            @Override
            protected void done() {
                departments.clear();
                try {
                    departments.addAll(get());
                    departmentModel.removeAllElements();
                    departmentModel.addAll(departments);
                } catch (InterruptedException | ExecutionException e) {
                    throw new RuntimeException(e);
                } finally {
                    finishWorker();
                }

            }
        };
        worker.execute();
    }

    private void loadStudentDataFromDb() {
        counter.incrementAndGet();
        progressBar.setIndeterminate(true);
        progressBar.setString("Loading students ...");
        SwingWorker<List<Student>, Void> worker = new SwingWorker<>() {

            @Override
            protected List<Student> doInBackground() throws Exception {
                return academicService.getAllStudents();
            }

            @Override
            protected void done() {
                students.clear();
                try {
                    students.addAll(get());
                    studentTableModel.fireTableDataChanged();
                } catch (InterruptedException | ExecutionException e) {
                    throw new RuntimeException(e);
                } finally {
                    finishWorker();
                }

            }
        };
        worker.execute();
    }

    private void createStudent(String id, String name, String address, boolean male, Department department) {
        counter.incrementAndGet();
        progressBar.setIndeterminate(true);
        progressBar.setString("Loading students ...");
        SwingWorker<Integer, Void> worker = new SwingWorker<>() {

            @Override
            protected Integer doInBackground() throws Exception {
                return academicService.registerNewStudent(id, name, address, male, department);
            }

            @Override
            protected void done() {
                departments.clear();
                try {
                    int result = get();
                    if (result == 1) {
                        loadStudentDataFromDb();
                        txtId.setText("");
                        txtName.setText("");
                        txtAddress.setText("");
//                        chkMale.setSelected(false);
//                        cmbDepartment.setSelectedIndex(0);

                    }
                } catch (InterruptedException | ExecutionException e) {
                    throw new RuntimeException(e);
                } finally {
                    finishWorker();
                }

            }
        };
        worker.execute();
    };

    private void finishWorker() {
        int value = counter.decrementAndGet();
        if (value == 0) {
            progressBar.setIndeterminate(false);
            progressBar.setString("Done");
        }
    }

    private static class StudentTableModel extends AbstractTableModel {
        private final String[] columnNames = {"ID", "Name", "Address", "Male", "Department"};
        private List<Student> students;

        public StudentTableModel(List<Student> students) {
            this.students = students;
        }

        @Override
        public int getRowCount() {
            return students.size();
        }

        @Override
        public int getColumnCount() {
            return columnNames.length;
        }

        @Override
        public Object getValueAt(int rowIndex, int columnIndex) {
            return switch (columnIndex) {
                case 0 -> students.get(rowIndex).getId();
                case 1 -> students.get(rowIndex).getName();
                case 2 -> students.get(rowIndex).getAddress();
                case 3 -> students.get(rowIndex).isMale();
                case 4 -> students.get(rowIndex).getDepartment().toString();
                default -> "";
            };
        }

        @Override
        public Class<?> getColumnClass(int columnIndex) {
            if (getValueAt(0, columnIndex) != null) {
                return getValueAt(0, columnIndex).getClass();
            }
            return Object.class;
        }

        @Override
        public String getColumnName(int column) {
            return columnNames[column];
        }
    }
}


