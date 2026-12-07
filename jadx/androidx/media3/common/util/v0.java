package androidx.media3.common.util;

import android.os.Bundle;

/* JADX INFO: compiled from: Size.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v0 f49064c = new v0(-1, -1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final v0 f49065d = new v0(0, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f49066e = r1.k1(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f49067f = Integer.toString(1, 36);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f49068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f49069b;

    public v0(int i10, int i11) {
        com.google.common.base.j0.d((i10 == -1 || i10 >= 0) && (i11 == -1 || i11 >= 0));
        this.f49068a = i10;
        this.f49069b = i11;
    }

    @h1
    public static v0 a(Bundle bundle) {
        return new v0(bundle.getInt(f49066e, -1), bundle.getInt(f49067f, -1));
    }

    public int b() {
        return this.f49069b;
    }

    public int c() {
        return this.f49068a;
    }

    @h1
    public Bundle d() {
        Bundle bundle = new Bundle();
        bundle.putInt(f49066e, this.f49068a);
        bundle.putInt(f49067f, this.f49069b);
        return bundle;
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof v0) {
            v0 v0Var = (v0) obj;
            if (this.f49068a == v0Var.f49068a && this.f49069b == v0Var.f49069b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.f49069b;
        int i11 = this.f49068a;
        return i10 ^ ((i11 >>> 16) | (i11 << 16));
    }

    public String toString() {
        return this.f49068a + "x" + this.f49069b;
    }
}