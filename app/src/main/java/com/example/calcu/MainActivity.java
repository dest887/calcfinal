package com.example.calcu;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button challenge, random20, random10, check;
    private TextView good, bad, f1, s2, t3;
    private EditText f4;
    private int num1,num2,num3,countg=0,countb=0,fcount=0,scount=0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        good = findViewById(R.id.textView12);
        bad = findViewById(R.id.textView13);
        f1 = findViewById(R.id.textView15);
        s2 = findViewById(R.id.textView16);
        t3 = findViewById(R.id.textView17);
        challenge = findViewById(R.id.button3);
        random20 = findViewById(R.id.button2);
        random10 = findViewById(R.id.button);
        check = findViewById(R.id.button4);
        f4 = findViewById(R.id.edi);
        good.setText("good"+countg);
        bad.setText("bad"+countb);
        random10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                f1.setText(String.valueOf((int) (Math.random() * 10 + 1)));
                t3.setText(String.valueOf((int) (Math.random() * 10 + 1)));
            }
        });

        random20.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(fcount>=10){
                f1.setText(String.valueOf((int) (Math.random() * 10 + 11)));
                t3.setText(String.valueOf((int) (Math.random() * 10 + 11)));}
            }
        });
        challenge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(scount>=10){
                f1.setText(String.valueOf((int) (Math.random() * 81 + 20)));
                t3.setText(String.valueOf((int) (Math.random() * 81 + 20 )));
            }}
        });
        check.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                num1 = Integer.parseInt(f1.getText().toString());
                num2 = Integer.parseInt(t3.getText().toString());
                num3 = Integer.parseInt(f4.getText().toString());
                if (num1<=10){
                if(num3==num1*num2){
                    countg++;
                    good.setText("good"+countg);
                    fcount++;
                }
                else{
                    countb++;
                    bad.setText("bad"+countb);
                    fcount=0;
                }}
                if(num1>10 && num1<=20){

                    if(num3==num1*num2){
                        countg++;
                        good.setText("good"+countg);
                        scount++;
                    }
                    else{
                        countb++;
                        bad.setText("bad"+countb);
                        scount=0;
                    }
                    }
                if(num1>20){

                    if(num3==num1*num2){
                        countg++;
                        good.setText("good"+countg);
                        scount++;
                    }
                    else{
                        countb++;
                        bad.setText("bad"+countb);
                        scount=0;
                    }
                }


            }






        });
        };
    }