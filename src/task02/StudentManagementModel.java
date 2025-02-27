/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package task02;

import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author jesslyn teo
 */
public class StudentManagementModel {

    // ----------------------------------------------
    // declaring attributes
    // ----------------------------------------------
    private List<Student> student;
    private List<Module> module;

    // ----------------------------------------------
    // explicit constructor
    // ----------------------------------------------
    public StudentManagementModel() {
        student = new ArrayList<>();
        module = new ArrayList<>();
    }

    // ----------------------------------------------
    // adding student / module
    // ----------------------------------------------
    public void addStudent(Student student) {
        this.student.add(student);
        FileHandler.reupdateFile(this.student);
    }

    public void addModule(Module module) {
        this.module.add(module);
        FileHandler.reupdateFile(this.student);
    }

    public void setStudents(List<Student> students) {
        this.student = students;
    }

    // ----------------------------------------------
    // getter methods
    // ----------------------------------------------
    public Student getStudentByAdminNumber(String adminNumber) {
        System.out.println(this.student);
        System.out.println("adminNumber : " + adminNumber);
        for (Student student : this.student) {
            if (student.getAdminNumber().equals(adminNumber)) {
                System.out.println("Finding Admin Number: " + student);
                return student;
            }
        }
        return null;
    }

    public Student getStudentByName(String name) {
        String normalizedName = name.replace(" ", "").toLowerCase();
        for (Student student : this.student) {
            String studentNameNormalized = student.getName().replace(" ", "").toLowerCase();
            if (studentNameNormalized.equals(normalizedName)) {
                return student;
            }
        }
        return null;
    }

    public List<Student> getStudentsByClass(String studentClass) {
        List<Student> result = new ArrayList<>();

        if (studentClass == null || studentClass.trim().isEmpty()) {
            return result;
        }

        for (Student student : this.student) {
            if (studentClass.equals(student.getStudentClass())) {
                result.add(student);
            }
        }

        return result;
    }

    public Student getStudent(Student targetStudent) {
        for (Student s : student) {
            if (s.getAdminNumber().equals(targetStudent.getAdminNumber())) {
                return s;
            }
        }

        return null;
    }

    public List<Student> getAllStudents() {
        return this.student;
    }

    // ----------------------------------------------
    // deleting student
    // ----------------------------------------------
    public void removeStudent(Student targetStudent) {
        student.remove(targetStudent);
        FileHandler.reupdateFile(this.student);
    }

    // ----------------------------------------------
    // clearing student / module
    // ----------------------------------------------
    public void clearStudents() {
        this.student.clear();
    }

    public void clearModules() {
        this.module.clear();
    }

    // ----------------------------------------------
    // existing name / admin number / module 
    // ----------------------------------------------
//    public boolean doesNameExist(String name) {
//        String normalizedName = name.replace(" ", "").toLowerCase();
//        for (Student students : this.student) {
//            String studentNameNormalized = students.getName().replace(" ", "").toLowerCase();
//            if (studentNameNormalized.equals(normalizedName)) {
//                return true;
//            }
//        }
//        return false;
//    }
//    
//    public boolean doesAdminNumberExist(String adminNumber) {
//        for (Student students : this.student) {
//            if (students.getAdminNumber().equals(adminNumber)) {
//                return true;
//            }
//        }
//        return false;
//    }
}
