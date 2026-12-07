package com.squareup.okhttp;

import androidx.collection.n3;
import com.squareup.okhttp.a0;
import com.squareup.okhttp.internal.b;
import com.squareup.okhttp.r;
import com.squareup.okhttp.y;
import java.io.File;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import okio.a1;
import okio.c1;
import okio.m0;
import okio.v0;
import okio.w0;

/* JADX INFO: compiled from: Cache.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f94648h = 201105;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f94649i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f94650j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f94651k = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.squareup.okhttp.internal.e f94652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.squareup.okhttp.internal.b f94653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f94654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f94655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f94656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f94657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f94658g;

    /* JADX INFO: compiled from: Cache.java */
    class a implements com.squareup.okhttp.internal.e {
        a() {
        }

        @Override // com.squareup.okhttp.internal.e
        public com.squareup.okhttp.internal.http.b a(a0 a0Var) throws IOException {
            return c.this.z(a0Var);
        }

        @Override // com.squareup.okhttp.internal.e
        public void b(y yVar) throws IOException {
            c.this.B(yVar);
        }

        @Override // com.squareup.okhttp.internal.e
        public a0 c(y yVar) throws IOException {
            return c.this.o(yVar);
        }

        @Override // com.squareup.okhttp.internal.e
        public void d(a0 a0Var, a0 a0Var2) throws Throwable {
            c.this.E(a0Var, a0Var2);
        }

        @Override // com.squareup.okhttp.internal.e
        public void e() {
            c.this.C();
        }

        @Override // com.squareup.okhttp.internal.e
        public void f(com.squareup.okhttp.internal.http.c cVar) {
            c.this.D(cVar);
        }
    }

    /* JADX INFO: compiled from: Cache.java */
    class b implements Iterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator<b.g> f94660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f94661b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f94662c;

        b() throws IOException {
            this.f94660a = c.this.f94653b.c0();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.f94661b;
            this.f94661b = null;
            this.f94662c = true;
            return str;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f94661b != null) {
                return true;
            }
            this.f94662c = false;
            while (this.f94660a.hasNext()) {
                b.g next = this.f94660a.next();
                try {
                    this.f94661b = ((w0) m0.e(next.d(0))).a3(Long.MAX_VALUE);
                    return true;
                } catch (IOException unused) {
                } finally {
                    next.close();
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f94662c) {
                throw new IllegalStateException("remove() before next()");
            }
            this.f94660a.remove();
        }
    }

    /* JADX INFO: renamed from: com.squareup.okhttp.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Cache.java */
    private final class C1033c implements com.squareup.okhttp.internal.http.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b.e f94664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private a1 f94665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f94666c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private a1 f94667d;

        /* JADX INFO: renamed from: com.squareup.okhttp.c$c$a */
        /* JADX INFO: compiled from: Cache.java */
        class a extends okio.x {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f94669b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b.e f94670c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(a1 a1Var, c cVar, b.e eVar) {
                super(a1Var);
                this.f94669b = cVar;
                this.f94670c = eVar;
            }

            @Override // okio.x, okio.a1, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                synchronized (c.this) {
                    try {
                        if (C1033c.this.f94666c) {
                            return;
                        }
                        C1033c.this.f94666c = true;
                        c.i(c.this);
                        super.close();
                        this.f94670c.f();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public C1033c(b.e eVar) throws IOException {
            this.f94664a = eVar;
            a1 a1VarG = eVar.g(1);
            this.f94665b = a1VarG;
            this.f94667d = new a(a1VarG, c.this, eVar);
        }

        @Override // com.squareup.okhttp.internal.http.b
        public a1 a() {
            return this.f94667d;
        }

        @Override // com.squareup.okhttp.internal.http.b
        public void abort() {
            synchronized (c.this) {
                try {
                    if (this.f94666c) {
                        return;
                    }
                    this.f94666c = true;
                    c.j(c.this);
                    com.squareup.okhttp.internal.j.c(this.f94665b);
                    try {
                        this.f94664a.a();
                    } catch (IOException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Cache.java */
    private static class d extends b0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b.g f94672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final okio.n f94673c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f94674d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f94675e;

        /* JADX INFO: compiled from: Cache.java */
        class a extends okio.y {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b.g f94676b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c1 c1Var, b.g gVar) {
                super(c1Var);
                this.f94676b = gVar;
            }

            @Override // okio.y, okio.c1, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.f94676b.close();
                super.close();
            }
        }

        public d(b.g gVar, String str, String str2) {
            this.f94672b = gVar;
            this.f94674d = str;
            this.f94675e = str2;
            this.f94673c = m0.e(new a(gVar.d(1), gVar));
        }

        @Override // com.squareup.okhttp.b0
        public long e() {
            try {
                String str = this.f94675e;
                if (str != null) {
                    return Long.parseLong(str);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // com.squareup.okhttp.b0
        public u f() {
            String str = this.f94674d;
            if (str != null) {
                return u.c(str);
            }
            return null;
        }

        @Override // com.squareup.okhttp.b0
        public okio.n source() {
            return this.f94673c;
        }
    }

    public c(File file, long j10) {
        this(file, j10, com.squareup.okhttp.internal.io.a.f95157a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int A(okio.n nVar) throws IOException {
        try {
            long jH4 = nVar.h4();
            String strV3 = nVar.v3();
            if (jH4 >= 0 && jH4 <= n3.f6103c && strV3.isEmpty()) {
                return (int) jH4;
            }
            throw new IOException("expected an int but was \"" + jH4 + strV3 + "\"");
        } catch (NumberFormatException e10) {
            throw new IOException(e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(y yVar) throws IOException {
        this.f94653b.Z(F(yVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void C() {
        this.f94657f++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void D(com.squareup.okhttp.internal.http.c cVar) {
        try {
            this.f94658g++;
            if (cVar.f95028a != null) {
                this.f94656e++;
            } else if (cVar.f95029b != null) {
                this.f94657f++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(a0 a0Var, a0 a0Var2) throws Throwable {
        b.e eVarB;
        e eVar = new e(a0Var2);
        try {
            eVarB = ((d) a0Var.k()).f94672b.b();
            if (eVarB != null) {
                try {
                    eVar.f(eVarB);
                    eVarB.f();
                } catch (IOException unused) {
                    a(eVarB);
                }
            }
        } catch (IOException unused2) {
            eVarB = null;
        }
    }

    private static String F(y yVar) {
        return com.squareup.okhttp.internal.j.q(yVar.r());
    }

    private void a(b.e eVar) {
        if (eVar != null) {
            try {
                eVar.a();
            } catch (IOException unused) {
            }
        }
    }

    static /* synthetic */ int i(c cVar) {
        int i10 = cVar.f94654c;
        cVar.f94654c = i10 + 1;
        return i10;
    }

    static /* synthetic */ int j(c cVar) {
        int i10 = cVar.f94655d;
        cVar.f94655d = i10 + 1;
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.squareup.okhttp.internal.http.b z(a0 a0Var) throws Throwable {
        b.e eVarA;
        String strM = a0Var.B().m();
        if (com.squareup.okhttp.internal.http.i.a(a0Var.B().m())) {
            try {
                B(a0Var.B());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!strM.equals("GET") || com.squareup.okhttp.internal.http.k.g(a0Var)) {
            return null;
        }
        e eVar = new e(a0Var);
        try {
            eVarA = this.f94653b.A(F(a0Var.B()));
            if (eVarA == null) {
                return null;
            }
            try {
                eVar.f(eVarA);
                return new C1033c(eVarA);
            } catch (IOException unused2) {
                a(eVarA);
                return null;
            }
        } catch (IOException unused3) {
            eVarA = null;
        }
    }

    public Iterator<String> G() throws IOException {
        return new b();
    }

    public void k() throws IOException {
        this.f94653b.close();
    }

    public void l() throws IOException {
        this.f94653b.z();
    }

    public void m() throws IOException {
        this.f94653b.D();
    }

    public void n() throws IOException {
        this.f94653b.flush();
    }

    a0 o(y yVar) {
        try {
            b.g gVarH = this.f94653b.H(F(yVar));
            if (gVarH != null) {
                try {
                    e eVar = new e(gVarH.d(0));
                    a0 a0VarD = eVar.d(yVar, gVarH);
                    if (eVar.b(yVar, a0VarD)) {
                        return a0VarD;
                    }
                    com.squareup.okhttp.internal.j.c(a0VarD.k());
                    return null;
                } catch (IOException unused) {
                    com.squareup.okhttp.internal.j.c(gVarH);
                }
            }
        } catch (IOException unused2) {
        }
        return null;
    }

    public File p() {
        return this.f94653b.K();
    }

    public synchronized int q() {
        return this.f94657f;
    }

    public long r() {
        return this.f94653b.L();
    }

    public synchronized int s() {
        return this.f94656e;
    }

    public synchronized int t() {
        return this.f94658g;
    }

    public long u() throws IOException {
        return this.f94653b.size();
    }

    public synchronized int v() {
        return this.f94655d;
    }

    public synchronized int w() {
        return this.f94654c;
    }

    public void x() throws IOException {
        this.f94653b.N();
    }

    public boolean y() {
        return this.f94653b.isClosed();
    }

    c(File file, long j10, com.squareup.okhttp.internal.io.a aVar) {
        this.f94652a = new a();
        this.f94653b = com.squareup.okhttp.internal.b.y(aVar, file, f94648h, 2, j10);
    }

    /* JADX INFO: compiled from: Cache.java */
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f94678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final r f94679b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f94680c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final x f94681d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f94682e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f94683f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final r f94684g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final q f94685h;

        public e(c1 c1Var) throws IOException {
            try {
                okio.n nVarE = m0.e(c1Var);
                this.f94678a = ((w0) nVarE).a3(Long.MAX_VALUE);
                this.f94680c = ((w0) nVarE).a3(Long.MAX_VALUE);
                r.b bVar = new r.b();
                int iA = c.A(nVarE);
                for (int i10 = 0; i10 < iA; i10++) {
                    bVar.d(((w0) nVarE).a3(Long.MAX_VALUE));
                }
                this.f94679b = bVar.f();
                com.squareup.okhttp.internal.http.p pVarB = com.squareup.okhttp.internal.http.p.b(((w0) nVarE).a3(Long.MAX_VALUE));
                this.f94681d = pVarB.f95146a;
                this.f94682e = pVarB.f95147b;
                this.f94683f = pVarB.f95148c;
                r.b bVar2 = new r.b();
                int iA2 = c.A(nVarE);
                for (int i11 = 0; i11 < iA2; i11++) {
                    bVar2.d(((w0) nVarE).a3(Long.MAX_VALUE));
                }
                this.f94684g = bVar2.f();
                if (a()) {
                    String strA3 = ((w0) nVarE).a3(Long.MAX_VALUE);
                    if (strA3.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strA3 + "\"");
                    }
                    this.f94685h = q.b(((w0) nVarE).a3(Long.MAX_VALUE), c(nVarE), c(nVarE));
                } else {
                    this.f94685h = null;
                }
                c1Var.close();
            } catch (Throwable th) {
                c1Var.close();
                throw th;
            }
        }

        private boolean a() {
            return this.f94678a.startsWith("https://");
        }

        private List<Certificate> c(okio.n nVar) throws IOException {
            int iA = c.A(nVar);
            if (iA == -1) {
                return Collections.EMPTY_LIST;
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iA);
                for (int i10 = 0; i10 < iA; i10++) {
                    String strV3 = nVar.v3();
                    okio.l lVar = new okio.l();
                    lVar.k0(okio.o.i(strV3));
                    arrayList.add(certificateFactory.generateCertificate(lVar.r0()));
                }
                return arrayList;
            } catch (CertificateException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        private void e(okio.m mVar, List<Certificate> list) throws IOException {
            try {
                mVar.s1(list.size());
                mVar.writeByte(10);
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    mVar.i3(okio.o.P(list.get(i10).getEncoded()).d());
                    mVar.writeByte(10);
                }
            } catch (CertificateEncodingException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public boolean b(y yVar, a0 a0Var) {
            return this.f94678a.equals(yVar.r()) && this.f94680c.equals(yVar.m()) && com.squareup.okhttp.internal.http.k.q(a0Var, this.f94679b, yVar);
        }

        public a0 d(y yVar, b.g gVar) {
            String strA = this.f94684g.a("Content-Type");
            String strA2 = this.f94684g.a("Content-Length");
            y yVarG = new y.b().v(this.f94678a).o(this.f94680c, null).n(this.f94679b).g();
            a0.b bVar = new a0.b();
            bVar.z(yVarG);
            bVar.x(this.f94681d);
            bVar.q(this.f94682e);
            bVar.u(this.f94683f);
            bVar.t(this.f94684g);
            bVar.l(new d(gVar, strA, strA2));
            bVar.r(this.f94685h);
            return bVar.m();
        }

        public void f(b.e eVar) throws Throwable {
            okio.m mVarD = m0.d(eVar.g(0));
            v0 v0Var = (v0) mVarD;
            v0Var.i3(this.f94678a);
            v0Var.writeByte(10);
            v0Var.i3(this.f94680c);
            v0Var.writeByte(10);
            v0Var.s1(this.f94679b.i());
            v0Var.writeByte(10);
            int i10 = this.f94679b.i();
            for (int i11 = 0; i11 < i10; i11++) {
                v0Var.i3(this.f94679b.d(i11));
                v0Var.i3(": ");
                v0Var.i3(this.f94679b.k(i11));
                v0Var.writeByte(10);
            }
            v0Var.i3(new com.squareup.okhttp.internal.http.p(this.f94681d, this.f94682e, this.f94683f).toString());
            v0Var.writeByte(10);
            v0Var.s1(this.f94684g.i());
            v0Var.writeByte(10);
            int i12 = this.f94684g.i();
            for (int i13 = 0; i13 < i12; i13++) {
                v0Var.i3(this.f94684g.d(i13));
                v0Var.i3(": ");
                v0Var.i3(this.f94684g.k(i13));
                v0Var.writeByte(10);
            }
            if (a()) {
                v0Var.writeByte(10);
                v0Var.i3(this.f94685h.a());
                v0Var.writeByte(10);
                e(mVarD, this.f94685h.f());
                e(mVarD, this.f94685h.d());
            }
            v0Var.close();
        }

        public e(a0 a0Var) {
            this.f94678a = a0Var.B().r();
            this.f94679b = com.squareup.okhttp.internal.http.k.p(a0Var);
            this.f94680c = a0Var.B().m();
            this.f94681d = a0Var.A();
            this.f94682e = a0Var.o();
            this.f94683f = a0Var.w();
            this.f94684g = a0Var.s();
            this.f94685h = a0Var.p();
        }
    }
}