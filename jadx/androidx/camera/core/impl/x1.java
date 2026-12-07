package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: compiled from: ImmediateSurface.java */
/* JADX INFO: loaded from: classes.dex */
public final class x1 extends DeferrableSurface {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Surface f4938p;

    public x1(@androidx.annotation.o0 Surface surface, @androidx.annotation.o0 Size size, int i10) {
        super(size, i10);
        this.f4938p = surface;
    }

    @Override // androidx.camera.core.impl.DeferrableSurface
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Surface> p() {
        return androidx.camera.core.impl.utils.futures.n.p(this.f4938p);
    }

    public x1(@androidx.annotation.o0 Surface surface) {
        this.f4938p = surface;
    }
}