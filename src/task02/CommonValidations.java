/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package task02;

import java.util.regex.Pattern;

/**
 *
 * @author jesslyn teo - p2323064 & nyan lin htun p2329594
 */
public class CommonValidations {

    //--------------------------------------------------------------------------------------------
    // universal
    //--------------------------------------------------------------------------------------------
    // using object input allows it to take in any sort of data type
    public static boolean staticValidateInputIsEmpty(Object input) {
        if (input == null) {
            return true;
        }
        if (input instanceof String && ((String) input).trim().isEmpty()) {
            return true;
        }
        return false;
    }

    public static boolean validateInputIsString(Object input) {
        if (input instanceof String) {
            return true;
        }
        return false;
    }

    public static boolean validateInputIsInteger(Object input) {
        try {
            Integer.parseInt((String) input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    //--------------------------------------------------------------------------------------------
    // validate user input for module credit units 
    //--------------------------------------------------------------------------------------------
    public static boolean validateModuleCreditUnitInRange(int intInput) {
        return intInput >= 1 && intInput <= 7;
    }

    //--------------------------------------------------------------------------------------------
    // validate user input for grade
    //--------------------------------------------------------------------------------------------
    public static boolean validateMarksInput(int marks) {
        return marks >= 0 && marks <= 100;
    }

    public static boolean validateGradeInput(String input) {
        return input.equals("A") || input.equals("B") || input.equals("C") || input.equals("D") || input.equals("F");
    }

    //--------------------------------------------------------------------------------------------
    // validate user input for class
    //--------------------------------------------------------------------------------------------    
    public static boolean validateClassFormat(String str) {
        String regex = "^[A-Za-z0-9]{3,4}/[A-Za-z0-9]{2}/[A-Za-z0-9]{2}/[A-Za-z0-9]{2}$";
        return Pattern.matches(regex, str);
    }

    //--------------------------------------------------------------------------------------------
    // formatting user input for class before inserting it in 
    //--------------------------------------------------------------------------------------------
    public static String formatClass(String studentClass) {
        if (validateClassFormat(studentClass)) {

            // normalise the input (remove slashes and convert to uppercase)
            String normalizedInput = studentClass.replace("/", "").toUpperCase();
            System.out.println(normalizedInput);

            // ensures all classes having the same format (considering this is only for dit)
            if (normalizedInput.length() == 9) {
                String formattedClass = normalizedInput.substring(0, 3) + "/"
                        + normalizedInput.substring(3, 5) + "/"
                        + normalizedInput.substring(5, 7) + "/"
                        + normalizedInput.substring(7);
                System.out.println(formattedClass);
                return formattedClass;
            }
        }
        return null; // returns null if the format is incorrect or the class is not valid
    }

    //--------------------------------------------------------------------------------------------
    // validate admin number  
    //--------------------------------------------------------------------------------------------
    public static boolean validateAdminNumber(String adminNumber) {
        if (staticValidateInputIsEmpty(adminNumber)) {
            return false;
        }
        // converts the entire string to uppercase
        adminNumber = adminNumber.toUpperCase();

        // eg P2323064 
        String regex = "^P\\d{7}$";
        return adminNumber.matches(regex);
    }

    //--------------------------------------------------------------------------------------------
    // validate module code  
    //--------------------------------------------------------------------------------------------
    public static boolean validateModuleCode(String moduleCode) {
        if (staticValidateInputIsEmpty(moduleCode)) {
            return false;
        }
        // converting moduleCode to uppercase to standardize for matching
        moduleCode = moduleCode.toUpperCase();

        // eg ST0509 
        String regex = "^[A-Z]{2}\\d{4}$";
        return moduleCode.matches(regex);
    }

    //--------------------------------------------------------------------------------------------
    // formatting user input for class before inserting it in 
    //--------------------------------------------------------------------------------------------
    public static String formatAdminNumber(String adminNumber) {
        adminNumber = adminNumber.toUpperCase();
        if (validateAdminNumber(adminNumber)) {
            return adminNumber;
        }
        return null;
    }

    //--------------------------------------------------------------------------------------------
    // formatting user input for module code before inserting it in 
    //--------------------------------------------------------------------------------------------
    public static String formatModuleCode(String moduleCode) {
        if (validateModuleCode(moduleCode)) {
            return moduleCode.toUpperCase();
        }
        return null;
    }

    //--------------------------------------------------------------------------------------------
    // formatting user input for module name before inserting it in 
    //--------------------------------------------------------------------------------------------
    public static String formatModuleName(String moduleName) {
        moduleName = moduleName.toUpperCase();
        System.out.println("format main method called"); // debugging statement
        if (!staticValidateInputIsEmpty(moduleName)) {
            System.out.println("format module name called"); // debugging statement
            return moduleName;
        }
        return null;
    }
}
