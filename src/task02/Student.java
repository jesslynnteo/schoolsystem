/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package task02;

import java.util.List;
import java.util.ArrayList;
import java.io.Serializable;

/**
 *
 * @author jesslyn teo - p2323064
 */
public class Student implements Serializable {

    // ----------------------------------------------
    // declaring attributes
    // ----------------------------------------------
    private List<Module> module;
    private String name;
    private String adminNumber;
    private String studentClass;
    private double gpa;

    // ----------------------------------------------
    // non-explicit constructor
    // ----------------------------------------------
    public Student() {
        this.name = "";
        this.adminNumber = "";
        this.studentClass = "";
        this.module = new ArrayList<>();
        this.gpa = 0.0;
    }

    // ----------------------------------------------
    // explicit constructor
    // ----------------------------------------------
    public Student(String name, String adminNumber, String studentClass, List<Module> module, double gpa) {
        this.name = name;
        this.adminNumber = adminNumber;
        this.studentClass = studentClass;
        this.module = module;
        this.gpa = gpa;
    }

    //----------------------------------------------
    // accessor methods
    //----------------------------------------------
    public String getName() {
        return name;
    }

    public String getAdminNumber() {
        return adminNumber;
    }

    public String getStudentClass() {
        return studentClass;
    }

    public List<Module> getModule() {
        return module;
    }

    public double getGPA() {
        this.gpa = calculateGPA();
        return gpa;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAdminNumber(String adminNumber) {
        this.adminNumber = adminNumber;
    }

    public void setStudentClass(String studentClass) {
        this.studentClass = studentClass;
    }

    public void setModule(List<Module> module) {
        this.module = module;
    }

    public void setGPA(double gpa) {
        this.gpa = calculateGPA();
    }

    public void addModule(Module newModule) {
        this.module.add(newModule);
    }

    //----------------------------------------------
    // calculate gpa method
    //----------------------------------------------
    public double calculateGPA() {
        // declarations
        int totalPoints = 0;
        int totalCredits = 0;

        System.out.println("module : " + module); // debugging statements

        // check if there are any modules
        if (module.isEmpty()) {
            return 0.0;
        }

        // getting the total points and credits from the modules
        for (Module mod : module) {
            int credits = mod.getCreditUnits();
            double marks = mod.getMarks();
            int gradePoints = getGPAPoints(marks);
            totalPoints += gradePoints * credits;
            totalCredits += credits;
        }

        // calculates the gpa
        double gpa = (double) totalPoints / totalCredits;

        // formats the gpa to 2dp
        return Double.parseDouble(String.format("%.2f", gpa));
    }

    //----------------------------------------------
    // get gpa points based on marks
    //----------------------------------------------
    public int getGPAPoints(double marks) {
        System.out.println(marks); // debugging statements

        // declarations
        int points = 0;

        // returning points relative to the marks
        if (marks >= 80) {
            points = 4;
        } else if (marks >= 70 && marks <= 79) {
            points = 3;
        } else if (marks >= 60 && marks <= 69) {
            points = 2;
        } else if (marks >= 50 && marks <= 59) {
            points = 1;
        } else if (marks < 50 && marks > 0) {
            points = 0;
        }

        return points;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(studentClass).append(';')
          .append(adminNumber).append(';')
          .append(name).append(';')
          .append(module.size()).append(';');
        
        for (Module modules : module) {
            sb.append(modules.getModuleCode()).append(';')
              .append(modules.getModuleName()).append(';')
              .append(modules.getCreditUnits()).append(';')
              .append(modules.getMarks()).append(';');
        }
        
        return sb.toString();
    }
}
