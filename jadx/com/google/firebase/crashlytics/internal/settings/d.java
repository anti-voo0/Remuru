package com.google.firebase.crashlytics.internal.settings;

/* JADX INFO: compiled from: Settings.java */
/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f89270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f89271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f89272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f89273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f89274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f89275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f89276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f89277h;

    /* JADX INFO: compiled from: Settings.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f89278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f89279b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f89280c;

        public a(boolean z10, boolean z11, boolean z12) {
            this.f89278a = z10;
            this.f89279b = z11;
            this.f89280c = z12;
        }
    }

    /* JADX INFO: compiled from: Settings.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f89281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f89282b;

        public b(int i10, int i11) {
            this.f89281a = i10;
            this.f89282b = i11;
        }
    }

    public d(long j10, b bVar, a aVar, int i10, int i11, double d10, double d11, int i12) {
        this.f89272c = j10;
        this.f89270a = bVar;
        this.f89271b = aVar;
        this.f89273d = i10;
        this.f89274e = i11;
        this.f89275f = d10;
        this.f89276g = d11;
        this.f89277h = i12;
    }

    public boolean a(long j10) {
        return this.f89272c < j10;
    }
}