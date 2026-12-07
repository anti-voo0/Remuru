package androidx.media3.common;

import android.os.Bundle;

/* JADX INFO: compiled from: PlaybackParameters.java */
/* JADX INFO: loaded from: classes3.dex */
public final class l1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l1 f48271d = new l1(1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f48272e = androidx.media3.common.util.r1.k1(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f48273f = Integer.toString(1, 36);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f48274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f48275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f48276c;

    public l1(@androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10) {
        this(f10, 1.0f);
    }

    @androidx.media3.common.util.h1
    public static l1 a(Bundle bundle) {
        return new l1(bundle.getFloat(f48272e, 1.0f), bundle.getFloat(f48273f, 1.0f));
    }

    @androidx.media3.common.util.h1
    public long b(long j10) {
        return j10 * ((long) this.f48276c);
    }

    @androidx.media3.common.util.h1
    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putFloat(f48272e, this.f48274a);
        bundle.putFloat(f48273f, this.f48275b);
        return bundle;
    }

    @androidx.annotation.j
    @androidx.media3.common.util.h1
    public l1 d(@androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10) {
        return new l1(this.f48274a, f10);
    }

    @androidx.annotation.j
    public l1 e(@androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10) {
        return new l1(f10, this.f48275b);
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l1.class == obj.getClass()) {
            l1 l1Var = (l1) obj;
            if (this.f48274a == l1Var.f48274a && this.f48275b == l1Var.f48275b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Float.floatToRawIntBits(this.f48275b) + ((Float.floatToRawIntBits(this.f48274a) + 527) * 31);
    }

    public String toString() {
        return androidx.media3.common.util.r1.V("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f48274a), Float.valueOf(this.f48275b));
    }

    public l1(@androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10, @androidx.annotation.x(from = 0.0d, fromInclusive = false) float f11) {
        com.google.common.base.j0.d(f10 > 0.0f);
        com.google.common.base.j0.d(f11 > 0.0f);
        this.f48274a = f10;
        this.f48275b = f11;
        this.f48276c = Math.round(f10 * 1000.0f);
    }
}