package androidx.camera.camera2.internal.compat.workaround;

import androidx.annotation.o0;
import androidx.camera.camera2.internal.compat.quirk.UseTorchAsFlashQuirk;
import androidx.camera.core.impl.t2;

/* JADX INFO: compiled from: UseTorchAsFlash.java */
/* JADX INFO: loaded from: classes.dex */
public class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f3407a;

    public b0(@o0 t2 t2Var) {
        this.f3407a = t2Var.b(UseTorchAsFlashQuirk.class);
    }

    public boolean a() {
        return this.f3407a;
    }
}