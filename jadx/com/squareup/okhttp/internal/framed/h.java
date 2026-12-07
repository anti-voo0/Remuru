package com.squareup.okhttp.internal.framed;

import com.google.common.primitives.t;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okio.c1;
import okio.m0;

/* JADX INFO: compiled from: Hpack.java */
/* JADX INFO: loaded from: classes7.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f94891a = 15;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f94892b = 31;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f94893c = 63;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f94894d = 127;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final f[] f94895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map<okio.o, Integer> f94896f;

    /* JADX INFO: compiled from: Hpack.java */
    static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final okio.n f94898b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f94899c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f94900d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f94902f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<f> f94897a = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        f[] f94901e = new f[8];

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f94903g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f94904h = 0;

        a(int i10, c1 c1Var) {
            this.f94902f = r0.length - 1;
            this.f94899c = i10;
            this.f94900d = i10;
            this.f94898b = m0.e(c1Var);
        }

        private void a() {
            int i10 = this.f94900d;
            int i11 = this.f94904h;
            if (i10 < i11) {
                if (i10 == 0) {
                    b();
                } else {
                    d(i11 - i10);
                }
            }
        }

        private void b() {
            this.f94897a.clear();
            Arrays.fill(this.f94901e, (Object) null);
            this.f94902f = this.f94901e.length - 1;
            this.f94903g = 0;
            this.f94904h = 0;
        }

        private int c(int i10) {
            return this.f94902f + 1 + i10;
        }

        private int d(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f94901e.length;
                while (true) {
                    length--;
                    i11 = this.f94902f;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    int i13 = this.f94901e[length].f94890c;
                    i10 -= i13;
                    this.f94904h -= i13;
                    this.f94903g--;
                    i12++;
                }
                f[] fVarArr = this.f94901e;
                System.arraycopy(fVarArr, i11 + 1, fVarArr, i11 + 1 + i12, this.f94903g);
                this.f94902f += i12;
            }
            return i12;
        }

        private okio.o f(int i10) {
            return i(i10) ? h.f94895e[i10].f94888a : this.f94901e[c(i10 - h.f94895e.length)].f94888a;
        }

        private void h(int i10, f fVar) {
            this.f94897a.add(fVar);
            int i11 = fVar.f94890c;
            if (i10 != -1) {
                i11 -= this.f94901e[c(i10)].f94890c;
            }
            int i12 = this.f94900d;
            if (i11 > i12) {
                b();
                return;
            }
            int iD = d((this.f94904h + i11) - i12);
            if (i10 == -1) {
                int i13 = this.f94903g + 1;
                f[] fVarArr = this.f94901e;
                if (i13 > fVarArr.length) {
                    f[] fVarArr2 = new f[fVarArr.length * 2];
                    System.arraycopy(fVarArr, 0, fVarArr2, fVarArr.length, fVarArr.length);
                    this.f94902f = this.f94901e.length - 1;
                    this.f94901e = fVarArr2;
                }
                int i14 = this.f94902f;
                this.f94902f = i14 - 1;
                this.f94901e[i14] = fVar;
                this.f94903g++;
            } else {
                this.f94901e[c(i10) + iD + i10] = fVar;
            }
            this.f94904h += i11;
        }

        private boolean i(int i10) {
            return i10 >= 0 && i10 <= h.f94895e.length - 1;
        }

        private int k() throws IOException {
            return this.f94898b.readByte() & 255;
        }

        private void n(int i10) throws IOException {
            if (i(i10)) {
                this.f94897a.add(h.f94895e[i10]);
                return;
            }
            int iC = c(i10 - h.f94895e.length);
            if (iC >= 0) {
                f[] fVarArr = this.f94901e;
                if (iC <= fVarArr.length - 1) {
                    this.f94897a.add(fVarArr[iC]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i10 + 1));
        }

        private void p(int i10) throws IOException {
            h(-1, new f(f(i10), l()));
        }

        private void q() throws IOException {
            okio.o oVarL = l();
            h.b(oVarL);
            h(-1, new f(oVarL, l()));
        }

        private void r(int i10) throws IOException {
            this.f94897a.add(new f(f(i10), l()));
        }

        private void s() throws IOException {
            okio.o oVarL = l();
            h.b(oVarL);
            this.f94897a.add(new f(oVarL, l()));
        }

        public List<f> e() {
            ArrayList arrayList = new ArrayList(this.f94897a);
            this.f94897a.clear();
            return arrayList;
        }

        void g(int i10) {
            this.f94899c = i10;
            this.f94900d = i10;
            a();
        }

        int j() {
            return this.f94900d;
        }

        okio.o l() throws IOException {
            int iK = k();
            boolean z10 = (iK & 128) == 128;
            int iO = o(iK, 127);
            return z10 ? okio.o.P(j.f().c(this.f94898b.y3(iO))) : this.f94898b.C1(iO);
        }

        void m() throws IOException {
            while (!this.f94898b.c4()) {
                byte b10 = this.f94898b.readByte();
                int i10 = b10 & 255;
                if (i10 == 128) {
                    throw new IOException("index == 0");
                }
                if ((b10 & 128) == 128) {
                    n(o(i10, 127) - 1);
                } else if (i10 == 64) {
                    q();
                } else if ((b10 & t.f84657a) == 64) {
                    p(o(i10, 63) - 1);
                } else if ((b10 & 32) == 32) {
                    int iO = o(i10, 31);
                    this.f94900d = iO;
                    if (iO < 0 || iO > this.f94899c) {
                        throw new IOException("Invalid dynamic table size update " + this.f94900d);
                    }
                    a();
                } else if (i10 == 16 || i10 == 0) {
                    s();
                } else {
                    r(o(i10, 15) - 1);
                }
            }
        }

        int o(int i10, int i11) throws IOException {
            int i12 = i10 & i11;
            if (i12 < i11) {
                return i12;
            }
            int i13 = 0;
            while (true) {
                int iK = k();
                if ((iK & 128) == 0) {
                    return i11 + (iK << i13);
                }
                i11 += (iK & 127) << i13;
                i13 += 7;
            }
        }
    }

    /* JADX INFO: compiled from: Hpack.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final okio.l f94905a;

        b(okio.l lVar) {
            this.f94905a = lVar;
        }

        void a(okio.o oVar) throws IOException {
            c(oVar.s(), 127, 0);
            this.f94905a.k0(oVar);
        }

        void b(List<f> list) throws IOException {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                okio.o oVarK0 = list.get(i10).f94888a.k0();
                Integer num = (Integer) h.f94896f.get(oVarK0);
                if (num != null) {
                    c(num.intValue() + 1, 15, 0);
                    a(list.get(i10).f94889b);
                } else {
                    this.f94905a.p0(0);
                    a(oVarK0);
                    a(list.get(i10).f94889b);
                }
            }
        }

        void c(int i10, int i11, int i12) throws IOException {
            if (i10 < i11) {
                this.f94905a.p0(i10 | i12);
                return;
            }
            this.f94905a.p0(i12 | i11);
            int i13 = i10 - i11;
            while (i13 >= 128) {
                this.f94905a.p0(128 | (i13 & 127));
                i13 >>>= 7;
            }
            this.f94905a.p0(i13);
        }
    }

    static {
        f fVar = new f(f.f94885h, okio.o.m(""));
        okio.o oVar = f.f94882e;
        f fVar2 = new f(oVar, okio.o.m("GET"));
        f fVar3 = new f(oVar, okio.o.m("POST"));
        okio.o oVar2 = f.f94883f;
        f fVar4 = new f(oVar2, okio.o.m("/"));
        f fVar5 = new f(oVar2, okio.o.m("/index.html"));
        okio.o oVar3 = f.f94884g;
        f fVar6 = new f(oVar3, okio.o.m("http"));
        f fVar7 = new f(oVar3, okio.o.m("https"));
        okio.o oVar4 = f.f94881d;
        f94895e = new f[]{fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7, new f(oVar4, okio.o.m("200")), new f(oVar4, okio.o.m("204")), new f(oVar4, okio.o.m("206")), new f(oVar4, okio.o.m("304")), new f(oVar4, okio.o.m("400")), new f(oVar4, okio.o.m("404")), new f(oVar4, okio.o.m("500")), new f("accept-charset", ""), new f("accept-encoding", "gzip, deflate"), new f("accept-language", ""), new f("accept-ranges", ""), new f("accept", ""), new f("access-control-allow-origin", ""), new f("age", ""), new f("allow", ""), new f("authorization", ""), new f("cache-control", ""), new f("content-disposition", ""), new f("content-encoding", ""), new f("content-language", ""), new f("content-length", ""), new f("content-location", ""), new f("content-range", ""), new f("content-type", ""), new f("cookie", ""), new f("date", ""), new f("etag", ""), new f("expect", ""), new f("expires", ""), new f("from", ""), new f("host", ""), new f("if-match", ""), new f("if-modified-since", ""), new f("if-none-match", ""), new f("if-range", ""), new f("if-unmodified-since", ""), new f("last-modified", ""), new f("link", ""), new f("location", ""), new f("max-forwards", ""), new f("proxy-authenticate", ""), new f("proxy-authorization", ""), new f("range", ""), new f("referer", ""), new f("refresh", ""), new f("retry-after", ""), new f("server", ""), new f("set-cookie", ""), new f("strict-transport-security", ""), new f("transfer-encoding", ""), new f("user-agent", ""), new f("vary", ""), new f("via", ""), new f("www-authenticate", "")};
        f94896f = e();
    }

    private h() {
    }

    static /* synthetic */ okio.o b(okio.o oVar) throws IOException {
        d(oVar);
        return oVar;
    }

    private static okio.o d(okio.o oVar) throws IOException {
        int iS = oVar.s();
        for (int i10 = 0; i10 < iS; i10++) {
            byte bG = oVar.G(i10);
            if (bG >= 65 && bG <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(oVar.s0()));
            }
        }
        return oVar;
    }

    private static Map<okio.o, Integer> e() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f94895e.length);
        int i10 = 0;
        while (true) {
            f[] fVarArr = f94895e;
            if (i10 >= fVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(fVarArr[i10].f94888a)) {
                linkedHashMap.put(fVarArr[i10].f94888a, Integer.valueOf(i10));
            }
            i10++;
        }
    }
}