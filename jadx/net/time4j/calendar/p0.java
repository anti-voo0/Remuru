package net.time4j.calendar;

import java.io.IOException;
import java.text.ParsePosition;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: Tabot.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p0 implements Comparable<p0> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f113357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f113358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final p0[] f113359d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f113360a;

    /* JADX INFO: compiled from: Tabot.java */
    enum a implements net.time4j.format.v<p0> {
        TABOT;

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: F0 */
        public int compare(net.time4j.engine.p pVar, net.time4j.engine.p pVar2) {
            a aVar = TABOT;
            return ((p0) pVar.v(aVar)).d() - ((p0) pVar2.v(aVar)).d();
        }

        @Override // net.time4j.format.v
        public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException {
            appendable.append(((p0) pVar.v(TABOT)).e((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT)));
        }

        @Override // net.time4j.engine.q
        public String S(Locale locale) {
            return name();
        }

        @Override // net.time4j.engine.q
        public Object Y0() {
            return p0.f(1);
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return false;
        }

        public p0 a() {
            return p0.f(30);
        }

        public p0 d() {
            return p0.f(1);
        }

        @Override // net.time4j.format.v
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public p0 z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
            Locale locale = (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT);
            int index = parsePosition.getIndex();
            for (int i10 = 1; i10 <= 30; i10++) {
                String strE = p0.f(i10).e(locale);
                int length = strE.length() + index;
                if (length <= charSequence.length() && strE.equals(charSequence.subSequence(index, length).toString())) {
                    parsePosition.setIndex(length);
                    return p0.f(i10);
                }
            }
            return null;
        }

        @Override // net.time4j.engine.q
        public Class<p0> getType() {
            return p0.class;
        }

        @Override // net.time4j.engine.q
        public char l() {
            return (char) 0;
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return true;
        }

        @Override // net.time4j.engine.q
        public boolean x() {
            return false;
        }

        @Override // net.time4j.engine.q
        public Object y0() {
            return p0.f(30);
        }
    }

    static {
        new net.time4j.calendar.service.d();
        net.time4j.i18n.e eVarI = net.time4j.i18n.e.i("calendar/names/ethiopic/ethiopic", Locale.ROOT);
        net.time4j.i18n.e eVarI2 = net.time4j.i18n.e.i("calendar/names/ethiopic/ethiopic", new Locale("am"));
        String[] strArr = new String[30];
        String[] strArr2 = new String[30];
        p0[] p0VarArr = new p0[30];
        int i10 = 0;
        while (i10 < 30) {
            StringBuilder sb2 = new StringBuilder("T_");
            int i11 = i10 + 1;
            sb2.append(String.valueOf(i11));
            String string = sb2.toString();
            strArr[i10] = eVarI.g(string);
            strArr2[i10] = eVarI2.g(string);
            p0VarArr[i10] = new p0(i11);
            i10 = i11;
        }
        f113357b = strArr;
        f113358c = strArr2;
        f113359d = p0VarArr;
    }

    private p0(int i10) {
        this.f113360a = i10;
    }

    public static List<p0> a() {
        return Collections.unmodifiableList(Arrays.asList(f113359d));
    }

    private static net.time4j.i18n.e c(Locale locale) {
        return net.time4j.i18n.e.i("calendar/names/ethiopic/ethiopic", locale);
    }

    public static p0 f(int i10) {
        if (i10 < 1 || i10 > 30) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range 1-30: ", i10));
        }
        return f113359d[i10 - 1];
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(p0 p0Var) {
        return this.f113360a - p0Var.f113360a;
    }

    public int d() {
        return this.f113360a;
    }

    public String e(Locale locale) {
        return locale.getLanguage().equals("am") ? f113358c[this.f113360a - 1] : f113357b[this.f113360a - 1];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p0) && this.f113360a == ((p0) obj).f113360a;
    }

    public int hashCode() {
        return Integer.valueOf(this.f113360a).hashCode();
    }

    public String toString() {
        return "Tabot of day-of-month " + this.f113360a;
    }
}