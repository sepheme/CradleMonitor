package com.emseph.cradlemonitor;

import static com.emseph.cradlemonitor.ListenerBtnClick.*;
import static com.emseph.cradlemonitor.BtnEventListener.*;

import static com.emseph.cradlemonitor.AppClass.CHANNEL_1_ID;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.app.ActivityManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import com.firebase.client.DataSnapshot;
import com.firebase.client.Firebase;
import com.firebase.client.FirebaseError;
import com.firebase.client.ValueEventListener;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity extends AppCompatActivity {
    private ImageButton btnFan, btnNet, btnCradle;
    public static ImageButton btnMPlay, btnMPrev, btnMNext, btnMLoop, btnMRefresh;

    private Firebase motionValue, soundValue, tempValue, motorValue, netValue, fanValue, musicStatusValue, musicCycle;
    private DatabaseReference databaseReference;
    private TextView motionRes, soundRes, tempRes, txtMusic;
    private String musicStatusListener;
    private int bufferMotor, bufferFan, bufferNet;

    NotificationManager notificationManager;
    int notificationIdCounterMotion = 100; // Initialize a counter for unique notification IDs
    int notificationIdCounterSound = 200;
    int notificationIdCounterTemperature = 300;
    boolean notifMotionSent = false, notifSoundSent = false, notifTempSent = false;
    public static int mp3Stat = 0, mp3Cycle = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        //Checks for notification permissions
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(MainActivity.this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(MainActivity.this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, 101);
            }
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        GeneralFunctions generalFunctions = new GeneralFunctions();

        notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

//        Firebase Components
        Firebase.setAndroidContext(this);
        databaseReference = FirebaseDatabase.getInstance().getReference();
//        OUTPUT VALUES
        fanValue = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/motor/fan");
        motorValue = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/motor/crib");
        netValue = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/motor/net");
//        SENSOR VALUES
        motionValue = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/values/motion");
        soundValue = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/values/sound");
        tempValue = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/values/temp");
//        MP3 VALUES
        musicStatusValue = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/music/buffer/status");
        musicCycle = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/music/buffer/singleCycle");
//        View Components
        motionRes = findViewById(R.id.menuMotionValue);
        soundRes = findViewById(R.id.menuSoundValue);
        tempRes = findViewById(R.id.menuTempVal);
        txtMusic = findViewById(R.id.txtMusic);
        btnCradle = findViewById(R.id.btnCradle);
        btnFan = findViewById(R.id.btnFan);
        btnNet = findViewById(R.id.btnNet);
        btnMPlay = findViewById(R.id.btnPlay);
        btnMNext = findViewById(R.id.btnNext);
        btnMPrev = findViewById(R.id.btnPrevious);
        btnMLoop = findViewById(R.id.btnLoopPlay);
        btnMRefresh = findViewById(R.id.btnRefresh);

//        Event Listeners

        motionValue.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.getValue(String.class); // Use explicit data type conversion

                if (!value.isEmpty() && !"0".equals(value)) { // Invert the condition to check for non-empty and not equal to "0"
                    motionRes.setText("DETECTED");
                    motionRes.setTextColor(Color.RED);
//                    summaryNotification();
//                    makeNotifMotion();
                } else if ("0".equals(value)) {
                    motionRes.setText("CLEAR");
                    motionRes.setTextColor(Color.rgb(0, 235, 0));
                }
            }


            @Override
            public void onCancelled(FirebaseError firebaseError) {

            }
        });
        soundValue.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.getValue().toString();
                if (!value.equals("0") && !value.isEmpty()) {
                    soundRes.setText("DETECTED");
                    soundRes.setTextColor(Color.RED);
                    summaryNotification();
//                    makeNotifSound();
                } else if ("0".equals(value)) {
                    soundRes.setText("CLEAR");
                    soundRes.setTextColor(Color.GREEN);
                }
            }

            @Override
            public void onCancelled(FirebaseError firebaseError) {

            }
        });
        ListenerTemp listenerTemp = new ListenerTemp(tempRes);
        tempValue.addValueEventListener(listenerTemp);
