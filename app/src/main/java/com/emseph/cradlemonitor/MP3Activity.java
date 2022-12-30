package com.emseph.cradlemonitor;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.firebase.client.DataSnapshot;
import com.firebase.client.Firebase;
import com.firebase.client.FirebaseError;
import com.firebase.client.ValueEventListener;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MP3Activity extends AppCompatActivity {
    private Firebase
            mp3Vol,mp3Stat ;

    private DatabaseReference databaseReference;

    private TextView
            mp3StatRes,mp3VolRes;

    private Switch
            mp3Switch;

    private Button
            btnOk,btnCancel;

    private String bufferStatus, bufferVolume;

    private int counter = 0;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mp3_settings);

        Firebase.setAndroidContext(this);
        databaseReference = FirebaseDatabase.getInstance().getReference();

        mp3Stat = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/music");
        mp3Vol = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/music/volume");

        mp3StatRes = findViewById(R.id.actMP3StatVal);
        mp3VolRes = findViewById(R.id.actMP3VolVal);
        mp3Switch = findViewById(R.id.mp3Switch);
        btnCancel = findViewById(R.id.btnCancel);
        btnOk = findViewById(R.id.btnOK);


//        Event Listeners
        mp3Stat.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.child("/status").getValue().toString();
                mp3StatRes.setText(value);
                if(value.equals("on")){
                    mp3Switch.setChecked(true);
                }
                else{
                    mp3Switch.setChecked(false);
                }
            }

            @Override
            public void onCancelled(FirebaseError firebaseError) {

            }
        });
        mp3Stat.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
//                String value = dataSnapshot.getValue().toString();
//                mp3VolRes.setText(value);
                String value = dataSnapshot.child("/volume").getValue().toString();
                mp3VolRes.setText(value);
            }

            @Override
            public void onCancelled(FirebaseError firebaseError) {

            }
        });

//        Action Listeners

        while (counter <= 0){
            btnOk.setEnabled(false);
        }

        mp3Switch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                counter++;
                btnOk.setEnabled(true);
                System.out.println(counter);
                if(mp3Switch.isChecked()){
                    bufferStatus = "on";
                }
                else{
                    bufferStatus = "off";
                }
            }
        });

        btnOk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                System.out.println(bufferStatus);
                mp3Stat.addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot dataSnapshot) {
                        String valueStatus = dataSnapshot.child("/status").getValue().toString();
                        String valueVolume = dataSnapshot.child("/volume").getValue().toString();
                        databaseReference.child("/music/status").setValue(bufferStatus);
//                        if (value.equals("off")){
//                            databaseReference.child("motor/net").setValue("on");
//                        }
//                        else if (value.equals("on")){
//                            databaseReference.child("motor/net").setValue("off");
//                        }
                    }

                    @Override
                    public void onCancelled(FirebaseError firebaseError) {

                    }
                });
            }
        });

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getBaseContext(),MainActivity.class);
                startActivity(intent);
            }
        });
    }
}
