//package com.emseph.cradlemonitor;
//
//import static com.emseph.cradlemonitor.AppClass.CHANNEL_1_ID;
//
//import android.app.Notification;
//import android.app.NotificationManager;
//import android.content.Context;
//
//import androidx.core.app.NotificationCompat;
//
//public class Notifs {
//    public static class summaryNotification {
//        private Context context;
//        NotificationManager notificationManager = new (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);;
//
//        public summaryNotification(Context context, NotificationManager notificationManager){
//            this.context = context;
//            this.notificationManager = notificationManager;
//        }
//        Notification notification = new NotificationCompat.Builder(context.getApplicationContext(), CHANNEL_1_ID).setSmallIcon(R.drawable.notif_logo).setGroup("NOTIFICATION GROUP").setGroupSummary(true).setStyle(new NotificationCompat.InboxStyle()).setPriority(NotificationCompat.PRIORITY_DEFAULT).build();
////        NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
//        context.notificationManager.notify(20, notification);
//    }
//}
