package androidx.camera.core.resolutionselector;

import androidx.annotation.c1;
import androidx.annotation.o0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: AspectRatioStrategy.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f5533c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f5534d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public static final a f5535e = new a(0, 1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public static final a f5536f = new a(1, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5538b;

    /* JADX INFO: renamed from: androidx.camera.core.resolutionselector.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AspectRatioStrategy.java */
    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0022a {
    }

    public a(int i10, int i11) {
        this.f5537a = i10;
        this.f5538b = i11;
    }

    public int a() {
        return this.f5538b;
    }

    public int b() {
        return this.f5537a;
    }
}