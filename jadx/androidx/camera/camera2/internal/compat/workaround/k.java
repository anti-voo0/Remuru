package androidx.camera.camera2.internal.compat.workaround;

import android.util.Size;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.core.impl.h3;

/* JADX INFO: compiled from: MaxPreviewSize.java */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final ExtraCroppingQuirk f3416a;

    public k() {
        this((ExtraCroppingQuirk) androidx.camera.camera2.internal.compat.quirk.c.b(ExtraCroppingQuirk.class));
    }

    @o0
    public Size a(@o0 Size size) {
        Size sizeE;
        ExtraCroppingQuirk extraCroppingQuirk = this.f3416a;
        return (extraCroppingQuirk == null || (sizeE = extraCroppingQuirk.e(h3.b.PRIV)) == null) ? size : sizeE.getHeight() * sizeE.getWidth() > size.getHeight() * size.getWidth() ? sizeE : size;
    }

    @m1
    k(@q0 ExtraCroppingQuirk extraCroppingQuirk) {
        this.f3416a = extraCroppingQuirk;
    }
}