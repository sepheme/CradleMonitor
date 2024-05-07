package com.emseph.cradlemonitor;

import static com.emseph.cradlemonitor.AppClass.CHANNEL_FG_ID;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.IBinder;
import android.widget.RemoteViews;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import com.firebase.client.DataSnapshot;
import com.firebase.client.Firebase;
import com.firebase.client.FirebaseError;
import com.firebase.client.ValueEventListener;


public class MainActivityService extends Service {
    @Override
    public void onCreate() {
        super.onCreate();
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null) {
            runningNotif();
        }
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
//        runningNotif();
        super.onDestroy();
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    //    private void runningNotif() {
//        RemoteViews viewCollapse = new RemoteViews(getPackageName(), R.layout.activity_notif_collapsed);
//        RemoteViews viewExpand = new RemoteViews(getPackageName(), R.layout.activity_notif_expanded_1);
//        NotificationCompat.Builder builder =
//                new NotificationCompat.Builder(getApplicationContext(), CHANNEL_FG_ID)
//                        .setSmallIcon(R.drawable.notif_logo)
//                        .setContentTitle("Cradle Monitor Dashboard")
//                        .setCustomContentView(viewCollapse)
//                        .setCustomBigContentView(viewExpand)
//                        .setOngoing(true)
//                        .setAutoCancel(true)
//                        .setPriority(NotificationCompat.PRIORITY_HIGH);
//        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
//        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
//                .putExtra("data", "Some value passed");
//
//        PendingIntent pendingIntent = PendingIntent.getActivity(getApplicationContext(), 0, intent, PendingIntent.FLAG_MUTABLE);
//        builder.setContentIntent(pendingIntent);
////        NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
//
////        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
////            NotificationChannel notificationChannel =
////                    notificationManager.getNotificationChannel(CHANNEL_FG_ID);
////            if (notificationChannel == null) {
////                int importance = NotificationManager.IMPORTANCE_HIGH;
////                notificationChannel = new NotificationChannel(CHANNEL_FG_ID, "Foreground Service", importance);
////                notificationChannel.setLightColor(Color.GREEN);
////                notificationChannel.enableVibration(true);
////                notificationManager.createNotificationChannel(notificationChannel);
////            }
////        }
//        Notification notification = builder.build();
//        startForeground(1, notification);
//    }
//SEPARATOR
    private void runningNotif() {
        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(getApplicationContext(), CHANNEL_FG_ID)
                        .setSmallIcon(R.drawable.notif_logo)
                        .setContentTitle("Cradle Monitor Dashboard")
                        .setSubText("Background Service")
                        .setContentText("Cradle Monitor is running in the background")
                        .setOngoing(true)
                        .setAutoCancel(false)
                        .setGroup("BG_SERVICE_GROUP")
                        .setPriority(NotificationCompat.PRIORITY_HIGH);
        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                .putExtra("data", "Some value passed");

        PendingIntent pendingIntent = PendingIntent.getActivity(getApplicationContext(), 0, intent, PendingIntent.FLAG_MUTABLE);
        builder.setContentIntent(pendingIntent);
        Notification notification = builder.build();
        startForeground(1, notification);
    }


}
