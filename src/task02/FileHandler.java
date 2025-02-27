/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package task02;

import java.io.File;
import java.util.List;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileInputStream;
import javax.swing.JOptionPane;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 *
 * @author jesslyn teo - p2323064
 */
public class FileHandler {

    // ----------------------------------------------
    // reading the students from the file
    // ----------------------------------------------
    public static List<String[]> readStudentsFile(String fileName) {
        List<String[]> students = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            int lineNumber = 0;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                // Trim the line to remove any trailing whitespace or semicolons
                line = line.trim();
                if (line.endsWith(";")) {
                    line = line.substring(0, line.length() - 1);
                }
                String[] studentData = line.split(";");
                students.add(studentData);
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error reading file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        return students;
    }

    // ----------------------------------------------
    // loading the students data
    // ----------------------------------------------
    public static List<String[]> loadStudentsData() {
        String fileName = "students.txt";
        return readStudentsFile(fileName);
    }

    // ----------------------------------------------
    // loading the data and adding Student Module
    // ----------------------------------------------
    public static void loadStudentDataFromFile(StudentManagementController studentManagementController) {
        File file = new File("students.ser");
        if (file.exists()) {
            loadStudentsFromFile(studentManagementController.getStudentManagementModel(), "students.ser");
        } else {
            try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
                String line;
                int lineNumber = 0;
                while ((line = br.readLine()) != null) {
                    lineNumber++;
                    // trim the line to remove any trailing whitespace or semicolons
                    line = line.trim();
                    if (line.endsWith(";")) {
                        line = line.substring(0, line.length() - 1);
                    }
                    String[] studentDataSplit = line.split(";");
                    String studentClass = studentDataSplit[0];
                    String adminNumber = studentDataSplit[1];
                    String name = studentDataSplit[2];
                    int noOfModules = Integer.parseInt(studentDataSplit[3]);

                    Student student = studentManagementController.createNewStudent(name, adminNumber, studentClass);

                    for (int i = 0; i < noOfModules; i++) {
                        String moduleCode = studentDataSplit[4 + i * 4 + 0];
                        String moduleName = studentDataSplit[4 + i * 4 + 1];
                        int creditUnit = Integer.parseInt(studentDataSplit[4 + i * 4 + 2]);
                        double marks = Double.parseDouble(studentDataSplit[4 + i * 4 + 3]);
                        studentManagementController.addModuleForStudent(student, moduleCode, moduleName, creditUnit, marks);
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error reading file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ----------------------------------------------
    // updating file if there are updates
    // ----------------------------------------------
    public static void reupdateFile(List<Student> students) {
        saveStudentsToFileSer(students, "students.ser");
        saveStudentsToFileTxt(students, "students.txt");
    }

    // ----------------------------------------------
    // saving the edits being made to txt file
    // ----------------------------------------------
    public static void saveStudentsToFileTxt(List<Student> students, String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            for (Student student : students) {
                writer.write(student.toString() + System.lineSeparator());
                System.out.println(student);
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error saving to TXT: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ----------------------------------------------
    // saving the edits being made to ser file
    // ----------------------------------------------
    public static void saveStudentsToFileSer(List<Student> students, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(students);
            System.out.println(students);
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error saving to SER: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ----------------------------------------------
    // seralised file 
    // ----------------------------------------------
    public static List<Student> loadStudentsFromFile(StudentManagementModel studentManagementModel, String filename) {
        List<Student> students = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            students = (List<Student>) ois.readObject();
            studentManagementModel.setStudents(students);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error loading from file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        return students;
    }
}