//        tempValue.addValueEventListener(new ValueEventListener() {
//            @Override
//            public void onDataChange(DataSnapshot dataSnapshot) {
//                if (dataSnapshot.exists()) {
//                    String valString = dataSnapshot.getValue().toString();
//                    double value = (double) Double.parseDouble(valString);
////                    double value = (double) dataSnapshot.getValue();
//                    System.out.println("TEMP VALUE: " + value);
//                    double valueF = generalFunctions.tempConvertF(value);
//                    double valueK = generalFunctions.tempConvertK(value);
//                    tempRes.setText(String.format("%.2f°C | %.2f°F | %.2fK", value, valueF, valueK));
//                    int textColor;
//                    if (value >= 38) {
//                        textColor = Color.RED;
////                        summaryNotification();
////                        makeNotifTemp("too hot.");
//                    } else if (value >= 23) {
//                        textColor = Color.rgb(255, 165, 0);
//                    } else if (value >= 20) {
//                        textColor = Color.GREEN;
//                    } else {
//                        // Handle cases where valueInt is less than 20 (customize as needed)
//                        textColor = Color.BLUE;
//                    }
//                    tempRes.setTextColor(textColor);
//                }
//            }
//
//            @Override
//            public void onCancelled(FirebaseError firebaseError) {
//
//            }
//        });

        /*
        Button Event Listeners
        Uses static subclasses in the BtnEventListener Class
        */
        FanListener fanListener = new FanListener(this, btnFan);
        MotorListener motorListener = new MotorListener(this, btnCradle);
        MusicCycleListener musicCycleListener = new MusicCycleListener(this, btnMLoop);
        MusicStatusListener musicStatusListener = new MusicStatusListener(btnMPlay, txtMusic);
        NetListener netListener = new NetListener(btnNet, this);

        fanValue.addValueEventListener(fanListener);
        motorValue.addValueEventListener(motorListener);
        musicCycle.addValueEventListener(musicCycleListener);
        musicStatusValue.addValueEventListener(musicStatusListener);
        netValue.addValueEventListener(netListener);

        /*
        Button Action Listeners
        Uses static subclasses in ListenerBtnClick Class
        */
        ClickFan clickFan = new ClickFan(fanValue, databaseReference);
        ClickMotor clickMotor = new ClickMotor(motorValue, databaseReference);
        ClickNet clickNet = new ClickNet(netValue, databaseReference);


        ClickLoop clickLoop = new ClickLoop(databaseReference, musicCycle);
        ClickNext clickNext = new ClickNext(databaseReference);
        ClickPlay clickPlay = new ClickPlay(databaseReference, musicStatusValue);
        ClickPrev clickPrev = new ClickPrev(databaseReference);
        ClickReset clickReset = new ClickReset(databaseReference, generalFunctions);

        btnCradle.setOnClickListener(clickMotor);
        btnFan.setOnClickListener(clickFan);
        btnNet.setOnClickListener(clickNet);

        btnMLoop.setOnClickListener(clickLoop);
        btnMPlay.setOnClickListener(clickPlay);
        btnMNext.setOnClickListener(clickNext);
        btnMPrev.setOnClickListener(clickPrev);
        btnMRefresh.setOnClickListener(clickReset);
    }


    @Override
    public void onBackPressed() {
        Intent serviceIntent = new Intent(getApplicationContext(), MainActivityService.class);
        startService(serviceIntent);
        super.onBackPressed();
    }

    @Override
    protected void onStop() {
        startServiceIfNeeded();
        super.onStop();
    }

    @Override
    protected void onDestroy() {
        startServiceIfNeeded();
        super.onDestroy();
    }

    private void startServiceIfNeeded() {
        // Check if the service is already running to avoid starting it multiple times
        if (!isServiceRunning(MainActivityService.class)) {
            Intent serviceIntent = new Intent(getApplicationContext(), MainActivityService.class);
            startService(serviceIntent);
        }
    }

    private boolean isServiceRunning(Class<?> serviceClass) {
        ActivityManager manager = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
        for (ActivityManager.RunningServiceInfo service : manager.getRunningServices(Integer.MAX_VALUE)) {
            if (serviceClass.getName().equals(service.service.getClassName())) {
                return true;
            }
        }
        return false;
    }

    private void summaryNotification() {
        Notification notification = new NotificationCompat.Builder(getApplicationContext(), CHANNEL_1_ID).setSmallIcon(R.drawable.notif_logo).setGroup("NOTIFICATION GROUP").setGroupSummary(true).setStyle(new NotificationCompat.InboxStyle()).setPriority(NotificationCompat.PRIORITY_DEFAULT).build();
//        NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        notificationManager.notify(20, notification);
    }

    void makeNotifSound() {
        summaryNotification();
        Notification notification = new NotificationCompat.Builder(getApplicationContext(), CHANNEL_1_ID).setSmallIcon(R.drawable.notif_logo).setContentTitle("Sound Sensor").setContentText("Sound has been detected in the crib!").setAutoCancel(true).setGroup("NOTIFICATION GROUP").setPriority(NotificationCompat.PRIORITY_DEFAULT).build();
        int notificationId = notificationIdCounterSound++;
        notificationManager.notify(notificationId, notification);
    }

    void makeNotifMotion() {
//        if (!notifMotionSent) {
        Notification notification = new NotificationCompat.Builder(getApplicationContext(), CHANNEL_1_ID).setSmallIcon(R.drawable.notif_logo).setContentTitle("[ALERT]Motion").setContentText("Movement has been detected in the crib!").setAutoCancel(true).setGroup("NOTIFICATION GROUP").setPriority(NotificationCompat.PRIORITY_DEFAULT).build();
        int notificationId = notificationIdCounterMotion++;
        notificationManager.notify(notificationId, notification);
        summaryNotification();
//            notifMotionSent = true;
//            new Handler().postDelayed(new Runnable() {
//                @Override
//                public void run() {
//                    notifMotionSent = false;
//                }
//            }, 10000);
//        }
    }

    void makeNotifTemp(String s) {
        if (!notifMotionSent) {
            String channelID = "CRADLEMON_NOTIFICATIONS";
            NotificationCompat.Builder builder = new NotificationCompat.Builder(getApplicationContext(), channelID);
            builder.setSmallIcon(R.drawable.notif_logo).setContentTitle("[Alert]Temp").setContentText("The temperature is " + s).setAutoCancel(true).setPriority(NotificationCompat.PRIORITY_DEFAULT);
//            Intent intent = new Intent(getApplicationContext(), MainActivity.class);
//            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
//                    .putExtra("dataMotion", "Motion value");
//
//            PendingIntent pendingIntent = PendingIntent.getActivity(getApplicationContext(), 0, intent, PendingIntent.FLAG_MUTABLE);
//            builder.setContentIntent(pendingIntent);


            // Use a unique notification ID for each notification
            int notificationId = notificationIdCounterMotion++;
            notificationManager.notify(notificationId, builder.build());
//            notifMotionSent = true;
//            new Handler().postDelayed(new Runnable() {
//                @Override
//                public void run() {
//                    notifMotionSent = false;
//                }
//            }, 5000);
        }
    }

}