package com.squareup.okhttp.internal.framed;

import androidx.camera.camera2.internal.u;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;
import okio.a1;
import okio.c1;
import okio.f1;

/* JADX INFO: compiled from: FramedStream.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final /* synthetic */ boolean f94855l = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f94857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f94858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.squareup.okhttp.internal.framed.d f94859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<f> f94860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<f> f94861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c f94862g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final b f94863h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f94856a = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final d f94864i = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final d f94865j = new d();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.squareup.okhttp.internal.framed.a f94866k = null;

    /* JADX INFO: compiled from: FramedStream.java */
    final class b implements a1 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f94867e = 16384;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final /* synthetic */ boolean f94868f = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final okio.l f94869a = new okio.l();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f94870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f94871c;

        b() {
        }

        /* JADX WARN: Finally extract failed */
        private void d(boolean z10) throws IOException {
            long jMin;
            e eVar;
            synchronized (e.this) {
                e.this.f94865j.A();
                while (true) {
                    try {
                        e eVar2 = e.this;
                        if (eVar2.f94857b > 0 || this.f94871c || this.f94870b || eVar2.f94866k != null) {
                            break;
                        } else {
                            e.this.D();
                        }
                    } catch (Throwable th) {
                        e.this.f94865j.I();
                        throw th;
                    }
                }
                e.this.f94865j.I();
                e.this.k();
                jMin = Math.min(e.this.f94857b, this.f94869a.size());
                eVar = e.this;
                eVar.f94857b -= jMin;
            }
            eVar.f94865j.A();
            try {
                e.this.f94859d.p0(e.this.f94858c, z10 && jMin == this.f94869a.size(), this.f94869a, jMin);
                e.this.f94865j.I();
            } catch (Throwable th2) {
                e.this.f94865j.I();
                throw th2;
            }
        }

        @Override // okio.a1
        public f1 I() {
            return e.this.f94865j;
        }

        @Override // okio.a1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (e.this) {
                try {
                    if (this.f94870b) {
                        return;
                    }
                    if (!e.this.f94863h.f94871c) {
                        if (this.f94869a.size() > 0) {
                            while (this.f94869a.size() > 0) {
                                d(true);
                            }
                        } else {
                            e.this.f94859d.p0(e.this.f94858c, true, null, 0L);
                        }
                    }
                    synchronized (e.this) {
                        this.f94870b = true;
                    }
                    e.this.f94859d.flush();
                    e.this.j();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // okio.a1, java.io.Flushable
        public void flush() throws IOException {
            synchronized (e.this) {
                e.this.k();
            }
            while (this.f94869a.size() > 0) {
                d(false);
                e.this.f94859d.flush();
            }
        }

        @Override // okio.a1
        public void m3(okio.l lVar, long j10) throws IOException {
            this.f94869a.m3(lVar, j10);
            while (this.f94869a.size() >= 16384) {
                d(false);
            }
        }
    }

    /* JADX INFO: compiled from: FramedStream.java */
    private final class c implements c1 {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final /* synthetic */ boolean f94873g = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final okio.l f94874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final okio.l f94875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f94876c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f94877d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f94878e;

        private void d() throws IOException {
            if (this.f94877d) {
                throw new IOException("stream closed");
            }
            if (e.this.f94866k == null) {
                return;
            }
            throw new IOException("stream was reset: " + e.this.f94866k);
        }

        private void f() throws IOException {
            e.this.f94864i.A();
            while (this.f94875b.size() == 0 && !this.f94878e && !this.f94877d && e.this.f94866k == null) {
                try {
                    e.this.D();
                } finally {
                    e.this.f94864i.I();
                }
            }
        }

        @Override // okio.c1
        public long D4(okio.l lVar, long j10) throws IOException {
            if (j10 < 0) {
                throw new IllegalArgumentException(u.a("byteCount < 0: ", j10));
            }
            synchronized (e.this) {
                try {
                    f();
                    d();
                    if (this.f94875b.size() == 0) {
                        return -1L;
                    }
                    okio.l lVar2 = this.f94875b;
                    long jD4 = lVar2.D4(lVar, Math.min(j10, lVar2.size()));
                    e eVar = e.this;
                    long j11 = eVar.f94856a + jD4;
                    eVar.f94856a = j11;
                    if (j11 >= eVar.f94859d.f94805p.j(65536) / 2) {
                        e.this.f94859d.H0(e.this.f94858c, e.this.f94856a);
                        e.this.f94856a = 0L;
                    }
                    synchronized (e.this.f94859d) {
                        try {
                            e.this.f94859d.f94803n += jD4;
                            if (e.this.f94859d.f94803n >= e.this.f94859d.f94805p.j(65536) / 2) {
                                e.this.f94859d.H0(0, e.this.f94859d.f94803n);
                                e.this.f94859d.f94803n = 0L;
                            }
                        } finally {
                        }
                    }
                    return jD4;
                } finally {
                }
            }
        }

        @Override // okio.c1
        public f1 I() {
            return e.this.f94864i;
        }

        @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (e.this) {
                this.f94877d = true;
                this.f94875b.c();
                e.this.notifyAll();
            }
            e.this.j();
        }

        void e(okio.n nVar, long j10) throws IOException {
            boolean z10;
            boolean z11;
            while (j10 > 0) {
                synchronized (e.this) {
                    z10 = this.f94878e;
                    z11 = this.f94875b.size() + j10 > this.f94876c;
                }
                if (z11) {
                    nVar.skip(j10);
                    e.this.n(com.squareup.okhttp.internal.framed.a.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z10) {
                    nVar.skip(j10);
                    return;
                }
                long jD4 = nVar.D4(this.f94874a, j10);
                if (jD4 == -1) {
                    throw new EOFException();
                }
                j10 -= jD4;
                synchronized (e.this) {
                    try {
                        boolean z12 = this.f94875b.size() == 0;
                        this.f94875b.o3(this.f94874a);
                        if (z12) {
                            e.this.notifyAll();
                        }
                    } finally {
                    }
                }
            }
        }

        private c(long j10) {
            this.f94874a = new okio.l();
            this.f94875b = new okio.l();
            this.f94876c = j10;
        }
    }

    /* JADX INFO: compiled from: FramedStream.java */
    class d extends okio.j {
        d() {
        }

        @Override // okio.j
        protected IOException C(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // okio.j
        protected void G() {
            e.this.n(com.squareup.okhttp.internal.framed.a.CANCEL);
        }

        public void I() throws IOException {
            if (B()) {
                throw C(null);
            }
        }
    }

    e(int i10, com.squareup.okhttp.internal.framed.d dVar, boolean z10, boolean z11, List<f> list) {
        if (dVar == null) {
            throw new NullPointerException("connection == null");
        }
        if (list == null) {
            throw new NullPointerException("requestHeaders == null");
        }
        this.f94858c = i10;
        this.f94859d = dVar;
        this.f94857b = dVar.f94806q.j(65536);
        c cVar = new c(dVar.f94805p.j(65536));
        this.f94862g = cVar;
        b bVar = new b();
        this.f94863h = bVar;
        cVar.f94878e = z11;
        bVar.f94871c = z10;
        this.f94860e = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            throw new InterruptedIOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() throws IOException {
        boolean z10;
        boolean zW;
        synchronized (this) {
            try {
                z10 = !this.f94862g.f94878e && this.f94862g.f94877d && (this.f94863h.f94871c || this.f94863h.f94870b);
                zW = w();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            l(com.squareup.okhttp.internal.framed.a.CANCEL);
        } else {
            if (zW) {
                return;
            }
            this.f94859d.k0(this.f94858c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() throws IOException {
        if (this.f94863h.f94870b) {
            throw new IOException("stream closed");
        }
        if (this.f94863h.f94871c) {
            throw new IOException("stream finished");
        }
        if (this.f94866k == null) {
            return;
        }
        throw new IOException("stream was reset: " + this.f94866k);
    }

    private boolean m(com.squareup.okhttp.internal.framed.a aVar) {
        synchronized (this) {
            try {
                if (this.f94866k != null) {
                    return false;
                }
                if (this.f94862g.f94878e && this.f94863h.f94871c) {
                    return false;
                }
                this.f94866k = aVar;
                notifyAll();
                this.f94859d.k0(this.f94858c);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void A(List<f> list, g gVar) {
        com.squareup.okhttp.internal.framed.a aVar;
        boolean zW;
        synchronized (this) {
            try {
                aVar = null;
                zW = true;
                if (this.f94861f == null) {
                    if (gVar.a()) {
                        aVar = com.squareup.okhttp.internal.framed.a.PROTOCOL_ERROR;
                    } else {
                        this.f94861f = list;
                        zW = w();
                        notifyAll();
                    }
                } else if (gVar.b()) {
                    aVar = com.squareup.okhttp.internal.framed.a.STREAM_IN_USE;
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(this.f94861f);
                    arrayList.addAll(list);
                    this.f94861f = arrayList;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            n(aVar);
        } else {
            if (zW) {
                return;
            }
            this.f94859d.k0(this.f94858c);
        }
    }

    synchronized void B(com.squareup.okhttp.internal.framed.a aVar) {
        if (this.f94866k == null) {
            this.f94866k = aVar;
            notifyAll();
        }
    }

    public void C(List<f> list, boolean z10) throws IOException {
        boolean z11;
        synchronized (this) {
            try {
                if (list == null) {
                    throw new NullPointerException("responseHeaders == null");
                }
                if (this.f94861f != null) {
                    throw new IllegalStateException("reply already sent");
                }
                this.f94861f = list;
                if (z10) {
                    z11 = false;
                } else {
                    z11 = true;
                    this.f94863h.f94871c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f94859d.v0(this.f94858c, z11, list);
        if (z11) {
            this.f94859d.flush();
        }
    }

    public f1 E() {
        return this.f94865j;
    }

    void i(long j10) {
        this.f94857b += j10;
        if (j10 > 0) {
            notifyAll();
        }
    }

    public void l(com.squareup.okhttp.internal.framed.a aVar) throws IOException {
        if (m(aVar)) {
            this.f94859d.w0(this.f94858c, aVar);
        }
    }

    public void n(com.squareup.okhttp.internal.framed.a aVar) {
        if (m(aVar)) {
            this.f94859d.E0(this.f94858c, aVar);
        }
    }

    public com.squareup.okhttp.internal.framed.d o() {
        return this.f94859d;
    }

    public synchronized com.squareup.okhttp.internal.framed.a p() {
        return this.f94866k;
    }

    public int q() {
        return this.f94858c;
    }

    public List<f> r() {
        return this.f94860e;
    }

    public synchronized List<f> s() throws IOException {
        List<f> list;
        try {
            this.f94864i.A();
            while (this.f94861f == null && this.f94866k == null) {
                try {
                    D();
                } catch (Throwable th) {
                    this.f94864i.I();
                    throw th;
                }
            }
            this.f94864i.I();
            list = this.f94861f;
            if (list == null) {
                throw new IOException("stream was reset: " + this.f94866k);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return list;
    }

    public a1 t() {
        synchronized (this) {
            try {
                if (this.f94861f == null && !v()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f94863h;
    }

    public c1 u() {
        return this.f94862g;
    }

    public boolean v() {
        return this.f94859d.f94791b == ((this.f94858c & 1) == 1);
    }

    public synchronized boolean w() {
        try {
            if (this.f94866k != null) {
                return false;
            }
            if (this.f94862g.f94878e || this.f94862g.f94877d) {
                if (this.f94863h.f94871c || this.f94863h.f94870b) {
                    if (this.f94861f != null) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public f1 x() {
        return this.f94864i;
    }

    void y(okio.n nVar, int i10) throws IOException {
        this.f94862g.e(nVar, i10);
    }

    void z() {
        boolean zW;
        synchronized (this) {
            this.f94862g.f94878e = true;
            zW = w();
            notifyAll();
        }
        if (zW) {
            return;
        }
        this.f94859d.k0(this.f94858c);
    }
}