package androidx.camera.core.impl;

import android.view.Surface;

/* JADX INFO: compiled from: SessionProcessorSurface.java */
/* JADX INFO: loaded from: classes.dex */
public final class c3 extends DeferrableSurface {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Surface f4467p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f4468q;

    public c3(@androidx.annotation.o0 Surface surface, int i10) {
        this.f4467p = surface;
        this.f4468q = i10;
    }

    @Override // androidx.camera.core.impl.DeferrableSurface
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Surface> p() {
        return androidx.camera.core.impl.utils.futures.n.p(this.f4467p);
    }

    public int r() {
        return this.f4468q;
    }
}