package com.emseph.cradlemonitor;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.firebase.client.DataSnapshot;
import com.firebase.client.Firebase;
import com.firebase.client.FirebaseError;
import com.firebase.client.ValueEventListener;
import com.google.firebase.database.DatabaseReference;

public class MP3Activity extends AppCompatActivity {
    private Firebase
            mp3Vol,mp3Stat ;
    private TextView
            mp3StatRes,mp3VolRes;

    private Button
            btnOk,btnCancel;

    private DatabaseReference databaseReference;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mp3_dialog);

        mp3Stat = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/mp3-player/status");
        mp3Vol = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/mp3-player/volume");

        mp3StatRes = findViewById(R.id.actMP3StatVal);
        mp3VolRes = findViewById(R.id.actMP3VolVal);
        btnOk = findViewById(R.id.actMP3BtnOK);
        btnCancel = findViewById(R.id.actMP3BtnCancel);

//        Event Listeners
        mp3Stat.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.getValue().toString();
                mp3StatRes.setText(value);
            }

            @Override
            public void onCancelled(FirebaseError firebaseError) {

            }
        });
        mp3Vol.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.getValue().toString();
                mp3VolRes.setText(value);
            }

            @Override
            public void onCancelled(FirebaseError firebaseError) {

            }
        });

//        Action Listeners
        btnOk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mp3Stat.addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot dataSnapshot) {
                        String value = dataSnapshot.getValue().toString();
                        if (value.equals("off")){
                            databaseReference.child("mp3-player/status").setValue("on");
                        }
                        else if (value.equals("on")){
                            databaseReference.child("mp3-player/status").setValue("off");
                        }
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
                mp3VolRes.setText("0");
            }
        });
    }
}
