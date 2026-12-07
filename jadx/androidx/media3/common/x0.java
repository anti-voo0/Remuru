package androidx.media3.common;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: HeartRating.java */
/* JADX INFO: loaded from: classes3.dex */
public final class x0 extends p1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f49167j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f49168k = androidx.media3.common.util.r1.k1(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f49169l = Integer.toString(2, 36);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f49170h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f49171i;

    public x0() {
        this.f49170h = false;
        this.f49171i = false;
    }

    @androidx.media3.common.util.h1
    public static x0 d(Bundle bundle) {
        com.google.common.base.j0.d(bundle.getInt(p1.f48556g, -1) == 0);
        return bundle.getBoolean(f49168k, false) ? new x0(bundle.getBoolean(f49169l, false)) : new x0();
    }

    @Override // androidx.media3.common.p1
    public boolean b() {
        return this.f49170h;
    }

    @Override // androidx.media3.common.p1
    @androidx.media3.common.util.h1
    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(p1.f48556g, 0);
        bundle.putBoolean(f49168k, this.f49170h);
        bundle.putBoolean(f49169l, this.f49171i);
        return bundle;
    }

    public boolean e() {
        return this.f49171i;
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return this.f49171i == x0Var.f49171i && this.f49170h == x0Var.f49170h;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f49170h), Boolean.valueOf(this.f49171i));
    }

    public x0(boolean z10) {
        this.f49170h = true;
        this.f49171i = z10;
    }
}