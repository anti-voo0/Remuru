package com.squareup.okhttp.internal.http;

import androidx.camera.camera2.internal.u;
import com.squareup.okhttp.a0;
import com.squareup.okhttp.b0;
import com.squareup.okhttp.r;
import com.squareup.okhttp.y;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okio.a1;
import okio.c1;
import okio.f1;
import okio.m0;
import okio.z;

/* JADX INFO: compiled from: Http1xStream.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e implements j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f95042g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f95043h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f95044i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f95045j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f95046k = 4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f95047l = 5;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f95048m = 6;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f95049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final okio.n f95050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final okio.m f95051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h f95052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f95053f = 0;

    /* JADX INFO: compiled from: Http1xStream.java */
    private abstract class b implements c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final z f95054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected boolean f95055b;

        private b() {
            this.f95054a = new z(e.this.f95050c.I());
        }

        @Override // okio.c1
        public f1 I() {
            return this.f95054a;
        }

        protected final void a() throws IOException {
            if (e.this.f95053f != 5) {
                throw new IllegalStateException("state: " + e.this.f95053f);
            }
            e.this.n(this.f95054a);
            e.this.f95053f = 6;
            if (e.this.f95049b != null) {
                e.this.f95049b.s(e.this);
            }
        }

        protected final void b() {
            if (e.this.f95053f == 6) {
                return;
            }
            e.this.f95053f = 6;
            if (e.this.f95049b != null) {
                e.this.f95049b.l();
                e.this.f95049b.s(e.this);
            }
        }
    }

    /* JADX INFO: compiled from: Http1xStream.java */
    private final class c implements a1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final z f95057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f95058b;

        private c() {
            this.f95057a = new z(e.this.f95051d.I());
        }

        @Override // okio.a1
        public f1 I() {
            return this.f95057a;
        }

        @Override // okio.a1, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (this.f95058b) {
                return;
            }
            this.f95058b = true;
            e.this.f95051d.i3("0\r\n\r\n");
            e.this.n(this.f95057a);
            e.this.f95053f = 3;
        }

        @Override // okio.a1, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (this.f95058b) {
                return;
            }
            e.this.f95051d.flush();
        }

        @Override // okio.a1
        public void m3(okio.l lVar, long j10) throws IOException {
            if (this.f95058b) {
                throw new IllegalStateException("closed");
            }
            if (j10 == 0) {
                return;
            }
            e.this.f95051d.i2(j10);
            e.this.f95051d.i3("\r\n");
            e.this.f95051d.m3(lVar, j10);
            e.this.f95051d.i3("\r\n");
        }
    }

    /* JADX INFO: compiled from: Http1xStream.java */
    private class d extends b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f95060h = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f95061d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f95062e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final h f95063f;

        d(h hVar) throws IOException {
            super();
            this.f95061d = -1L;
            this.f95062e = true;
            this.f95063f = hVar;
        }

        private void c() throws IOException {
            if (this.f95061d != -1) {
                e.this.f95050c.v3();
            }
            try {
                this.f95061d = e.this.f95050c.D2();
                String strTrim = e.this.f95050c.v3().trim();
                if (this.f95061d < 0 || !(strTrim.isEmpty() || strTrim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f95061d + strTrim + "\"");
                }
                if (this.f95061d == 0) {
                    this.f95062e = false;
                    this.f95063f.w(e.this.v());
                    a();
                }
            } catch (NumberFormatException e10) {
                throw new ProtocolException(e10.getMessage());
            }
        }

        @Override // okio.c1
        public long D4(okio.l lVar, long j10) throws IOException {
            if (j10 < 0) {
                throw new IllegalArgumentException(u.a("byteCount < 0: ", j10));
            }
            if (this.f95055b) {
                throw new IllegalStateException("closed");
            }
            if (!this.f95062e) {
                return -1L;
            }
            long j11 = this.f95061d;
            if (j11 == 0 || j11 == -1) {
                c();
                if (!this.f95062e) {
                    return -1L;
                }
            }
            long jD4 = e.this.f95050c.D4(lVar, Math.min(j10, this.f95061d));
            if (jD4 != -1) {
                this.f95061d -= jD4;
                return jD4;
            }
            b();
            throw new ProtocolException("unexpected end of stream");
        }

        @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f95055b) {
                return;
            }
            if (this.f95062e && !com.squareup.okhttp.internal.j.h(this, 100, TimeUnit.MILLISECONDS)) {
                b();
            }
            this.f95055b = true;
        }
    }

    /* JADX INFO: renamed from: com.squareup.okhttp.internal.http.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Http1xStream.java */
    private final class C1036e implements a1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final z f95065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f95066b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f95067c;

        @Override // okio.a1
        public f1 I() {
            return this.f95065a;
        }

        @Override // okio.a1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f95066b) {
                return;
            }
            this.f95066b = true;
            if (this.f95067c > 0) {
                throw new ProtocolException("unexpected end of stream");
            }
            e.this.n(this.f95065a);
            e.this.f95053f = 3;
        }

        @Override // okio.a1, java.io.Flushable
        public void flush() throws IOException {
            if (this.f95066b) {
                return;
            }
            e.this.f95051d.flush();
        }

        @Override // okio.a1
        public void m3(okio.l lVar, long j10) throws IOException {
            if (this.f95066b) {
                throw new IllegalStateException("closed");
            }
            com.squareup.okhttp.internal.j.a(lVar.size(), 0L, j10);
            if (j10 <= this.f95067c) {
                e.this.f95051d.m3(lVar, j10);
                this.f95067c -= j10;
            } else {
                throw new ProtocolException("expected " + this.f95067c + " bytes but received " + j10);
            }
        }

        private C1036e(long j10) {
            this.f95065a = new z(e.this.f95051d.I());
            this.f95067c = j10;
        }
    }

    /* JADX INFO: compiled from: Http1xStream.java */
    private class f extends b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f95069d;

        public f(long j10) throws IOException {
            super();
            this.f95069d = j10;
            if (j10 == 0) {
                a();
            }
        }

        @Override // okio.c1
        public long D4(okio.l lVar, long j10) throws IOException {
            if (j10 < 0) {
                throw new IllegalArgumentException(u.a("byteCount < 0: ", j10));
            }
            if (this.f95055b) {
                throw new IllegalStateException("closed");
            }
            if (this.f95069d == 0) {
                return -1L;
            }
            long jD4 = e.this.f95050c.D4(lVar, Math.min(this.f95069d, j10));
            if (jD4 == -1) {
                b();
                throw new ProtocolException("unexpected end of stream");
            }
            long j11 = this.f95069d - jD4;
            this.f95069d = j11;
            if (j11 == 0) {
                a();
            }
            return jD4;
        }

        @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f95055b) {
                return;
            }
            if (this.f95069d != 0 && !com.squareup.okhttp.internal.j.h(this, 100, TimeUnit.MILLISECONDS)) {
                b();
            }
            this.f95055b = true;
        }
    }

    /* JADX INFO: compiled from: Http1xStream.java */
    private class g extends b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f95071d;

        private g() {
            super();
        }

        @Override // okio.c1
        public long D4(okio.l lVar, long j10) throws IOException {
            if (j10 < 0) {
                throw new IllegalArgumentException(u.a("byteCount < 0: ", j10));
            }
            if (this.f95055b) {
                throw new IllegalStateException("closed");
            }
            if (this.f95071d) {
                return -1L;
            }
            long jD4 = e.this.f95050c.D4(lVar, j10);
            if (jD4 != -1) {
                return jD4;
            }
            this.f95071d = true;
            a();
            return -1L;
        }

        @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f95055b) {
                return;
            }
            if (!this.f95071d) {
                b();
            }
            this.f95055b = true;
        }
    }

    public e(q qVar, okio.n nVar, okio.m mVar) {
        this.f95049b = qVar;
        this.f95050c = nVar;
        this.f95051d = mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(z zVar) {
        f1 f1VarN = zVar.n();
        zVar.o(f1.f115747f);
        f1VarN.c();
        f1VarN.d();
    }

    private c1 o(a0 a0Var) throws IOException {
        if (!h.p(a0Var)) {
            return t(0L);
        }
        if ("chunked".equalsIgnoreCase(a0Var.r("Transfer-Encoding", null))) {
            return r(this.f95052e);
        }
        long jE = k.e(a0Var);
        return jE != -1 ? t(jE) : u();
    }

    @Override // com.squareup.okhttp.internal.http.j
    public void a() throws IOException {
        this.f95051d.flush();
    }

    @Override // com.squareup.okhttp.internal.http.j
    public void b(n nVar) throws IOException {
        if (this.f95053f == 1) {
            this.f95053f = 3;
            nVar.b(this.f95051d);
        } else {
            throw new IllegalStateException("state: " + this.f95053f);
        }
    }

    @Override // com.squareup.okhttp.internal.http.j
    public a0.b c() throws IOException {
        return w();
    }

    @Override // com.squareup.okhttp.internal.http.j
    public void cancel() {
        com.squareup.okhttp.internal.io.b bVarC = this.f95049b.c();
        if (bVarC != null) {
            bVarC.e();
        }
    }

    @Override // com.squareup.okhttp.internal.http.j
    public void d(h hVar) {
        this.f95052e = hVar;
    }

    @Override // com.squareup.okhttp.internal.http.j
    public a1 e(y yVar, long j10) throws IOException {
        if ("chunked".equalsIgnoreCase(yVar.h("Transfer-Encoding"))) {
            return q();
        }
        if (j10 != -1) {
            return s(j10);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // com.squareup.okhttp.internal.http.j
    public void f(y yVar) throws IOException {
        this.f95052e.G();
        x(yVar.i(), m.a(yVar, this.f95052e.f95097b.c().b().b().type()));
    }

    @Override // com.squareup.okhttp.internal.http.j
    public b0 g(a0 a0Var) throws IOException {
        return new l(a0Var.s(), m0.e(o(a0Var)));
    }

    public boolean p() {
        return this.f95053f == 6;
    }

    public a1 q() {
        if (this.f95053f == 1) {
            this.f95053f = 2;
            return new c();
        }
        throw new IllegalStateException("state: " + this.f95053f);
    }

    public c1 r(h hVar) throws IOException {
        if (this.f95053f == 4) {
            this.f95053f = 5;
            return new d(hVar);
        }
        throw new IllegalStateException("state: " + this.f95053f);
    }

    public a1 s(long j10) {
        if (this.f95053f == 1) {
            this.f95053f = 2;
            return new C1036e(j10);
        }
        throw new IllegalStateException("state: " + this.f95053f);
    }

    public c1 t(long j10) throws IOException {
        if (this.f95053f == 4) {
            this.f95053f = 5;
            return new f(j10);
        }
        throw new IllegalStateException("state: " + this.f95053f);
    }

    public c1 u() throws IOException {
        if (this.f95053f != 4) {
            throw new IllegalStateException("state: " + this.f95053f);
        }
        q qVar = this.f95049b;
        if (qVar == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.f95053f = 5;
        qVar.l();
        return new g();
    }

    public r v() throws IOException {
        r.b bVar = new r.b();
        while (true) {
            String strV3 = this.f95050c.v3();
            if (strV3.length() == 0) {
                return bVar.f();
            }
            com.squareup.okhttp.internal.d.f94785b.a(bVar, strV3);
        }
    }

    public a0.b w() throws IOException {
        p pVarB;
        a0.b bVar;
        int i10 = this.f95053f;
        if (i10 != 1 && i10 != 3) {
            throw new IllegalStateException("state: " + this.f95053f);
        }
        do {
            try {
                pVarB = p.b(this.f95050c.v3());
                bVar = new a0.b();
                bVar.x(pVarB.f95146a);
                bVar.q(pVarB.f95147b);
                bVar.u(pVarB.f95148c);
                bVar.t(v());
            } catch (EOFException e10) {
                IOException iOException = new IOException("unexpected end of stream on " + this.f95049b);
                iOException.initCause(e10);
                throw iOException;
            }
        } while (pVarB.f95147b == 100);
        this.f95053f = 4;
        return bVar;
    }

    public void x(r rVar, String str) throws IOException {
        if (this.f95053f != 0) {
            throw new IllegalStateException("state: " + this.f95053f);
        }
        this.f95051d.i3(str).i3("\r\n");
        int i10 = rVar.i();
        for (int i11 = 0; i11 < i10; i11++) {
            this.f95051d.i3(rVar.d(i11)).i3(": ").i3(rVar.k(i11)).i3("\r\n");
        }
        this.f95051d.i3("\r\n");
        this.f95053f = 1;
    }
}