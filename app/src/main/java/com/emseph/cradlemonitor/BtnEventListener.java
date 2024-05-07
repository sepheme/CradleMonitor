package com.emseph.cradlemonitor;

import android.app.Activity;
import android.content.Context;
import android.widget.ImageButton;
import android.widget.TextView;

import com.firebase.client.DataSnapshot;
import com.firebase.client.FirebaseError;
import com.firebase.client.ValueEventListener;

/*
This class handles all the events from FireBase that alters the appearance of the buttons/texts
in the Application.
 */
public class BtnEventListener {

    public static class FanListener implements ValueEventListener {
        private Context context;
        private ImageButton btnFan;
        private TextView txtFan;

        public FanListener(Context context, ImageButton btnFan, TextView txtFan) {
            this.context = context;
            this.btnFan = btnFan;
            this.txtFan = txtFan;
        }

        @Override
        public void onDataChange(DataSnapshot dataSnapshot) {
            String value = dataSnapshot.getValue().toString();
            if (value.equals("0")) {
                btnFan.setBackground(context.getDrawable(R.drawable.layout_circular_red_filled));
                txtFan.setText("CLOSED");
            } else if (value.equals("1")) {
                btnFan.setBackground(context.getDrawable(R.drawable.layout_circular_green_filled));
                txtFan.setText("OPEN");
            }
        }

        @Override
        public void onCancelled(FirebaseError firebaseError) {

        }
    }

    public static class MotorListener implements ValueEventListener {
        private Context context;
        private ImageButton btnCradle;
        private TextView txtCradle;

        public MotorListener(Context context, ImageButton btnCradle, TextView txtCradle) {
            this.context = context;
            this.btnCradle = btnCradle;
            this.txtCradle = txtCradle;
        }

        @Override
        public void onDataChange(DataSnapshot dataSnapshot) {
            String value = dataSnapshot.getValue().toString();
            if (value.equals("0")) {
                btnCradle.setBackground(context.getDrawable(R.drawable.layout_circular_red_filled));
                txtCradle.setText("CLOSED");
            } else if (value.equals("1")) {
                btnCradle.setBackground(context.getDrawable(R.drawable.layout_circular_green_filled));
                txtCradle.setText("OPEN");
            }
        }

        @Override
        public void onCancelled(FirebaseError firebaseError) {

        }
    }

    public static class MusicCycleListener implements ValueEventListener {
        private Activity activity;
        private Context context;
        private ImageButton btnMLoop;
        private int mp3Cycle;

        public MusicCycleListener(Context context, ImageButton imageButton) {
            this.context = context;
            this.btnMLoop = imageButton;
        }

        @Override
        public void onDataChange(DataSnapshot dataSnapshot) {
            String value = dataSnapshot.getValue().toString();
            if (value.equals("0")) {
                btnMLoop.setBackground(context.getDrawable(R.drawable.layout_circular_red_filled));
                MainActivity.mp3Cycle = 0;
            } else if (value.equals("1")) {
                btnMLoop.setBackground(context.getDrawable(R.drawable.layout_circular_green_filled));
                MainActivity.mp3Cycle = 1;
            }

        }

        @Override
        public void onCancelled(FirebaseError firebaseError) {

        }
    }

    public static class MusicStatusListener implements ValueEventListener {
        private ImageButton btnMPlay;
        private TextView txtMusic;

        public MusicStatusListener(ImageButton btnMPlay,
                                   TextView txtMusic) {
            this.btnMPlay = btnMPlay;
            this.txtMusic = txtMusic;
        }

        @Override
        public void onDataChange(DataSnapshot dataSnapshot) {
            String value = dataSnapshot.getValue().toString();
            if (value.equals("Paused")) {
                MainActivity.mp3Stat = 0;
                btnMPlay.setImageResource(R.drawable.ic_mp3_play);
                txtMusic.setText("Play");
            } else if (value.equals("Playing")) {
                MainActivity.mp3Stat = 1;
                btnMPlay.setImageResource(R.drawable.ic_pause);
                txtMusic.setText("Pause");
            }
        }

        @Override
        public void onCancelled(FirebaseError firebaseError) {

        }
    }

    public static class NetListener implements ValueEventListener {
        private ImageButton btnNet;
        private Context context;
        private TextView txtNet;

        public NetListener(Context context, ImageButton btnNet, TextView txtNet) {
            this.context = context;
            this.btnNet = btnNet;
            this.txtNet = txtNet;
        }

        @Override
        public void onDataChange(DataSnapshot dataSnapshot) {
            String value = dataSnapshot.getValue().toString();
            if (value.equals("0")) {
                btnNet.setBackground(context.getDrawable(R.drawable.layout_circular_green_filled));
                txtNet.setText("OPEN");
            } else if (value.equals("1")) {
                btnNet.setBackground(context.getDrawable(R.drawable.layout_circular_red_filled));
                txtNet.setText("CLOSED");
            }
        }

        @Override
        public void onCancelled(FirebaseError firebaseError) {

        }
    }

}



