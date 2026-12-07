package androidx.camera.core;

import androidx.annotation.c1;

/* JADX INFO: compiled from: FocusMeteringResult.java */
/* JADX INFO: loaded from: classes.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f5778a;

    private y0(boolean z10) {
        this.f5778a = z10;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public static y0 a(boolean z10) {
        return new y0(z10);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public static y0 b() {
        return new y0(false);
    }

    public boolean c() {
        return this.f5778a;
    }
}