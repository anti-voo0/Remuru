package net.time4j.format.platform;

import androidx.camera.camera2.internal.q2;
import ec.d;
import java.io.IOException;
import java.text.DateFormat;
import java.text.FieldPosition;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import net.time4j.c0;
import net.time4j.d0;
import net.time4j.engine.ChronoException;
import net.time4j.engine.q;
import net.time4j.engine.r;
import net.time4j.engine.x;
import net.time4j.format.a;
import net.time4j.format.e;
import net.time4j.format.g;
import net.time4j.format.t;
import net.time4j.g0;
import net.time4j.l0;
import net.time4j.l1;
import net.time4j.m0;
import net.time4j.n0;
import net.time4j.tz.k;
import net.time4j.tz.l;
import net.time4j.tz.p;
import net.time4j.x0;

/* JADX INFO: compiled from: SimpleFormatter.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a<T> implements t<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f113834f = "<RFC-1123>";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f113835g = "EEE, d MMM yyyy HH:mm:ss Z";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f113836h = "d MMM yyyy HH:mm:ss Z";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Date f113837i = new Date(Long.MIN_VALUE);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final l0 f113838j = l0.x1(1970, 1, 1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map<Class<?>, x<?>> f113839k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a<d0> f113840l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<T> f113841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f113842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Locale f113843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f113844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f113845e;

    /* JADX INFO: renamed from: net.time4j.format.platform.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SimpleFormatter.java */
    private static class C1239a extends r<C1239a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<q<?>, Object> f113846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private k f113847b = null;

        C1239a(b bVar) {
            HashMap map = new HashMap();
            if (bVar.isSet(1)) {
                map.put(l0.f114067q, Integer.valueOf(bVar.a(1)));
            }
            if (bVar.isSet(2)) {
                map.put(l0.f114071u, Integer.valueOf(bVar.a(2) + 1));
            }
            if (bVar.isSet(6)) {
                map.put(l0.f114074x, Integer.valueOf(bVar.a(6)));
            }
            if (bVar.isSet(5)) {
                map.put(l0.f114072v, Integer.valueOf(bVar.a(5)));
            }
            if (bVar.isSet(9)) {
                map.put(m0.f114113t, c0.values()[bVar.a(9)]);
            }
            if (bVar.isSet(10)) {
                map.put(m0.f114116w, Integer.valueOf(bVar.a(10)));
            }
            if (bVar.isSet(11)) {
                map.put(m0.f114117x, Integer.valueOf(bVar.a(11)));
            }
            if (bVar.isSet(12)) {
                map.put(m0.f114119z, Integer.valueOf(bVar.a(12)));
            }
            if (bVar.isSet(13)) {
                map.put(m0.B, Integer.valueOf(bVar.a(13)));
            }
            if (bVar.isSet(14)) {
                map.put(m0.D, Integer.valueOf(bVar.a(14)));
            }
            this.f113846a = Collections.unmodifiableMap(map);
        }

        private void L(q<?> qVar) {
            if (!this.f113846a.containsKey(qVar)) {
                throw new ChronoException(g0.a(qVar, new StringBuilder("Element not supported: ")));
            }
        }

        @Override // net.time4j.engine.r
        public Set<q<?>> B() {
            return Collections.unmodifiableSet(this.f113846a.keySet());
        }

        @Override // net.time4j.engine.r
        public <V> boolean F(q<V> qVar, V v10) {
            return qVar != null;
        }

        void M(k kVar) {
            this.f113847b = kVar;
        }

        @Override // net.time4j.engine.r
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public <V> C1239a J(q<V> qVar, V v10) {
            qVar.getClass();
            if (v10 == null) {
                this.f113846a.remove(qVar);
                return this;
            }
            this.f113846a.put(qVar, v10);
            return this;
        }

        @Override // net.time4j.engine.r, net.time4j.engine.p
        public boolean f() {
            return this.f113847b != null;
        }

        @Override // net.time4j.engine.r, net.time4j.engine.p
        public <V> V i(q<V> qVar) {
            L(qVar);
            return (V) qVar.Y0();
        }

        @Override // net.time4j.engine.r, net.time4j.engine.p
        public boolean o(q<?> qVar) {
            return this.f113846a.containsKey(qVar);
        }

        @Override // net.time4j.engine.r, net.time4j.engine.p
        public <V> V p(q<V> qVar) {
            L(qVar);
            return (V) qVar.y0();
        }

        @Override // net.time4j.engine.r, net.time4j.engine.p
        public int s(q<Integer> qVar) {
            if (this.f113846a.containsKey(qVar)) {
                return ((Integer) Integer.class.cast(this.f113846a.get(qVar))).intValue();
            }
            return Integer.MIN_VALUE;
        }

        @Override // net.time4j.engine.r, net.time4j.engine.p
        public <V> V v(q<V> qVar) {
            L(qVar);
            return (V) qVar.getType().cast(this.f113846a.get(qVar));
        }

        @Override // net.time4j.engine.r, net.time4j.engine.p
        public k x() {
            k kVar = this.f113847b;
            if (kVar != null) {
                return kVar;
            }
            throw new ChronoException("Timezone was not parsed.");
        }

        @Override // net.time4j.engine.r
        protected x<C1239a> z() {
            throw new UnsupportedOperationException("Parsed values do not have any chronology.");
        }
    }

    /* JADX INFO: compiled from: SimpleFormatter.java */
    private static class b extends GregorianCalendar {
        b(TimeZone timeZone, Locale locale) {
            super(timeZone, locale);
            setGregorianChange(a.f113837i);
        }

        int a(int i10) {
            return super.internalGet(i10);
        }
    }

    static {
        HashMap map = new HashMap();
        map.put(l0.class, l0.Y0());
        map.put(m0.class, m0.B0());
        map.put(n0.class, n0.f0());
        map.put(d0.class, d0.t0());
        f113839k = Collections.unmodifiableMap(map);
        f113840l = new a<>(d0.class, "<RFC-1123>", Locale.ENGLISH, g.SMART, "GMT");
    }

    private a(Class<T> cls, String str, Locale locale, g gVar, String str2) {
        if (cls == null) {
            throw new NullPointerException("Missing chronological type");
        }
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Format pattern is empty.");
        }
        if (locale == null) {
            throw new NullPointerException("Locale is not specified.");
        }
        if (gVar == null) {
            throw new NullPointerException("Missing leniency.");
        }
        this.f113841a = cls;
        this.f113842b = str;
        this.f113843c = locale;
        this.f113844d = gVar;
        this.f113845e = str2;
    }

    private static String k(DateFormat dateFormat) {
        if (dateFormat instanceof SimpleDateFormat) {
            return ((SimpleDateFormat) SimpleDateFormat.class.cast(dateFormat)).toPattern();
        }
        throw new IllegalStateException("Cannot retrieve format pattern: " + dateFormat);
    }

    private boolean l() {
        boolean z10 = false;
        for (int length = this.f113842b.length() - 1; length >= 0; length--) {
            char cCharAt = this.f113842b.charAt(length);
            if (cCharAt == '\'') {
                z10 = !z10;
            } else if (!z10 && cCharAt == 'z') {
                return true;
            }
        }
        return false;
    }

    public static a<l0> m(String str, Locale locale) {
        return new a<>(l0.class, str, locale, g.SMART, null);
    }

    public static a<l0> n(e eVar, Locale locale) {
        return m(k(DateFormat.getDateInstance(eVar.a(), locale)), locale);
    }

    public static a<d0> o(String str, Locale locale, k kVar) {
        return new a<>(d0.class, str, locale, g.SMART, kVar.b());
    }

    public static a<d0> p(e eVar, e eVar2, Locale locale, k kVar) {
        return o(k(DateFormat.getDateTimeInstance(eVar.a(), eVar2.a(), locale)), locale, kVar);
    }

    public static a<m0> q(String str, Locale locale) {
        return new a<>(m0.class, str, locale, g.SMART, null);
    }

    public static a<m0> r(e eVar, Locale locale) {
        return q(d.a(k(DateFormat.getTimeInstance(eVar.a(), locale))), locale);
    }

    public static a<n0> s(String str, Locale locale) {
        return new a<>(n0.class, str, locale, g.SMART, null);
    }

    public static a<n0> t(e eVar, e eVar2, Locale locale) {
        return s(d.a(k(DateFormat.getDateTimeInstance(eVar.a(), eVar2.a(), locale))), locale);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private T u(CharSequence charSequence, ParsePosition parsePosition, net.time4j.format.r rVar) {
        String strB;
        Object objO0;
        String string = charSequence.toString();
        if (this.f113841a.equals(l0.class)) {
            SimpleDateFormat simpleDateFormatX = x();
            objO0 = x0.f114464b.b(simpleDateFormatX.parse(string, parsePosition)).o1(p.f114398k).i0();
            y(rVar, simpleDateFormatX);
        } else if (this.f113841a.equals(m0.class)) {
            SimpleDateFormat simpleDateFormatX2 = x();
            objO0 = x0.f114464b.b(simpleDateFormatX2.parse(string, parsePosition)).o1(p.f114398k).k0();
            y(rVar, simpleDateFormatX2);
        } else if (this.f113841a.equals(n0.class)) {
            SimpleDateFormat simpleDateFormatX3 = x();
            objO0 = x0.f114464b.b(simpleDateFormatX3.parse(string, parsePosition)).o1(p.f114398k);
            y(rVar, simpleDateFormatX3);
        } else {
            int i10 = 0;
            if (this.f113841a.equals(d0.class)) {
                String strReplace = this.f113842b;
                if (strReplace.equals("<RFC-1123>")) {
                    String strSubstring = string.substring(parsePosition.getIndex());
                    strReplace = (strSubstring.length() < 4 || strSubstring.charAt(3) != ',') ? "d MMM yyyy HH:mm:ss Z" : "EEE, d MMM yyyy HH:mm:ss Z";
                    int length = strSubstring.length();
                    while (true) {
                        length--;
                        if (length < 0 || i10 >= 2) {
                            break;
                        }
                        if (strSubstring.charAt(length) == ':') {
                            i10++;
                        }
                    }
                    if (i10 >= 2) {
                        strReplace = strReplace.replace(":ss", "");
                    }
                }
                l1 l1Var = (l1) new a(l1.class, strReplace, this.f113843c, this.f113844d, this.f113845e).u(charSequence, parsePosition, rVar);
                objO0 = l1Var == null ? null : l1Var.t();
            } else if (this.f113841a.equals(l1.class)) {
                String str = this.f113845e;
                String strReplace2 = str == null ? "GMT-18:00" : str.replace("UTC", "GMT");
                b bVar = new b(TimeZone.getTimeZone(strReplace2), this.f113843c);
                Date date = w(this.f113842b, this.f113843c, bVar, !this.f113844d.c()).parse(string, parsePosition);
                if (date == null || parsePosition.getErrorIndex() >= 0) {
                    return null;
                }
                C1239a c1239a = new C1239a(bVar);
                int i11 = bVar.get(16) + bVar.get(15);
                if (i11 == -1080) {
                    parsePosition.setErrorIndex(parsePosition.getIndex());
                    throw new IllegalArgumentException(q2.a("Cannot parse text without timezone: ", string));
                }
                if (bVar.getTimeZone().getID().equals(strReplace2)) {
                    strB = (this.f113845e == null || bVar.getTimeZone().getOffset(date.getTime()) != i11) ? p.s(i11 / 1000).b() : this.f113845e;
                } else {
                    strB = bVar.getTimeZone().getID();
                }
                k kVarG = l.Z(strB).G();
                c1239a.M(kVarG);
                n0 n0Var = (n0) n0.f0().d(c1239a, c(), this.f113844d.a(), false);
                objO0 = n0Var == null ? null : n0Var.t0(kVarG).O0(kVarG);
                if (rVar != null) {
                    rVar.a(c1239a);
                }
            }
        }
        return this.f113841a.cast(objO0);
    }

    private void v(T t10, Appendable appendable) throws IOException {
        CharSequence charSequenceB;
        if (this.f113841a.equals(l0.class)) {
            l0 l0Var = (l0) l0.class.cast(t10);
            x0<Date, d0> x0Var = x0.f114464b;
            n0 n0VarQ0 = l0Var.Q0();
            n0VarQ0.getClass();
            charSequenceB = x().format(x0Var.c(n0VarQ0.b0(p.f114398k)));
        } else if (this.f113841a.equals(m0.class)) {
            m0 m0Var = (m0) m0.class.cast(t10);
            x0<Date, d0> x0Var2 = x0.f114464b;
            l0 l0Var2 = f113838j;
            l0Var2.getClass();
            charSequenceB = x().format(x0Var2.c(n0.E0(l0Var2, m0Var).b0(p.f114398k)));
        } else if (this.f113841a.equals(n0.class)) {
            n0 n0Var = (n0) n0.class.cast(t10);
            x0<Date, d0> x0Var3 = x0.f114464b;
            n0Var.getClass();
            charSequenceB = x().format(x0Var3.c(n0Var.b0(p.f114398k)));
        } else if (this.f113841a.equals(d0.class)) {
            d0 d0Var = (d0) d0.class.cast(t10);
            if (this.f113845e == null) {
                throw new IllegalArgumentException("Cannot print moment without timezone.");
            }
            String str = this.f113842b;
            if (str.equals("<RFC-1123>")) {
                str = "EEE, d MMM yyyy HH:mm:ss Z";
            }
            charSequenceB = new a(l1.class, str, this.f113843c, this.f113844d, this.f113845e).b(d0Var.L0(this.f113845e));
        } else {
            if (!this.f113841a.equals(l1.class)) {
                throw new IllegalArgumentException(androidx.compose.runtime.d0.a("Not formattable: ", t10));
            }
            l1 l1Var = (l1) l1.class.cast(t10);
            d0 d0VarT = l1Var.t();
            Date dateC = x0.f114464b.c(d0VarT);
            String strB = this.f113845e;
            if (strB == null) {
                strB = l1Var.x().b();
            }
            l lVarZ = l.Z(strB);
            SimpleDateFormat simpleDateFormatW = w(this.f113842b, this.f113843c, new b(TimeZone.getTimeZone("GMT" + lVarZ.I(d0VarT).toString()), this.f113843c), !this.f113844d.c());
            FieldPosition fieldPosition = new FieldPosition(17);
            String string = simpleDateFormatW.format(dateC, new StringBuffer(), fieldPosition).toString();
            int beginIndex = fieldPosition.getBeginIndex();
            int endIndex = fieldPosition.getEndIndex();
            if (endIndex <= beginIndex || beginIndex <= 0 || (lVarZ.G() instanceof p) || !l()) {
                charSequenceB = string;
            } else {
                boolean zT = lVarZ.T(d0VarT);
                charSequenceB = string.substring(0, beginIndex) + lVarZ.D(!this.f113842b.contains("zzzz") ? zT ? net.time4j.tz.d.SHORT_DAYLIGHT_TIME : net.time4j.tz.d.SHORT_STANDARD_TIME : zT ? net.time4j.tz.d.LONG_DAYLIGHT_TIME : net.time4j.tz.d.LONG_STANDARD_TIME, this.f113843c) + string.substring(endIndex);
            }
        }
        appendable.append(charSequenceB);
    }

    private static SimpleDateFormat w(String str, Locale locale, b bVar, boolean z10) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, locale);
        simpleDateFormat.setCalendar(bVar);
        simpleDateFormat.setLenient(z10);
        return simpleDateFormat;
    }

    private SimpleDateFormat x() {
        return w(this.f113842b, this.f113843c, new b(TimeZone.getTimeZone("GMT"), this.f113843c), !this.f113844d.c());
    }

    private static void y(net.time4j.format.r rVar, SimpleDateFormat simpleDateFormat) {
        if (rVar != null) {
            rVar.a(new C1239a((b) b.class.cast(simpleDateFormat.getCalendar())));
        }
    }

    @Override // net.time4j.format.t
    public t<T> a(Locale locale) {
        return new a(this.f113841a, this.f113842b, locale, this.f113844d, this.f113845e);
    }

    @Override // net.time4j.format.t
    public String b(T t10) {
        StringBuilder sb2 = new StringBuilder();
        try {
            v(t10, sb2);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // net.time4j.format.t
    public net.time4j.engine.d c() {
        x<?> xVar = f113839k.get(this.f113841a);
        a.b bVar = xVar == null ? new a.b() : new a.b(xVar);
        bVar.j(this.f113843c);
        bVar.e(net.time4j.format.a.f113524f, this.f113844d);
        String str = this.f113845e;
        if (str != null) {
            bVar.l(str);
        }
        return bVar.a();
    }

    @Override // net.time4j.format.t
    public T d(CharSequence charSequence, net.time4j.format.r rVar) throws ParseException {
        if (rVar == null) {
            throw new NullPointerException("Missing raw values.");
        }
        ParsePosition parsePosition = new ParsePosition(0);
        try {
            T tU = u(charSequence, parsePosition, rVar);
            if (tU != null && parsePosition.getErrorIndex() <= -1) {
                return tU;
            }
            throw new ParseException("Cannot parse: " + ((Object) charSequence), parsePosition.getErrorIndex());
        } catch (RuntimeException e10) {
            ParseException parseException = new ParseException(e10.getMessage(), parsePosition.getErrorIndex());
            parseException.initCause(e10);
            throw parseException;
        }
    }

    @Override // net.time4j.format.t
    public t<T> e(g gVar) {
        return new a(this.f113841a, this.f113842b, this.f113843c, gVar, this.f113845e);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f113841a.equals(aVar.f113841a) && this.f113842b.equals(aVar.f113842b) && this.f113843c.equals(aVar.f113843c) && this.f113844d == aVar.f113844d) {
                String str = this.f113845e;
                String str2 = aVar.f113845e;
                if (str != null ? str.equals(str2) : str2 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // net.time4j.format.t
    public t<T> f(k kVar) {
        return h(kVar.b());
    }

    @Override // net.time4j.format.t
    public t<T> h(String str) {
        return new a(this.f113841a, this.f113842b, this.f113843c, this.f113844d, str);
    }

    public int hashCode() {
        return (this.f113845e.hashCode() * 37) + (this.f113843c.hashCode() * 31) + (this.f113842b.hashCode() * 17);
    }

    @Override // net.time4j.format.t
    public String i(T t10) {
        return b(t10);
    }

    @Override // net.time4j.format.t
    public T j(CharSequence charSequence) throws ParseException {
        ParsePosition parsePosition = new ParsePosition(0);
        try {
            T tU = u(charSequence, parsePosition, null);
            if (tU != null && parsePosition.getErrorIndex() <= -1) {
                return tU;
            }
            throw new ParseException("Cannot parse: " + ((Object) charSequence), parsePosition.getErrorIndex());
        } catch (RuntimeException e10) {
            ParseException parseException = new ParseException(e10.getMessage(), parsePosition.getErrorIndex());
            parseException.initCause(e10);
            throw parseException;
        }
    }
}