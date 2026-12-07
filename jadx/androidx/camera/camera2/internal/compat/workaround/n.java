package androidx.camera.camera2.internal.compat.workaround;

import androidx.annotation.o0;
import androidx.camera.camera2.internal.compat.quirk.AutoFlashUnderExposedQuirk;
import androidx.camera.core.impl.t2;

/* JADX INFO: compiled from: OverrideAeModeForStillCapture.java */
/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f3422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3423b = false;

    public n(@o0 t2 t2Var) {
        this.f3422a = t2Var.c(AutoFlashUnderExposedQuirk.class) != null;
    }

    public void a() {
        this.f3423b = false;
    }

    public void b() {
        this.f3423b = true;
    }

    public boolean c(int i10) {
        return this.f3423b && i10 == 0 && this.f3422a;
    }
}