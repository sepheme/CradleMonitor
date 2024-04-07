package com.emseph.cradlemonitor;
import static com.emseph.cradlemonitor.AppClass.CHANNEL_1_ID;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Color;
import android.widget.TextView;

import androidx.core.app.NotificationCompat;

import com.firebase.client.DataSnapshot;
import com.firebase.client.FirebaseError;
import com.firebase.client.ValueEventListener;

class ListenerTemp implements ValueEventListener {

    private MainActivity mainActivity;
    private TextView tempRes;

    public ListenerTemp(MainActivity mainActivity, TextView tempRes) {
        this.mainActivity = mainActivity;
        this.tempRes = tempRes;
    }

    GeneralFunctions generalFunctions = new GeneralFunctions();

    @Override
    public void onDataChange(DataSnapshot dataSnapshot) {
        if (dataSnapshot.exists()) {
            String valString = dataSnapshot.getValue().toString();
            double value = Double.parseDouble(valString);
            double valueF = generalFunctions.tempConvertF(value);
            double valueK = generalFunctions.tempConvertK(value);
            tempRes.setText(String.format("%.2f°C | %.2f°F | %.2fK", value, valueF, valueK));
            int textColor;
            if (value >= 38) {
                textColor = Color.RED;
//                mainActivity.summaryNotification();
//                mainActivity.makeNotifTemp("too hot!");
            } else if (value >= 23) {
                textColor = Color.rgb(255, 165, 0);
            } else if (value >= 20) {
                textColor = Color.GREEN;
            } else {
                textColor = Color.BLUE;
            }
            tempRes.setTextColor(textColor);
        }
    }

    @Override
    public void onCancelled(FirebaseError firebaseError) {
        // Handle errors if needed
    }
}

