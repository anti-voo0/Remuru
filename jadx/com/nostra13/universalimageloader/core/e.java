package com.nostra13.universalimageloader.core;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.nostra13.universalimageloader.core.download.b;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImageLoaderConfiguration.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Resources f93255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f93256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f93257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f93258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f93259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final f8.a f93260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Executor f93261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Executor f93262h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f93263i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final boolean f93264j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final int f93265k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final int f93266l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final com.nostra13.universalimageloader.core.assist.g f93267m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final com.nostra13.universalimageloader.cache.memory.c f93268n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final c8.a f93269o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final com.nostra13.universalimageloader.core.download.b f93270p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final com.nostra13.universalimageloader.core.decode.b f93271q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final com.nostra13.universalimageloader.core.c f93272r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final com.nostra13.universalimageloader.core.download.b f93273s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final com.nostra13.universalimageloader.core.download.b f93274t;

    /* JADX INFO: compiled from: ImageLoaderConfiguration.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f93275a;

        static {
            int[] iArr = new int[b.a.values().length];
            f93275a = iArr;
            try {
                iArr[b.a.HTTP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93275a[b.a.HTTPS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: ImageLoaderConfiguration.java */
    public static class b {
        public static final int C = 3;
        public static final int D = 3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f93278a;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private com.nostra13.universalimageloader.core.decode.b f93299v;
        private static final String A = "memoryCache() and memoryCacheSize() calls overlap each other";
        private static final String B = "threadPoolSize(), threadPriority() and tasksProcessingOrder() calls can overlap taskExecutor() and taskExecutorForCachedImages() calls.";

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f93276y = "diskCache(), diskCacheSize() and diskCacheFileCount calls overlap each other";

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final String f93277z = "diskCache() and diskCacheFileNameGenerator() calls overlap each other";
        public static final com.nostra13.universalimageloader.core.assist.g E = com.nostra13.universalimageloader.core.assist.g.FIFO;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f93279b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f93280c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f93281d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f93282e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private f8.a f93283f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Executor f93284g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Executor f93285h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f93286i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f93287j = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f93288k = 3;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f93289l = 3;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f93290m = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private com.nostra13.universalimageloader.core.assist.g f93291n = E;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f93292o = 0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private long f93293p = 0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f93294q = 0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private com.nostra13.universalimageloader.cache.memory.c f93295r = null;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private c8.a f93296s = null;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private d8.a f93297t = null;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private com.nostra13.universalimageloader.core.download.b f93298u = null;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private com.nostra13.universalimageloader.core.c f93300w = null;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private boolean f93301x = false;

        public b(Context context) {
            this.f93278a = context.getApplicationContext();
        }

        private void I() {
            if (this.f93284g == null) {
                this.f93284g = com.nostra13.universalimageloader.core.a.c(this.f93288k, this.f93289l, this.f93291n);
            } else {
                this.f93286i = true;
            }
            if (this.f93285h == null) {
                this.f93285h = com.nostra13.universalimageloader.core.a.c(this.f93288k, this.f93289l, this.f93291n);
            } else {
                this.f93287j = true;
            }
            if (this.f93296s == null) {
                if (this.f93297t == null) {
                    this.f93297t = new d8.b();
                }
                this.f93296s = com.nostra13.universalimageloader.core.a.b(this.f93278a, this.f93297t, this.f93293p, this.f93294q);
            }
            if (this.f93295r == null) {
                this.f93295r = com.nostra13.universalimageloader.core.a.g(this.f93278a, this.f93292o);
            }
            if (this.f93290m) {
                this.f93295r = new com.nostra13.universalimageloader.cache.memory.impl.b(this.f93295r, com.nostra13.universalimageloader.utils.e.a());
            }
            if (this.f93298u == null) {
                this.f93298u = new com.nostra13.universalimageloader.core.download.a(this.f93278a);
            }
            if (this.f93299v == null) {
                this.f93299v = new com.nostra13.universalimageloader.core.decode.a(this.f93301x);
            }
            if (this.f93300w == null) {
                this.f93300w = com.nostra13.universalimageloader.core.c.t();
            }
        }

        @Deprecated
        public b A(int i10) {
            return F(i10);
        }

        public b B(c8.a aVar) {
            if (this.f93293p > 0 || this.f93294q > 0) {
                com.nostra13.universalimageloader.utils.d.i("diskCache(), diskCacheSize() and diskCacheFileCount calls overlap each other", new Object[0]);
            }
            if (this.f93297t != null) {
                com.nostra13.universalimageloader.utils.d.i("diskCache() and diskCacheFileNameGenerator() calls overlap each other", new Object[0]);
            }
            this.f93296s = aVar;
            return this;
        }

        public b C(int i10, int i11, f8.a aVar) {
            this.f93281d = i10;
            this.f93282e = i11;
            this.f93283f = aVar;
            return this;
        }

        public b D(int i10) {
            if (i10 <= 0) {
                throw new IllegalArgumentException("maxFileCount must be a positive number");
            }
            if (this.f93296s != null) {
                com.nostra13.universalimageloader.utils.d.i("diskCache(), diskCacheSize() and diskCacheFileCount calls overlap each other", new Object[0]);
            }
            this.f93294q = i10;
            return this;
        }

        public b E(d8.a aVar) {
            if (this.f93296s != null) {
                com.nostra13.universalimageloader.utils.d.i("diskCache() and diskCacheFileNameGenerator() calls overlap each other", new Object[0]);
            }
            this.f93297t = aVar;
            return this;
        }

        public b F(int i10) {
            if (i10 <= 0) {
                throw new IllegalArgumentException("maxCacheSize must be a positive number");
            }
            if (this.f93296s != null) {
                com.nostra13.universalimageloader.utils.d.i("diskCache(), diskCacheSize() and diskCacheFileCount calls overlap each other", new Object[0]);
            }
            this.f93293p = i10;
            return this;
        }

        public b G(com.nostra13.universalimageloader.core.decode.b bVar) {
            this.f93299v = bVar;
            return this;
        }

        public b H(com.nostra13.universalimageloader.core.download.b bVar) {
            this.f93298u = bVar;
            return this;
        }

        public b J(com.nostra13.universalimageloader.cache.memory.c cVar) {
            if (this.f93292o != 0) {
                com.nostra13.universalimageloader.utils.d.i("memoryCache() and memoryCacheSize() calls overlap each other", new Object[0]);
            }
            this.f93295r = cVar;
            return this;
        }

        public b K(int i10, int i11) {
            this.f93279b = i10;
            this.f93280c = i11;
            return this;
        }

        public b L(int i10) {
            if (i10 <= 0) {
                throw new IllegalArgumentException("memoryCacheSize must be a positive number");
            }
            if (this.f93295r != null) {
                com.nostra13.universalimageloader.utils.d.i("memoryCache() and memoryCacheSize() calls overlap each other", new Object[0]);
            }
            this.f93292o = i10;
            return this;
        }

        public b M(int i10) {
            if (i10 <= 0 || i10 >= 100) {
                throw new IllegalArgumentException("availableMemoryPercent must be in range (0 < % < 100)");
            }
            if (this.f93295r != null) {
                com.nostra13.universalimageloader.utils.d.i("memoryCache() and memoryCacheSize() calls overlap each other", new Object[0]);
            }
            this.f93292o = (int) ((i10 / 100.0f) * Runtime.getRuntime().maxMemory());
            return this;
        }

        public b N(Executor executor) {
            if (this.f93288k != 3 || this.f93289l != 3 || this.f93291n != E) {
                com.nostra13.universalimageloader.utils.d.i("threadPoolSize(), threadPriority() and tasksProcessingOrder() calls can overlap taskExecutor() and taskExecutorForCachedImages() calls.", new Object[0]);
            }
            this.f93284g = executor;
            return this;
        }

        public b O(Executor executor) {
            if (this.f93288k != 3 || this.f93289l != 3 || this.f93291n != E) {
                com.nostra13.universalimageloader.utils.d.i("threadPoolSize(), threadPriority() and tasksProcessingOrder() calls can overlap taskExecutor() and taskExecutorForCachedImages() calls.", new Object[0]);
            }
            this.f93285h = executor;
            return this;
        }

        public b P(com.nostra13.universalimageloader.core.assist.g gVar) {
            if (this.f93284g != null || this.f93285h != null) {
                com.nostra13.universalimageloader.utils.d.i("threadPoolSize(), threadPriority() and tasksProcessingOrder() calls can overlap taskExecutor() and taskExecutorForCachedImages() calls.", new Object[0]);
            }
            this.f93291n = gVar;
            return this;
        }

        public b Q(int i10) {
            if (this.f93284g != null || this.f93285h != null) {
                com.nostra13.universalimageloader.utils.d.i("threadPoolSize(), threadPriority() and tasksProcessingOrder() calls can overlap taskExecutor() and taskExecutorForCachedImages() calls.", new Object[0]);
            }
            this.f93288k = i10;
            return this;
        }

        public b R(int i10) {
            if (this.f93284g != null || this.f93285h != null) {
                com.nostra13.universalimageloader.utils.d.i("threadPoolSize(), threadPriority() and tasksProcessingOrder() calls can overlap taskExecutor() and taskExecutorForCachedImages() calls.", new Object[0]);
            }
            if (i10 < 1) {
                this.f93289l = 1;
                return this;
            }
            if (i10 > 10) {
                this.f93289l = 10;
                return this;
            }
            this.f93289l = i10;
            return this;
        }

        public b S() {
            this.f93301x = true;
            return this;
        }

        public e t() {
            I();
            return new e(this, null);
        }

        public b u(com.nostra13.universalimageloader.core.c cVar) {
            this.f93300w = cVar;
            return this;
        }

        public b v() {
            this.f93290m = true;
            return this;
        }

        @Deprecated
        public b w(c8.a aVar) {
            return B(aVar);
        }

        @Deprecated
        public b x(int i10, int i11, f8.a aVar) {
            return C(i10, i11, aVar);
        }

        @Deprecated
        public b y(int i10) {
            return D(i10);
        }

        @Deprecated
        public b z(d8.a aVar) {
            return E(aVar);
        }
    }

    /* JADX INFO: compiled from: ImageLoaderConfiguration.java */
    private static class c implements com.nostra13.universalimageloader.core.download.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.nostra13.universalimageloader.core.download.b f93302a;

        public c(com.nostra13.universalimageloader.core.download.b bVar) {
            this.f93302a = bVar;
        }

        @Override // com.nostra13.universalimageloader.core.download.b
        public InputStream a(String str, Object obj) throws IOException {
            int i10 = a.f93275a[b.a.c(str).ordinal()];
            if (i10 == 1 || i10 == 2) {
                throw new IllegalStateException();
            }
            return this.f93302a.a(str, obj);
        }
    }

    /* JADX INFO: compiled from: ImageLoaderConfiguration.java */
    private static class d implements com.nostra13.universalimageloader.core.download.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.nostra13.universalimageloader.core.download.b f93303a;

        public d(com.nostra13.universalimageloader.core.download.b bVar) {
            this.f93303a = bVar;
        }

        @Override // com.nostra13.universalimageloader.core.download.b
        public InputStream a(String str, Object obj) throws IOException {
            InputStream inputStreamA = this.f93303a.a(str, obj);
            int i10 = a.f93275a[b.a.c(str).ordinal()];
            return (i10 == 1 || i10 == 2) ? new com.nostra13.universalimageloader.core.assist.c(inputStreamA) : inputStreamA;
        }
    }

    /* synthetic */ e(b bVar, a aVar) {
        this(bVar);
    }

    public static e a(Context context) {
        return new b(context).t();
    }

    com.nostra13.universalimageloader.core.assist.e b() {
        DisplayMetrics displayMetrics = this.f93255a.getDisplayMetrics();
        int i10 = this.f93256b;
        if (i10 <= 0) {
            i10 = displayMetrics.widthPixels;
        }
        int i11 = this.f93257c;
        if (i11 <= 0) {
            i11 = displayMetrics.heightPixels;
        }
        return new com.nostra13.universalimageloader.core.assist.e(i10, i11);
    }

    private e(b bVar) {
        this.f93255a = bVar.f93278a.getResources();
        this.f93256b = bVar.f93279b;
        this.f93257c = bVar.f93280c;
        this.f93258d = bVar.f93281d;
        this.f93259e = bVar.f93282e;
        this.f93260f = bVar.f93283f;
        this.f93261g = bVar.f93284g;
        this.f93262h = bVar.f93285h;
        this.f93265k = bVar.f93288k;
        this.f93266l = bVar.f93289l;
        this.f93267m = bVar.f93291n;
        this.f93269o = bVar.f93296s;
        this.f93268n = bVar.f93295r;
        this.f93272r = bVar.f93300w;
        com.nostra13.universalimageloader.core.download.b bVar2 = bVar.f93298u;
        this.f93270p = bVar2;
        this.f93271q = bVar.f93299v;
        this.f93263i = bVar.f93286i;
        this.f93264j = bVar.f93287j;
        this.f93273s = new c(bVar2);
        this.f93274t = new d(bVar2);
        com.nostra13.universalimageloader.utils.d.j(bVar.f93301x);
    }
}