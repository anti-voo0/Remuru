package com.nostra13.universalimageloader.core;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.os.Handler;

/* JADX INFO: compiled from: DisplayImageOptions.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f93150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f93151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f93152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Drawable f93153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Drawable f93154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Drawable f93155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f93156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f93157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f93158i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.nostra13.universalimageloader.core.assist.d f93159j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final BitmapFactory.Options f93160k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f93161l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f93162m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Object f93163n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final f8.a f93164o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final f8.a f93165p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.nostra13.universalimageloader.core.display.a f93166q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Handler f93167r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f93168s;

    /* JADX INFO: compiled from: DisplayImageOptions.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f93169a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f93170b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f93171c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Drawable f93172d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Drawable f93173e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Drawable f93174f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f93175g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f93176h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f93177i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private com.nostra13.universalimageloader.core.assist.d f93178j = com.nostra13.universalimageloader.core.assist.d.IN_SAMPLE_POWER_OF_2;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private BitmapFactory.Options f93179k = new BitmapFactory.Options();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f93180l = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f93181m = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private Object f93182n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private f8.a f93183o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private f8.a f93184p = null;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private com.nostra13.universalimageloader.core.display.a f93185q = new com.nostra13.universalimageloader.core.display.f();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Handler f93186r = null;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f93187s = false;

        public b A(c cVar) {
            this.f93169a = cVar.f93150a;
            this.f93170b = cVar.f93151b;
            this.f93171c = cVar.f93152c;
            this.f93172d = cVar.f93153d;
            this.f93173e = cVar.f93154e;
            this.f93174f = cVar.f93155f;
            this.f93175g = cVar.f93156g;
            this.f93176h = cVar.f93157h;
            this.f93177i = cVar.f93158i;
            this.f93178j = cVar.f93159j;
            this.f93179k = cVar.f93160k;
            this.f93180l = cVar.f93161l;
            this.f93181m = cVar.f93162m;
            this.f93182n = cVar.f93163n;
            this.f93183o = cVar.f93164o;
            this.f93184p = cVar.f93165p;
            this.f93185q = cVar.f93166q;
            this.f93186r = cVar.f93167r;
            this.f93187s = cVar.f93168s;
            return this;
        }

        public b B(boolean z10) {
            this.f93181m = z10;
            return this;
        }

        public b C(BitmapFactory.Options options) {
            if (options == null) {
                throw new IllegalArgumentException("decodingOptions can't be null");
            }
            this.f93179k = options;
            return this;
        }

        public b D(int i10) {
            this.f93180l = i10;
            return this;
        }

        public b E(com.nostra13.universalimageloader.core.display.a aVar) {
            if (aVar == null) {
                throw new IllegalArgumentException("displayer can't be null");
            }
            this.f93185q = aVar;
            return this;
        }

        public b F(Object obj) {
            this.f93182n = obj;
            return this;
        }

        public b G(Handler handler) {
            this.f93186r = handler;
            return this;
        }

        public b H(com.nostra13.universalimageloader.core.assist.d dVar) {
            this.f93178j = dVar;
            return this;
        }

        public b I(f8.a aVar) {
            this.f93184p = aVar;
            return this;
        }

        public b J(f8.a aVar) {
            this.f93183o = aVar;
            return this;
        }

        public b K() {
            this.f93175g = true;
            return this;
        }

        public b L(boolean z10) {
            this.f93175g = z10;
            return this;
        }

        public b M(int i10) {
            this.f93170b = i10;
            return this;
        }

        public b N(Drawable drawable) {
            this.f93173e = drawable;
            return this;
        }

        public b O(int i10) {
            this.f93171c = i10;
            return this;
        }

        public b P(Drawable drawable) {
            this.f93174f = drawable;
            return this;
        }

        public b Q(int i10) {
            this.f93169a = i10;
            return this;
        }

        public b R(Drawable drawable) {
            this.f93172d = drawable;
            return this;
        }

        @Deprecated
        public b S(int i10) {
            this.f93169a = i10;
            return this;
        }

        b T(boolean z10) {
            this.f93187s = z10;
            return this;
        }

        public b t(Bitmap.Config config) {
            if (config == null) {
                throw new IllegalArgumentException("bitmapConfig can't be null");
            }
            this.f93179k.inPreferredConfig = config;
            return this;
        }

        public c u() {
            return new c(this);
        }

        @Deprecated
        public b v() {
            this.f93176h = true;
            return this;
        }

        public b w(boolean z10) {
            this.f93176h = z10;
            return this;
        }

        @Deprecated
        public b x() {
            return z(true);
        }

        @Deprecated
        public b y(boolean z10) {
            return z(z10);
        }

        public b z(boolean z10) {
            this.f93177i = z10;
            return this;
        }
    }

    public static c t() {
        return new b().u();
    }

    public Drawable A(Resources resources) {
        int i10 = this.f93152c;
        return i10 != 0 ? resources.getDrawable(i10) : this.f93155f;
    }

    public Drawable B(Resources resources) {
        int i10 = this.f93150a;
        return i10 != 0 ? resources.getDrawable(i10) : this.f93153d;
    }

    public com.nostra13.universalimageloader.core.assist.d C() {
        return this.f93159j;
    }

    public f8.a D() {
        return this.f93165p;
    }

    public f8.a E() {
        return this.f93164o;
    }

    public boolean F() {
        return this.f93157h;
    }

    public boolean G() {
        return this.f93158i;
    }

    public boolean H() {
        return this.f93162m;
    }

    public boolean I() {
        return this.f93156g;
    }

    boolean J() {
        return this.f93168s;
    }

    public boolean K() {
        return this.f93161l > 0;
    }

    public boolean L() {
        return this.f93165p != null;
    }

    public boolean M() {
        return this.f93164o != null;
    }

    public boolean N() {
        return (this.f93154e == null && this.f93151b == 0) ? false : true;
    }

    public boolean O() {
        return (this.f93155f == null && this.f93152c == 0) ? false : true;
    }

    public boolean P() {
        return (this.f93153d == null && this.f93150a == 0) ? false : true;
    }

    public BitmapFactory.Options u() {
        return this.f93160k;
    }

    public int v() {
        return this.f93161l;
    }

    public com.nostra13.universalimageloader.core.display.a w() {
        return this.f93166q;
    }

    public Object x() {
        return this.f93163n;
    }

    public Handler y() {
        return this.f93167r;
    }

    public Drawable z(Resources resources) {
        int i10 = this.f93151b;
        return i10 != 0 ? resources.getDrawable(i10) : this.f93154e;
    }

    private c(b bVar) {
        this.f93150a = bVar.f93169a;
        this.f93151b = bVar.f93170b;
        this.f93152c = bVar.f93171c;
        this.f93153d = bVar.f93172d;
        this.f93154e = bVar.f93173e;
        this.f93155f = bVar.f93174f;
        this.f93156g = bVar.f93175g;
        this.f93157h = bVar.f93176h;
        this.f93158i = bVar.f93177i;
        this.f93159j = bVar.f93178j;
        this.f93160k = bVar.f93179k;
        this.f93161l = bVar.f93180l;
        this.f93162m = bVar.f93181m;
        this.f93163n = bVar.f93182n;
        this.f93164o = bVar.f93183o;
        this.f93165p = bVar.f93184p;
        this.f93166q = bVar.f93185q;
        this.f93167r = bVar.f93186r;
        this.f93168s = bVar.f93187s;
    }
}