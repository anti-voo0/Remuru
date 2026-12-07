package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.x0;

/* JADX INFO: compiled from: WindowUtils.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class h0 {

    /* JADX INFO: compiled from: WindowUtils.java */
    private static class a {
        private a() {
        }

        @o0
        static Rect a(@o0 WindowManager windowManager) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            Rect rect = new Rect();
            rect.right = point.x;
            rect.bottom = point.y;
            return rect;
        }
    }

    /* JADX INFO: compiled from: WindowUtils.java */
    @x0(api = 30)
    private static class b {
        private b() {
        }

        @o0
        static Rect a(@o0 WindowManager windowManager) {
            return androidx.compose.ui.window.s.a(androidx.compose.ui.window.r.a(windowManager));
        }
    }

    private h0() {
    }

    @o0
    public static Rect a(@o0 Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        return Build.VERSION.SDK_INT >= 30 ? b.a(windowManager) : a.a(windowManager);
    }
}