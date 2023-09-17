package com.emseph.cradlemonitor;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import com.firebase.client.DataSnapshot;
import com.firebase.client.Firebase;
import com.firebase.client.FirebaseError;
import com.firebase.client.ValueEventListener;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity extends AppCompatActivity {
    private ImageButton
            btnFan, btnNet, btnCradle, btnToy,
            btnMPlay, btnMPrev, btnMNext, btnMLoop;
    private Button
            btnLog;
    private Firebase
            motionValue, soundValue, tempValue,
            netValue, motorValue, fanValue,toyValue,
            musicMaster, musicStatusValue, musicVolumeValue;
    private DatabaseReference
            databaseReference;
    private TextView
            motionRes, soundRes, tempRes,
            musicStatusBufferTxt, musicVolumeBufferTxt;
    private String
            musicStatusListener, musicVolumeListener;
    private int
            bufferMotor, bufferFan, bufferNet,bufferToy;
    private AlertDialog dialog;
    int notificationIdCounterMotion = 100; // Initialize a counter for unique notification IDs
    int notificationIdCounterSound = 200;
    int notificationIdCounterTemperature = 300;

    void makeNotifSound() {
        String channelID = "CHANNEL_ID_NOTIFICATION";
        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(getApplicationContext(), channelID);
        builder.setSmallIcon(R.drawable.notif_logo)
                .setContentTitle("")
                .setContentText("Sound has been detected in the crib!")
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);
        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                .putExtra("data", "Some value passed");

        PendingIntent pendingIntent = PendingIntent.getActivity(getApplicationContext(), 0, intent, PendingIntent.FLAG_MUTABLE);
        builder.setContentIntent(pendingIntent);
        NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            NotificationChannel notificationChannel =
                    notificationManager.getNotificationChannel(channelID);
            if (notificationChannel == null) {
                int importance = NotificationManager.IMPORTANCE_HIGH;
                notificationChannel = new NotificationChannel(channelID, "Some description", importance);
                notificationChannel.setLightColor(Color.GREEN);
                notificationChannel.enableVibration(true);
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }
        // Use a unique notification ID for each notification
        int notificationId = notificationIdCounterSound++;
        notificationManager.notify(notificationId, builder.build());
    }

    void makeNotifMotion() {
        String channelID = "CHANNEL_ID_NOTIFICATION";
        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(getApplicationContext(), channelID);
        builder.setSmallIcon(R.drawable.notif_logo)
                .setContentTitle("")
                .setContentText("Movement has been detected in the crib!")
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);
        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                .putExtra("data", "Some value passed");

        PendingIntent pendingIntent = PendingIntent.getActivity(getApplicationContext(), 0, intent, PendingIntent.FLAG_MUTABLE);
        builder.setContentIntent(pendingIntent);
        NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            NotificationChannel notificationChannel =
                    notificationManager.getNotificationChannel(channelID);
            if (notificationChannel == null) {
                int importance = NotificationManager.IMPORTANCE_HIGH;
                notificationChannel = new NotificationChannel(channelID, "Some description", importance);
                notificationChannel.setLightColor(Color.GREEN);
                notificationChannel.enableVibration(true);
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }

        // Use a unique notification ID for each notification
        int notificationId = notificationIdCounterMotion++;
        notificationManager.notify(notificationId, builder.build());
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Functions functions = new Functions();
        Notification notification = new Notification();
//        Notification Component
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(MainActivity.this,
                    Manifest.permission.POST_NOTIFICATIONS) !=
                    PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(MainActivity.this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS}, 101);
            }
        }
        Intent serviceIntent = new Intent(getApplicationContext(), MainActivityService.class);
        startService(serviceIntent);

//        Firebase Components
        Firebase.setAndroidContext(this);
        databaseReference = FirebaseDatabase.getInstance().getReference();

        motorValue = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/motor/crib");
        netValue = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/motor/net");
        fanValue = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/motor/fan");
        toyValue = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/motor/toy");

        motionValue = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/values/motion");
        soundValue = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/values/sound");
        tempValue = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/values/temp");

        musicMaster = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/music/");
        musicStatusValue = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/music/status");
        musicVolumeValue = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/music/volume");

