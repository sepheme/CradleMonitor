package com.emseph.cradlemonitor;

import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class LogMainActivity extends AppCompatActivity {
    Button btn;
    private Button[] newBTN;
    LinearLayout linearLayout;
    static int i=1;
    static LinearLayout.LayoutParams params;
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log_main);
//        btn= (Button)findViewById(R.id.addBtn);
        btn = findViewById(R.id.btnAdd);
        btn.setText("Add");
        linearLayout = (LinearLayout) findViewById(R.id.LinearCont);
        linearLayout.setOrientation(LinearLayout.VERTICAL);

        params = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);



        btn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                newBTN = new Button[99];
                newBTN[i] = new Button(LogMainActivity.this);

                //params.addRule(LinearLayout.BELOW, R.id.i);


                newBTN[i].setLayoutParams(params);
                newBTN[i].setText("Button "+i);
                newBTN[i].setId(i);

                //add button to the layout
                linearLayout.addView(newBTN[i]);


                Toast.makeText(LogMainActivity.this, "Button"+ +i+"/ ID "+String.valueOf(newBTN[i].getId()), Toast.LENGTH_SHORT).show();
                i++;
            }
        });
    }
}
