package androidx.camera.core.impl;

import android.util.ArrayMap;
import android.util.Pair;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: TagBundle.java */
/* JADX INFO: loaded from: classes.dex */
public class j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Map<String, Object> f4550a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f4548c = "android.hardware.camera2.CaptureRequest.setTag.";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f4549d = "android.hardware.camera2.CaptureRequest.setTag.CX";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j3 f4547b = new j3(new ArrayMap());

    protected j3(@androidx.annotation.o0 Map<String, Object> map) {
        this.f4550a = map;
    }

    @androidx.annotation.o0
    public static j3 a(@androidx.annotation.o0 Pair<String, Object> pair) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put((String) pair.first, pair.second);
        return new j3(arrayMap);
    }

    @androidx.annotation.o0
    public static j3 b() {
        return f4547b;
    }

    @androidx.annotation.o0
    public static j3 c(@androidx.annotation.o0 j3 j3Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : j3Var.e()) {
            arrayMap.put(str, j3Var.d(str));
        }
        return new j3(arrayMap);
    }

    @androidx.annotation.q0
    public Object d(@androidx.annotation.o0 String str) {
        return this.f4550a.get(str);
    }

    @androidx.annotation.o0
    public Set<String> e() {
        return this.f4550a.keySet();
    }

    @androidx.annotation.o0
    public final String toString() {
        return "android.hardware.camera2.CaptureRequest.setTag.CX";
    }
}