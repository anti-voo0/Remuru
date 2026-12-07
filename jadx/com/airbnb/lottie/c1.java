package com.airbnb.lottie;

import java.util.Arrays;

/* JADX INFO: compiled from: LottieResult.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c1<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.q0
    private final V f69995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private final Throwable f69996b;

    public c1(V v10) {
        this.f69995a = v10;
        this.f69996b = null;
    }

    @androidx.annotation.q0
    public Throwable a() {
        return this.f69996b;
    }

    @androidx.annotation.q0
    public V b() {
        return this.f69995a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        V v10 = this.f69995a;
        if (v10 != null && v10.equals(c1Var.f69995a)) {
            return true;
        }
        Throwable th = this.f69996b;
        if (th == null || c1Var.f69996b == null) {
            return false;
        }
        return th.toString().equals(this.f69996b.toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f69995a, this.f69996b});
    }

    public c1(Throwable th) {
        this.f69996b = th;
        this.f69995a = null;
    }
}