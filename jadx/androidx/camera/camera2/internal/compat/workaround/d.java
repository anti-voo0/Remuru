package androidx.camera.camera2.internal.compat.workaround;

import android.util.Size;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;

/* JADX INFO: compiled from: DisplaySizeCorrector.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final SmallDisplaySizeQuirk f3408a = (SmallDisplaySizeQuirk) androidx.camera.camera2.internal.compat.quirk.c.b(SmallDisplaySizeQuirk.class);

    @q0
    public Size a() {
        SmallDisplaySizeQuirk smallDisplaySizeQuirk = this.f3408a;
        if (smallDisplaySizeQuirk != null) {
            return smallDisplaySizeQuirk.e();
        }
        return null;
    }
}