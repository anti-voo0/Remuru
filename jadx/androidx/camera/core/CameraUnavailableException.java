package androidx.camera.core;

import androidx.annotation.c1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public class CameraUnavailableException extends Exception {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f4101b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f4102c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f4103d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f4104e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f4105f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f4106g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f4107h = 6;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4108a;

    @androidx.annotation.c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public CameraUnavailableException(int i10) {
        this.f4108a = i10;
    }

    public int a() {
        return this.f4108a;
    }

    public CameraUnavailableException(int i10, @androidx.annotation.q0 String str) {
        super(str);
        this.f4108a = i10;
    }

    public CameraUnavailableException(int i10, @androidx.annotation.q0 String str, @androidx.annotation.q0 Throwable th) {
        super(str, th);
        this.f4108a = i10;
    }

    public CameraUnavailableException(int i10, @androidx.annotation.q0 Throwable th) {
        super(th);
        this.f4108a = i10;
    }
}