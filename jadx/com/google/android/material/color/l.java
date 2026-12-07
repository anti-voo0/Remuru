package com.google.android.material.color;

import android.content.Context;
import android.os.Build;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.material.color.v;
import java.util.Map;

/* JADX INFO: compiled from: ColorResourcesOverride.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public interface l {
    @q0
    static l c() {
        int i10 = Build.VERSION.SDK_INT;
        if ((30 > i10 || i10 > 33) && i10 < 34) {
            return null;
        }
        return v.b.f78991a;
    }

    @o0
    Context a(@o0 Context context, @o0 Map<Integer, Integer> map);

    boolean b(@o0 Context context, @o0 Map<Integer, Integer> map);
}