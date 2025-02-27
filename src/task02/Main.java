/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package task02;

/**
 *
 * @author jesslyn teo - p2323064 & nyan lin htun p2329594
 */
public class Main {

    public static void main(String[] args) {
        // ----------------------------------------------
        // declaring attributes
        // ----------------------------------------------
        StudentManagementModel model = new StudentManagementModel();
        StudentManagementView view = new StudentManagementView();
        StudentManagementController controller = new StudentManagementController(model, view);
        MessagesView messagesView = new MessagesView();

        // ----------------------------------------------
        // used for view and loading file 
        // ----------------------------------------------
        view.setController(controller, messagesView);
        FileHandler.loadStudentDataFromFile(controller);
        controller.start();
        view.setVisible(true);
    }
}
