// InputValidator.java
package utils;

// this java class is for validating any user input across the system
public class InputValidator {

    // checks the date format
    public static boolean isValidDate(String date) {
        return date.matches("\\d{4}-\\d{2}-\\d{2}");  // must be  YYYY-MM-DD
    }

    // checking time format - HH:mm
    public static boolean isValidTime(String time) {
        return time.matches("\\d{2}:\\d{2}");
    }

    // checks that the number entered is a positive number
    public static boolean isPositiveNumber(int number) {
        return number > 0;
    }

    // checks that the field is not empty
    public static boolean isNotEmpty(String text) {
        return text != null && !text.trim().isEmpty();
    }
}