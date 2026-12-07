package androidx.media3.common;

import android.view.Surface;

/* JADX INFO: compiled from: SurfaceInfo.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class k4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Surface f48266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f48267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f48268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f48269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f48270e;

    public k4(Surface surface, int i10, int i11) {
        this(surface, i10, i11, 0, false);
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k4)) {
            return false;
        }
        k4 k4Var = (k4) obj;
        return this.f48267b == k4Var.f48267b && this.f48268c == k4Var.f48268c && this.f48269d == k4Var.f48269d && this.f48270e == k4Var.f48270e && this.f48266a.equals(k4Var.f48266a);
    }

    public int hashCode() {
        return (((((((this.f48266a.hashCode() * 31) + this.f48267b) * 31) + this.f48268c) * 31) + this.f48269d) * 31) + (this.f48270e ? 1 : 0);
    }

    public k4(Surface surface, int i10, int i11, int i12) {
        this(surface, i10, i11, i12, false);
    }

    public k4(Surface surface, int i10, int i11, int i12, boolean z10) {
        com.google.common.base.j0.e(i12 == 0 || i12 == 90 || i12 == 180 || i12 == 270, "orientationDegrees must be 0, 90, 180, or 270");
        this.f48266a = surface;
        this.f48267b = i10;
        this.f48268c = i11;
        this.f48269d = i12;
        this.f48270e = z10;
    }
}