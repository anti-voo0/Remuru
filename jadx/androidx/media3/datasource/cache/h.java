package androidx.media3.datasource.cache;

import androidx.annotation.n1;
import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.datasource.v;
import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: CacheWriter.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class h {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f49966k = 131072;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.datasource.cache.a f49967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Cache f49968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f49969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f49970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f49971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private final a f49972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f49973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f49974h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f49975i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile boolean f49976j;

    /* JADX INFO: compiled from: CacheWriter.java */
    public interface a {
        void a(long j10, long j11, long j12);
    }

    public h(androidx.media3.datasource.cache.a aVar, v vVar, @q0 byte[] bArr, @q0 a aVar2) {
        this.f49967a = aVar;
        this.f49968b = aVar.v();
        this.f49969c = vVar;
        this.f49971e = bArr == null ? new byte[131072] : bArr;
        this.f49972f = aVar2;
        this.f49970d = aVar.w().b(vVar);
        this.f49973g = vVar.f50135g;
    }

    private long c() {
        long j10 = this.f49974h;
        if (j10 == -1) {
            return -1L;
        }
        return j10 - this.f49969c.f50135g;
    }

    private void d(long j10) {
        this.f49975i += j10;
        a aVar = this.f49972f;
        if (aVar != null) {
            aVar.a(c(), this.f49975i, j10);
        }
    }

    private void e(long j10) {
        if (this.f49974h == j10) {
            return;
        }
        this.f49974h = j10;
        a aVar = this.f49972f;
        if (aVar != null) {
            aVar.a(c(), this.f49975i, 0L);
        }
    }

    private long f(long j10, long j11) throws Exception {
        long jA;
        boolean z10 = true;
        boolean z11 = j10 + j11 == this.f49974h || j11 == -1;
        if (j11 != -1) {
            v.b bVarA = this.f49969c.a();
            bVarA.i(j10);
            bVarA.h(j11);
            try {
                jA = this.f49967a.a(bVarA.a());
            } catch (Exception unused) {
                androidx.media3.datasource.u.a(this.f49967a);
                z10 = false;
                jA = -1;
            }
        } else {
            z10 = false;
            jA = -1;
        }
        if (!z10) {
            g();
            v.b bVarA2 = this.f49969c.a();
            bVarA2.i(j10);
            bVarA2.h(-1L);
            try {
                jA = this.f49967a.a(bVarA2.a());
            } catch (Exception e10) {
                androidx.media3.datasource.u.a(this.f49967a);
                throw e10;
            }
        }
        if (z11 && jA != -1) {
            try {
                e(jA + j10);
            } catch (Exception e11) {
                androidx.media3.datasource.u.a(this.f49967a);
                throw e11;
            }
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 != -1) {
            g();
            androidx.media3.datasource.cache.a aVar = this.f49967a;
            byte[] bArr = this.f49971e;
            i10 = aVar.read(bArr, 0, bArr.length);
            if (i10 != -1) {
                d(i10);
                i11 += i10;
            }
        }
        if (z11) {
            e(j10 + ((long) i11));
        }
        this.f49967a.close();
        return i11;
    }

    private void g() throws InterruptedIOException {
        if (this.f49976j) {
            throw new InterruptedIOException();
        }
    }

    @n1
    public void a() throws IOException {
        g();
        Cache cache = this.f49968b;
        String str = this.f49970d;
        v vVar = this.f49969c;
        this.f49975i = cache.j(str, vVar.f50135g, vVar.f50136h);
        v vVar2 = this.f49969c;
        long j10 = vVar2.f50136h;
        if (j10 != -1) {
            this.f49974h = vVar2.f50135g + j10;
        } else {
            long jE = l.e(this.f49968b.b(this.f49970d));
            if (jE == -1) {
                jE = -1;
            }
            this.f49974h = jE;
        }
        a aVar = this.f49972f;
        if (aVar != null) {
            aVar.a(c(), this.f49975i, 0L);
        }
        while (true) {
            long j11 = this.f49974h;
            if (j11 != -1 && this.f49973g >= j11) {
                return;
            }
            g();
            long j12 = this.f49974h;
            long jM = this.f49968b.m(this.f49970d, this.f49973g, j12 == -1 ? Long.MAX_VALUE : j12 - this.f49973g);
            if (jM > 0) {
                this.f49973g += jM;
            } else {
                long j13 = -jM;
                if (j13 == Long.MAX_VALUE) {
                    j13 = -1;
                }
                long j14 = this.f49973g;
                this.f49973g = j14 + f(j14, j13);
            }
        }
    }

    public void b() {
        this.f49976j = true;
    }
}