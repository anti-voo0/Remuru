package androidx.media3.common;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: StarRating.java */
/* JADX INFO: loaded from: classes3.dex */
public final class j4 extends p1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f48254j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f48255k = 5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f48256l = androidx.media3.common.util.r1.k1(1);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f48257m = Integer.toString(2, 36);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.g0(from = 1)
    private final int f48258h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f48259i;

    public j4(@androidx.annotation.g0(from = 1) int i10) {
        com.google.common.base.j0.e(i10 > 0, "maxStars must be a positive integer");
        this.f48258h = i10;
        this.f48259i = -1.0f;
    }

    @androidx.media3.common.util.h1
    public static j4 d(Bundle bundle) {
        com.google.common.base.j0.d(bundle.getInt(p1.f48556g, -1) == 2);
        int i10 = bundle.getInt(f48256l, 5);
        float f10 = bundle.getFloat(f48257m, -1.0f);
        return f10 == -1.0f ? new j4(i10) : new j4(i10, f10);
    }

    @Override // androidx.media3.common.p1
    public boolean b() {
        return this.f48259i != -1.0f;
    }

    @Override // androidx.media3.common.p1
    @androidx.media3.common.util.h1
    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(p1.f48556g, 2);
        bundle.putInt(f48256l, this.f48258h);
        bundle.putFloat(f48257m, this.f48259i);
        return bundle;
    }

    @androidx.annotation.g0(from = 1)
    public int e() {
        return this.f48258h;
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (!(obj instanceof j4)) {
            return false;
        }
        j4 j4Var = (j4) obj;
        return this.f48258h == j4Var.f48258h && this.f48259i == j4Var.f48259i;
    }

    public float f() {
        return this.f48259i;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f48258h), Float.valueOf(this.f48259i));
    }

    public j4(@androidx.annotation.g0(from = 1) int i10, @androidx.annotation.x(from = 0.0d) float f10) {
        boolean z10 = false;
        com.google.common.base.j0.e(i10 > 0, "maxStars must be a positive integer");
        if (f10 >= 0.0f && f10 <= i10) {
            z10 = true;
        }
        com.google.common.base.j0.e(z10, "starRating is out of range [0, maxStars]");
        this.f48258h = i10;
        this.f48259i = f10;
    }
}