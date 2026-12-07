package com.google.android.material.resources;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.compose.ui.text.font.i1;

/* JADX INFO: compiled from: TypefaceUtils.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class h {
    private h() {
    }

    @q0
    public static Typeface a(@o0 Context context, @o0 Typeface typeface) {
        return b(context.getResources().getConfiguration(), typeface);
    }

    @q0
    public static Typeface b(@o0 Configuration configuration, @o0 Typeface typeface) {
        if (Build.VERSION.SDK_INT < 31 || androidx.compose.ui.platform.h.a(configuration) == Integer.MAX_VALUE || androidx.compose.ui.platform.h.a(configuration) == 0 || typeface == null) {
            return null;
        }
        return i1.a(typeface, o1.a.e(androidx.compose.ui.platform.h.a(configuration) + typeface.getWeight(), 1, 1000), typeface.isItalic());
    }
}