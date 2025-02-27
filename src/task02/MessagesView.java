/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package task02;

import javax.swing.JOptionPane;

/**
 *
 * @author jesslyn teo - p2323064
 */
public class MessagesView {

    //----------------------------------------------
    // message output for unselected student 
    //----------------------------------------------
    public static void unselectedStudentMessage() {
        JOptionPane.showMessageDialog(
                null,
                Messages.get("dialog.displayUnselectedStudent.message"),
                Messages.get("dialog.displayUnselectedStudent.title"),
                JOptionPane.ERROR_MESSAGE
        );
    }

    //----------------------------------------------
    // message output unfound student 
    //----------------------------------------------
    public static void unfoundStudentMessage() {
        JOptionPane.showMessageDialog(
                null,
                Messages.get("dialog.displayUnfoundStudent.message"),
                Messages.get("dialog.displayUnfoundStudent.title"),
                JOptionPane.ERROR_MESSAGE
        );
    }

    //----------------------------------------------
    // message output success updating class
    //----------------------------------------------
    public static void successfulUpdatingStudentClass() {
        JOptionPane.showMessageDialog(
                null,
                Messages.get("dialog.updateStudentClass.message"),
                Messages.get("dialog.getAdminMainOptions.title"),
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    //----------------------------------------------
    // message output success adding student
    //----------------------------------------------
    public static void successfulAddStudentMessage() {
        JOptionPane.showMessageDialog(
                null,
                Messages.get("dialog.addStudentSuccessfulMessage.message"),
                Messages.get("dialog.getAdminMainOptions.title"),
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    //----------------------------------------------
    // message output in duplicate name 
    //----------------------------------------------
    public static void errorDuplicateName() {
        JOptionPane.showMessageDialog(
                null,
                Messages.get("dialog.duplicateError.name"),
                Messages.get("dialog.duplicateError.title"),
                JOptionPane.ERROR_MESSAGE
        );
    }

    //----------------------------------------------
    // message output in duplicate admin 
    //----------------------------------------------
    public static void errorDuplicateAdminNumber() {
        JOptionPane.showMessageDialog(
                null,
                Messages.get("dialog.duplicateError.adminNumber"),
                Messages.get("dialog.duplicateError.title"),
                JOptionPane.ERROR_MESSAGE
        );
    }

    //----------------------------------------------
    // message output in success delete 
    //---------------------------------------------
    public static void successfulDeleteStudentMessage() {
        JOptionPane.showMessageDialog(
                null,
                Messages.get("dialog.deleteStudentSuccessfulMessage.message"),
                Messages.get("dialog.getAdminMainOptions.title"),
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    //----------------------------------------------
    // message output in unsuccess delete 
    //---------------------------------------------
    public static void errorDeleteStudentMessage() {
        JOptionPane.showMessageDialog(
                null,
                Messages.get("dialog.deleteStudentErrorMessage.message"),
                Messages.get("dialog.getAdminMainOptions.title"),
                JOptionPane.ERROR_MESSAGE
        );
    }

    //----------------------------------------------
    // message output in success added module
    //---------------------------------------------
    public static void successfulAddModuleForStudentMessage() {
        JOptionPane.showMessageDialog(
                null,
                Messages.get("dialog.addModuleForStudentSuccessfulMessage.message"),
                Messages.get("dialog.getAdminMainOptions.title"),
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    //----------------------------------------------
    // message output in unsuccess added module 
    //---------------------------------------------
    public static void unsuccessfulAddModuleForStudentMessage() {
        JOptionPane.showMessageDialog(
                null,
                Messages.get("dialog.addModuleForStudentUnsuccessfulMessage.message"),
                Messages.get("dialog.getAdminMainOptions.title"),
                JOptionPane.ERROR_MESSAGE
        );
    }

    //----------------------------------------------
    // messages output for empty input 
    //----------------------------------------------
    public static void displayEmptyInputMessage() {
        JOptionPane.showMessageDialog(
                null,
                Messages.get("dialog.displayEmptyErrorMessage.message"),
                Messages.get("dialog.displayErrorMessage.title"),
                JOptionPane.ERROR_MESSAGE
        );
    }

    //----------------------------------------------
    // messages output for input not within range
    //----------------------------------------------
    public static void displayInputNotWithinRange() {
        JOptionPane.showMessageDialog(
                null,
                Messages.get("dialog.displayInputNotWithinRange.message"),
                Messages.get("dialog.displayErrorMessage.title"),
                JOptionPane.ERROR_MESSAGE
        );
    }

    //----------------------------------------------
    // messages output for input not an integer
    //----------------------------------------------
    public static void displayInputNotAnInteger() {
        JOptionPane.showMessageDialog(
                null,
                Messages.get("dialog.displayErrorInputNotAnInteger.message"),
                Messages.get("dialog.displayErrorMessage.title"),
                JOptionPane.ERROR_MESSAGE
        );
    }

    //----------------------------------------------
    // messages output for input not an integer
    //----------------------------------------------
    public static void displayInputNotAnString() {
        JOptionPane.showMessageDialog(
                null,
                Messages.get("dialog.displayErrorInputNotString.message"),
                Messages.get("dialog.displayErrorMessage.title"),
                JOptionPane.ERROR_MESSAGE
        );
    }

    //----------------------------------------------
    // messages output for error 
    //----------------------------------------------
    public static void displayErrorMessage() {
        JOptionPane.showMessageDialog(
                null,
                Messages.get("dialog.displayErrorMessage.message"),
                Messages.get("dialog.displayErrorMessage.title"),
                JOptionPane.ERROR_MESSAGE
        );
    }

    //----------------------------------------------
    // validation for class
    //----------------------------------------------
    public static void displayErrorClassMessage() {
        JOptionPane.showMessageDialog(
                null,
                Messages.get("dialog.validationClassMessage.message"),
                Messages.get("dialog.validationClassMessage.title"),
                JOptionPane.ERROR_MESSAGE
        );
    }

    //----------------------------------------------
    // validation for admin number
    //----------------------------------------------
    public static void displayErrorAdminNumberMessage() {
        JOptionPane.showMessageDialog(
                null,
                Messages.get("dialog.validationAdminMessage.message"),
                Messages.get("dialog.validationAdminMessage.title"),
                JOptionPane.ERROR_MESSAGE
        );
    }

    //----------------------------------------------
    // validation for module code
    //----------------------------------------------
    public static void displayErrorModuleCodeMessage() {
        JOptionPane.showMessageDialog(
                null,
                Messages.get("dialog.validationModuleCodeMessage.message"),
                Messages.get("dialog.validationModuleCodeMessage.title"),
                JOptionPane.ERROR_MESSAGE
        );
    }
}
