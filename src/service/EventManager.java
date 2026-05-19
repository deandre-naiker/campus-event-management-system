// EventManager.java
package service;
import utils.InputValidator;
import model.Event;
import model.Student;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

//this class file handles all the systems logic
public class EventManager {

    // this array stores all the events
    private ArrayList<Event> events;

    // constructor
    public EventManager() {
        this.events = new ArrayList<>();
    }


// the staff features such as creating and viewing events
    // creating a new event
    public void createEvent(Scanner scanner) {
        System.out.println("\n--- Create New Event ---");

        // getting the events ID
        int eventId = -1;
        while (true) {
            System.out.print("Event ID: ");
            try {
                String input = scanner.nextLine().trim();
                if (InputValidator.isNotEmpty(input)) {  // using the validator method
                    eventId = Integer.parseInt(input);
                    if (findEventById(eventId) != null) {
                        System.out.println("ID already exists! Try another.");
                    } else if (InputValidator.isPositiveNumber(eventId)) {  // using the validator method
                        break;
                    } else {
                        System.out.println("Event ID must be a positive number!");
                    }
                } else {
                    System.out.println("Event ID cannot be empty!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid! Please enter a number.");
            }
        }

        // getting the events name
        String name = "";
        while (true) {
            System.out.print("Event Name: ");
            name = scanner.nextLine().trim();
            if (InputValidator.isNotEmpty(name)) {  // validating the user doesn't leave it blank
                break;
            }
            System.out.println("Name cannot be empty!");
        }

        // getting the event date
        String date = "";
        while (true) {
            System.out.print("Event Date (yyyy-mm-dd): ");
            date = scanner.nextLine().trim();
            if (InputValidator.isValidDate(date)) {  // Using validator
                break;
            }
            System.out.println("Invalid date format! Use yyyy-mm-dd");
        }

        // getting the events time in the fixed format
        String time = "";
        while (true) {
            System.out.print("Event Time (HH:mm): ");
            time = scanner.nextLine().trim();
            if (InputValidator.isValidTime(time)) {  // ensuring the format of the time is correct
                break;
            }
            System.out.println("Invalid time format! Use HH:mm");
        }

        // getting the location for the event
        String location = "";
        while (true) {
            System.out.print("Location: ");
            location = scanner.nextLine().trim();
            if (InputValidator.isNotEmpty(location)) {  // ensuring the space isn't left blank
                break;
            }
            System.out.println("Location cannot be empty!");
        }

        // getting the max number of participants
        int maxParticipants = -1;
        while (true) {
            System.out.print("Maximum Participants: ");
            try {
                maxParticipants = Integer.parseInt(scanner.nextLine().trim());
                if (InputValidator.isPositiveNumber(maxParticipants)) {  // validating that it is a positive number
                    break;
                }
                System.out.println("Must be greater than 0!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid! Please enter a number.");
            }
        }


        // creating and then storing the event
        Event newEvent = new Event(eventId, name, date,
                time, location, maxParticipants);
        events.add(newEvent);
        System.out.println("Event created successfully!");
        saveData();
    }

    //updating any existing event
    public void updateEvent(Scanner scanner) {

        System.out.println("\n--- Update Event ---");
        // first we show all events without the sorting prompt
        if (events.isEmpty()) {
            System.out.println("No events available.");
            return;
        }
        // we display all events
        System.out.println("\n-- All Events --");
        for (Event event : events) {
            System.out.println(event);
        }

        System.out.print("\nEnter Event ID to update: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Event event = findEventById(id);

            if (event == null) {
                System.out.println("Event not found!");
                return;
            }

            System.out.println("\nUpdating Event: " + event.getEventName());

            // updating the event name is optional
            System.out.print("New Name (Leave blank to skip): ");
            String newName = scanner.nextLine().trim();
            if (!newName.isEmpty()) {
                event.setEventName(newName);
            }

            // updating the event time is optional (just leave it blank)
            System.out.print("New Time (HH:mm, leave blank to skip): ");
            String newTime = scanner.nextLine().trim();
            if (!newTime.isEmpty()) {
                if (InputValidator.isValidTime(newTime)) {
                    event.setEventTime(newTime);
                } else {
                    System.out.println("Invalid time format! Time not updated.");
                }
            }

            // updating the events location also is optional if there are no changes
            System.out.print("New Location (Leave blank to skip): ");
            String newLocation = scanner.nextLine().trim();
            if (!newLocation.isEmpty()) {
                event.setLocation(newLocation);
            }

            System.out.println("Event updated successfully!");
            saveData();

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID entered.");
        }
    }

    // cancelling an event
    public void cancelEvent(Scanner scanner) {

        System.out.println("\n--- Cancel Event ---");
        if (events.isEmpty()) {
            System.out.println("No events available.");
            return;
        }

        System.out.println("\n-- All Events --");
        for (Event event : events) {
            System.out.println(event);
        }

        System.out.print("\nEnter Event ID to cancel: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Event event = findEventById(id);

            if (event == null) {
                System.out.println("Event not found!");
                return;
            }

            events.remove(event);
            System.out.println("Event cancelled successfully!");
            saveData();

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID entered.");
        }
    }

    // viewing all events created
    public void viewAllEvents(Scanner scanner) {
        System.out.println("\n-- View Events --");
        if (events.isEmpty()) {
            System.out.println("No events available.");
            return;
        }
        // sorting the said events according to what option the user picks
        System.out.println("Sort by: 1. Name  2. Date  3. None");
        System.out.print("Enter choice: ");

        String choice = scanner.nextLine().trim();
        ArrayList<Event> sortedEvents = new ArrayList<>(events);

        switch (choice) {
            case "1":
                sortedEvents.sort(Comparator.comparing(Event::getEventName));
                break;
            case "2":
                sortedEvents.sort(Comparator.comparing(Event::getEventDate));
                break;
            case "3":
                // no sorting required
                break;
            default:
                System.out.println("Invalid choice, showing unsorted events.");
        }

        // displaying the events in a single line
        for (Event event : sortedEvents) {
            System.out.println(event);
        }
    }

// the student features like viewing and reg for events

    // registering a student for a specific event happening
    public void registerStudent(Scanner scanner, Student student) {
        System.out.println("\n--- Register for Event ---");

        System.out.print("Enter Event ID to register: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Event event = findEventById(id);

            if (event == null) {
                System.out.println("Event not found.");
                return;
            }

            String studentId = student.getUserId();

            // checking for any duplicate registrations
            if (event.isRegistered(studentId)) {
                System.out.println("You are already registered for this event!");
                return;
            }
            if (event.isOnWaitlist(studentId)) {
                System.out.println("You are already on the waitlist for this event!");
                return;
            }

            // registered or waitlisted handling
            if (event.hasSpace()) {
                event.getRegisteredStudents().add(studentId);
                System.out.println("Successfully registered for: " +
                        event.getEventName());
            } else {
                event.getWaitlist().add(studentId);
                System.out.println("Event is full. Added to waitlist for: " +
                        event.getEventName());
            }
            saveData();

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID entered.");
        }
    }

    // cancelling a students registration for an event
    public void cancelRegistration(Scanner scanner, Student student) {
        System.out.println("\n--- Cancel Registration ---");

        System.out.print("Enter Event ID to cancel registration: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Event event = findEventById(id);

            if (event == null) {
                System.out.println("Event not found!");
                return;
            }

            String studentId = student.getUserId();

            if (event.isRegistered(studentId)) {
                event.getRegisteredStudents().remove(studentId);
                System.out.println("Registration cancelled successfully!");

                // promoting the waitlist student in the background thread
                if (!event.getWaitlist().isEmpty()) {
                    WaitListPromotionThread thread =
                            new WaitListPromotionThread(event);
                    thread.start();
                }

            } else if (event.isOnWaitlist(studentId)) {
                event.getWaitlist().remove(studentId);
                System.out.println("Removed from waitlist successfully.");
            } else {
                System.out.println("You are not registered for this event.");
            }
            saveData();

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID entered.");
        }
    }


    // searching for an event using the name or date
    public void searchEvents(Scanner scanner) {
        System.out.println("\n--- Search Events ---");
        System.out.print("Enter Event Name or Date (YYYY-MM-DD): ");
        String searchTerm = scanner.nextLine().trim();

        boolean found = false;

        for (Event event : events) {
            // extracting the date or event name
            if (event.getEventDate().equals(searchTerm) ||
                    event.getEventName().equalsIgnoreCase(searchTerm)) {
                System.out.println(event);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No events match your search.");
        }
    }


// helper methods
    // finding an event by the ID
    private Event findEventById(int id) {
        for (Event event : events) {
            if (event.getEventId() == id) {
                return event;
            }
        }
        return null;
    }

    // loading the data from the file
    public void loadData() {
        events = FileHandler.loadEvents();
    }

    // and saving the data to the file
    public void saveData() {
        FileHandler.saveEvents(events);
    }
}
