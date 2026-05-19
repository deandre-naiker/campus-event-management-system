// Event.java
package model;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

// this stores all the event details such as the registered students and the waitlisted students

public class Event {

    // the event details
    private int eventId;
    private String eventName;
    private String eventDate;
    private String eventTime;
    private String location;
    private int maxParticipants;

    // an array list of the registered student IDs
    private ArrayList<String> registeredStudents;

    // waitlist of students using a queue
    private Queue<String> waitlist;

    // constructor for a new event
    public Event(int eventId, String eventName, String eventDate,
                 String eventTime, String location, int maxParticipants) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.eventDate = eventDate;
        this.eventTime = eventTime;
        this.location = location;
        this.maxParticipants = maxParticipants;
        this.registeredStudents = new ArrayList<>();
        this.waitlist = new LinkedList<>();
    }

    // get methods
    public int getEventId() { return eventId; }
    public String getEventName() { return eventName; }
    public String getEventDate() { return eventDate; }
    public String getEventTime() { return eventTime; }
    public String getLocation() { return location; }
    public int getMaxParticipants() { return maxParticipants; }
    public ArrayList<String> getRegisteredStudents() { return registeredStudents; }
    public Queue<String> getWaitlist() { return waitlist; }

    // set methods
    public void setEventName(String eventName) { this.eventName = eventName; }
    public void setEventTime(String eventTime) { this.eventTime = eventTime; }
    public void setLocation(String location) { this.location = location; }

    // help methods
    public boolean hasSpace() {
        return registeredStudents.size() < maxParticipants;
    }

    // true if the student is already registered
    public boolean isRegistered(String studentId) {
        return registeredStudents.contains(studentId);
    }

    //true if the student is on the waitlist
    public boolean isOnWaitlist(String studentId) {
        return waitlist.contains(studentId);
    }

    // we then display the event details in a tidy manner
    @Override
    public String toString() {
        return "ID:" + eventId + " | Name:" + eventName +
                " | Date:" + eventDate + " | Time:" + eventTime +
                " | Location:" + location +
                " | Registered:" + registeredStudents.size() +
                " | Waitlist:" + waitlist.size();
    }
}