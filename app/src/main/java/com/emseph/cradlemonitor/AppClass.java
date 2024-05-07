package com.emseph.cradlemonitor;

import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.os.Build;

import java.util.ArrayList;
import java.util.List;

public class AppClass extends Application {
    List<NotificationChannel> channels = new ArrayList<>();

    public static final String CHANNEL_FG_ID = "CM_FG";
    public static final String CHANNEL_1_ID = "CM_IO";
    public static final String CG_FG_ID = "CM_G_FG";
    public static final String CG_N_ID = "CM_G_ID";


    @Override
    public void onCreate() {
        super.onCreate();
        createNotificationChannels();
    }

    private void createNotificationChannels() {
        String chanVar = "";
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannelGroup BG_SERVICE_GROUP = new NotificationChannelGroup(
                    CG_FG_ID,
                    "Cradle Monitor Foreground"
            );
            NotificationChannelGroup NOTIFICATION_GROUP = new NotificationChannelGroup(
                    CG_N_ID,
                    "Cradle Monitor Notifications"
            );
            NotificationChannel channelFG = new NotificationChannel(
                    CHANNEL_FG_ID,
                    "Foreground Channel",
                    NotificationManager.IMPORTANCE_HIGH
            );
            NotificationChannel channel1 = new NotificationChannel(
                    CHANNEL_1_ID,
                    "Devices Channel",
                    NotificationManager.IMPORTANCE_HIGH
            );
            NotificationManager manager = getSystemService(NotificationManager.class);
            manager.createNotificationChannelGroup(BG_SERVICE_GROUP);
            manager.createNotificationChannelGroup(NOTIFICATION_GROUP);
            channelFG.setGroup(CG_FG_ID);
            channel1.setGroup(CG_N_ID);
            channel1.setDescription("This channel is for the sensor and other devices");
            channelFG.setDescription("This is the foreground channel");
            channelFG.enableVibration(true);
            channel1.enableVibration(true);
            channels.add(channel1);
            channels.add(channelFG);
            manager.createNotificationChannels(channels);
        }
    }

}
