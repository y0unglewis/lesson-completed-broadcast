package com.example.lessoncompletedbroadcast;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final int WORD_COUNT = 20;
    private final BroadcastReceiver lessonReceiver = new LessonReceiver();
    private Button btnComplete;
    private TextView tvWordCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        registerLessonReceiver();
        setupEvents();
    }

    private void initViews() {
        btnComplete = findViewById(R.id.btnComplete);
        tvWordCount = findViewById(R.id.tvWordCount);
        tvWordCount.setText(getString(R.string.word_count, WORD_COUNT));
    }

    private void setupEvents() {
        btnComplete.setOnClickListener(v -> completeLesson());
    }

    private void registerLessonReceiver() {
        IntentFilter filter = new IntentFilter(AppConstants.ACTION_LESSON_COMPLETED);

        // Android 13 trở lên cần xác định phạm vi nhận Broadcast.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(lessonReceiver, filter, RECEIVER_NOT_EXPORTED);
        } else {
            registerReceiver(lessonReceiver, filter);
        }
    }

    private void completeLesson() {
        // Gửi thông báo hoàn thành bài học trong ứng dụng.
        Intent intent = new Intent(AppConstants.ACTION_LESSON_COMPLETED);
        intent.setPackage(getPackageName());
        intent.putExtra(AppConstants.EXTRA_WORD_COUNT, WORD_COUNT);
        sendBroadcast(intent);
    }

    @Override
    protected void onDestroy() {
        unregisterReceiver(lessonReceiver);
        super.onDestroy();
    }
}
