// WaitListPromotionThread.java
package service;

import model.Event;


// this java class handles when a student cancels their reg
public class WaitListPromotionThread extends Thread {

    private Event event;

    // the constructor
    public WaitListPromotionThread(Event event) {
        this.event = event;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(500);

            // this promotes the first student in the waitlist
            if (!event.getWaitlist().isEmpty()) {
                String promotedStudent = event.getWaitlist().poll();
                event.getRegisteredStudents().add(promotedStudent);
                System.out.println("\nRegistration cancelled. Student " +
                        promotedStudent +
                        " has been promoted from the waitlist to: " +
                        event.getEventName());
            }

        } catch (InterruptedException e) {
            System.out.println("Promotion interrupted.");
        }
    }
}
