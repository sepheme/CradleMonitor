//package com.emseph.cradlemonitor;
//import android.content.DialogInterface;
//import android.content.Intent;
//import android.os.Bundle;
//import android.view.View;
//import android.widget.Button;
//import android.widget.CompoundButton;
//import android.widget.ImageButton;
//import android.widget.Switch;
//import android.widget.TextView;
//import android.widget.Toast;
//
//import androidx.annotation.Nullable;
//import androidx.appcompat.app.AlertDialog;
//import androidx.appcompat.app.AppCompatActivity;
//
//import com.firebase.client.DataSnapshot;
//import com.firebase.client.Firebase;
//import com.firebase.client.FirebaseError;
//import com.firebase.client.ValueEventListener;
//import com.google.firebase.database.DatabaseReference;
//import com.google.firebase.database.FirebaseDatabase;
//
//public class MP3Activity extends AppCompatActivity {
//    private Firebase
//            mp3Vol,mp3Stat ;
//
//    private DatabaseReference databaseReference;
//
//    private TextView
//            mp3StatRes,mp3VolRes;
//
//    private ImageButton
//            mp3Switch;
//
//    private Button
//            btnOk,btnCancel, btnInc, btnDec;
//
//    private String bufferStatus, bufferVolume;
//
//    private int bufferVolumeInt;
//
//    private int counter = 0;
//
//    @Override
//    public void onCreate(@Nullable Bundle savedInstanceState) {
//        bufferVolumeInt = 0;
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_mp3_settings);
//
//        Firebase.setAndroidContext(this);
//        databaseReference = FirebaseDatabase.getInstance().getReference();
//
//        mp3Stat = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/music");
//        mp3Vol = new Firebase("https://cradle-monitor-default-rtdb.firebaseio.com/music/volume");
//
//        mp3StatRes = findViewById(R.id.actMP3StatVal);
//        mp3VolRes = findViewById(R.id.actMP3VolVal);
//
//        mp3Switch = findViewById(R.id.mp3Switch);
//        btnCancel = findViewById(R.id.btnCancel);
//        btnOk = findViewById(R.id.btnOK);
//
//        btnInc = findViewById(R.id.volInc);
//        btnDec = findViewById(R.id.volDec);
//
//
////        Event Listeners
//        mp3Stat.addValueEventListener(new ValueEventListener() {
//            @Override
//            public void onDataChange(DataSnapshot dataSnapshot) {
//                String value = dataSnapshot.child("/status").getValue().toString();
//                mp3StatRes.setText(value);
//                if(value.equals("1")){
//                    mp3Switch.setBackground(getDrawable(R.drawable.layout_circular_green_filled));
//                    bufferStatus = "1";
//                }
//                else{
//                    mp3Switch.setBackground(getDrawable(R.drawable.layout_circular_red_filled));
//                    bufferStatus = "0";
//                }
//            }
//
//            @Override
//            public void onCancelled(FirebaseError firebaseError) {
//
//            }
//        });
//        mp3Stat.addValueEventListener(new ValueEventListener() {
//            @Override
//            public void onDataChange(DataSnapshot dataSnapshot) {
////                String value = dataSnapshot.getValue().toString();
////                mp3VolRes.setText(value);
//                String value = dataSnapshot.child("/volume").getValue().toString();
//                mp3VolRes.setText(value);
//                bufferVolume = value;
//                bufferVolumeInt = Integer.valueOf(bufferVolume);
//                System.out.println("Current Volume: "+bufferVolumeInt);
//                if(bufferVolumeInt==30){
//                    btnInc.setEnabled(false);
//                }
//                if(bufferVolumeInt==0){
//                    btnDec.setEnabled(false);
//                }
//            }
//
//            @Override
//            public void onCancelled(FirebaseError firebaseError) {
//
//            }
//        });
////        Action Listeners
////        mp3Switch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
////            @Override
////            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
////                btnOk.setEnabled(true);
////                if(mp3Switch.isChecked()){
////                    mp3StatRes.setText("1");
////                    bufferStatus = "1";
////                }
////                else{
////                    mp3StatRes.setText("0");
////                    bufferStatus = "0";
////                }
////            }
////        });
//
//        mp3Switch.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
////                netValue.addListenerForSingleValueEvent(new ValueEventListener() {
////                    @Override
////                    public void onDataChange(DataSnapshot dataSnapshot) {
////                        String value = dataSnapshot.getValue().toString();
////                        if (value.equals("0")){
////                            databaseReference.child("motor/net").setValue("1");
////                        }
////                        else if (value.equals("1")){
////                            databaseReference.child("motor/net").setValue("0");
////                        }
////                    }
////
////                    @Override
////                    public void onCancelled(FirebaseError firebaseError) {
////
////                    }
////                });
//                if(bufferStatus=="1"){
//                    mp3StatRes.setText("0");
//                    bufferStatus="0";
//                    mp3Switch.setBackground(getDrawable(R.drawable.layout_circular_red_filled));
//                }
//                else{
//                    mp3StatRes.setText("1");
//                    bufferStatus="1";
//                    mp3Switch.setBackground(getDrawable(R.drawable.layout_circular_green_filled));
//                }
//            }
//        });
//
//        btnOk.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
////                System.out.println(bufferStatus);
////                mp3Stat.addListenerForSingleValueEvent(new ValueEventListener() {
////                    @Override
////                    public void onDataChange(DataSnapshot dataSnapshot) {
////                        databaseReference.child("/music/status").setValue(bufferStatus);
////                        databaseReference.child("/music/volume").setValue(bufferVolume);
////                    }
////                    @Override
////                    public void onCancelled(FirebaseError firebaseError) {
////                    }
////                });
////                openMenu();
//                dialogConfirm();
//            }
//        });
////
//        btnCancel.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
////                Intent intent = new Intent(getBaseContext(),MainActivity.class);
////                startActivity(intent);
//                openMenu();
//            }
//        });
//        btnInc.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                bufferVolumeInt++;
//                bufferVolume = String.valueOf(bufferVolumeInt);
//                mp3VolRes.setText(bufferVolume);
//                btnDec.setEnabled(true);
//                if(bufferVolumeInt==30){
//                    Toast.makeText(MP3Activity.this, "Maximum Volume Reached!", Toast.LENGTH_SHORT).show();
//                    btnInc.setEnabled(false);
//                    bufferVolumeInt = 30;
//                    bufferVolume = String.valueOf(bufferVolumeInt);
//                    mp3VolRes.setText(bufferVolume);
//                }
//            }
//        });
//        btnDec.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                    bufferVolumeInt--;
//                    bufferVolume = String.valueOf(bufferVolumeInt);
//                    mp3VolRes.setText(bufferVolume);
//                    btnInc.setEnabled(true);
//                    if(bufferVolumeInt==0){
//                        Toast.makeText(MP3Activity.this, "Minimum Volume Reached!", Toast.LENGTH_SHORT).show();
//                        btnDec.setEnabled(false);
//                        bufferVolumeInt = 0;
//                        bufferVolume = String.valueOf(bufferVolumeInt);
//                        mp3VolRes.setText(bufferVolume);
//                    }
//            }
//        });
//    }
//    public void dialogConfirm(){
//        AlertDialog.Builder dialog = new AlertDialog.Builder(this);
//        dialog.setTitle("Confirm Settings");
//        dialog.setMessage("Are you sure of this setting?");
//        dialog.setPositiveButton("yes", new DialogInterface.OnClickListener() {
//            @Override
//            public void onClick(DialogInterface dialogInterface, int i) {
//                System.out.println("User picked yes");
//                System.out.println(bufferStatus);
//                mp3Stat.addListenerForSingleValueEvent(new ValueEventListener() {
//                    @Override
//                    public void onDataChange(DataSnapshot dataSnapshot) {
//                        databaseReference.child("/music/status").setValue(bufferStatus);
//                        databaseReference.child("/music/volume").setValue(bufferVolume);
//                    }
//                    @Override
//                    public void onCancelled(FirebaseError firebaseError) {
//                    }
//                });
//                openMenu();
//            }
//        });
//        dialog.setNegativeButton("no", new DialogInterface.OnClickListener() {
//            @Override
//            public void onClick(DialogInterface dialogInterface, int i) {
//                System.out.println("User picked no");
//            }
//        });
//        dialog.show();
//    }
//    public void openMenu(){
//        Intent intent = new Intent(getBaseContext(),MainActivity.class);
//        startActivity(intent);
//    }
//}
