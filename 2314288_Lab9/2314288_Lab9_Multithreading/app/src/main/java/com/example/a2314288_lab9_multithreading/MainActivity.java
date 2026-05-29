package com.example.a2314288_lab9_multithreading;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Menu;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.concurrent.atomic.AtomicBoolean;

public class MainActivity extends AppCompatActivity {
    ProgressBar bar;
    Handler handler;
    AtomicBoolean isrunning=new AtomicBoolean(false);
    //boolean
    Button btnstart;
    TextView lblmsg;

    @SuppressLint({"MissingInflatedId", "HandlerLeak"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        bar=(ProgressBar) findViewById(R.id.progressBar);
        btnstart= (Button) findViewById(R.id.btnStart);
        lblmsg= (TextView) findViewById(R.id.tv_percent);
        btnstart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                doStart();

            }
        });
        handler=new Handler(){
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                bar.setProgress(msg.arg1);
                lblmsg.setText(msg.arg1+"%");
            }
        };
        lblmsg=(TextView) findViewById(R.id.tv_percent);
    }
    public void doStart()
    {
        bar.setProgress(0);
        isrunning.set(false);
        Thread th=new Thread(new Runnable() {
            @Override
            public void run() {
                for(int i=1;i<=100 && isrunning.get();i++)
                {
                    SystemClock.sleep(100);
                    Message msg=handler.obtainMessage();
                    msg.arg1=i;
                    handler.sendMessage(msg);
                }
            }
        });
        isrunning.set(true);
        th.start();
    }

}