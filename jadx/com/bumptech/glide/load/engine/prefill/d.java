package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;
import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.collection.j0;
import com.bumptech.glide.util.k;

/* JADX INFO: compiled from: PreFillType.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m1
    static final Bitmap.Config f75438e = Bitmap.Config.RGB_565;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f75439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f75440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bitmap.Config f75441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f75442d;

    /* JADX INFO: compiled from: PreFillType.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f75443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f75444b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap.Config f75445c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f75446d;

        public a(int i10) {
            this(i10, i10);
        }

        d a() {
            return new d(this.f75443a, this.f75444b, this.f75445c, this.f75446d);
        }

        Bitmap.Config b() {
            return this.f75445c;
        }

        public a c(@q0 Bitmap.Config config) {
            this.f75445c = config;
            return this;
        }

        public a d(int i10) {
            if (i10 <= 0) {
                throw new IllegalArgumentException("Weight must be > 0");
            }
            this.f75446d = i10;
            return this;
        }

        public a(int i10, int i11) {
            this.f75446d = 1;
            if (i10 <= 0) {
                throw new IllegalArgumentException("Width must be > 0");
            }
            if (i11 <= 0) {
                throw new IllegalArgumentException("Height must be > 0");
            }
            this.f75443a = i10;
            this.f75444b = i11;
        }
    }

    d(int i10, int i11, Bitmap.Config config, int i12) {
        k.e(config, "Config must not be null");
        this.f75441c = config;
        this.f75439a = i10;
        this.f75440b = i11;
        this.f75442d = i12;
    }

    Bitmap.Config a() {
        return this.f75441c;
    }

    int b() {
        return this.f75440b;
    }

    int c() {
        return this.f75442d;
    }

    int d() {
        return this.f75439a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f75440b == dVar.f75440b && this.f75439a == dVar.f75439a && this.f75442d == dVar.f75442d && this.f75441c == dVar.f75441c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f75441c.hashCode() + (((this.f75439a * 31) + this.f75440b) * 31)) * 31) + this.f75442d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("PreFillSize{width=");
        sb2.append(this.f75439a);
        sb2.append(", height=");
        sb2.append(this.f75440b);
        sb2.append(", config=");
        sb2.append(this.f75441c);
        sb2.append(", weight=");
        return j0.a(sb2, this.f75442d, '}');
    }
}