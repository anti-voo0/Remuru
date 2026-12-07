package net.time4j.history;

import androidx.collection.n3;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.text.ParsePosition;
import java.util.List;
import java.util.Locale;
import net.time4j.e0;
import net.time4j.engine.ChronoException;
import net.time4j.engine.a0;
import net.time4j.engine.q;
import net.time4j.engine.r;
import net.time4j.format.u;
import net.time4j.format.x;
import net.time4j.l0;

/* JADX INFO: compiled from: HistoricIntegerElement.java */
/* JADX INFO: loaded from: classes7.dex */
final class l extends net.time4j.history.internal.c implements ec.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f113954g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f113955h = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f113956i = 4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f113957j = 5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f113958k = 6;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f113959l = 7;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f113960m = 8;
    private static final long serialVersionUID = -6283098762945747308L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient int f113961f;
    private final d history;

    /* JADX INFO: compiled from: HistoricIntegerElement.java */
    private static class a<C extends r<C>> implements a0<C, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f113962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f113963b;

        a(int i10, d dVar) {
            this.f113962a = i10;
            this.f113963b = dVar;
        }

        private h b(C c10, int i10) {
            h hVarE = this.f113963b.e((l0) c10.v(l0.f114066p));
            p pVar = p.DUAL_DATING;
            o oVarW = this.f113963b.w();
            int i11 = this.f113962a;
            switch (i11) {
                case 2:
                    break;
                case 3:
                    return this.f113963b.a(h.g(hVarE.c(), hVarE.e(), i10, hVarE.b()));
                case 4:
                    return h.g(hVarE.c(), hVarE.e(), hVarE.d(), i10);
                case 5:
                    int iC = this.f113963b.w().c(hVarE);
                    h hVarM = this.f113963b.m(hVarE.c(), iC);
                    int iV = this.f113963b.v(hVarE.c(), iC);
                    if (i10 == 1) {
                        return hVarM;
                    }
                    if (i10 <= 1 || i10 > iV) {
                        throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
                    }
                    return this.f113963b.e((l0) this.f113963b.d(hVarM).f0(net.time4j.engine.i.i(i10 - 1)));
                case 6:
                case 7:
                    pVar = i11 == 6 ? p.AFTER_NEW_YEAR : p.BEFORE_NEW_YEAR;
                    break;
                case 8:
                    int iE = hVarE.e() % 100;
                    return this.f113963b.a(h.h(hVarE.c(), ((i10 - 1) * 100) + (iE != 0 ? iE : 100), hVarE.d(), hVarE.b(), pVar, oVarW));
                default:
                    throw new UnsupportedOperationException("Unknown element index: " + this.f113962a);
            }
            return this.f113963b.a(h.h(hVarE.c(), i10, hVarE.d(), hVarE.b(), pVar, oVarW));
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ q a(Object obj) {
            e((r) obj);
            throw null;
        }

        public q<?> c(C c10) {
            throw new UnsupportedOperationException("Never called.");
        }

        public q<?> e(C c10) {
            throw new UnsupportedOperationException("Never called.");
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Integer u(C c10) {
            h hVarB;
            int iD;
            try {
                h hVarE = this.f113963b.e((l0) c10.v(l0.f114066p));
                int i10 = 8;
                int i11 = 999984973;
                switch (this.f113962a) {
                    case 2:
                    case 6:
                    case 7:
                    case 8:
                        d dVar = this.f113963b;
                        if (dVar != d.f113901s) {
                            if (dVar == d.f113900r) {
                                i11 = hVarE.c() == j.BC ? 999979466 : 999979465;
                            } else if (dVar == d.f113899q) {
                                i11 = hVarE.c() == j.BC ? 1000000000 : 999999999;
                            } else {
                                i11 = hVarE.c() == j.BC ? 45 : 9999;
                            }
                        }
                        if (this.f113962a == 8) {
                            i11 = ((i11 - 1) / 100) + 1;
                        }
                        return Integer.valueOf(i11);
                    case 3:
                        if (hVarE.c() != j.BYZANTINE || hVarE.e() != 999984973) {
                            i10 = 12;
                        }
                        hVarB = b(c10, i10);
                        iD = i10;
                        break;
                    case 4:
                        iD = this.f113963b.k(hVarE).d(hVarE);
                        hVarB = b(c10, iD);
                        break;
                    case 5:
                        int iV = this.f113963b.v(hVarE.c(), this.f113963b.w().c(hVarE));
                        if (iV != -1) {
                            return Integer.valueOf(iV);
                        }
                        throw new ChronoException("Length of historic year undefined.");
                    default:
                        throw new UnsupportedOperationException("Unknown element index: " + this.f113962a);
                }
                if (this.f113963b.B(hVarB)) {
                    return Integer.valueOf(iD);
                }
                List<f> listP = this.f113963b.p();
                int size = listP.size() - 1;
                while (true) {
                    if (size >= 0) {
                        f fVar = listP.get(size);
                        if (hVarE.compareTo(fVar.f113928c) < 0) {
                            hVarB = fVar.f113929d;
                        } else {
                            size--;
                        }
                    }
                }
                return Integer.valueOf(this.f113962a == 3 ? hVarB.d() : hVarB.b());
            } catch (RuntimeException e10) {
                throw new ChronoException(e10.getMessage(), (Throwable) e10);
            }
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer v(C c10) {
            try {
                h hVarE = this.f113963b.e((l0) c10.v(l0.f114066p));
                int i10 = this.f113962a;
                if (i10 != 2 && i10 != 6 && i10 != 7 && i10 != 8) {
                    h hVarB = b(c10, 1);
                    if (this.f113963b.B(hVarB)) {
                        return 1;
                    }
                    if (this.f113962a == 5) {
                        throw new ChronoException("Historic New Year cannot be determined.");
                    }
                    List<f> listP = this.f113963b.p();
                    int size = listP.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        f fVar = listP.get(size);
                        if (hVarE.compareTo(fVar.f113928c) >= 0) {
                            hVarB = fVar.f113928c;
                            break;
                        }
                        size--;
                    }
                    return Integer.valueOf(this.f113962a == 3 ? hVarB.d() : hVarB.b());
                }
                return (hVarE.c() != j.BYZANTINE || hVarE.d() < 9) ? 1 : 0;
            } catch (IllegalArgumentException e10) {
                throw new ChronoException(e10.getMessage(), (Throwable) e10);
            }
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Integer p(C c10) {
            int iE;
            try {
                l0 l0Var = (l0) c10.v(l0.f114066p);
                h hVarE = this.f113963b.e(l0Var);
                switch (this.f113962a) {
                    case 2:
                        iE = hVarE.e();
                        break;
                    case 3:
                        iE = hVarE.d();
                        break;
                    case 4:
                        iE = hVarE.b();
                        break;
                    case 5:
                        iE = (int) ((l0Var.d() - this.f113963b.d(this.f113963b.m(hVarE.c(), this.f113963b.w().c(hVarE))).d()) + 1);
                        break;
                    case 6:
                    case 7:
                        iE = this.f113963b.w().c(hVarE);
                        break;
                    case 8:
                        iE = ((hVarE.e() - 1) / 100) + 1;
                        break;
                    default:
                        throw new UnsupportedOperationException("Unknown element index: " + this.f113962a);
                }
                return Integer.valueOf(iE);
            } catch (IllegalArgumentException e10) {
                throw new ChronoException(e10.getMessage(), (Throwable) e10);
            }
        }

        @Override // net.time4j.engine.a0
        public boolean l(C c10, Integer num) {
            if (num == null) {
                return false;
            }
            try {
                return this.f113963b.B(b(c10, num.intValue()));
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C o(C c10, Integer num, boolean z10) {
            if (num == null) {
                throw new IllegalArgumentException("Missing historic element value.");
            }
            return (C) c10.J(l0.f114066p, this.f113963b.d(b(c10, num.intValue())));
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ q r(Object obj) {
            c((r) obj);
            throw null;
        }
    }

    l(char c10, int i10, int i11, d dVar, int i12) {
        super(b0(i12), c10, i10, i11);
        this.history = dVar;
        this.f113961f = i12;
    }

    private void P(String str, int i10) {
        if (str.length() <= i10) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Element ");
        sb2.append(name());
        sb2.append(" cannot be printed as the formatted value ");
        sb2.append(str);
        sb2.append(" exceeds the maximum width of ");
        throw new IllegalArgumentException(android.support.v4.media.b.a(sb2, i10, "."));
    }

    private String Q(net.time4j.format.j jVar, char c10, int i10, int i11, int i12) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(jVar.q(i10));
        sb2.append('/');
        if (jVar.l() && i11 >= 100 && net.time4j.base.c.a(i10, 100) == net.time4j.base.c.a(i11, 100)) {
            int iC = net.time4j.base.c.c(i11, 100);
            if (iC < 10) {
                sb2.append(c10);
            }
            sb2.append(jVar.q(iC));
        } else {
            sb2.append(jVar.q(i11));
        }
        return jVar.l() ? W(sb2.toString(), i12, c10) : sb2.toString();
    }

    private int R(int i10, int i11, int i12) {
        if (i11 < 0) {
            return Integer.MAX_VALUE;
        }
        if (i11 >= 100 || i10 < 100) {
            return Integer.MAX_VALUE;
        }
        int i13 = i11 < 10 ? 10 : 100;
        if (Math.abs(i11 - net.time4j.base.c.c(i10, i13)) <= i12) {
            return (net.time4j.base.c.a(i10, i13) * i13) + i11;
        }
        return Integer.MAX_VALUE;
    }

    private u V(net.time4j.engine.d dVar, net.time4j.format.m mVar) {
        return net.time4j.format.b.f((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT)).n((x) dVar.b(net.time4j.format.a.f113525g, x.WIDE), mVar);
    }

    private static String W(String str, int i10, char c10) {
        int length = str.length();
        if (i10 <= length) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        int i11 = i10 - length;
        for (int i12 = 0; i12 < i11; i12++) {
            sb2.append(c10);
        }
        sb2.append(str);
        return sb2.toString();
    }

    private static int a0(net.time4j.format.j jVar, char c10, CharSequence charSequence, int i10, ParsePosition parsePosition, net.time4j.format.g gVar) {
        int i11;
        boolean z10;
        int iCharAt;
        long jO = 0;
        if (jVar.l()) {
            if (jVar == net.time4j.format.j.ARABIC && charSequence.charAt(i10) == '-') {
                i11 = i10 + 1;
                z10 = true;
            } else {
                i11 = i10;
                z10 = false;
            }
            iCharAt = gVar.c() ? 0 : jVar.j().charAt(0);
            int iMin = Math.min(i11 + 9, charSequence.length());
            int i12 = i11;
            while (i11 < iMin) {
                int iCharAt2 = charSequence.charAt(i11) - c10;
                if (iCharAt2 >= 0 && iCharAt2 <= 9) {
                    jO = (jO * 10) + ((long) iCharAt2);
                    i12++;
                } else {
                    if (iCharAt == 0 || c10 == iCharAt || (iCharAt = charSequence.charAt(i11) - iCharAt) < 0 || iCharAt > 9) {
                        break;
                    }
                    jO = (jO * 10) + ((long) iCharAt);
                    i12++;
                    c10 = iCharAt;
                }
                i11++;
            }
            if (jO > n3.f6103c) {
                parsePosition.setErrorIndex(i10);
                return Integer.MIN_VALUE;
            }
            if (!z10) {
                i10 = i12;
            } else if (i12 != i10 + 1) {
                jO = net.time4j.base.c.k(jO);
                i10 = i12;
            }
        } else {
            int length = charSequence.length();
            for (int i13 = i10; i13 < length && jVar.h(charSequence.charAt(i13)); i13++) {
                iCharAt++;
            }
            if (iCharAt > 0) {
                int i14 = iCharAt + i10;
                jO = jVar.o(charSequence.subSequence(i10, i14).toString(), gVar);
                i10 = i14;
            }
        }
        parsePosition.setIndex(i10);
        return (int) jO;
    }

    private static String b0(int i10) {
        switch (i10) {
            case 2:
                return "YEAR_OF_ERA";
            case 3:
                return "HISTORIC_MONTH";
            case 4:
                return "HISTORIC_DAY_OF_MONTH";
            case 5:
                return "HISTORIC_DAY_OF_YEAR";
            case 6:
                return "YEAR_AFTER";
            case 7:
                return "YEAR_BEFORE";
            case 8:
                return "CENTURY_OF_ERA";
            default:
                throw new UnsupportedOperationException(android.support.v4.media.a.a("Unknown element index: ", i10));
        }
    }

    private Object readResolve() throws ObjectStreamException {
        String strName = name();
        if (strName.equals("YEAR_OF_ERA")) {
            return this.history.M();
        }
        if (strName.equals("HISTORIC_MONTH")) {
            return this.history.C();
        }
        if (strName.equals("HISTORIC_DAY_OF_MONTH")) {
            return this.history.g();
        }
        if (strName.equals("HISTORIC_DAY_OF_YEAR")) {
            return this.history.h();
        }
        if (strName.equals("YEAR_AFTER")) {
            return this.history.L(p.AFTER_NEW_YEAR);
        }
        if (strName.equals("YEAR_BEFORE")) {
            return this.history.L(p.BEFORE_NEW_YEAR);
        }
        if (strName.equals("CENTURY_OF_ERA")) {
            return this.history.b();
        }
        throw new InvalidObjectException("Unknown element: ".concat(strName));
    }

    @Override // net.time4j.engine.e
    protected boolean A(net.time4j.engine.e<?> eVar) {
        return this.history.equals(((l) eVar).history);
    }

    @Override // ec.a
    public void D0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, net.time4j.format.j jVar, char c10, int i10, int i11) throws IOException {
        int iC;
        if (this.f113961f == 5) {
            appendable.append(String.valueOf(pVar.v(this.history.h())));
            return;
        }
        h hVarE = pVar instanceof net.time4j.base.a ? this.history.e(l0.d1((net.time4j.base.a) pVar)) : (h) pVar.v(this.history.f());
        int i12 = this.f113961f;
        if (i12 != 2) {
            if (i12 != 3) {
                if (i12 != 4) {
                    throw new ChronoException("Not printable as text: " + name());
                }
                appendable.append(String.valueOf(hVarE.b()));
                return;
            }
            int iIntValue = ((Integer) dVar.b(ec.a.W1, 0)).intValue();
            int iD = hVarE.d();
            if (iIntValue == 0) {
                appendable.append(V(dVar, (net.time4j.format.m) dVar.b(net.time4j.format.a.f113526h, net.time4j.format.m.FORMAT)).g(e0.n(iD)));
                return;
            }
            String strQ = jVar.q(iD);
            if (jVar.l()) {
                strQ = W(strQ, iIntValue, c10);
            }
            appendable.append(strQ);
            return;
        }
        o oVarW = this.history.w();
        int iE = hVarE.e();
        String string = null;
        if (!o.f113967d.equals(oVarW) && (iC = oVarW.c(hVarE)) != iE) {
            net.time4j.engine.c<p> cVar = d.f113898p;
            p pVar2 = p.DUAL_DATING;
            if (dVar.b(cVar, pVar2) == pVar2) {
                string = Q(jVar, c10, iC, iE, i10);
            } else {
                iE = iC;
            }
        }
        if (string == null) {
            string = jVar.l() ? W(jVar.q(iE), i10, c10) : jVar.q(iE);
        }
        if (jVar.l()) {
            char cCharAt = jVar.j().charAt(0);
            if (c10 != cCharAt) {
                StringBuilder sb2 = new StringBuilder();
                int length = string.length();
                for (int i13 = 0; i13 < length; i13++) {
                    char cCharAt2 = string.charAt(i13);
                    if (jVar.h(cCharAt2)) {
                        sb2.append((char) ((c10 - cCharAt) + cCharAt2));
                    } else {
                        sb2.append(cCharAt2);
                    }
                }
                string = sb2.toString();
            }
            P(string, i11);
        }
        appendable.append(string);
    }

    @Override // ec.a
    public Integer F(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar, r<?> rVar) {
        int i10 = this.f113961f;
        if (i10 == 3) {
            int index = parsePosition.getIndex();
            if (((Integer) dVar.b(ec.a.W1, 0)).intValue() == 0) {
                net.time4j.engine.c cVar = net.time4j.format.a.f113526h;
                net.time4j.format.m mVar = net.time4j.format.m.FORMAT;
                net.time4j.format.m mVar2 = (net.time4j.format.m) dVar.b(cVar, mVar);
                e0 e0Var = (e0) V(dVar, mVar2).d(charSequence, parsePosition, e0.class, dVar);
                if (e0Var == null && ((Boolean) dVar.b(net.time4j.format.a.f113529k, Boolean.TRUE)).booleanValue()) {
                    parsePosition.setErrorIndex(-1);
                    parsePosition.setIndex(index);
                    if (mVar2 == mVar) {
                        mVar = net.time4j.format.m.STANDALONE;
                    }
                    e0Var = (e0) V(dVar, mVar).d(charSequence, parsePosition, e0.class, dVar);
                }
                if (e0Var == null) {
                    return null;
                }
                return Integer.valueOf(e0Var.h());
            }
        } else if (i10 == 6 || i10 == 7 || i10 == 8) {
            throw new ChronoException("Not parseable as text element: " + name());
        }
        net.time4j.format.j jVar = (net.time4j.format.j) dVar.b(net.time4j.format.a.f113530l, net.time4j.format.j.ARABIC);
        net.time4j.engine.c cVar2 = net.time4j.format.a.f113531m;
        char cCharValue = dVar.c(cVar2) ? ((Character) dVar.a(cVar2)).charValue() : jVar.l() ? jVar.j().charAt(0) : '0';
        net.time4j.format.g gVar = jVar.l() ? net.time4j.format.g.SMART : (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART);
        int index2 = parsePosition.getIndex();
        int iA0 = a0(jVar, cCharValue, charSequence, index2, parsePosition, gVar);
        int index3 = parsePosition.getIndex();
        if (this.f113961f == 2 && index3 > index2 && !o.f113967d.equals(this.history.w()) && index3 < charSequence.length() && charSequence.charAt(index3) == '/') {
            net.time4j.engine.c<p> cVar3 = d.f113898p;
            p pVar = p.DUAL_DATING;
            if (dVar.b(cVar3, pVar) == pVar) {
                int i11 = index3 + 1;
                int iA02 = a0(jVar, cCharValue, charSequence, i11, parsePosition, gVar);
                int index4 = parsePosition.getIndex();
                if (index4 == i11) {
                    parsePosition.setIndex(index3);
                } else {
                    int i12 = this.history.w().f(j.AD, iA0) != n.CALCULUS_PISANUS ? 1 : 2;
                    int iR = R(iA0, iA02, i12);
                    if (jVar.l() && iR != Integer.MAX_VALUE) {
                        if (rVar != null) {
                            rVar.H(net.time4j.history.internal.c.f113947e, iA0);
                        }
                        index3 = index4;
                        iA0 = iR;
                    } else if (Math.abs(iA02 - iA0) <= i12) {
                        if (rVar != null) {
                            rVar.H(net.time4j.history.internal.c.f113947e, iA0);
                        }
                        iA0 = iA02;
                        index3 = index4;
                    } else {
                        parsePosition.setIndex(index3);
                    }
                }
            }
        }
        if (index3 != index2) {
            return Integer.valueOf(iA0);
        }
        parsePosition.setErrorIndex(index2);
        return null;
    }

    @Override // net.time4j.format.v
    public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException {
        net.time4j.format.j jVar = (net.time4j.format.j) dVar.b(net.time4j.format.a.f113530l, net.time4j.format.j.ARABIC);
        net.time4j.engine.c cVar = net.time4j.format.a.f113531m;
        D0(pVar, appendable, dVar, jVar, dVar.c(cVar) ? ((Character) dVar.a(cVar)).charValue() : jVar.l() ? jVar.j().charAt(0) : '0', 1, 10);
    }

    @Override // net.time4j.history.internal.c, net.time4j.engine.e
    protected boolean K() {
        return false;
    }

    public Integer Z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
        return F(charSequence, parsePosition, dVar, null);
    }

    @Override // net.time4j.engine.e
    protected <T extends r<T>> a0<T, Integer> y(net.time4j.engine.x<T> xVar) {
        if (xVar.R(l0.f114066p)) {
            return new a(this.f113961f, this.history);
        }
        return null;
    }

    @Override // net.time4j.format.v
    public Integer z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
        return F(charSequence, parsePosition, dVar, null);
    }
}