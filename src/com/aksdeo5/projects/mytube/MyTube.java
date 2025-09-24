package com.aksdeo5.projects.mytube;

public class MyTube {

    public static void launch() {
        var video = new Video();
        video.setFileName("birthday.mp4");
        video.setTitle("Jennifer's birthday");
        video.setUser(new User("john@domain.com"));

        VideoEncoder encoder = new XVideoEncoder();
        VideoDatabase database = new YSqlVideoDatabase();
        NotificationService notificationService = new ZEmailService();
        var processor = new VideoProcessor(encoder, database, notificationService);
        processor.process(video);
    }

}
