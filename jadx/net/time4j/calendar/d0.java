package net.time4j.calendar;

import java.io.IOException;
import java.io.ObjectStreamException;
import java.text.ParsePosition;
import java.util.Locale;
import net.time4j.engine.ChronoException;

/* JADX INFO: compiled from: KoreanEra.java */
/* JADX INFO: loaded from: classes7.dex */
public enum d0 implements net.time4j.engine.j {
    DANGI;

    private final transient net.time4j.engine.q<d0> eraElement;
    private final transient net.time4j.engine.q<Integer> yearOfEraElement;

    /* JADX INFO: compiled from: KoreanEra.java */
    private static class b extends net.time4j.format.d<d0> implements net.time4j.format.v<d0> {
        private static final long serialVersionUID = -5179188137244162427L;

        private b() {
            super("ERA");
        }

        private Object readResolve() throws ObjectStreamException {
            return d0.DANGI.a();
        }

        @Override // net.time4j.format.v
        public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException, ChronoException {
            appendable.append(d0.DANGI.c((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT), (net.time4j.format.x) dVar.b(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE)));
        }

        @Override // net.time4j.engine.e
        protected boolean K() {
            return true;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public d0 y0() {
            return d0.DANGI;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public d0 Y0() {
            return d0.DANGI;
        }

        @Override // net.time4j.format.v
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public d0 z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
            Locale locale = (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT);
            boolean zBooleanValue = ((Boolean) dVar.b(net.time4j.format.a.f113527i, Boolean.TRUE)).booleanValue();
            boolean zBooleanValue2 = ((Boolean) dVar.b(net.time4j.format.a.f113528j, Boolean.FALSE)).booleanValue();
            net.time4j.format.x xVar = (net.time4j.format.x) dVar.b(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE);
            int index = parsePosition.getIndex();
            d0 d0Var = d0.DANGI;
            String strC = d0Var.c(locale, xVar);
            int iMax = Math.max(Math.min(strC.length() + index, charSequence.length()), index);
            if (iMax > index) {
                String string = charSequence.subSequence(index, iMax).toString();
                if (zBooleanValue) {
                    strC = strC.toLowerCase(locale);
                    string = string.toLowerCase(locale);
                }
                if (strC.equals(string) || (zBooleanValue2 && strC.startsWith(string))) {
                    parsePosition.setIndex(iMax);
                    return d0Var;
                }
            }
            parsePosition.setErrorIndex(index);
            return null;
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return false;
        }

        @Override // net.time4j.engine.q
        public Class<d0> getType() {
            return d0.class;
        }

        @Override // net.time4j.engine.e, net.time4j.engine.q
        public char l() {
            return 'G';
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return true;
        }

        @Override // net.time4j.engine.e
        protected <T extends net.time4j.engine.r<T>> net.time4j.engine.a0<T, d0> y(net.time4j.engine.x<T> xVar) {
            if (xVar.R(net.time4j.l0.f114066p)) {
                return new c();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: KoreanEra.java */
    private static class c implements net.time4j.engine.a0<net.time4j.engine.r<?>, d0> {
        private c() {
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(net.time4j.engine.r<?> rVar) {
            c(rVar);
            throw null;
        }

        public net.time4j.engine.q<?> b(net.time4j.engine.r<?> rVar) {
            throw new AbstractMethodError("Never called.");
        }

        public net.time4j.engine.q<?> c(net.time4j.engine.r<?> rVar) {
            throw new AbstractMethodError("Never called.");
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public d0 u(net.time4j.engine.r<?> rVar) {
            return d0.DANGI;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public d0 v(net.time4j.engine.r<?> rVar) {
            return d0.DANGI;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public d0 p(net.time4j.engine.r<?> rVar) {
            return d0.DANGI;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(net.time4j.engine.r<?> rVar, d0 d0Var) {
            return d0Var == d0.DANGI;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.r<?> o(net.time4j.engine.r<?> rVar, d0 d0Var, boolean z10) {
            if (l(rVar, d0Var)) {
                return rVar;
            }
            throw new IllegalArgumentException("Invalid Korean era: " + d0Var);
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(net.time4j.engine.r<?> rVar) {
            b(rVar);
            throw null;
        }

        c(a aVar) {
        }
    }

    /* JADX INFO: compiled from: KoreanEra.java */
    private static class d implements net.time4j.engine.a0<net.time4j.engine.r<?>, Integer> {
        private d() {
        }

        private int e(net.time4j.engine.r<?> rVar) {
            return ((net.time4j.l0) rVar.v(net.time4j.l0.f114066p)).l() + 2333;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(net.time4j.engine.r<?> rVar) {
            c(rVar);
            throw null;
        }

        public net.time4j.engine.q<?> b(net.time4j.engine.r<?> rVar) {
            throw new AbstractMethodError("Never called.");
        }

        public net.time4j.engine.q<?> c(net.time4j.engine.r<?> rVar) {
            throw new AbstractMethodError("Never called.");
        }

        public Integer f(net.time4j.engine.r<?> rVar) {
            return 1000002332;
        }

        public Integer i(net.time4j.engine.r<?> rVar) {
            return -999997666;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Integer p(net.time4j.engine.r<?> rVar) {
            return Integer.valueOf(e(rVar));
        }

        @Override // net.time4j.engine.a0
        public boolean l(net.time4j.engine.r<?> rVar, Integer num) {
            return num != null && num.intValue() >= -999997666 && num.intValue() <= 1000002332;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.r<?> o(net.time4j.engine.r<?> rVar, Integer num, boolean z10) {
            if (num == null) {
                throw new IllegalArgumentException("Missing year of era.");
            }
            if (l(rVar, num)) {
                int iE = e(rVar);
                net.time4j.f fVar = net.time4j.l0.f114066p;
                return rVar.J(fVar, (net.time4j.l0) ((net.time4j.l0) rVar.v(fVar)).S(num.intValue() - iE, net.time4j.h.YEARS));
            }
            throw new IllegalArgumentException("Invalid year of era: " + num);
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(net.time4j.engine.r<?> rVar) {
            b(rVar);
            throw null;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ Integer u(net.time4j.engine.r<?> rVar) {
            return 1000002332;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ Integer v(net.time4j.engine.r<?> rVar) {
            return -999997666;
        }

        d(a aVar) {
        }
    }

    /* JADX INFO: compiled from: KoreanEra.java */
    private static class e extends net.time4j.format.d<Integer> {
        private static final long serialVersionUID = -7864513245908399367L;

        private e() {
            super("YEAR_OF_ERA");
        }

        private Object readResolve() throws ObjectStreamException {
            return d0.DANGI.d();
        }

        @Override // net.time4j.engine.e
        protected boolean K() {
            return true;
        }

        public Integer L() {
            return 5332;
        }

        public Integer N() {
            return 3978;
        }

        @Override // net.time4j.engine.q
        public /* bridge */ /* synthetic */ Object Y0() {
            return 3978;
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return false;
        }

        @Override // net.time4j.engine.q
        public Class<Integer> getType() {
            return Integer.class;
        }

        @Override // net.time4j.engine.e, net.time4j.engine.q
        public char l() {
            return 'y';
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return true;
        }

        @Override // net.time4j.engine.e
        protected <T extends net.time4j.engine.r<T>> net.time4j.engine.a0<T, Integer> y(net.time4j.engine.x<T> xVar) {
            if (xVar.R(net.time4j.l0.f114066p)) {
                return new d();
            }
            return null;
        }

        @Override // net.time4j.engine.q
        public /* bridge */ /* synthetic */ Object y0() {
            return 5332;
        }
    }

    d0() {
        this.eraElement = new b();
        this.yearOfEraElement = new e();
    }

    @net.time4j.engine.d0(format = "G")
    net.time4j.engine.q<d0> a() {
        return this.eraElement;
    }

    public String b(Locale locale) {
        return c(locale, net.time4j.format.x.WIDE);
    }

    public String c(Locale locale, net.time4j.format.x xVar) {
        return net.time4j.format.b.d("dangi", locale).c(xVar).g(this);
    }

    @net.time4j.engine.d0(format = "y")
    net.time4j.engine.q<Integer> d() {
        return this.yearOfEraElement;
    }
}