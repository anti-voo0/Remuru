package net.time4j.calendar;

import java.io.ObjectStreamException;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Locale;
import net.time4j.calendar.m0;
import net.time4j.calendar.n;

/* JADX INFO: compiled from: CyclicYear.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g extends m0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final g[] f113222q;
    private static final long serialVersionUID = 4908662352833192131L;

    /* JADX INFO: compiled from: CyclicYear.java */
    class a extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f113223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f113224b;

        a(int i10, int i11) {
            this.f113223a = i10;
            this.f113224b = i11;
        }

        @Override // net.time4j.calendar.n
        public int f() {
            int i10 = this.f113223a;
            int i11 = this.f113224b;
            return i10 + i11 + (i11 < 0 ? 2696 : 2636);
        }
    }

    /* JADX INFO: compiled from: CyclicYear.java */
    class b extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f113226a;

        b(int i10) {
            this.f113226a = i10;
        }

        @Override // net.time4j.calendar.n
        public int f() {
            return (g.this.getNumber() + ((this.f113226a - 1) * 60)) - 1;
        }
    }

    static {
        g[] gVarArr = new g[60];
        int i10 = 0;
        while (i10 < 60) {
            int i11 = i10 + 1;
            gVarArr[i10] = new g(i11);
            i10 = i11;
        }
        f113222q = gVarArr;
    }

    private g(int i10) {
        super(i10);
    }

    public static g r(int i10) {
        if (i10 < 1 || i10 > 60) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
        }
        return f113222q[i10 - 1];
    }

    public static g s(m0.b bVar, m0.a aVar) {
        return r(m0.k(bVar, aVar).getNumber());
    }

    static g t(CharSequence charSequence, ParsePosition parsePosition, Locale locale, boolean z10) {
        m0 m0VarL = m0.l(charSequence, parsePosition, locale, z10);
        if (m0VarL == null) {
            return null;
        }
        return r(m0VarL.getNumber());
    }

    public static g u(String str, Locale locale) throws ParseException {
        return r(m0.m(str, locale).getNumber());
    }

    public n p(int i10) {
        if (i10 >= 1) {
            return new b(i10);
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Cycle number must not be smaller than 1: ", i10));
    }

    public n q(c cVar) {
        if (!cVar.f()) {
            throw new IllegalArgumentException("Chinese era must be related to a Qing dynasty.");
        }
        if (cVar != c.QING_KANGXI_1662_1723 || getNumber() != 39) {
            int iE = cVar.e();
            return new a(iE, getNumber() - new n.a(iE).g().getNumber());
        }
        throw new IllegalArgumentException("Ambivalent cyclic year in Kangxi-era (1662 or 1722): " + g(Locale.ROOT));
    }

    @Override // net.time4j.calendar.m0
    Object readResolve() throws ObjectStreamException {
        return r(getNumber());
    }

    @Override // net.time4j.calendar.m0
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public g n(int i10) {
        return i10 == 0 ? this : r(super.n(i10).getNumber());
    }
}