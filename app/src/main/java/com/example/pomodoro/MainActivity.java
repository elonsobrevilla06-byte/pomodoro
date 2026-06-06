package com.example.pomodoro;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {
        Button btn,btnreset, btnrest;
        TextView countdown;
        CountDownTimer timer, resttimer;
        AlertDialog.Builder builder;

        FloatingActionButton chatAi;

        ProgressBar bar;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btnreset = findViewById(R.id.buttonReset);
        btn = findViewById(R.id.startButton);
        bar = findViewById(R.id.progressBar);
        btnrest = findViewById(R.id.Rest);
        countdown = findViewById(R.id.timerCount);
        chatAi = findViewById(R.id.floatingButton);
        builder = new AlertDialog.Builder(this);

        chatAi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AiChatBot.class);
                startActivity(intent);
            }
        });
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                builder.setTitle("START LEARNING");
               builder.setMessage("Do you want to study?");
                builder.setCancelable(true);
                builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        startTimer();
                    }
                });
                builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.cancel();
                    }
                }).show();
            }
        });
        btnrest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                builder.setTitle("5 Minute Rest")
                        .setMessage("REST FOR 5 MINUTES")
                        .setCancelable(true);
                builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        RestTimer();
                    }
                });
                builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.cancel();
                    }
                }).show();
            }
        });
        btnreset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            builder.setTitle("RESET TIMER")
                    .setMessage("RESET TIMER?")
                    .setCancelable(true);
            builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    resetTime();
                }
            });
            builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                   dialog.cancel();
                }
            }).show();

            }
        });
    }
public void startTimer(){
    long twentyFiveMinutesInMillis = 25 * 60 * 1000;
    int totalSeconds =  25 * 60;
    bar.setMax(25 * 60);
    timer = new CountDownTimer(twentyFiveMinutesInMillis,1000) {
        @Override
        public void onTick(long millisUntilFinished) {
            long secondsLeft = millisUntilFinished / 1000;

            long seconds = (millisUntilFinished / 1000) % 60;
            long minutes = (millisUntilFinished / 1000) / 60;
            String format = String.format("%02d:%02d", minutes, seconds);

           int progress = totalSeconds - (int) secondsLeft;
           bar.setProgress(progress);
            countdown.setText(format);
        }

        @Override
        public void onFinish() {
            countdown.setText("00:00");
            Toast.makeText(MainActivity.this,"Times up", Toast.LENGTH_SHORT).show();
            MediaPlayer player = MediaPlayer.create(MainActivity.this, R.raw.kawai_alarm );
            player.start();
        }
    }.start();
}

public void RestTimer(){
       long fiveMinutesInMill = 5 * 60 * 1000;
       resttimer = new CountDownTimer(fiveMinutesInMill, 1000) {
           @Override
           public void onTick(long millisUntilFinished) {
               long seconds = (millisUntilFinished / 1000) % 60;
               long minutes = (millisUntilFinished / 1000) / 60;
               String format = String.format("%02d:%02d", minutes,seconds);
               bar.setMax(5 * 60);
               bar.incrementProgressBy(1);
               countdown.setText(format);
           }

           @Override
           public void onFinish() {
                countdown.setText("00:00");
                Toast.makeText(MainActivity.this, "Times up", Toast.LENGTH_LONG).show();
                MediaPlayer player = MediaPlayer.create(MainActivity.this, R.raw.kawai_alarm);
                player.start();
           }
       }.start();
}
public void resetTime(){
        if(timer != null){
            timer.cancel();
        }
        countdown.setText("25:00");
        bar.setProgress(0);
        bar.setMax(0);
}
}