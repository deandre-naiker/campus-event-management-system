// FileHandler.java
package service;

import model.Event;
import java.io.*;
import java.util.ArrayList;

// this jave class handles the saving and loading from all files and keeps the data even if the program is stopped
public class FileHandler {

    // the filepath where all events are saved
    private static final String FILE_PATH = "data/events.txt";

    // saving any events to the filepath
    public static void saveEvents(ArrayList<Event> events) {
        // creating a data folder if it doesn't exist already
        new File("data").mkdirs();

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_PATH))) {

            for (Event event : events) {
                // saving the event details on one line separated by | so it neat and readable
                writer.write(event.getEventId() + "|" +
                        event.getEventName() + "|" +
                        event.getEventDate() + "|" +
                        event.getEventTime() + "|" +
                        event.getLocation() + "|" +
                        event.getMaxParticipants() + "|" +
                        String.join(",",
                                event.getRegisteredStudents()) + "|" +
                        String.join(",",
                                event.getWaitlist()));
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // loading all the events from the filepath
    public static ArrayList<Event> loadEvents() {
        ArrayList<Event> events = new ArrayList<>();
        File file = new File(FILE_PATH);

        // if there is no file that exists we will just return the empty list
        if (!file.exists()) {
            return events;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_PATH))) {

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split("\\|", -1);

                if (parts.length < 8) continue;

                int eventId = Integer.parseInt(parts[0]);
                String name = parts[1];
                String date = parts[2];
                String time = parts[3];
                String location = parts[4];
                int maxParticipants = Integer.parseInt(parts[5]);

                Event event = new Event(eventId, name, date,
                        time, location, maxParticipants);

                // loading the registered students
                if (!parts[6].isEmpty()) {
                    for (String studentId : parts[6].split(",")) {
                        event.getRegisteredStudents().add(studentId);
                    }
                }

                // loading the waitlist of students
                if (!parts[7].isEmpty()) {
                    for (String studentId : parts[7].split(",")) {
                        event.getWaitlist().add(studentId);
                    }
                }

                events.add(event);
            }

        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }

        return events;
    }
}