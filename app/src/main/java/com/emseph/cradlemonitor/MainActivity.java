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
            motionRes, soundRes, tempRes;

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
        motionRes = findViewById(R.id.motionVal);
        soundRes = findViewById(R.id.soundVal);
        tempRes = findViewById(R.id.tempVal);
        btnCradle = findViewById(R.id.btnCradle);
        btnFan = findViewById(R.id.btnFan);
        btnNet = findViewById(R.id.btnNet);
        btnMusic = findViewById(R.id.btnMusic);

//        Event Listeners
        motionValue.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.getValue().toString();
                motionRes.setText(value);
            }

            @Override
            public void onCancelled(FirebaseError firebaseError) {

            }
        });

        soundValue.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.getValue().toString();
                soundRes.setText(value);
            }

            @Override
            public void onCancelled(FirebaseError firebaseError) {

            }
        });

        tempValue.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.getValue().toString();
                tempRes.setText(value);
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
                showDialog();
            }
        });
    }
    public void openMP3Settings(){
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("MP3 Settings");
    }

    public void openMusicDialog(){
        MP3Dialog mp3Dialog = new MP3Dialog();
        mp3Dialog.show(getSupportFragmentManager(), "MP3 Settings");
    }
    public void showDialog(){
        final AlertDialog.Builder dialog = new AlertDialog.Builder(this);
        dialog.setTitle("MP3 Settings");
        dialog.setMessage("Change MP3 Player Settings");
        LayoutInflater inflater = LayoutInflater.from(this);
        View mp3settingsView = inflater.inflate(R.layout.activity_mp3_dialog,null);
        TextView musicStatus = (TextView)mp3settingsView.findViewById(R.id.actMP3StatVal);
        TextView musicVolume = (TextView)mp3settingsView.findViewById(R.id.actMP3VolVal);
        Switch musicSwitch = (Switch)mp3settingsView.findViewById(R.id.mp3Switch);
        Boolean musicSwitchState = musicSwitch.isChecked();
        System.out.println("Switch State: "+musicSwitchState);
        System.out.println("DB read val:"+musicStatusListener);
        if (musicStatusListener == "on"){
            musicSwitch.setChecked(true);
            System.out.println("Switch State: "+musicSwitchState);
        }
        else{
            musicSwitch.setChecked(false);
            System.out.println("Switch State: "+musicSwitchState);
        }

        dialog.setView(mp3settingsView);
        musicStatus.setText(musicStatusListener);
        musicVolume.setText(musicVolumeListener);
        dialog.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                FirebaseDatabase database = FirebaseDatabase.getInstance();
                DatabaseReference myRef = database.getReference();
                myRef.addValueEventListener(new com.google.firebase.database.ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull com.google.firebase.database.DataSnapshot snapshot) {
                        Object value = snapshot.getValue();
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(MainActivity.this,"Failed to read value.",Toast.LENGTH_SHORT).show();
                    }
                });
                myRef.child("music").child(musicStatus.getText().toString()).child("status").setValue(musicStatus.getText().toString());
                myRef.child("music").child(musicStatus.getText().toString()).child("volume").setValue(musicStatus.getText().toString());
                Toast.makeText(MainActivity.this,"Settings applied.",Toast.LENGTH_SHORT).show();
            }
        });
        dialog.setNegativeButton("CANCEL", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        dialog.show();
    }

//    public void openMP3Dialog(){
//        AlertDialog.Builder alert = new AlertDialog.Builder(MainActivity.this);
//        alert.setTitle("MP3 Settings");
//        View dialogView = getLayoutInflater().inflate(R.layout.activity_mp3_dialog,null);
//        Button btn_dialog_OK = (Button)dialogView.findViewById(R.id.actMP3BtnOK);
//        Button btn_dialog_Cancel = (Button)dialogView.findViewById(R.id.actMP3BtnCancel);
//
//        TextView musicStatus = (TextView)dialogView.findViewById(R.id.actMP3StatVal);
//        TextView musicVolume = (TextView)dialogView.findViewById(R.id.actMP3VolVal);
//
//        alert.setView(dialogView);
//
//        final AlertDialog mp3Dialog = alert.create();
//        mp3Dialog.setCanceledOnTouchOutside(false);
//
//        btn_dialog_OK.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                musicStatusValue.addListenerForSingleValueEvent(new ValueEventListener() {
//                    @Override
//                    public void onDataChange(DataSnapshot dataSnapshot) {
//                        String value = dataSnapshot.getValue().toString();
//                        databaseReference.child("music/status").setValue(musicStatus);
//                        databaseReference.child("music/volume").setValue(musicVolume);
//                    }
//
//                    @Override
//                    public void onCancelled(FirebaseError firebaseError) {
//
//                    }
//                });
//            }
//        });
//
//        btn_dialog_Cancel.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                mp3Dialog.dismiss();
//            }
//        });
//    }
}