package com.squareup.okhttp.internal.http;

import com.squareup.okhttp.a0;
import com.squareup.okhttp.b0;
import com.squareup.okhttp.r;
import com.squareup.okhttp.x;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okio.a1;
import okio.c1;
import okio.f1;
import okio.m0;
import okio.o;
import okio.y;

/* JADX INFO: compiled from: Http2xStream.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f implements j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final okio.o f95073f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final okio.o f95074g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final okio.o f95075h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final okio.o f95076i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final okio.o f95077j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final okio.o f95078k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final okio.o f95079l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final okio.o f95080m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final List<okio.o> f95081n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final List<okio.o> f95082o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final List<okio.o> f95083p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final List<okio.o> f95084q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f95085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.squareup.okhttp.internal.framed.d f95086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h f95087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.squareup.okhttp.internal.framed.e f95088e;

    /* JADX INFO: compiled from: Http2xStream.java */
    class a extends y {
        public a(c1 c1Var) {
            super(c1Var);
        }

        @Override // okio.y, okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            f.this.f95085b.s(f.this);
            super.close();
        }
    }

    static {
        okio.o oVarM = okio.o.m("connection");
        f95073f = oVarM;
        o.a aVar = okio.o.f115904d;
        okio.o oVarL = aVar.l("host");
        f95074g = oVarL;
        okio.o oVarL2 = aVar.l("keep-alive");
        f95075h = oVarL2;
        okio.o oVarL3 = aVar.l("proxy-connection");
        f95076i = oVarL3;
        okio.o oVarL4 = aVar.l("transfer-encoding");
        f95077j = oVarL4;
        okio.o oVarL5 = aVar.l("te");
        f95078k = oVarL5;
        okio.o oVarL6 = aVar.l("encoding");
        f95079l = oVarL6;
        okio.o oVarL7 = aVar.l("upgrade");
        f95080m = oVarL7;
        okio.o oVar = com.squareup.okhttp.internal.framed.f.f94882e;
        okio.o oVar2 = com.squareup.okhttp.internal.framed.f.f94883f;
        okio.o oVar3 = com.squareup.okhttp.internal.framed.f.f94884g;
        okio.o oVar4 = com.squareup.okhttp.internal.framed.f.f94885h;
        okio.o oVar5 = com.squareup.okhttp.internal.framed.f.f94886i;
        okio.o oVar6 = com.squareup.okhttp.internal.framed.f.f94887j;
        f95081n = com.squareup.okhttp.internal.j.l(oVarM, oVarL, oVarL2, oVarL3, oVarL4, oVar, oVar2, oVar3, oVar4, oVar5, oVar6);
        f95082o = com.squareup.okhttp.internal.j.l(oVarM, oVarL, oVarL2, oVarL3, oVarL4);
        f95083p = com.squareup.okhttp.internal.j.l(oVarM, oVarL, oVarL2, oVarL3, oVarL5, oVarL4, oVarL6, oVarL7, oVar, oVar2, oVar3, oVar4, oVar5, oVar6);
        f95084q = com.squareup.okhttp.internal.j.l(oVarM, oVarL, oVarL2, oVarL3, oVarL5, oVarL4, oVarL6, oVarL7);
    }

    public f(q qVar, com.squareup.okhttp.internal.framed.d dVar) {
        this.f95085b = qVar;
        this.f95086c = dVar;
    }

    public static List<com.squareup.okhttp.internal.framed.f> i(com.squareup.okhttp.y yVar) {
        r rVarI = yVar.i();
        ArrayList arrayList = new ArrayList(rVarI.i() + 4);
        arrayList.add(new com.squareup.okhttp.internal.framed.f(com.squareup.okhttp.internal.framed.f.f94882e, yVar.m()));
        arrayList.add(new com.squareup.okhttp.internal.framed.f(com.squareup.okhttp.internal.framed.f.f94883f, m.c(yVar.k())));
        arrayList.add(new com.squareup.okhttp.internal.framed.f(com.squareup.okhttp.internal.framed.f.f94885h, com.squareup.okhttp.internal.j.j(yVar.k())));
        arrayList.add(new com.squareup.okhttp.internal.framed.f(com.squareup.okhttp.internal.framed.f.f94884g, yVar.k().R()));
        int i10 = rVarI.i();
        for (int i11 = 0; i11 < i10; i11++) {
            okio.o oVarL = okio.o.f115904d.l(rVarI.d(i11).toLowerCase(Locale.US));
            if (!f95083p.contains(oVarL)) {
                arrayList.add(new com.squareup.okhttp.internal.framed.f(oVarL, rVarI.k(i11)));
            }
        }
        return arrayList;
    }

    private static String j(String str, String str2) {
        return str + (char) 0 + str2;
    }

    public static a0.b k(List<com.squareup.okhttp.internal.framed.f> list) throws IOException {
        r.b bVar = new r.b();
        int size = list.size();
        String str = null;
        for (int i10 = 0; i10 < size; i10++) {
            okio.o oVar = list.get(i10).f94888a;
            String strS0 = list.get(i10).f94889b.s0();
            if (oVar.equals(com.squareup.okhttp.internal.framed.f.f94881d)) {
                str = strS0;
            } else if (!f95084q.contains(oVar)) {
                bVar.c(oVar.s0(), strS0);
            }
        }
        if (str == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        p pVarB = p.b("HTTP/1.1 ".concat(str));
        a0.b bVar2 = new a0.b();
        bVar2.x(x.HTTP_2);
        bVar2.q(pVarB.f95147b);
        bVar2.u(pVarB.f95148c);
        bVar2.t(bVar.f());
        return bVar2;
    }

    public static a0.b l(List<com.squareup.okhttp.internal.framed.f> list) throws IOException {
        r.b bVar = new r.b();
        int size = list.size();
        String str = null;
        String str2 = "HTTP/1.1";
        for (int i10 = 0; i10 < size; i10++) {
            okio.o oVar = list.get(i10).f94888a;
            String strS0 = list.get(i10).f94889b.s0();
            int i11 = 0;
            while (i11 < strS0.length()) {
                int iIndexOf = strS0.indexOf(0, i11);
                if (iIndexOf == -1) {
                    iIndexOf = strS0.length();
                }
                String strSubstring = strS0.substring(i11, iIndexOf);
                if (oVar.equals(com.squareup.okhttp.internal.framed.f.f94881d)) {
                    str = strSubstring;
                } else if (oVar.equals(com.squareup.okhttp.internal.framed.f.f94887j)) {
                    str2 = strSubstring;
                } else if (!f95082o.contains(oVar)) {
                    bVar.c(oVar.s0(), strSubstring);
                }
                i11 = iIndexOf + 1;
            }
        }
        if (str == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        p pVarB = p.b(str2 + " " + str);
        a0.b bVar2 = new a0.b();
        bVar2.x(x.SPDY_3);
        bVar2.q(pVarB.f95147b);
        bVar2.u(pVarB.f95148c);
        bVar2.t(bVar.f());
        return bVar2;
    }

    public static List<com.squareup.okhttp.internal.framed.f> m(com.squareup.okhttp.y yVar) {
        r rVarI = yVar.i();
        ArrayList arrayList = new ArrayList(rVarI.i() + 5);
        arrayList.add(new com.squareup.okhttp.internal.framed.f(com.squareup.okhttp.internal.framed.f.f94882e, yVar.m()));
        arrayList.add(new com.squareup.okhttp.internal.framed.f(com.squareup.okhttp.internal.framed.f.f94883f, m.c(yVar.k())));
        arrayList.add(new com.squareup.okhttp.internal.framed.f(com.squareup.okhttp.internal.framed.f.f94887j, okio.o.f115904d.l("HTTP/1.1")));
        arrayList.add(new com.squareup.okhttp.internal.framed.f(com.squareup.okhttp.internal.framed.f.f94886i, com.squareup.okhttp.internal.j.j(yVar.k())));
        arrayList.add(new com.squareup.okhttp.internal.framed.f(com.squareup.okhttp.internal.framed.f.f94884g, yVar.k().R()));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i10 = rVarI.i();
        for (int i11 = 0; i11 < i10; i11++) {
            okio.o oVarL = okio.o.f115904d.l(rVarI.d(i11).toLowerCase(Locale.US));
            if (!f95081n.contains(oVarL)) {
                String strK = rVarI.k(i11);
                if (linkedHashSet.add(oVarL)) {
                    arrayList.add(new com.squareup.okhttp.internal.framed.f(oVarL, strK));
                } else {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= arrayList.size()) {
                            break;
                        }
                        if (((com.squareup.okhttp.internal.framed.f) arrayList.get(i12)).f94888a.equals(oVarL)) {
                            arrayList.set(i12, new com.squareup.okhttp.internal.framed.f(oVarL, j(((com.squareup.okhttp.internal.framed.f) arrayList.get(i12)).f94889b.s0(), strK)));
                            break;
                        }
                        i12++;
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.squareup.okhttp.internal.http.j
    public void a() throws IOException {
        this.f95088e.t().close();
    }

    @Override // com.squareup.okhttp.internal.http.j
    public void b(n nVar) throws IOException {
        nVar.b(this.f95088e.t());
    }

    @Override // com.squareup.okhttp.internal.http.j
    public a0.b c() throws IOException {
        return this.f95086c.N() == x.HTTP_2 ? k(this.f95088e.s()) : l(this.f95088e.s());
    }

    @Override // com.squareup.okhttp.internal.http.j
    public void cancel() {
        com.squareup.okhttp.internal.framed.e eVar = this.f95088e;
        if (eVar != null) {
            eVar.n(com.squareup.okhttp.internal.framed.a.CANCEL);
        }
    }

    @Override // com.squareup.okhttp.internal.http.j
    public void d(h hVar) {
        this.f95087d = hVar;
    }

    @Override // com.squareup.okhttp.internal.http.j
    public a1 e(com.squareup.okhttp.y yVar, long j10) throws IOException {
        return this.f95088e.t();
    }

    @Override // com.squareup.okhttp.internal.http.j
    public void f(com.squareup.okhttp.y yVar) throws IOException {
        if (this.f95088e != null) {
            return;
        }
        this.f95087d.G();
        com.squareup.okhttp.internal.framed.e eVarV = this.f95086c.V(this.f95086c.N() == x.HTTP_2 ? i(yVar) : m(yVar), this.f95087d.t(yVar), true);
        this.f95088e = eVarV;
        f1 f1VarX = eVarV.x();
        long jT = this.f95087d.f95096a.t();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        f1VarX.k(jT, timeUnit);
        this.f95088e.E().k(this.f95087d.f95096a.x(), timeUnit);
    }

    @Override // com.squareup.okhttp.internal.http.j
    public b0 g(a0 a0Var) throws IOException {
        return new l(a0Var.s(), m0.e(new a(this.f95088e.u())));
    }
}