//        View Components
        motionRes = findViewById(R.id.menuMotionValue);
        soundRes = findViewById(R.id.menuSoundValue);
        tempRes = findViewById(R.id.menuTempVal);
        btnCradle = findViewById(R.id.btnCradle);
        btnFan = findViewById(R.id.btnFan);
        btnNet = findViewById(R.id.btnNet);
        btnToy = findViewById(R.id.btnToy);
        btnMPlay = findViewById(R.id.btnPlay);
        btnMNext = findViewById(R.id.btnNext);
        btnMPrev = findViewById(R.id.btnPrevious);
        btnMLoop = findViewById(R.id.btnLoopPlay);

//        Event Listeners

        motionValue.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.getValue(String.class); // Use explicit data type conversion

                if (!value.isEmpty() && !"0".equals(value)) { // Invert the condition to check for non-empty and not equal to "0"
                    motionRes.setVisibility(View.VISIBLE);
                    makeNotifMotion();
                } else if ("0".equals(value)) {
                    motionRes.setText("CLEAR");
                    motionRes.setTextColor(Color.GREEN);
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
                    soundRes.setVisibility(View.VISIBLE);
                    makeNotifSound();
                } else if ("0".equals(value)) {
                    soundRes.setText("CLEAR");
                    soundRes.setTextColor(Color.GREEN);
                }
            }

            @Override
            public void onCancelled(FirebaseError firebaseError) {

            }
        });

        tempValue.addValueEventListener(new ValueEventListener() {

            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                if (dataSnapshot.exists()) {
//                    long valueLong = dataSnapshot.getValue(Long.class);
//                    String value = dataSnapshot.getValue().toString();
                    double value = (double) dataSnapshot.getValue();
                    double valueF = functions.tempConvertF(value);
                    double valueK = functions.tempConvertK(value);
                    tempRes.setText(String.format("%.2f°C | %.2f°F | %.2fK", value, valueF, valueK));
                    int textColor;
                    if (value >= 38) {
                        textColor = Color.RED;
                    } else if (value >= 23) {
                        textColor = Color.rgb(255, 165, 0);
                    } else if (value >= 20) {
                        textColor = Color.GREEN;
                    } else {
                        // Handle cases where valueInt is less than 20 (customize as needed)
                        textColor = Color.BLUE;
                    }
                    tempRes.setTextColor(textColor);
                }
            }

            @Override
            public void onCancelled(FirebaseError firebaseError) {

            }
        });

//        Button Event Listeners

        motorValue.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.getValue().toString();
                if (value.equals("0")) {
                    btnCradle.setBackground(getDrawable(R.drawable.layout_circular_red_filled));
                    bufferMotor = 0;
                } else if (value.equals("1")) {
                    btnCradle.setBackground(getDrawable(R.drawable.layout_circular_green_filled));
                    bufferMotor = 1;
                }
            }

            @Override
            public void onCancelled(FirebaseError firebaseError) {

            }
        });

        netValue.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.getValue().toString();
                if (value.equals("0")) {
                    btnNet.setBackground(getDrawable(R.drawable.layout_circular_red_filled));
                } else if (value.equals("1")) {
                    btnNet.setBackground(getDrawable(R.drawable.layout_circular_green_filled));
                }
            }

            @Override
            public void onCancelled(FirebaseError firebaseError) {

            }
        });

        fanValue.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.getValue().toString();
                if (value.equals("0")) {
                    btnFan.setBackground(getDrawable(R.drawable.layout_circular_red_filled));
                    bufferFan = 0;
                } else if (value.equals("1")) {
                    btnFan.setBackground(getDrawable(R.drawable.layout_circular_green_filled));
                    bufferFan = 1;
                }
            }

            @Override
            public void onCancelled(FirebaseError firebaseError) {

            }
        });
        toyValue.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.getValue().toString();
                if (value.equals("0")) {
                    btnToy.setBackground(getDrawable(R.drawable.layout_circular_red_filled));
                    bufferToy = 0;
                } else if (value.equals("1")) {
                    btnToy.setBackground(getDrawable(R.drawable.layout_circular_green_filled));
                    bufferToy = 1;
                }
            }

            @Override
            public void onCancelled(FirebaseError firebaseError) {

            }
        });

        musicStatusValue.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.getValue().toString();
                if (value.equals("0")) {
                    musicStatusListener = value;
                    System.out.println("MP3 Status: " + musicStatusListener);
                } else if (value.equals("1")) {
                    musicStatusListener = value;
                    System.out.println("MP3 Status: " + musicStatusListener);
                }
            }

            @Override
            public void onCancelled(FirebaseError firebaseError) {

            }
        });

        musicVolumeValue.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.getValue().toString();
                musicVolumeListener = value;
                System.out.println("MP3 Volume: " + musicVolumeListener);
            }

            @Override
            public void onCancelled(FirebaseError firebaseError) {

            }
        });

