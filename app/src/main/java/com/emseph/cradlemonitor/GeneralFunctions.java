package com.emseph.cradlemonitor;
import android.os.CountDownTimer;
import android.widget.ImageButton;


public class GeneralFunctions {

    void disableBtn(ImageButton button) {
        button.setEnabled(false);
        new CountDownTimer(5000, 1000) { //Set Timer for 3 seconds
            public void onTick(long millisUntilFinished) {
            }
            @Override
            public void onFinish() {
                button.setEnabled(true);
            }
        }.start();
    }
    double tempConvertK(double a){
        double param = 273.00;
        double result = a + param;
        return result;
    }
    double tempConvertF(double a){
        double result;
        result = (((a/5)*9)+32);
        return result;
    }

}

