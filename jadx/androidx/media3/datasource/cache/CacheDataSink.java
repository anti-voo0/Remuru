package androidx.media3.datasource.cache;

import androidx.annotation.q0;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.n;
import androidx.media3.datasource.v;
import com.google.common.base.j0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
@h1
public final class CacheDataSink implements androidx.media3.datasource.n {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f49892k = 5242880;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f49893l = 20480;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f49894m = 2097152;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f49895n = "CacheDataSink";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Cache f49896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f49897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f49898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private v f49899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f49900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private File f49901f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private OutputStream f49902g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f49903h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f49904i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private r f49905j;

    public static final class CacheDataSinkException extends Cache.CacheException {
        public CacheDataSinkException(IOException iOException) {
            super(iOException);
        }
    }

    public static final class a implements n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Cache f49906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f49907b = CacheDataSink.f49892k;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f49908c = CacheDataSink.f49893l;

        @Override // androidx.media3.datasource.n.a
        public androidx.media3.datasource.n a() {
            Cache cache = this.f49906a;
            cache.getClass();
            return new CacheDataSink(cache, this.f49907b, this.f49908c);
        }

        @y5.a
        public a b(int i10) {
            this.f49908c = i10;
            return this;
        }

        @y5.a
        public a c(Cache cache) {
            this.f49906a = cache;
            return this;
        }

        @y5.a
        public a d(long j10) {
            this.f49907b = j10;
            return this;
        }
    }

    public CacheDataSink(Cache cache, long j10) {
        this(cache, j10, f49893l);
    }

    private void b() throws IOException {
        OutputStream outputStream = this.f49902g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            r1.t(this.f49902g);
            this.f49902g = null;
            File file = this.f49901f;
            this.f49901f = null;
            this.f49896a.p(file, this.f49903h);
        } catch (Throwable th) {
            r1.t(this.f49902g);
            this.f49902g = null;
            File file2 = this.f49901f;
            this.f49901f = null;
            file2.delete();
            throw th;
        }
    }

    private void c(v vVar) throws IOException {
        long j10 = vVar.f50136h;
        long jMin = j10 != -1 ? Math.min(j10 - this.f49904i, this.f49900e) : -1L;
        Cache cache = this.f49896a;
        String str = vVar.f50137i;
        r1.o(str);
        this.f49901f = cache.i(str, vVar.f50135g + this.f49904i, jMin);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f49901f);
        if (this.f49898c > 0) {
            r rVar = this.f49905j;
            if (rVar == null) {
                this.f49905j = new r(fileOutputStream, this.f49898c);
            } else {
                rVar.a(fileOutputStream);
            }
            this.f49902g = this.f49905j;
        } else {
            this.f49902g = fileOutputStream;
        }
        this.f49903h = 0L;
    }

    @Override // androidx.media3.datasource.n
    public void a(v vVar) throws CacheDataSinkException {
        vVar.f50137i.getClass();
        if (vVar.f50136h == -1 && vVar.d(2)) {
            this.f49899d = null;
            return;
        }
        this.f49899d = vVar;
        this.f49900e = vVar.d(4) ? this.f49897b : Long.MAX_VALUE;
        this.f49904i = 0L;
        try {
            c(vVar);
        } catch (IOException e10) {
            throw new CacheDataSinkException((Throwable) e10);
        }
    }

    @Override // androidx.media3.datasource.n
    public void close() throws CacheDataSinkException {
        if (this.f49899d == null) {
            return;
        }
        try {
            b();
        } catch (IOException e10) {
            throw new CacheDataSinkException((Throwable) e10);
        }
    }

    @Override // androidx.media3.datasource.n
    public void write(byte[] bArr, int i10, int i11) throws CacheDataSinkException {
        v vVar = this.f49899d;
        if (vVar == null) {
            return;
        }
        int i12 = 0;
        while (i12 < i11) {
            try {
                if (this.f49903h == this.f49900e) {
                    b();
                    c(vVar);
                }
                int iMin = (int) Math.min(i11 - i12, this.f49900e - this.f49903h);
                OutputStream outputStream = this.f49902g;
                r1.o(outputStream);
                outputStream.write(bArr, i10 + i12, iMin);
                i12 += iMin;
                long j10 = iMin;
                this.f49903h += j10;
                this.f49904i += j10;
            } catch (IOException e10) {
                throw new CacheDataSinkException((Throwable) e10);
            }
        }
    }

    public CacheDataSink(Cache cache, long j10, int i10) {
        j0.h0(j10 > 0 || j10 == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        if (j10 != -1 && j10 < 2097152) {
            c0.n("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        cache.getClass();
        this.f49896a = cache;
        this.f49897b = j10 == -1 ? Long.MAX_VALUE : j10;
        this.f49898c = i10;
    }
}