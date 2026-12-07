package net.time4j.format.expert;

import java.io.IOException;
import java.text.ParseException;
import java.util.Collections;
import java.util.Locale;
import net.time4j.format.expert.c;
import net.time4j.i1;
import net.time4j.m0;
import net.time4j.n0;

/* JADX INFO: compiled from: Iso8601Format.java */
/* JADX INFO: loaded from: classes7.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char f113720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f113721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f113722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final net.time4j.engine.o<net.time4j.engine.p> f113723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final net.time4j.engine.o<Character> f113724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final net.time4j.format.expert.c<net.time4j.l0> f113725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final net.time4j.format.expert.c<net.time4j.l0> f113726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final net.time4j.format.expert.c<net.time4j.l0> f113727h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final net.time4j.format.expert.c<net.time4j.l0> f113728i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final net.time4j.format.expert.c<net.time4j.l0> f113729j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final net.time4j.format.expert.c<net.time4j.l0> f113730k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final net.time4j.format.expert.c<net.time4j.l0> f113731l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final net.time4j.format.expert.c<net.time4j.l0> f113732m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final net.time4j.format.expert.c<m0> f113733n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final net.time4j.format.expert.c<m0> f113734o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final net.time4j.format.expert.c<n0> f113735p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final net.time4j.format.expert.c<n0> f113736q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final net.time4j.format.expert.c<net.time4j.d0> f113737r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final net.time4j.format.expert.c<net.time4j.d0> f113738s;

    /* JADX INFO: compiled from: Iso8601Format.java */
    static class a implements e<net.time4j.l0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f113739a;

        a(boolean z10) {
            this.f113739a = z10;
        }

        public <R> R a(net.time4j.l0 l0Var, Appendable appendable, net.time4j.engine.d dVar, net.time4j.engine.t<net.time4j.engine.p, R> tVar) throws IOException {
            (this.f113739a ? n.f113726g : n.f113725f).d0(l0Var, appendable, dVar);
            return null;
        }

        @Override // net.time4j.format.expert.e
        public /* bridge */ /* synthetic */ Object k(net.time4j.l0 l0Var, Appendable appendable, net.time4j.engine.d dVar, net.time4j.engine.t tVar) throws IOException {
            a(l0Var, appendable, dVar, tVar);
            return null;
        }
    }

    /* JADX INFO: compiled from: Iso8601Format.java */
    static class b implements net.time4j.format.expert.d<net.time4j.l0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f113740a;

        b(boolean z10) {
            this.f113740a = z10;
        }

        @Override // net.time4j.format.expert.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public net.time4j.l0 g(CharSequence charSequence, w wVar, net.time4j.engine.d dVar) {
            int length = charSequence.length();
            int iF = wVar.f();
            int i10 = length - iF;
            int i11 = 0;
            for (int i12 = iF + 1; i12 < length; i12++) {
                char cCharAt = charSequence.charAt(i12);
                if (cCharAt == '-') {
                    i11++;
                } else {
                    if (cCharAt == '/' || cCharAt == 'T') {
                        i10 = i12 - iF;
                        break;
                    }
                    if (cCharAt == 'W') {
                        return this.f113740a ? n.f113730k.X(charSequence, wVar) : n.f113729j.X(charSequence, wVar);
                    }
                }
            }
            if (this.f113740a) {
                return i11 == 1 ? n.f113728i.X(charSequence, wVar) : n.f113726g.X(charSequence, wVar);
            }
            int i13 = i10 - 4;
            char cCharAt2 = charSequence.charAt(iF);
            if (cCharAt2 == '+' || cCharAt2 == '-') {
                i13 = i10 - 6;
            }
            return i13 == 3 ? n.f113727h.X(charSequence, wVar) : n.f113725f.X(charSequence, wVar);
        }
    }

    /* JADX INFO: compiled from: Iso8601Format.java */
    private static class c implements net.time4j.engine.o<net.time4j.engine.p> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.engine.q<Integer> f113741a;

        /* JADX INFO: compiled from: Iso8601Format.java */
        class a implements net.time4j.engine.o<net.time4j.engine.p> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f113742a;

            a(c cVar) {
                this.f113742a = cVar;
            }

            @Override // net.time4j.engine.o
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean test(net.time4j.engine.p pVar) {
                return c.this.test(pVar) || this.f113742a.test(pVar);
            }
        }

        c(net.time4j.engine.q<Integer> qVar) {
            this.f113741a = qVar;
        }

        net.time4j.engine.o<net.time4j.engine.p> a(c cVar) {
            return new a(cVar);
        }

        @Override // net.time4j.engine.o
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean test(net.time4j.engine.p pVar) {
            return pVar.s(this.f113741a) > 0;
        }
    }

    /* JADX INFO: compiled from: Iso8601Format.java */
    private static class d implements net.time4j.engine.o<Character> {
        private d() {
        }

        @Override // net.time4j.engine.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Character ch) {
            return ch.charValue() == 'T';
        }

        d(a aVar) {
        }
    }

    static {
        f113720a = Boolean.getBoolean("net.time4j.format.iso.decimal.dot") ? org.apache.commons.io.j.f116242a : ',';
        c cVar = new c(m0.B);
        f113721b = cVar;
        c cVar2 = new c(m0.F);
        f113722c = cVar2;
        f113723d = cVar.new a(cVar2);
        f113724e = new d();
        f113725f = b(false);
        f113726g = b(true);
        f113727h = h(false);
        f113728i = h(true);
        f113729j = m(false);
        f113730k = m(true);
        f113731l = c(false);
        f113732m = c(true);
        f113733n = k(false);
        f113734o = k(true);
        f113735p = l(false);
        f113736q = l(true);
        f113737r = g(false);
        f113738s = g(true);
    }

    private n() {
    }

    private static <T extends net.time4j.engine.r<T>> void a(c.d<T> dVar, boolean z10) {
        dVar.u0(net.time4j.format.a.f113530l, net.time4j.format.j.ARABIC);
        dVar.s0(net.time4j.format.a.f113531m, '0');
        dVar.l(m0.f114118y, 2);
        dVar.r0(null);
        if (z10) {
            dVar.r(':');
        }
        dVar.l(m0.f114119z, 2);
        dVar.r0(f113723d);
        if (z10) {
            dVar.r(':');
        }
        dVar.l(m0.B, 2);
        dVar.r0(f113722c);
        if (f113720a == ',') {
            dVar.s(',', org.apache.commons.io.j.f116242a);
        } else {
            dVar.s(org.apache.commons.io.j.f116242a, ',');
        }
        dVar.n(m0.F, 0, 9, false);
        for (int i10 = 0; i10 < 5; i10++) {
            dVar.a0();
        }
    }

    private static net.time4j.format.expert.c<net.time4j.l0> b(boolean z10) {
        c.d dVarI0 = net.time4j.format.expert.c.i0(net.time4j.l0.class, Locale.ROOT);
        dVarI0.u0(net.time4j.format.a.f113530l, net.time4j.format.j.ARABIC);
        dVarI0.s0(net.time4j.format.a.f113531m, '0');
        dVarI0.q(net.time4j.l0.f114067q, 4, 9, b0.SHOW_WHEN_BIG_NUMBER);
        if (z10) {
            dVarI0.r(org.objectweb.asm.signature.b.f117578c);
        }
        dVarI0.l(net.time4j.l0.f114071u, 2);
        if (z10) {
            dVarI0.r(org.objectweb.asm.signature.b.f117578c);
        }
        dVarI0.l(net.time4j.l0.f114072v, 2);
        dVarI0.a0();
        dVarI0.a0();
        return dVarI0.U().u0(net.time4j.format.a.f113524f, net.time4j.format.g.STRICT);
    }

    private static net.time4j.format.expert.c<net.time4j.l0> c(boolean z10) {
        c.d dVarI0 = net.time4j.format.expert.c.i0(net.time4j.l0.class, Locale.ROOT);
        dVarI0.e(net.time4j.l0.f114066p, new a(z10), new b(z10));
        return dVarI0.U().u0(net.time4j.format.a.f113524f, net.time4j.format.g.STRICT);
    }

    private static net.time4j.format.expert.d<net.time4j.l0> d(boolean z10) {
        return new b(z10);
    }

    private static e<net.time4j.l0> e(boolean z10) {
        return new a(z10);
    }

    private static net.time4j.format.expert.c<net.time4j.d0> f(net.time4j.format.e eVar, boolean z10) {
        c.d dVarI0 = net.time4j.format.expert.c.i0(net.time4j.d0.class, Locale.ROOT);
        dVarI0.e(net.time4j.l0.f114066p, new a(z10), new b(z10));
        dVarI0.r('T');
        a(dVarI0, z10);
        dVarI0.R(eVar, z10, Collections.singletonList("Z"));
        return dVarI0.U();
    }

    private static net.time4j.format.expert.c<net.time4j.d0> g(boolean z10) {
        c.d dVarI0 = net.time4j.format.expert.c.i0(net.time4j.d0.class, Locale.ROOT);
        dVarI0.e(net.time4j.d0.t0().e0(), f(net.time4j.format.e.MEDIUM, z10), f(net.time4j.format.e.SHORT, z10));
        return dVarI0.U().u0(net.time4j.format.a.f113524f, net.time4j.format.g.STRICT).f(net.time4j.tz.p.f114398k);
    }

    private static net.time4j.format.expert.c<net.time4j.l0> h(boolean z10) {
        c.d dVarI0 = net.time4j.format.expert.c.i0(net.time4j.l0.class, Locale.ROOT);
        dVarI0.u0(net.time4j.format.a.f113530l, net.time4j.format.j.ARABIC);
        dVarI0.s0(net.time4j.format.a.f113531m, '0');
        dVarI0.q(net.time4j.l0.f114067q, 4, 9, b0.SHOW_WHEN_BIG_NUMBER);
        if (z10) {
            dVarI0.r(org.objectweb.asm.signature.b.f117578c);
        }
        dVarI0.l(net.time4j.l0.f114074x, 3);
        dVarI0.a0();
        dVarI0.a0();
        return dVarI0.U().u0(net.time4j.format.a.f113524f, net.time4j.format.g.STRICT);
    }

    public static net.time4j.l0 i(CharSequence charSequence) throws ParseException {
        w wVar = new w(0);
        net.time4j.l0 l0VarJ = j(charSequence, wVar);
        if (l0VarJ == null || wVar.i()) {
            throw new ParseException(wVar.d(), wVar.c());
        }
        if (wVar.f() >= charSequence.length()) {
            return l0VarJ;
        }
        throw new ParseException("Trailing characters found: " + ((Object) charSequence), wVar.f());
    }

    public static net.time4j.l0 j(CharSequence charSequence, w wVar) {
        int length = charSequence.length();
        int iF = wVar.f();
        int i10 = length - iF;
        if (i10 < 7) {
            wVar.l(length, "Too short to be compatible with ISO-8601: " + ((Object) charSequence.subSequence(iF, length)));
            return null;
        }
        int i11 = 0;
        for (int i12 = iF + 1; i12 < length; i12++) {
            char cCharAt = charSequence.charAt(i12);
            if (cCharAt == '-') {
                i11++;
            } else {
                if (cCharAt == '/' || cCharAt == 'T') {
                    i10 = i12 - iF;
                    break;
                }
                if (cCharAt == 'W') {
                    return i11 > 0 ? f113730k.X(charSequence, wVar) : f113729j.X(charSequence, wVar);
                }
            }
        }
        if (i11 != 0) {
            return i11 == 1 ? f113728i.X(charSequence, wVar) : f113726g.X(charSequence, wVar);
        }
        int i13 = i10 - 4;
        char cCharAt2 = charSequence.charAt(iF);
        if (cCharAt2 == '+' || cCharAt2 == '-') {
            i13 = i10 - 6;
        }
        return i13 == 3 ? f113727h.X(charSequence, wVar) : f113725f.X(charSequence, wVar);
    }

    private static net.time4j.format.expert.c<m0> k(boolean z10) {
        c.d dVarI0 = net.time4j.format.expert.c.i0(m0.class, Locale.ROOT);
        dVarI0.p0(f113724e, 1);
        a(dVarI0, z10);
        return dVarI0.U().u0(net.time4j.format.a.f113524f, net.time4j.format.g.STRICT);
    }

    private static net.time4j.format.expert.c<n0> l(boolean z10) {
        c.d dVarI0 = net.time4j.format.expert.c.i0(n0.class, Locale.ROOT);
        dVarI0.e(net.time4j.l0.f114066p, new a(z10), new b(z10));
        dVarI0.r('T');
        a(dVarI0, z10);
        return dVarI0.U().u0(net.time4j.format.a.f113524f, net.time4j.format.g.STRICT);
    }

    private static net.time4j.format.expert.c<net.time4j.l0> m(boolean z10) {
        c.d dVarI0 = net.time4j.format.expert.c.i0(net.time4j.l0.class, Locale.ROOT);
        dVarI0.u0(net.time4j.format.a.f113530l, net.time4j.format.j.ARABIC);
        dVarI0.s0(net.time4j.format.a.f113531m, '0');
        dVarI0.q(net.time4j.l0.f114068r, 4, 9, b0.SHOW_WHEN_BIG_NUMBER);
        if (z10) {
            dVarI0.r(org.objectweb.asm.signature.b.f117578c);
        }
        dVarI0.r('W');
        dVarI0.l(i1.f113988q.p(), 2);
        if (z10) {
            dVarI0.r(org.objectweb.asm.signature.b.f117578c);
        }
        dVarI0.m(net.time4j.l0.f114073w, 1);
        dVarI0.a0();
        dVarI0.a0();
        return dVarI0.U().u0(net.time4j.format.a.f113524f, net.time4j.format.g.STRICT);
    }
}