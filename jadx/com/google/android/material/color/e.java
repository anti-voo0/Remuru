package com.google.android.material.color;

import androidx.annotation.h1;
import androidx.annotation.o0;

/* JADX INFO: compiled from: ColorContrastOptions.java */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @h1
    private final int f78654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @h1
    private final int f78655b;

    /* JADX INFO: compiled from: ColorContrastOptions.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @h1
        private int f78656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @h1
        private int f78657b;

        @o0
        public e c() {
            return new e(this);
        }

        @o0
        @y5.a
        public b d(@h1 int i10) {
            this.f78657b = i10;
            return this;
        }

        @o0
        @y5.a
        public b e(@h1 int i10) {
            this.f78656a = i10;
            return this;
        }
    }

    @h1
    public int a() {
        return this.f78655b;
    }

    @h1
    public int b() {
        return this.f78654a;
    }

    private e(b bVar) {
        this.f78654a = bVar.f78656a;
        this.f78655b = bVar.f78657b;
    }
}