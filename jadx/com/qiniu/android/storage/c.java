package com.qiniu.android.storage;

import java.io.File;

/* JADX INFO: compiled from: Configuration.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f94054t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f94055u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f94056v = 4194304;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.qiniu.android.common.f f94057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f94058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f94059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f94060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f94061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f94062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f94063g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f94064h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f94065i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f94066j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f94067k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f94068l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f94069m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f94070n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final n f94071o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final h f94072p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.qiniu.android.http.d f94073q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final com.qiniu.android.http.f f94074r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final com.qiniu.android.http.request.c f94075s;

    /* JADX INFO: compiled from: Configuration.java */
    class a implements h {
        a() {
        }

        @Override // com.qiniu.android.storage.h
        public String a(String str, File file) {
            StringBuilder sbA = androidx.camera.core.processing.util.e.a(str, "_._");
            sbA.append((Object) new StringBuffer(file.getAbsolutePath()).reverse());
            return sbA.toString();
        }

        @Override // com.qiniu.android.storage.h
        public String b(String str, String str2) {
            if (str2 == null) {
                str2 = "";
            }
            return androidx.camera.core.impl.utils.i.a(str, "_._", str2);
        }
    }

    /* JADX INFO: compiled from: Configuration.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.qiniu.android.http.request.c f94077a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.qiniu.android.common.f f94078b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private n f94079c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private h f94080d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private com.qiniu.android.http.d f94081e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f94082f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f94083g = 2097152;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f94084h = 4194304;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f94085i = 10;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f94086j = 30;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f94087k = 10;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f94088l = 1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f94089m = 500;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f94090n = false;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f94091o = true;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private com.qiniu.android.http.f f94092p = null;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f94093q = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f94094r = c.f94054t;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f94095s = 3;

        public b A(com.qiniu.android.http.d dVar) {
            this.f94081e = dVar;
            return this;
        }

        public b B(int i10) {
            this.f94084h = i10;
            return this;
        }

        public b C(n nVar) {
            this.f94079c = nVar;
            return this;
        }

        public b D(n nVar, h hVar) {
            this.f94079c = nVar;
            this.f94080d = hVar;
            return this;
        }

        public b E(com.qiniu.android.http.request.c cVar) {
            this.f94077a = cVar;
            return this;
        }

        public b F(int i10) {
            this.f94087k = i10;
            return this;
        }

        public b G(int i10) {
            this.f94094r = i10;
            return this;
        }

        public b H(int i10) {
            this.f94089m = i10;
            return this;
        }

        public b I(int i10) {
            this.f94088l = i10;
            return this;
        }

        public b J(com.qiniu.android.http.f fVar) {
            this.f94092p = fVar;
            return this;
        }

        public b K(boolean z10) {
            this.f94093q = z10;
            return this;
        }

        public b L(boolean z10) {
            this.f94082f = z10;
            return this;
        }

        public b M(int i10) {
            this.f94086j = i10;
            return this;
        }

        public b N(com.qiniu.android.common.f fVar) {
            this.f94078b = fVar;
            return this;
        }

        public b u(boolean z10) {
            this.f94090n = z10;
            return this;
        }

        public b v(boolean z10) {
            this.f94091o = z10;
            return this;
        }

        public c w() {
            return new c(this);
        }

        public b x(int i10) {
            this.f94083g = i10;
            return this;
        }

        public b y(int i10) {
            this.f94095s = i10;
            return this;
        }

        public b z(int i10) {
            this.f94085i = i10;
            return this;
        }
    }

    private h a(h hVar) {
        return hVar == null ? new a() : hVar;
    }

    private c(b bVar) {
        this.f94075s = bVar.f94077a;
        this.f94066j = bVar.f94093q;
        this.f94067k = bVar.f94094r;
        this.f94068l = bVar.f94095s;
        if (bVar.f94094r == f94054t) {
            if (bVar.f94083g < 1024) {
                bVar.f94083g = 1024;
            }
        } else if (bVar.f94094r == f94055u && bVar.f94083g < 1048576) {
            bVar.f94083g = 1048576;
        }
        this.f94058b = bVar.f94083g;
        this.f94059c = bVar.f94084h;
        this.f94062f = bVar.f94085i;
        this.f94063g = bVar.f94086j;
        this.f94064h = bVar.f94087k;
        this.f94071o = bVar.f94079c;
        this.f94072p = a(bVar.f94080d);
        this.f94060d = bVar.f94088l;
        this.f94061e = bVar.f94089m;
        this.f94070n = bVar.f94091o;
        this.f94069m = bVar.f94090n;
        this.f94073q = bVar.f94081e;
        this.f94074r = bVar.f94092p;
        this.f94065i = bVar.f94082f;
        this.f94057a = bVar.f94078b != null ? bVar.f94078b : new com.qiniu.android.common.a();
    }
}