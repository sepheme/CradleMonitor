package com.emseph.cradlemonitor;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;

public class Notification extends AppCompatActivity {

//    private void makeNotifMotion(){
//        String channelID = "CHANNEL_ID_NOTIFICATION";
//        NotificationCompat.Builder builder =
//                new NotificationCompat.Builder(getApplicationContext(),channelID);
//        builder.setSmallIcon(R.drawable.notif_logo)
//                .setContentTitle("")
//                .setContentText("Movement has been detected in the crib!")
//                .setAutoCancel(true)
//                .setPriority(NotificationCompat.PRIORITY_DEFAULT);
//        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
//        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
//                .putExtra("data","Some value passed");
//
//        PendingIntent pendingIntent = PendingIntent.getActivity(getApplicationContext(),0,intent,PendingIntent.FLAG_MUTABLE);
//        builder.setContentIntent(pendingIntent);
//        NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
//
//        if(android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O){
//            NotificationChannel notificationChannel =
//                    notificationManager.getNotificationChannel(channelID);
//            if(notificationChannel == null){
//                int importance = NotificationManager.IMPORTANCE_HIGH;
//                notificationChannel = new NotificationChannel(channelID,"Some description", importance);
//                notificationChannel.setLightColor(Color.GREEN);
//                notificationChannel.enableVibration(true);
//                notificationManager.createNotificationChannel(notificationChannel);
//            }
//        }
//        notificationManager.notify(3,builder.build());
//    }

    //private void makeNotifMotion() {
//        int notifCounter = 0;
//    String channelID = "CHANNEL_ID_NOTIFICATION";
//    NotificationCompat.Builder builder =
//            new NotificationCompat.Builder(getApplicationContext(), channelID);
//    builder.setSmallIcon(R.drawable.notif_logo)
//            .setContentTitle("")
//            .setContentText("Movement has been detected in the crib!")
//            .setAutoCancel(true)
//            .setPriority(NotificationCompat.PRIORITY_DEFAULT);
//
//    // Add a timestamp to the notification
//    builder.setWhen(System.currentTimeMillis());
//
//    Intent intent = new Intent(getApplicationContext(), MainActivity.class);
//    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
//            .putExtra("data", "Some value passed");
//
//    PendingIntent pendingIntent = PendingIntent.getActivity(getApplicationContext(), 0, intent, PendingIntent.FLAG_MUTABLE);
//    builder.setContentIntent(pendingIntent);
//    NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
//
//    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
//        NotificationChannel notificationChannel =
//                notificationManager.getNotificationChannel(channelID);
//        if (notificationChannel == null) {
//            int importance = NotificationManager.IMPORTANCE_HIGH;
//            notificationChannel = new NotificationChannel(channelID, "Some description", importance);
//            notificationChannel.setLightColor(Color.GREEN);
//            notificationChannel.enableVibration(true);
//            notificationManager.createNotificationChannel(notificationChannel);
//        }
//    }
//    int notifID = notifCounter++;
//    notificationManager.notify(notifID, builder.build());
//}

}