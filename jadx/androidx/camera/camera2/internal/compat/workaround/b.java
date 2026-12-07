package androidx.camera.camera2.internal.compat.workaround;

import androidx.annotation.o0;
import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.core.impl.t2;

/* JADX INFO: compiled from: AutoFlashAEModeDisabler.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f3405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3406b;

    public b(@o0 t2 t2Var) {
        this.f3405a = t2Var.b(ImageCaptureFailWithAutoFlashQuirk.class);
        this.f3406b = androidx.camera.camera2.internal.compat.quirk.c.b(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) != null;
    }

    public int a(int i10) {
        if ((this.f3405a || this.f3406b) && i10 == 2) {
            return 1;
        }
        return i10;
    }
}