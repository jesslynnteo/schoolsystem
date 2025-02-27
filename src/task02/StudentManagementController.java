/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package task02;

import java.util.List;

/**
 *
 * @author jesslyn teo - p2323064
 */
public class StudentManagementController {

    // ----------------------------------------------
    // declaring attributes
    // ----------------------------------------------
    private StudentManagementModel studentManagementModel;
    private StudentManagementView studentManagementView;

    // ----------------------------------------------
    // explicit constructor
    // ----------------------------------------------
    public StudentManagementController(StudentManagementModel studentManagementModel, StudentManagementView studentManagementView) {
        this.studentManagementModel = studentManagementModel;
        this.studentManagementView = studentManagementView;
    }

    // ----------------------------------------------
    // setting up the model and view
    // ----------------------------------------------
    public void setStudentManagementModel(StudentManagementModel studentManagementModel) {
        this.studentManagementModel = studentManagementModel;
    }

    public void setStudentManagementView(StudentManagementView studentManagementView) {
        this.studentManagementView = studentManagementView;
    }

    // ----------------------------------------------
    // initialising the controller
    // ----------------------------------------------
    public void start() {
        MessagesView messagesView = new MessagesView();
        studentManagementView.setController(this, messagesView);
    }

    // ----------------------------------------------
    // getter methods
    // ----------------------------------------------
    public StudentManagementModel getStudentManagementModel() {
        return studentManagementModel;
    }

    public Student getStudentByAdminNumber(String adminNumber) {
        return studentManagementModel.getStudentByAdminNumber(adminNumber);
    }

    public Student getStudentByName(String name) {
        return studentManagementModel.getStudentByName(name);
    }

    public Student getStudentsByAdminNumber(String adminNumber) {
        return studentManagementModel.getStudentByAdminNumber(adminNumber);
    }

    public Student getStudent(Student student) {
        return studentManagementModel.getStudent(student);
    }

    public List<Student> getStudentsByClass(String classSpecial) {
        return studentManagementModel.getStudentsByClass(classSpecial);
    }

    public List<Student> getAllStudents() {
        return this.studentManagementModel.getAllStudents();
    }

    // ----------------------------------------------
    // creating a new student 
    // ----------------------------------------------
    public Student createNewStudent(String name, String adminNumber, String classSpecial) {
        Student student = new Student();
        student.setAdminNumber(adminNumber.toUpperCase());
        student.setName(name);
        student.setStudentClass(classSpecial.toUpperCase());
        this.studentManagementModel.addStudent(student);

        return student;
    }

    // ----------------------------------------------
    // adding a module for a student
    // ----------------------------------------------
    public void addModuleForStudent(Student student, String moduleCode, String moduleName, int creditUnits, double marks) {
        Module module = new Module(moduleCode.toUpperCase(), moduleName, creditUnits, marks);
        student.addModule(module);

        // updates the file 
        FileHandler.reupdateFile(this.studentManagementModel.getAllStudents());
    }

    // ----------------------------------------------
    // removing the student
    // ----------------------------------------------
    public void removeStudent(Student student) {
        this.studentManagementModel.removeStudent(student);
    }

}
