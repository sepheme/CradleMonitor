package com.emseph.cradlemonitor;

import android.app.Activity;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import com.emseph.cradlemonitor.R;

public class ViewInitializer {
    private ImageButton btnFan, btnNet, btnCradle, btnMPlay, btnMPrev, btnMNext, btnMLoop, btnMRefresh;
    private TextView motionRes, soundRes, tempRes, txtMusic;
    private Activity activity;

    // Constructor to initialize with the activity
    public ViewInitializer(Activity activity, ImageButton btnCradle, ImageButton btnFan) {
        this.activity = activity;
        this.btnCradle = btnCradle;
        this.btnFan = btnFan;
    }

    // Method to initialize all views
    public void initializeViews() {
        motionRes = activity.findViewById(R.id.menuMotionValue);
        soundRes = activity.findViewById(R.id.menuSoundValue);
        tempRes = activity.findViewById(R.id.menuTempVal);
        txtMusic = activity.findViewById(R.id.txtMusic);
        btnCradle = activity.findViewById(R.id.btnCradle);
        btnFan = activity.findViewById(R.id.btnFan);
        btnNet = activity.findViewById(R.id.btnNet);
        btnMPlay = activity.findViewById(R.id.btnPlay);
        btnMNext = activity.findViewById(R.id.btnNext);
        btnMPrev = activity.findViewById(R.id.btnPrevious);
        btnMLoop = activity.findViewById(R.id.btnLoopPlay);
        btnMRefresh = activity.findViewById(R.id.btnRefresh);
    }
}
