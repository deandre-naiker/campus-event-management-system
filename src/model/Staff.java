// Staff.java
package model;

// this is for the staff
// we use inheritance to get the users role mainly
public class Staff extends User {

    // constructor
    public Staff(String userId, String name) {
        super(userId, name);
    }

    // this returns the users role
    @Override
    public String getRole() {
        return "Staff";
    }
}
