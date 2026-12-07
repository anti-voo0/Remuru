package com.google.android.material.color;

import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import d.a;

/* JADX INFO: compiled from: HarmonizedColorsOptions.java */
/* JADX INFO: loaded from: classes4.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.n
    @o0
    private final int[] f78760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private final q f78761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.f
    private final int f78762c;

    /* JADX INFO: compiled from: HarmonizedColorsOptions.java */
    public static class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        private q f78764b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.n
        @o0
        private int[] f78763a = new int[0];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.f
        private int f78765c = a.b.J0;

        @o0
        public s d() {
            return new s(this);
        }

        @o0
        @y5.a
        public b e(@androidx.annotation.f int i10) {
            this.f78765c = i10;
            return this;
        }

        @o0
        @y5.a
        public b f(@q0 q qVar) {
            this.f78764b = qVar;
            return this;
        }

        @o0
        @y5.a
        public b g(@androidx.annotation.n @o0 int[] iArr) {
            this.f78763a = iArr;
            return this;
        }
    }

    @o0
    public static s a() {
        b bVar = new b();
        bVar.f(q.c());
        return bVar.d();
    }

    @androidx.annotation.f
    public int b() {
        return this.f78762c;
    }

    @q0
    public q c() {
        return this.f78761b;
    }

    @androidx.annotation.n
    @o0
    public int[] d() {
        return this.f78760a;
    }

    @h1
    int e(@h1 int i10) {
        q qVar = this.f78761b;
        return (qVar == null || qVar.e() == 0) ? i10 : this.f78761b.e();
    }

    private s(b bVar) {
        this.f78760a = bVar.f78763a;
        this.f78761b = bVar.f78764b;
        this.f78762c = bVar.f78765c;
    }
}