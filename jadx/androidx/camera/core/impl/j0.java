package androidx.camera.core.impl;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: CameraMode.java */
/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f4542a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f4543b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f4544c = 2;

    /* JADX INFO: compiled from: CameraMode.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    private j0() {
    }

    @androidx.annotation.o0
    public static String a(int i10) {
        return i10 != 1 ? i10 != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA" : "CONCURRENT_CAMERA";
    }
}