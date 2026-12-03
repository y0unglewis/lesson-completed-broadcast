package com.example.lessoncompletedbroadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class LessonReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (AppConstants.ACTION_LESSON_COMPLETED.equals(intent.getAction())) {
            int wordCount = intent.getIntExtra(AppConstants.EXTRA_WORD_COUNT, 0);
            String message = context.getString(R.string.lesson_completed, wordCount);

            System.out.println(message);
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
        }
    }
}
