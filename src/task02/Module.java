/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package task02;

import java.io.Serializable;

/**
 *
 * @author jesslyn teo - p2323064 
 */
public class Module implements Serializable {

    // ----------------------------------------------
    // declaring attributes
    // ----------------------------------------------
    private String moduleCode;
    private String moduleName;
    private int creditUnits;
    private double marks;

    // ----------------------------------------------
    // non-explicit constructor
    // ----------------------------------------------
    public Module() {
        this.moduleCode = "";
        this.moduleName = "";
        this.creditUnits = 0;
        this.marks = 0;
    }

    // ----------------------------------------------
    // explicit constructor
    // ----------------------------------------------
    public Module(String moduleCode, String moduleName, int creditUnits, double marks) {
        this.moduleCode = moduleCode;
        this.moduleName = moduleName;
        this.creditUnits = creditUnits;
        this.marks = marks;
    }

    //----------------------------------------------
    // accessor methods
    //----------------------------------------------
    public String getModuleCode() {
        return moduleCode;
    }

    public String getModuleName() {
        return moduleName;
    }

    public int getCreditUnits() {
        return creditUnits;
    }

    public double getMarks() {
        return marks;
    }

    public void setModuleCode(String moduleCode) {
        this.moduleCode = moduleCode;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }

    public void setCreditUnits(int creditUnits) {
        this.creditUnits = creditUnits;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Module{"
                + "moduleCode='" + moduleCode + '\''
                + ", moduleName='" + moduleName + '\''
                + ", creditUnits=" + creditUnits
                + ", marks=" + marks
                + '}';
    }
}
