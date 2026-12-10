package org.example;

import lombok.*;
import util.Util;

@Getter
@EqualsAndHashCode
@ToString
public class Department {
    private String departmentId;
    private String departmentName;
    private static int nextId = 1;

    /**
     * checks if a department name is valid or not (should only contain letters or space, and is not empty)
     * @param departmentName the given department name
     * @return if the department name is valid or not (true/false)
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.isEmpty()) {
            return false;
        } else {
            for (int i = 0 ; i < departmentName.length() ; i++) {
                char ch = departmentName.charAt(i);
                if (!Character.isLetter(ch) && ch != ' ') {
                    return false;
                }
            }
            return true;
        }
    }

    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d", nextId++);
            this.departmentName = Util.toTitleCase(departmentName);
        } else {
            this.departmentId = null;
            this.departmentName = null;
        }
    }

    /**
     * sets the department name of a Department object only if the department name inputted is valid
     * @param departmentName the inputted department name
     */
    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }
}
