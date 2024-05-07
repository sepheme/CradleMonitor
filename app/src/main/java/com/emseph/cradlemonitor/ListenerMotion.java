package com.emseph.cradlemonitor;

import android.graphics.Color;
import android.widget.TextView;

import com.firebase.client.DataSnapshot;
import com.firebase.client.FirebaseError;
import com.firebase.client.ValueEventListener;

public class ListenerMotion implements ValueEventListener {
    private MainActivity mainActivity;
    private TextView motionRes;

    public ListenerMotion(MainActivity mainActivity, TextView motionRes) {
        this.mainActivity = mainActivity;
        this.motionRes = motionRes;
    }


    @Override
    public void onDataChange(DataSnapshot dataSnapshot) {
        String value = dataSnapshot.getValue().toString(); // Use explicit data type conversion
        if (!value.isEmpty() && !"0".equals(value)) { // Invert the condition to check for non-empty and not equal to "0"
            motionRes.setText("DETECTED");
            motionRes.setTextColor(Color.RED);
            mainActivity.makeNotifMotion();
        } else if ("0".equals(value)) {
            motionRes.setText("CLEAR");
            motionRes.setTextColor(Color.rgb(0, 235, 0));
        }
    }

    @Override
    public void onCancelled(FirebaseError firebaseError) {

    }
}
