package com.example.diamondstore;

import android.content.Context;
import androidx.appcompat.app.AlertDialog;

public class Utils {

    private static Utils instance;  // متغير ثابت للكائن

    // Constructor خاص: يمنع إنشاء كائنات جديدة مباشرة
    private Utils() {}

    // Singleton: الطريقة اللي نستدعي بها الكلاس من أي مكان
    public static Utils getInstance() {
        if (instance == null) {
            instance = new Utils();
        }
        return instance;
    }

    // دالة لإظهار رسالة للمستخدم
    public void showMessageDialog(Context context, String message) {
        new AlertDialog.Builder(context)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }
}