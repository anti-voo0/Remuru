package androidx.media3.common;

import android.os.Bundle;

/* JADX INFO: compiled from: VideoSize.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b5 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f47835e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f47836f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f47837g = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b5 f47838h = new b5(0, 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f47839i = androidx.media3.common.util.r1.k1(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f47840j = Integer.toString(1, 36);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f47841k = Integer.toString(3, 36);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.g0(from = 0)
    public final int f47842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.g0(from = 0)
    public final int f47843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.g0(from = 0, to = 359)
    @Deprecated
    public final int f47844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.x(from = 0.0d, fromInclusive = false)
    public final float f47845d;

    @androidx.media3.common.util.h1
    public b5(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11) {
        this(i10, i11, 1.0f);
    }

    @androidx.media3.common.util.h1
    public static b5 a(Bundle bundle) {
        return new b5(bundle.getInt(f47839i, 0), bundle.getInt(f47840j, 0), bundle.getFloat(f47841k, 1.0f));
    }

    @androidx.media3.common.util.h1
    public Bundle b() {
        Bundle bundle = new Bundle();
        int i10 = this.f47842a;
        if (i10 != 0) {
            bundle.putInt(f47839i, i10);
        }
        int i11 = this.f47843b;
        if (i11 != 0) {
            bundle.putInt(f47840j, i11);
        }
        float f10 = this.f47845d;
        if (f10 != 1.0f) {
            bundle.putFloat(f47841k, f10);
        }
        return bundle;
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b5) {
            b5 b5Var = (b5) obj;
            if (this.f47842a == b5Var.f47842a && this.f47843b == b5Var.f47843b && this.f47845d == b5Var.f47845d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Float.floatToRawIntBits(this.f47845d) + ((((217 + this.f47842a) * 31) + this.f47843b) * 31);
    }

    @androidx.media3.common.util.h1
    public b5(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11, @androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10) {
        this.f47842a = i10;
        this.f47843b = i11;
        this.f47844c = 0;
        this.f47845d = f10;
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public b5(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11, @androidx.annotation.g0(from = 0, to = 359) int i12, @androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10) {
        this(i10, i11, f10);
    }
}