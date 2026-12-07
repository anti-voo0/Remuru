package androidx.media3.common;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: PercentageRating.java */
/* JADX INFO: loaded from: classes3.dex */
public final class k1 extends p1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f48260i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f48261j = androidx.media3.common.util.r1.k1(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f48262h;

    public k1() {
        this.f48262h = -1.0f;
    }

    @androidx.media3.common.util.h1
    public static k1 d(Bundle bundle) {
        com.google.common.base.j0.d(bundle.getInt(p1.f48556g, -1) == 1);
        float f10 = bundle.getFloat(f48261j, -1.0f);
        return f10 == -1.0f ? new k1() : new k1(f10);
    }

    @Override // androidx.media3.common.p1
    public boolean b() {
        return this.f48262h != -1.0f;
    }

    @Override // androidx.media3.common.p1
    @androidx.media3.common.util.h1
    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(p1.f48556g, 1);
        bundle.putFloat(f48261j, this.f48262h);
        return bundle;
    }

    public float e() {
        return this.f48262h;
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        return (obj instanceof k1) && this.f48262h == ((k1) obj).f48262h;
    }

    public int hashCode() {
        return Objects.hash(Float.valueOf(this.f48262h));
    }

    public k1(@androidx.annotation.x(from = 0.0d, to = c0.i1.f67289o) float f10) {
        com.google.common.base.j0.e(f10 >= 0.0f && f10 <= 100.0f, "percent must be in the range of [0, 100]");
        this.f48262h = f10;
    }
}