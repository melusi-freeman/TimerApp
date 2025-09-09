package com.example.timerapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.timerapp.databinding.ActivityMainBinding;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {


    TextView text_time;
    Button button_start;
    Button button_reset;
    ActivityMainBinding binding;
    CounterThread counterThread;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding=ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        text_time=binding.textTime;
        button_start=binding.buttonStart;
        button_reset=binding.buttonResert;



        button_start.setOnClickListener(v->{

            counterThread=new CounterThread(1000,this::tick);
            counterThread.start();
            button_start.setEnabled(false);
        });
        button_reset.setOnClickListener(v->{
            button_start.setEnabled(true);
            counterThread.quit();
            text_time.setText("00:00:00");
        });
    }
    public void tick(int tickCount){
        text_time.setText(formatTime(tickCount));
    }
    private String formatTime(int totalSeconds) {
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int secs = totalSeconds % 60;
        return String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, secs);
    }
}