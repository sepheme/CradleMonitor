package com.emseph.cradlemonitor;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import com.firebase.client.DataSnapshot;
import com.firebase.client.Firebase;
import com.firebase.client.FirebaseError;
import com.firebase.client.ValueEventListener;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity extends AppCompatActivity {

    private ImageButton
            btnMusic, btnFan, btnNet, btnCradle;

    private Firebase
            motionValue, soundValue, tempValue, netValue, motorValue, fanValue, musicMaster,musicStatusValue, musicVolumeValue;

    private DatabaseReference
            databaseReference;


    private TextView
            motionRes, soundRes, tempRes,
            musicStatusBufferTxt,musicVolumeBufferTxt;

    private String
            musicStatusListener, musicVolumeListener;

    private AlertDialog dialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

//        Firebase Components
        Firebase.setAndroidContext(this);
        databaseReference = FirebaseDatabase.getInstance().getReference();

        motorValue = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/motor/crib");
        netValue = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/motor/net");
        fanValue = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/motor/fan");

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
        btnMusic = findViewById(R.id.btnMusic);

//        Event Listeners
        motionValue.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.getValue().toString();
                if(!value.equals("0")){
                    motionRes.setVisibility(View.VISIBLE);
                    motionRes.setText(value);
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
                if(!value.equals("0")){
                    soundRes.setVisibility(View.VISIBLE);
                    soundRes.setText(value);
                }
            }

            @Override
            public void onCancelled(FirebaseError firebaseError) {

            }
        });

        tempValue.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.getValue().toString();
                Long valueF = tempConvertF((long)dataSnapshot.getValue());
                Long valueK = tempConvertK((long)dataSnapshot.getValue());
                tempRes.setText(value+"°C | " +valueF+"°F | "+valueK+"K");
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
                if (value.equals("off")){
                    btnCradle.setBackground(getDrawable(R.drawable.layout_circular_red_filled));
                }
                else if (value.equals("on")){
                    btnCradle.setBackground(getDrawable(R.drawable.layout_circular_green_filled));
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
                if (value.equals("off")){
                    btnNet.setBackground(getDrawable(R.drawable.layout_circular_red_filled));
                }
                else if (value.equals("on")){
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
                if (value.equals("off")){
                    btnFan.setBackground(getDrawable(R.drawable.layout_circular_red_filled));
                }
                else if (value.equals("on")){
                    btnFan.setBackground(getDrawable(R.drawable.layout_circular_green_filled));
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
                if (value.equals("off")){
                    musicStatusListener = value;
                    System.out.println("MP3 Status: " + musicStatusListener);
                    btnMusic.setBackground(getDrawable(R.drawable.layout_circular_red_filled));
                }
                else if (value.equals("on")){
                    musicStatusListener = value;
                    System.out.println("MP3 Status: " + musicStatusListener);
                    btnMusic.setBackground(getDrawable(R.drawable.layout_circular_green_filled));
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
                motorValue.addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot dataSnapshot) {
                        String value = dataSnapshot.getValue().toString();
                        if (value.equals("off")){
                            databaseReference.child("motor/crib").setValue("on");
                        }
                        else if (value.equals("on")){
                            databaseReference.child("motor/crib").setValue("off");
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
                netValue.addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot dataSnapshot) {
                        String value = dataSnapshot.getValue().toString();
                        if (value.equals("off")){
                            databaseReference.child("motor/net").setValue("on");
                        }
                        else if (value.equals("on")){
                            databaseReference.child("motor/net").setValue("off");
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
                fanValue.addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot dataSnapshot) {
                        String value = dataSnapshot.getValue().toString();
                        if (value.equals("off")){
                            databaseReference.child("motor/fan").setValue("on");
                        }
                        else if (value.equals("on")){
                            databaseReference.child("motor/fan").setValue("off");
                        }
                    }

                    @Override
                    public void onCancelled(FirebaseError firebaseError) {

                    }
                });
            }
        });

        btnMusic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                MP3Dialog mp3Dialog = new MP3Dialog();
//                mp3Dialog.show(getSupportFragmentManager(),"settings");
//                showDialog();
                Intent intent = new Intent(getBaseContext(),MP3Activity.class);
                startActivity(intent);
            }
        });
    }
    private long tempConvertF(long a){
        long result;
        result = (((a/5)*9)+32);
        return result;
    }
    private long tempConvertK(long a){
        long param = 273;
        long result = a + param;
        return result;
    }

}