package com.example.timerapp;

import static android.os.Looper.getMainLooper;

import android.os.Handler;
import android.os.HandlerThread;

import java.util.concurrent.atomic.AtomicInteger;

public class CounterThread extends HandlerThread {
    private Handler backgroundHandler;
    private AtomicInteger timer=new AtomicInteger(0);
    private int delay;

    private CounterCallBack task;
    public CounterThread(int delayMilliseconds,CounterCallBack runnable){
        super("MyWorkerThread");
        this.delay=delayMilliseconds;
        this.task=runnable;
    }

    @Override
    protected void onLooperPrepared() {
        super.onLooperPrepared();
        backgroundHandler=new Handler(getLooper());

        backgroundHandler.post(this::addToMainQueue);
    }
    private void addToMainQueue(){

        new Handler(getMainLooper()).post(() -> {
            task.tick(timer.incrementAndGet());
        });

        backgroundHandler.postDelayed(this::addToMainQueue,delay);
    }

}
