package androidx.media3.common;

import android.os.Bundle;

/* JADX INFO: compiled from: Rating.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final float f48550a = -1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f48551b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f48552c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f48553d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f48554e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f48555f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f48556g = androidx.media3.common.util.r1.k1(0);

    p1() {
    }

    @androidx.media3.common.util.h1
    public static p1 a(Bundle bundle) {
        int i10 = bundle.getInt(f48556g, -1);
        if (i10 == 0) {
            return x0.d(bundle);
        }
        if (i10 == 1) {
            return k1.d(bundle);
        }
        if (i10 == 2) {
            return j4.d(bundle);
        }
        if (i10 == 3) {
            return l4.d(bundle);
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Unknown RatingType: ", i10));
    }

    public abstract boolean b();

    @androidx.media3.common.util.h1
    public abstract Bundle c();
}