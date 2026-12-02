package com.demo;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public class Timer {
    public static void check(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("DemoPrefs", 0);
        long j = sharedPreferences.getLong("startTime", 0L);
        long currentTimeMillis = System.currentTimeMillis();
        if (j == 0) {
            sharedPreferences.edit().putLong("startTime", currentTimeMillis).apply();
            return;
        }
        if (currentTimeMillis - j <= 3600000) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Trial Expired!");
        builder.setMessage("Your 1-hour trial period has expired. Buy full time access from the developer: jarvisxali.netlify.app");
        builder.setCancelable(false);
        builder.setPositiveButton("Exit App", new DialogInterface.OnClickListener() { // from class: com.demo.Timer.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                System.exit(0);
            }
        });
        builder.show();
    }
}
