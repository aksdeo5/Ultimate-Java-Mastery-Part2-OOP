package com.aksdeo5.projects.mytube;

public class ZEmailService implements NotificationService {
    @Override
    public void notifyUser(User user) {
        sendEmail(user);
    }

    private void sendEmail(User user) {
        System.out.println("Notifying " + user.getEmail() + "...");
        System.out.println("Done!\n");
    }
}
