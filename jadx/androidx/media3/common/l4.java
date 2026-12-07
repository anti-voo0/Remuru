package androidx.media3.common;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: ThumbRating.java */
/* JADX INFO: loaded from: classes3.dex */
public final class l4 extends p1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f48279j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f48280k = androidx.media3.common.util.r1.k1(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f48281l = Integer.toString(2, 36);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f48282h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f48283i;

    public l4() {
        this.f48282h = false;
        this.f48283i = false;
    }

    @androidx.media3.common.util.h1
    public static l4 d(Bundle bundle) {
        com.google.common.base.j0.d(bundle.getInt(p1.f48556g, -1) == 3);
        return bundle.getBoolean(f48280k, false) ? new l4(bundle.getBoolean(f48281l, false)) : new l4();
    }

    @Override // androidx.media3.common.p1
    public boolean b() {
        return this.f48282h;
    }

    @Override // androidx.media3.common.p1
    @androidx.media3.common.util.h1
    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(p1.f48556g, 3);
        bundle.putBoolean(f48280k, this.f48282h);
        bundle.putBoolean(f48281l, this.f48283i);
        return bundle;
    }

    public boolean e() {
        return this.f48283i;
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (!(obj instanceof l4)) {
            return false;
        }
        l4 l4Var = (l4) obj;
        return this.f48283i == l4Var.f48283i && this.f48282h == l4Var.f48282h;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f48282h), Boolean.valueOf(this.f48283i));
    }

    public l4(boolean z10) {
        this.f48282h = true;
        this.f48283i = z10;
    }
}