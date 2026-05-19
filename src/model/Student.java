// Student.java
package model;

// this is for the student
// we use inheritance to get the users role mainly

public class Student extends User {

    // constructor
    public Student(String userId, String name) {
        super(userId, name);
    }

    // this returns the users role (Student)
    @Override
    public String getRole() {
        return "Student";
    }
}
