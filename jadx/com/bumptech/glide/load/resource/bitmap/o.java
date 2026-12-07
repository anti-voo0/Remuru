package com.bumptech.glide.load.resource.bitmap;

/* JADX INFO: compiled from: DownsampleStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f75729a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f75730b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f75731c = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f75732d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f75733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o f75734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final o f75735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.bumptech.glide.load.h<o> f75736h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final boolean f75737i;

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class a extends o {
        a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.o
        public g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.o
        public float b(int i10, int i11, int i12, int i13) {
            if (Math.min(i11 / i13, i10 / i12) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r1);
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class b extends o {
        b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.o
        public g a(int i10, int i11, int i12, int i13) {
            return g.MEMORY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.o
        public float b(int i10, int i11, int i12, int i13) {
            int iCeil = (int) Math.ceil(Math.max(i11 / i13, i10 / i12));
            return 1.0f / (r2 << (Math.max(1, Integer.highestOneBit(iCeil)) >= iCeil ? 0 : 1));
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class c extends o {
        c() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.o
        public g a(int i10, int i11, int i12, int i13) {
            return b(i10, i11, i12, i13) == 1.0f ? g.QUALITY : o.f75731c.a(i10, i11, i12, i13);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.o
        public float b(int i10, int i11, int i12, int i13) {
            return Math.min(1.0f, o.f75731c.b(i10, i11, i12, i13));
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class d extends o {
        d() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.o
        public g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.o
        public float b(int i10, int i11, int i12, int i13) {
            return Math.max(i12 / i10, i13 / i11);
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class e extends o {
        e() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.o
        public g a(int i10, int i11, int i12, int i13) {
            return o.f75737i ? g.QUALITY : g.MEMORY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.o
        public float b(int i10, int i11, int i12, int i13) {
            if (o.f75737i) {
                return Math.min(i12 / i10, i13 / i11);
            }
            if (Math.max(i11 / i13, i10 / i12) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r2);
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class f extends o {
        f() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.o
        public g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.o
        public float b(int i10, int i11, int i12, int i13) {
            return 1.0f;
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    public enum g {
        MEMORY,
        QUALITY
    }

    static {
        d dVar = new d();
        f75733e = dVar;
        f75734f = new f();
        f75735g = dVar;
        f75736h = com.bumptech.glide.load.h.g("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", dVar);
        f75737i = true;
    }

    public abstract g a(int i10, int i11, int i12, int i13);

    public abstract float b(int i10, int i11, int i12, int i13);
}