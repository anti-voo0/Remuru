package androidx.camera.camera2.internal.compat.workaround;

import androidx.annotation.o0;
import androidx.camera.camera2.internal.compat.quirk.Preview3AThreadCrashQuirk;
import androidx.camera.core.impl.t2;

/* JADX INFO: compiled from: SessionResetPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f3435a;

    public u(@o0 t2 t2Var) {
        this.f3435a = t2Var.b(Preview3AThreadCrashQuirk.class);
    }

    public boolean a() {
        return this.f3435a;
    }
}