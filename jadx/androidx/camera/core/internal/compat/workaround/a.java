package androidx.camera.core.internal.compat.workaround;

import androidx.camera.core.internal.compat.quirk.CaptureFailedRetryQuirk;

/* JADX INFO: compiled from: CaptureFailedRetryEnabler.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CaptureFailedRetryQuirk f5033a = (CaptureFailedRetryQuirk) androidx.camera.core.internal.compat.quirk.b.b(CaptureFailedRetryQuirk.class);

    public int a() {
        return this.f5033a == null ? 0 : 1;
    }
}