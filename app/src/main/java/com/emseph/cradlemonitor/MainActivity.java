package com.emseph.cradlemonitor;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

import com.firebase.client.DataSnapshot;
import com.firebase.client.Firebase;
import com.firebase.client.FirebaseError;
import com.firebase.client.ValueEventListener;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity extends AppCompatActivity {

    private Firebase
            motionGet, soundGet, tempGet;

    private DatabaseReference
            databaseReference;


    private TextView motionRes, soundRes, tempRes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

//        Firebase Components
        Firebase.setAndroidContext(this);
        databaseReference = FirebaseDatabase.getInstance().getReference();

        motionGet = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/values/motion");
        soundGet = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/values/sound");
        tempGet = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/values/temp");

//        View Components
        motionRes = findViewById(R.id.motionVal);
        soundRes = findViewById(R.id.soundVal);
        tempRes = findViewById(R.id.tempVal);

//        Event Listeners
        motionGet.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.getValue().toString();
                motionRes.setText(value);
            }

            @Override
            public void onCancelled(FirebaseError firebaseError) {

            }
        });

        soundGet.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.getValue().toString();
                soundRes.setText(value);
            }

            @Override
            public void onCancelled(FirebaseError firebaseError) {

            }
        });

        tempGet.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.getValue().toString();
                tempRes.setText(value);
            }

            @Override
            public void onCancelled(FirebaseError firebaseError) {

            }
        });


//        Action Listeners



    }
}