package androidx.media3.datasource.cache;

import android.net.Uri;
import androidx.annotation.q0;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.FileDataSource;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.CacheDataSink;
import androidx.media3.datasource.f1;
import androidx.media3.datasource.g1;
import androidx.media3.datasource.l1;
import androidx.media3.datasource.m1;
import androidx.media3.datasource.n;
import androidx.media3.datasource.o;
import androidx.media3.datasource.v;
import com.google.common.base.j0;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CacheDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a implements androidx.media3.datasource.o {
    public static final int A = 0;
    public static final int B = 1;
    private static final long C = 102400;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f49909w = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f49910x = 2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f49911y = 4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f49912z = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Cache f49913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.datasource.o f49914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private final androidx.media3.datasource.o f49915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.media3.datasource.o f49916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f49917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private final c f49918g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f49919h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f49920i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f49921j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @q0
    private Uri f49922k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private v f49923l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private v f49924m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @q0
    private androidx.media3.datasource.o f49925n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f49926o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f49927p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f49928q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @q0
    private g f49929r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f49930s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f49931t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f49932u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f49933v;

    /* JADX INFO: compiled from: CacheDataSource.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: CacheDataSource.java */
    public interface c {
        void a(int i10);

        void b(long j10, long j11);
    }

    /* JADX INFO: compiled from: CacheDataSource.java */
    public static final class d implements o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Cache f49934a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        private n.a f49936c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f49938e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @q0
        private o.a f49939f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @q0
        private PriorityTaskManager f49940g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f49941h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f49942i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @q0
        private c f49943j;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private o.a f49935b = new FileDataSource.a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f f49937d = f.f49959a;

        private a f(@q0 androidx.media3.datasource.o oVar, int i10, int i11) {
            androidx.media3.datasource.n nVarA;
            Cache cache = this.f49934a;
            cache.getClass();
            if (this.f49938e || oVar == null) {
                nVarA = null;
            } else {
                n.a aVar = this.f49936c;
                if (aVar != null) {
                    nVarA = aVar.a();
                } else {
                    CacheDataSink.a aVar2 = new CacheDataSink.a();
                    aVar2.c(cache);
                    nVarA = aVar2.a();
                }
            }
            return new a(cache, oVar, this.f49935b.a(), nVarA, this.f49937d, i10, this.f49940g, i11, this.f49943j);
        }

        @Override // androidx.media3.datasource.o.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a a() {
            o.a aVar = this.f49939f;
            return f(aVar != null ? aVar.a() : null, this.f49942i, this.f49941h);
        }

        public a d() {
            o.a aVar = this.f49939f;
            return f(aVar != null ? aVar.a() : null, this.f49942i | 1, -4000);
        }

        public a e() {
            return f(null, this.f49942i | 1, -4000);
        }

        @q0
        public Cache g() {
            return this.f49934a;
        }

        public f h() {
            return this.f49937d;
        }

        @q0
        public PriorityTaskManager i() {
            return this.f49940g;
        }

        @y5.a
        public d j(Cache cache) {
            this.f49934a = cache;
            return this;
        }

        @y5.a
        public d k(f fVar) {
            this.f49937d = fVar;
            return this;
        }

        @y5.a
        public d l(o.a aVar) {
            this.f49935b = aVar;
            return this;
        }

        @y5.a
        public d m(@q0 n.a aVar) {
            this.f49936c = aVar;
            this.f49938e = aVar == null;
            return this;
        }

        @y5.a
        public d n(@q0 c cVar) {
            this.f49943j = cVar;
            return this;
        }

        @y5.a
        public d o(int i10) {
            this.f49942i = i10;
            return this;
        }

        @y5.a
        public d p(@q0 o.a aVar) {
            this.f49939f = aVar;
            return this;
        }

        @y5.a
        public d q(int i10) {
            this.f49941h = i10;
            return this;
        }

        @y5.a
        public d r(@q0 PriorityTaskManager priorityTaskManager) {
            this.f49940g = priorityTaskManager;
            return this;
        }
    }

    /* JADX INFO: compiled from: CacheDataSource.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    private boolean A() {
        return this.f49925n == this.f49914c;
    }

    private boolean B() {
        return !A();
    }

    private boolean C() {
        return this.f49925n == this.f49915d;
    }

    private void D() {
        c cVar = this.f49918g;
        if (cVar == null || this.f49932u <= 0) {
            return;
        }
        cVar.b(this.f49913b.n(), this.f49932u);
        this.f49932u = 0L;
    }

    private void E(int i10) {
        c cVar = this.f49918g;
        if (cVar != null) {
            cVar.a(i10);
        }
    }

    private void F(v vVar, boolean z10) throws IOException {
        g gVarE;
        long j10;
        long jMin;
        v vVarA;
        androidx.media3.datasource.o oVar;
        String str = vVar.f50137i;
        r1.o(str);
        if (this.f49931t) {
            gVarE = null;
        } else if (this.f49919h) {
            try {
                gVarE = this.f49913b.e(str, this.f49927p, this.f49928q);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            gVarE = this.f49913b.l(str, this.f49927p, this.f49928q);
        }
        if (gVarE == null) {
            oVar = this.f49916e;
            v.b bVarA = vVar.a();
            bVarA.i(this.f49927p);
            bVarA.h(this.f49928q);
            vVarA = bVarA.a();
            j10 = -1;
        } else if (gVarE.f49963d) {
            Uri uriFromFile = Uri.fromFile(gVarE.f49964e);
            long j11 = gVarE.f49961b;
            long j12 = this.f49927p - j11;
            long jMin2 = gVarE.f49962c - j12;
            j10 = -1;
            long j13 = this.f49928q;
            if (j13 != -1) {
                jMin2 = Math.min(jMin2, j13);
            }
            v.b bVarA2 = vVar.a();
            bVarA2.j(uriFromFile);
            bVarA2.l(j11);
            bVarA2.i(j12);
            bVarA2.h(jMin2);
            vVarA = bVarA2.a();
            oVar = this.f49914c;
        } else {
            j10 = -1;
            if (gVarE.c()) {
                jMin = this.f49928q;
            } else {
                jMin = gVarE.f49962c;
                long j14 = this.f49928q;
                if (j14 != -1) {
                    jMin = Math.min(jMin, j14);
                }
            }
            v.b bVarA3 = vVar.a();
            bVarA3.i(this.f49927p);
            bVarA3.h(jMin);
            vVarA = bVarA3.a();
            oVar = this.f49915d;
            if (oVar == null) {
                oVar = this.f49916e;
                this.f49913b.o(gVarE);
                gVarE = null;
            }
        }
        this.f49933v = (this.f49931t || oVar != this.f49916e) ? Long.MAX_VALUE : this.f49927p + C;
        if (z10) {
            j0.g0(z());
            if (oVar == this.f49916e) {
                return;
            }
            try {
                u();
            } catch (Throwable th) {
                if (!gVarE.f49963d) {
                    this.f49913b.o(gVarE);
                }
                throw th;
            }
        }
        if (gVarE != null && !gVarE.f49963d) {
            this.f49929r = gVarE;
        }
        this.f49925n = oVar;
        this.f49924m = vVarA;
        this.f49926o = 0L;
        long jA = oVar.a(vVarA);
        m mVar = new m();
        if (vVarA.f50136h == j10 && jA != j10) {
            this.f49928q = jA;
            mVar.e("exo_len", this.f49927p + jA);
        }
        if (B()) {
            Uri uri = oVar.getUri();
            this.f49922k = uri;
            m.i(mVar, vVar.f50129a.equals(uri) ? null : this.f49922k);
        }
        if (C()) {
            this.f49913b.q(str, mVar);
        }
    }

    private void G(String str) throws IOException {
        this.f49928q = 0L;
        if (C()) {
            m mVar = new m();
            mVar.e("exo_len", this.f49927p);
            this.f49913b.q(str, mVar);
        }
    }

    private int H(v vVar) {
        if (this.f49920i && this.f49930s) {
            return 0;
        }
        return (this.f49921j && vVar.f50136h == -1) ? 1 : -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void u() throws IOException {
        androidx.media3.datasource.o oVar = this.f49925n;
        if (oVar == null) {
            return;
        }
        try {
            oVar.close();
        } finally {
            this.f49924m = null;
            this.f49925n = null;
            g gVar = this.f49929r;
            if (gVar != null) {
                this.f49913b.o(gVar);
                this.f49929r = null;
            }
        }
    }

    private static Uri x(Cache cache, String str, Uri uri) {
        Uri uriC = l.c(cache.b(str));
        return uriC != null ? uriC : uri;
    }

    private void y(Throwable th) {
        if (A() || (th instanceof Cache.CacheException)) {
            this.f49930s = true;
        }
    }

    private boolean z() {
        return this.f49925n == this.f49916e;
    }

    @Override // androidx.media3.datasource.o
    public long a(v vVar) throws IOException {
        try {
            String strB = this.f49917f.b(vVar);
            v.b bVarA = vVar.a();
            bVarA.g(strB);
            v vVarA = bVarA.a();
            this.f49923l = vVarA;
            this.f49922k = x(this.f49913b, strB, vVarA.f50129a);
            this.f49927p = vVar.f50135g;
            int iH = H(vVar);
            boolean z10 = iH != -1;
            this.f49931t = z10;
            if (z10) {
                E(iH);
            }
            if (this.f49931t) {
                this.f49928q = -1L;
            } else {
                long jE = l.e(this.f49913b.b(strB));
                this.f49928q = jE;
                if (jE != -1) {
                    long j10 = jE - vVar.f50135g;
                    this.f49928q = j10;
                    if (j10 < 0) {
                        throw new DataSourceException(2008);
                    }
                }
            }
            long jMin = vVar.f50136h;
            if (jMin != -1) {
                long j11 = this.f49928q;
                if (j11 != -1) {
                    jMin = Math.min(j11, jMin);
                }
                this.f49928q = jMin;
            }
            long j12 = this.f49928q;
            if (j12 > 0 || j12 == -1) {
                F(vVarA, false);
            }
            long j13 = vVar.f50136h;
            return j13 != -1 ? j13 : this.f49928q;
        } catch (Throwable th) {
            y(th);
            throw th;
        }
    }

    @Override // androidx.media3.datasource.o
    public Map<String, List<String>> b() {
        return B() ? this.f49916e.b() : Collections.EMPTY_MAP;
    }

    @Override // androidx.media3.datasource.o
    public void close() throws IOException {
        this.f49923l = null;
        this.f49922k = null;
        this.f49927p = 0L;
        D();
        try {
            u();
        } catch (Throwable th) {
            y(th);
            throw th;
        }
    }

    @Override // androidx.media3.datasource.o
    @q0
    public Uri getUri() {
        return this.f49922k;
    }

    @Override // androidx.media3.datasource.o
    public void k(m1 m1Var) {
        m1Var.getClass();
        this.f49914c.k(m1Var);
        this.f49916e.k(m1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006e, code lost:
    
        if (r17.f49926o < r13) goto L29;
     */
    @Override // androidx.media3.common.b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        long j10;
        if (i11 == 0) {
            return 0;
        }
        if (this.f49928q == 0) {
            return -1;
        }
        v vVar = this.f49923l;
        vVar.getClass();
        v vVar2 = this.f49924m;
        vVar2.getClass();
        try {
            if (this.f49927p >= this.f49933v) {
                F(vVar, true);
            }
            androidx.media3.datasource.o oVar = this.f49925n;
            oVar.getClass();
            int i12 = oVar.read(bArr, i10, i11);
            if (i12 == -1) {
                if (B()) {
                    long j11 = vVar2.f50136h;
                    if (j11 != -1) {
                        j10 = 0;
                    }
                    String str = vVar.f50137i;
                    r1.o(str);
                    G(str);
                    return i12;
                }
                j10 = 0;
                long j12 = this.f49928q;
                if (j12 <= j10) {
                    if (j12 == -1) {
                    }
                }
                u();
                F(vVar, false);
                return read(bArr, i10, i11);
            }
            if (A()) {
                this.f49932u += (long) i12;
            }
            long j13 = i12;
            this.f49927p += j13;
            this.f49926o += j13;
            long j14 = this.f49928q;
            if (j14 != -1) {
                this.f49928q = j14 - j13;
                return i12;
            }
            return i12;
        } catch (Throwable th) {
            y(th);
            throw th;
        }
    }

    public Cache v() {
        return this.f49913b;
    }

    public f w() {
        return this.f49917f;
    }

    public a(Cache cache, @q0 androidx.media3.datasource.o oVar) {
        this(cache, oVar, 0);
    }

    public a(Cache cache, @q0 androidx.media3.datasource.o oVar, int i10) {
        this(cache, oVar, new FileDataSource(), new CacheDataSink(cache, 5242880L), i10, null, null);
    }

    public a(Cache cache, @q0 androidx.media3.datasource.o oVar, androidx.media3.datasource.o oVar2, @q0 androidx.media3.datasource.n nVar, int i10, @q0 c cVar) {
        this(cache, oVar, oVar2, nVar, i10, cVar, null);
    }

    public a(Cache cache, @q0 androidx.media3.datasource.o oVar, androidx.media3.datasource.o oVar2, @q0 androidx.media3.datasource.n nVar, int i10, @q0 c cVar, @q0 f fVar) {
        this(cache, oVar, oVar2, nVar, fVar, i10, null, -1000, cVar);
    }

    private a(Cache cache, @q0 androidx.media3.datasource.o oVar, androidx.media3.datasource.o oVar2, @q0 androidx.media3.datasource.n nVar, @q0 f fVar, int i10, @q0 PriorityTaskManager priorityTaskManager, int i11, @q0 c cVar) {
        this.f49913b = cache;
        this.f49914c = oVar2;
        this.f49917f = fVar == null ? f.f49959a : fVar;
        this.f49919h = (i10 & 1) != 0;
        this.f49920i = (i10 & 2) != 0;
        this.f49921j = (i10 & 4) != 0;
        if (oVar != null) {
            oVar = priorityTaskManager != null ? new g1(oVar, priorityTaskManager, i11) : oVar;
            this.f49916e = oVar;
            this.f49915d = nVar != null ? new l1(oVar, nVar) : null;
        } else {
            this.f49916e = f1.f50061b;
            this.f49915d = null;
        }
        this.f49918g = cVar;
    }
}