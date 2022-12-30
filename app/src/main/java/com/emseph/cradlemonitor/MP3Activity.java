package com.emseph.cradlemonitor;
import android.os.Bundle;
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

public class MP3Activity extends AppCompatActivity {
    private Firebase
            mp3Vol,mp3Stat ;
    private TextView
            mp3StatRes,mp3VolRes;

    private Switch
            mp3Switch;

    private Button
            btnOk,btnCancel;

    private DatabaseReference databaseReference;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mp3_settings);

        mp3Stat = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/music");
        mp3Vol = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/music/volume");

        mp3StatRes = findViewById(R.id.actMP3StatVal);
        mp3VolRes = findViewById(R.id.actMP3VolVal);

//        Event Listeners
        mp3Stat.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String value = dataSnapshot.child("/status").getValue().toString();
                mp3StatRes.setText(value);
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

//        mp3Switch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
//            @Override
//            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
//                if(mp3Switch.isChecked()){
//                    System.out.println("Gamer");
//                }
//                else{
//                    System.out.println("Di ka gamer");
//                }
//            }
//        });

//        btnOk.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                mp3Stat.addListenerForSingleValueEvent(new ValueEventListener() {
//                    @Override
//                    public void onDataChange(DataSnapshot dataSnapshot) {
//                        String value = dataSnapshot.getValue().toString();
//                        if (value.equals("off")){
//                            databaseReference.child("motor/net").setValue("on");
//                        }
//                        else if (value.equals("on")){
//                            databaseReference.child("motor/net").setValue("off");
//                        }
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
//        btnCancel.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                Intent intent = new Intent(getBaseContext(),MainActivity.class);
//                startActivity(intent);
//            }
//        });
    }
}