//        Action Listeners

        btnCradle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                btnCradle.setEnabled(false);
                new CountDownTimer(3000, 10) { //Set Timer for 3 seconds
                    public void onTick(long millisUntilFinished) {
                    }

                    @Override
                    public void onFinish() {
                        btnCradle.setEnabled(true);
                    }
                }.start();
                motorValue.addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot dataSnapshot) {
                        String value = "" + bufferMotor;
                        System.out.println("Motor Value: " + value);
                        if (value.equals("0")) {
                            databaseReference.child("motor/crib").setValue("1");
                        } else if (value.equals("1")) {
                            databaseReference.child("motor/crib").setValue("0");
                        }
                    }

                    @Override
                    public void onCancelled(FirebaseError firebaseError) {
                    }
                });
            }
        });

        btnNet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                btnNet.setEnabled(false);
                new CountDownTimer(3000, 10) { //Set Timer for 3 seconds
                    public void onTick(long millisUntilFinished) {
                    }

                    @Override
                    public void onFinish() {
                        btnNet.setEnabled(true);
                    }
                }.start();
                netValue.addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot dataSnapshot) {
                        String value = dataSnapshot.getValue().toString();
                        if (value.equals("0")) {
                            databaseReference.child("motor/net").setValue("1");
                        } else if (value.equals("1")) {
                            databaseReference.child("motor/net").setValue("0");
                        }
                    }

                    @Override
                    public void onCancelled(FirebaseError firebaseError) {

                    }
                });
            }
        });

        btnFan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                view.playSoundEffect(android.view.SoundEffectConstants.CLICK);
                btnFan.setEnabled(false);
                new CountDownTimer(3000, 10) { //Set Timer for 3 seconds
                    public void onTick(long millisUntilFinished) {
                    }

                    @Override
                    public void onFinish() {
                        btnFan.setEnabled(true);
                    }
                }.start();

                fanValue.addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot dataSnapshot) {
                        String value = "" + bufferFan;
                        if (value.equals("0")) {
                            databaseReference.child("motor/fan").setValue("1");
                        } else if (value.equals("1")) {
                            databaseReference.child("motor/fan").setValue("0");
                        }
                    }

                    @Override
                    public void onCancelled(FirebaseError firebaseError) {

                    }
                });
            }
        });
        btnToy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                btnToy.setEnabled(false);
                new CountDownTimer(3000, 10) { //Set Timer for 3 seconds
                    public void onTick(long millisUntilFinished) {
                    }

                    @Override
                    public void onFinish() {
                        btnToy.setEnabled(true);
                    }
                }.start();
                toyValue.addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot dataSnapshot) {
                        String value = "" + bufferToy;
                        if (value.equals("0")) {
                            databaseReference.child("motor/toy").setValue("1");
                        } else if (value.equals("1")) {
                            databaseReference.child("motor/toy").setValue("0");
                        }
                    }

                    @Override
                    public void onCancelled(FirebaseError firebaseError) {

                    }
                });
            }
        });

//        btnLog.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                Intent intent = new Intent(getBaseContext(), LogMainActivity.class);
//                startActivity(intent);
////               makeNotifSound();
//            }
//        });
//    }


    }
}