package com.google.common.cache;

import com.google.common.base.b0;
import com.google.common.base.j0;
import java.util.Arrays;

/* JADX INFO: compiled from: CacheStats.java */
/* JADX INFO: loaded from: classes4.dex */
@h
@com.google.common.annotations.b
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f82124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f82125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f82126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f82127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f82128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f82129f;

    public g(long hitCount, long missCount, long loadSuccessCount, long loadExceptionCount, long totalLoadTime, long evictionCount) {
        j0.d(hitCount >= 0);
        j0.d(missCount >= 0);
        j0.d(loadSuccessCount >= 0);
        j0.d(loadExceptionCount >= 0);
        j0.d(totalLoadTime >= 0);
        j0.d(evictionCount >= 0);
        this.f82124a = hitCount;
        this.f82125b = missCount;
        this.f82126c = loadSuccessCount;
        this.f82127d = loadExceptionCount;
        this.f82128e = totalLoadTime;
        this.f82129f = evictionCount;
    }

    public double a() {
        long jX = com.google.common.math.h.x(this.f82126c, this.f82127d);
        if (jX == 0) {
            return 0.0d;
        }
        return this.f82128e / jX;
    }

    public long b() {
        return this.f82129f;
    }

    public long c() {
        return this.f82124a;
    }

    public double d() {
        long jM = m();
        if (jM == 0) {
            return 1.0d;
        }
        return this.f82124a / jM;
    }

    public long e() {
        return com.google.common.math.h.x(this.f82126c, this.f82127d);
    }

    public boolean equals(@tb.a Object object) {
        if (object instanceof g) {
            g gVar = (g) object;
            if (this.f82124a == gVar.f82124a && this.f82125b == gVar.f82125b && this.f82126c == gVar.f82126c && this.f82127d == gVar.f82127d && this.f82128e == gVar.f82128e && this.f82129f == gVar.f82129f) {
                return true;
            }
        }
        return false;
    }

    public long f() {
        return this.f82127d;
    }

    public double g() {
        long jX = com.google.common.math.h.x(this.f82126c, this.f82127d);
        if (jX == 0) {
            return 0.0d;
        }
        return this.f82127d / jX;
    }

    public long h() {
        return this.f82126c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f82124a), Long.valueOf(this.f82125b), Long.valueOf(this.f82126c), Long.valueOf(this.f82127d), Long.valueOf(this.f82128e), Long.valueOf(this.f82129f)});
    }

    public g i(g other) {
        return new g(Math.max(0L, com.google.common.math.h.A(this.f82124a, other.f82124a)), Math.max(0L, com.google.common.math.h.A(this.f82125b, other.f82125b)), Math.max(0L, com.google.common.math.h.A(this.f82126c, other.f82126c)), Math.max(0L, com.google.common.math.h.A(this.f82127d, other.f82127d)), Math.max(0L, com.google.common.math.h.A(this.f82128e, other.f82128e)), Math.max(0L, com.google.common.math.h.A(this.f82129f, other.f82129f)));
    }

    public long j() {
        return this.f82125b;
    }

    public double k() {
        long jM = m();
        if (jM == 0) {
            return 0.0d;
        }
        return this.f82125b / jM;
    }

    public g l(g other) {
        return new g(com.google.common.math.h.x(this.f82124a, other.f82124a), com.google.common.math.h.x(this.f82125b, other.f82125b), com.google.common.math.h.x(this.f82126c, other.f82126c), com.google.common.math.h.x(this.f82127d, other.f82127d), com.google.common.math.h.x(this.f82128e, other.f82128e), com.google.common.math.h.x(this.f82129f, other.f82129f));
    }

    public long m() {
        return com.google.common.math.h.x(this.f82124a, this.f82125b);
    }

    public long n() {
        return this.f82128e;
    }

    public String toString() {
        b0.b bVarC = com.google.common.base.b0.c(this);
        bVarC.e("hitCount", this.f82124a);
        bVarC.e("missCount", this.f82125b);
        bVarC.e("loadSuccessCount", this.f82126c);
        bVarC.e("loadExceptionCount", this.f82127d);
        bVarC.e("totalLoadTime", this.f82128e);
        bVarC.e("evictionCount", this.f82129f);
        return bVarC.toString();
    }
}