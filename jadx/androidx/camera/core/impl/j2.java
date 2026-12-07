package androidx.camera.core.impl;

import android.util.ArrayMap;
import java.util.Map;

/* JADX INFO: compiled from: MutableTagBundle.java */
/* JADX INFO: loaded from: classes.dex */
public class j2 extends j3 {
    private j2(Map<String, Object> map) {
        super(map);
    }

    @androidx.annotation.o0
    public static j2 g() {
        return new j2(new ArrayMap());
    }

    @androidx.annotation.o0
    public static j2 h(@androidx.annotation.o0 j3 j3Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : j3Var.e()) {
            arrayMap.put(str, j3Var.d(str));
        }
        return new j2(arrayMap);
    }

    public void f(@androidx.annotation.o0 j3 j3Var) {
        Map<String, Object> map;
        Map<String, Object> map2 = this.f4550a;
        if (map2 == null || (map = j3Var.f4550a) == null) {
            return;
        }
        map2.putAll(map);
    }

    public void i(@androidx.annotation.o0 String str, @androidx.annotation.o0 Object obj) {
        this.f4550a.put(str, obj);
    }
}