package com.emseph.cradlemonitor;

import android.graphics.Color;
import android.widget.TextView;

import com.firebase.client.DataSnapshot;
import com.firebase.client.FirebaseError;
import com.firebase.client.ValueEventListener;

public class ListenerSound implements ValueEventListener {
    private MainActivity mainActivity;
    private TextView soundRes;
    public ListenerSound(MainActivity mainActivity, TextView soundRes) {
        this.mainActivity = mainActivity;
        this.soundRes = soundRes;
    }

    @Override
    public void onDataChange(DataSnapshot dataSnapshot) {
        String value = dataSnapshot.getValue().toString();
        if (!value.equals("0") && !value.isEmpty()) {
            soundRes.setText("DETECTED");
            soundRes.setTextColor(Color.RED);
//                    summaryNotification();
            mainActivity.makeNotifSound();
        } else if ("0".equals(value)) {
            soundRes.setText("CLEAR");
            soundRes.setTextColor(Color.GREEN);
        }
    }

    @Override
    public void onCancelled(FirebaseError firebaseError) {

    }
}
