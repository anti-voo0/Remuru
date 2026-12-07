package androidx.camera.core.resolutionselector;

import android.util.Size;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: ResolutionStrategy.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public static final d f5549c = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f5550d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f5551e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f5552f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f5553g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f5554h = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private Size f5555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5556b;

    /* JADX INFO: compiled from: ResolutionStrategy.java */
    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    private d() {
        this.f5555a = null;
        this.f5556b = 0;
    }

    @q0
    public Size a() {
        return this.f5555a;
    }

    public int b() {
        return this.f5556b;
    }

    public d(@o0 Size size, int i10) {
        this.f5555a = size;
        this.f5556b = i10;
    }
}