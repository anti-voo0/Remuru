package com.qiniu.android.utils;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.text.DateFormatSymbols;
import java.text.FieldPosition;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import org.objectweb.asm.d0;

/* JADX INFO: compiled from: FastDatePrinter.java */
/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f94387f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f94388g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f94389h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f94390i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f94391j = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f94392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeZone f94393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Locale f94394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient f[] f94395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int f94396e;

    /* JADX INFO: compiled from: FastDatePrinter.java */
    private static class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f94397a;

        a(char c10) {
            this.f94397a = c10;
        }

        @Override // com.qiniu.android.utils.j.f
        public int b() {
            return 1;
        }

        @Override // com.qiniu.android.utils.j.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            appendable.append(this.f94397a);
        }
    }

    /* JADX INFO: compiled from: FastDatePrinter.java */
    private static class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f94398a;

        b(d dVar) {
            this.f94398a = dVar;
        }

        @Override // com.qiniu.android.utils.j.d
        public void a(Appendable appendable, int i10) throws IOException {
            this.f94398a.a(appendable, i10);
        }

        @Override // com.qiniu.android.utils.j.f
        public int b() {
            return this.f94398a.b();
        }

        @Override // com.qiniu.android.utils.j.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            int i10 = calendar.get(7);
            this.f94398a.a(appendable, i10 != 1 ? i10 - 1 : 7);
        }
    }

    /* JADX INFO: compiled from: FastDatePrinter.java */
    private static class c implements f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final c f94399b = new c(3);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f94400c = new c(5);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f94401d = new c(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f94402a;

        c(int i10) {
            this.f94402a = i10;
        }

        static c d(int i10) {
            if (i10 == 1) {
                return f94399b;
            }
            if (i10 == 2) {
                return f94400c;
            }
            if (i10 == 3) {
                return f94401d;
            }
            throw new IllegalArgumentException("invalid number of X");
        }

        @Override // com.qiniu.android.utils.j.f
        public int b() {
            return this.f94402a;
        }

        @Override // com.qiniu.android.utils.j.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            int i10 = calendar.get(16) + calendar.get(15);
            if (i10 == 0) {
                appendable.append("Z");
                return;
            }
            if (i10 < 0) {
                appendable.append(org.objectweb.asm.signature.b.f117578c);
                i10 = -i10;
            } else {
                appendable.append('+');
            }
            int i11 = i10 / 3600000;
            j.c(appendable, i11);
            int i12 = this.f94402a;
            if (i12 < 5) {
                return;
            }
            if (i12 == 6) {
                appendable.append(':');
            }
            j.c(appendable, (i10 / 60000) - (i11 * 60));
        }
    }

    /* JADX INFO: compiled from: FastDatePrinter.java */
    private interface d extends f {
        void a(Appendable appendable, int i10) throws IOException;
    }

    /* JADX INFO: compiled from: FastDatePrinter.java */
    private static class e implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f94403a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f94404b;

        e(int i10, int i11) {
            if (i11 < 3) {
                throw new IllegalArgumentException();
            }
            this.f94403a = i10;
            this.f94404b = i11;
        }

        @Override // com.qiniu.android.utils.j.d
        public final void a(Appendable appendable, int i10) throws IOException {
            j.d(appendable, i10, this.f94404b);
        }

        @Override // com.qiniu.android.utils.j.f
        public int b() {
            return this.f94404b;
        }

        @Override // com.qiniu.android.utils.j.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            a(appendable, calendar.get(this.f94403a));
        }
    }

    /* JADX INFO: compiled from: FastDatePrinter.java */
    private interface f {
        int b();

        void c(Appendable appendable, Calendar calendar) throws IOException;
    }

    /* JADX INFO: compiled from: FastDatePrinter.java */
    private static class g implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f94405a;

        g(String str) {
            this.f94405a = str;
        }

        @Override // com.qiniu.android.utils.j.f
        public int b() {
            return this.f94405a.length();
        }

        @Override // com.qiniu.android.utils.j.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            appendable.append(this.f94405a);
        }
    }

    /* JADX INFO: compiled from: FastDatePrinter.java */
    private static class h implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f94406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f94407b;

        h(int i10, String[] strArr) {
            this.f94406a = i10;
            this.f94407b = strArr;
        }

        @Override // com.qiniu.android.utils.j.f
        public int b() {
            int length = this.f94407b.length;
            int i10 = 0;
            while (true) {
                length--;
                if (length < 0) {
                    return i10;
                }
                int length2 = this.f94407b[length].length();
                if (length2 > i10) {
                    i10 = length2;
                }
            }
        }

        @Override // com.qiniu.android.utils.j.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            appendable.append(this.f94407b[calendar.get(this.f94406a)]);
        }
    }

    /* JADX INFO: compiled from: FastDatePrinter.java */
    private static class i implements f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final i f94408b = new i(true);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final i f94409c = new i(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f94410a;

        i(boolean z10) {
            this.f94410a = z10;
        }

        @Override // com.qiniu.android.utils.j.f
        public int b() {
            return 5;
        }

        @Override // com.qiniu.android.utils.j.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            int i10 = calendar.get(16) + calendar.get(15);
            if (i10 < 0) {
                appendable.append(org.objectweb.asm.signature.b.f117578c);
                i10 = -i10;
            } else {
                appendable.append('+');
            }
            int i11 = i10 / 3600000;
            j.c(appendable, i11);
            if (this.f94410a) {
                appendable.append(':');
            }
            j.c(appendable, (i10 / 60000) - (i11 * 60));
        }
    }

    /* JADX INFO: renamed from: com.qiniu.android.utils.j$j, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FastDatePrinter.java */
    private static class C1027j implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f94411a;

        C1027j(d dVar) {
            this.f94411a = dVar;
        }

        @Override // com.qiniu.android.utils.j.d
        public void a(Appendable appendable, int i10) throws IOException {
            this.f94411a.a(appendable, i10);
        }

        @Override // com.qiniu.android.utils.j.f
        public int b() {
            return this.f94411a.b();
        }

        @Override // com.qiniu.android.utils.j.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            int leastMaximum = calendar.get(10);
            if (leastMaximum == 0) {
                leastMaximum = calendar.getLeastMaximum(10) + 1;
            }
            this.f94411a.a(appendable, leastMaximum);
        }
    }

    /* JADX INFO: compiled from: FastDatePrinter.java */
    private static class k implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f94412a;

        k(d dVar) {
            this.f94412a = dVar;
        }

        @Override // com.qiniu.android.utils.j.d
        public void a(Appendable appendable, int i10) throws IOException {
            this.f94412a.a(appendable, i10);
        }

        @Override // com.qiniu.android.utils.j.f
        public int b() {
            return this.f94412a.b();
        }

        @Override // com.qiniu.android.utils.j.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            int maximum = calendar.get(11);
            if (maximum == 0) {
                maximum = calendar.getMaximum(11) + 1;
            }
            this.f94412a.a(appendable, maximum);
        }
    }

    /* JADX INFO: compiled from: FastDatePrinter.java */
    private static class l implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final l f94413a = new l();

        l() {
        }

        @Override // com.qiniu.android.utils.j.d
        public final void a(Appendable appendable, int i10) throws IOException {
            j.c(appendable, i10);
        }

        @Override // com.qiniu.android.utils.j.f
        public int b() {
            return 2;
        }

        @Override // com.qiniu.android.utils.j.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            j.c(appendable, calendar.get(2) + 1);
        }
    }

    /* JADX INFO: compiled from: FastDatePrinter.java */
    private static class m implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f94414a;

        m(int i10) {
            this.f94414a = i10;
        }

        @Override // com.qiniu.android.utils.j.d
        public final void a(Appendable appendable, int i10) throws IOException {
            if (i10 < 100) {
                j.c(appendable, i10);
            } else {
                j.d(appendable, i10, 2);
            }
        }

        @Override // com.qiniu.android.utils.j.f
        public int b() {
            return 2;
        }

        @Override // com.qiniu.android.utils.j.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            a(appendable, calendar.get(this.f94414a));
        }
    }

    /* JADX INFO: compiled from: FastDatePrinter.java */
    private static class n implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final n f94415a = new n();

        n() {
        }

        @Override // com.qiniu.android.utils.j.d
        public final void a(Appendable appendable, int i10) throws IOException {
            j.c(appendable, i10);
        }

        @Override // com.qiniu.android.utils.j.f
        public int b() {
            return 2;
        }

        @Override // com.qiniu.android.utils.j.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            j.c(appendable, calendar.get(1) % 100);
        }
    }

    /* JADX INFO: compiled from: FastDatePrinter.java */
    private static class o implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final o f94416a = new o();

        o() {
        }

        @Override // com.qiniu.android.utils.j.d
        public final void a(Appendable appendable, int i10) throws IOException {
            if (i10 < 10) {
                appendable.append((char) (i10 + 48));
            } else {
                j.c(appendable, i10);
            }
        }

        @Override // com.qiniu.android.utils.j.f
        public int b() {
            return 2;
        }

        @Override // com.qiniu.android.utils.j.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            a(appendable, calendar.get(2) + 1);
        }
    }

    /* JADX INFO: compiled from: FastDatePrinter.java */
    private static class p implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f94417a;

        p(int i10) {
            this.f94417a = i10;
        }

        @Override // com.qiniu.android.utils.j.d
        public final void a(Appendable appendable, int i10) throws IOException {
            if (i10 < 10) {
                appendable.append((char) (i10 + 48));
            } else if (i10 < 100) {
                j.c(appendable, i10);
            } else {
                j.d(appendable, i10, 1);
            }
        }

        @Override // com.qiniu.android.utils.j.f
        public int b() {
            return 4;
        }

        @Override // com.qiniu.android.utils.j.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            a(appendable, calendar.get(this.f94417a));
        }
    }

    public j(String str, TimeZone timeZone, Locale locale) {
        this.f94392a = str;
        this.f94393b = timeZone;
        this.f94394c = locale;
        w();
    }

    private void A(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Appendable appendable, int i10) throws IOException {
        appendable.append((char) ((i10 / 10) + 48));
        appendable.append((char) ((i10 % 10) + 48));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Appendable appendable, int i10, int i11) throws IOException {
        if (i10 < 10000) {
            int i12 = i10 < 1000 ? i10 < 100 ? i10 < 10 ? 1 : 2 : 3 : 4;
            for (int i13 = i11 - i12; i13 > 0; i13--) {
                appendable.append('0');
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        if (i12 != 4) {
                            return;
                        }
                        appendable.append((char) ((i10 / 1000) + 48));
                        i10 %= 1000;
                    }
                    if (i10 >= 100) {
                        appendable.append((char) ((i10 / 100) + 48));
                        i10 %= 100;
                    } else {
                        appendable.append('0');
                    }
                }
                if (i10 >= 10) {
                    appendable.append((char) ((i10 / 10) + 48));
                    i10 %= 10;
                } else {
                    appendable.append('0');
                }
            }
            appendable.append((char) (i10 + 48));
            return;
        }
        char[] cArr = new char[10];
        int i14 = 0;
        while (i10 != 0) {
            cArr[i14] = (char) ((i10 % 10) + 48);
            i10 /= 10;
            i14++;
        }
        while (i14 < i11) {
            appendable.append('0');
            i11--;
        }
        while (true) {
            i14--;
            if (i14 < 0) {
                return;
            } else {
                appendable.append(cArr[i14]);
            }
        }
    }

    private <B extends Appendable> B e(Calendar calendar, B b10) {
        try {
            for (f fVar : this.f94395d) {
                fVar.c(b10, calendar);
            }
        } catch (IOException unused) {
        }
        return b10;
    }

    private String g(Calendar calendar) {
        StringBuilder sb2 = new StringBuilder(this.f94396e);
        e(calendar, sb2);
        return sb2.toString();
    }

    private void w() {
        ArrayList arrayList = (ArrayList) y();
        f[] fVarArr = (f[]) arrayList.toArray(new f[arrayList.size()]);
        this.f94395d = fVarArr;
        int length = fVarArr.length;
        int iB = 0;
        while (true) {
            length--;
            if (length < 0) {
                this.f94396e = iB;
                return;
            }
            iB += this.f94395d[length].b();
        }
    }

    private Calendar x() {
        return Calendar.getInstance(this.f94393b, this.f94394c);
    }

    protected d B(int i10, int i11) {
        return i11 != 1 ? i11 != 2 ? new e(i10, i11) : new m(i10) : new p(i10);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f94392a.equals(jVar.f94392a) && this.f94393b.equals(jVar.f94393b) && this.f94394c.equals(jVar.f94394c);
    }

    @Deprecated
    protected StringBuffer f(Calendar calendar, StringBuffer stringBuffer) {
        e(calendar, stringBuffer);
        return stringBuffer;
    }

    public <B extends Appendable> B h(long j10, B b10) {
        Calendar calendarX = x();
        calendarX.setTimeInMillis(j10);
        e(calendarX, b10);
        return b10;
    }

    public int hashCode() {
        return (((this.f94394c.hashCode() * 13) + this.f94393b.hashCode()) * 13) + this.f94392a.hashCode();
    }

    public <B extends Appendable> B i(Calendar calendar, B b10) {
        if (!calendar.getTimeZone().equals(this.f94393b)) {
            calendar = (Calendar) calendar.clone();
            calendar.setTimeZone(this.f94393b);
        }
        e(calendar, b10);
        return b10;
    }

    public <B extends Appendable> B j(Date date, B b10) {
        Calendar calendarX = x();
        calendarX.setTime(date);
        e(calendarX, b10);
        return b10;
    }

    public String k(long j10) {
        Calendar calendarX = x();
        calendarX.setTimeInMillis(j10);
        return g(calendarX);
    }

    String l(Object obj) {
        if (obj instanceof Date) {
            return n((Date) obj);
        }
        if (obj instanceof Calendar) {
            return m((Calendar) obj);
        }
        if (obj instanceof Long) {
            return k(((Long) obj).longValue());
        }
        throw new IllegalArgumentException("Unknown class: ".concat(obj == null ? "<null>" : obj.getClass().getName()));
    }

    public String m(Calendar calendar) {
        StringBuilder sb2 = new StringBuilder(this.f94396e);
        i(calendar, sb2);
        return sb2.toString();
    }

    public String n(Date date) {
        Calendar calendarX = x();
        calendarX.setTime(date);
        return g(calendarX);
    }

    public StringBuffer o(long j10, StringBuffer stringBuffer) {
        Calendar calendarX = x();
        calendarX.setTimeInMillis(j10);
        e(calendarX, stringBuffer);
        return stringBuffer;
    }

    @Deprecated
    public StringBuffer p(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        if (obj instanceof Date) {
            r((Date) obj, stringBuffer);
            return stringBuffer;
        }
        if (obj instanceof Calendar) {
            q((Calendar) obj, stringBuffer);
            return stringBuffer;
        }
        if (!(obj instanceof Long)) {
            throw new IllegalArgumentException("Unknown class: ".concat(obj == null ? "<null>" : obj.getClass().getName()));
        }
        o(((Long) obj).longValue(), stringBuffer);
        return stringBuffer;
    }

    public StringBuffer q(Calendar calendar, StringBuffer stringBuffer) {
        r(calendar.getTime(), stringBuffer);
        return stringBuffer;
    }

    public StringBuffer r(Date date, StringBuffer stringBuffer) {
        Calendar calendarX = x();
        calendarX.setTime(date);
        e(calendarX, stringBuffer);
        return stringBuffer;
    }

    public Locale s() {
        return this.f94394c;
    }

    public int t() {
        return this.f94396e;
    }

    public String toString() {
        return "FastDatePrinter[" + this.f94392a + "," + this.f94394c + "," + this.f94393b.getID() + "]";
    }

    public String u() {
        return this.f94392a;
    }

    public TimeZone v() {
        return this.f94393b;
    }

    protected List<f> y() {
        int i10;
        f gVar;
        f fVarB;
        f hVar;
        DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(this.f94394c);
        ArrayList arrayList = new ArrayList();
        String[] eras = dateFormatSymbols.getEras();
        String[] months = dateFormatSymbols.getMonths();
        String[] shortMonths = dateFormatSymbols.getShortMonths();
        String[] weekdays = dateFormatSymbols.getWeekdays();
        String[] shortWeekdays = dateFormatSymbols.getShortWeekdays();
        String[] amPmStrings = dateFormatSymbols.getAmPmStrings();
        int length = this.f94392a.length();
        int i11 = 0;
        int i12 = 0;
        while (i12 < length) {
            int[] iArr = {i12};
            String strZ = z(this.f94392a, iArr);
            int i13 = iArr[i11];
            int length2 = strZ.length();
            if (length2 == 0) {
                return arrayList;
            }
            char cCharAt = strZ.charAt(i11);
            switch (cCharAt) {
                case '\'':
                    String strSubstring = strZ.substring(1);
                    if (strSubstring.length() == 1) {
                        i10 = 0;
                        gVar = new a(strSubstring.charAt(0));
                    } else {
                        i10 = 0;
                        gVar = new g(strSubstring);
                    }
                    fVarB = gVar;
                    arrayList.add(fVarB);
                    i12 = i13 + 1;
                    i11 = i10;
                    break;
                case 'K':
                    fVarB = B(10, length2);
                    i10 = 0;
                    arrayList.add(fVarB);
                    i12 = i13 + 1;
                    i11 = i10;
                    break;
                case 'M':
                    if (length2 >= 4) {
                        hVar = new h(2, months);
                    } else if (length2 != 3) {
                        fVarB = length2 == 2 ? l.f94413a : o.f94416a;
                        i10 = 0;
                        arrayList.add(fVarB);
                        i12 = i13 + 1;
                        i11 = i10;
                    } else {
                        hVar = new h(2, shortMonths);
                    }
                    fVarB = hVar;
                    i10 = 0;
                    arrayList.add(fVarB);
                    i12 = i13 + 1;
                    i11 = i10;
                    break;
                case org.objectweb.asm.w.f117744v1 /* 83 */:
                    fVarB = B(14, length2);
                    i10 = 0;
                    arrayList.add(fVarB);
                    i12 = i13 + 1;
                    i11 = i10;
                    break;
                case org.objectweb.asm.w.J1 /* 97 */:
                    fVarB = new h(9, amPmStrings);
                    i10 = 0;
                    arrayList.add(fVarB);
                    i12 = i13 + 1;
                    i11 = i10;
                    break;
                case 'd':
                    fVarB = B(5, length2);
                    i10 = 0;
                    arrayList.add(fVarB);
                    i12 = i13 + 1;
                    i11 = i10;
                    break;
                case 'h':
                    fVarB = new C1027j(B(10, length2));
                    i10 = 0;
                    arrayList.add(fVarB);
                    i12 = i13 + 1;
                    i11 = i10;
                    break;
                case org.objectweb.asm.w.T1 /* 107 */:
                    fVarB = new k(B(11, length2));
                    i10 = 0;
                    arrayList.add(fVarB);
                    i12 = i13 + 1;
                    i11 = i10;
                    break;
                case 'm':
                    fVarB = B(12, length2);
                    i10 = 0;
                    arrayList.add(fVarB);
                    i12 = i13 + 1;
                    i11 = i10;
                    break;
                case org.objectweb.asm.w.f117645b2 /* 115 */:
                    fVarB = B(13, length2);
                    i10 = 0;
                    arrayList.add(fVarB);
                    i12 = i13 + 1;
                    i11 = i10;
                    break;
                case org.objectweb.asm.w.f117655d2 /* 117 */:
                    fVarB = new b(B(7, length2));
                    i10 = 0;
                    arrayList.add(fVarB);
                    i12 = i13 + 1;
                    i11 = i10;
                    break;
                case org.objectweb.asm.w.f117665f2 /* 119 */:
                    fVarB = B(3, length2);
                    i10 = 0;
                    arrayList.add(fVarB);
                    i12 = i13 + 1;
                    i11 = i10;
                    break;
                default:
                    switch (cCharAt) {
                        case d0.f117360p /* 68 */:
                            fVarB = B(6, length2);
                            i10 = 0;
                            arrayList.add(fVarB);
                            i12 = i13 + 1;
                            i11 = i10;
                            break;
                        case d0.f117361q /* 69 */:
                            fVarB = new h(7, length2 < 4 ? shortWeekdays : weekdays);
                            i10 = 0;
                            arrayList.add(fVarB);
                            i12 = i13 + 1;
                            i11 = i10;
                            break;
                        case d0.f117362r /* 70 */:
                            fVarB = B(8, length2);
                            i10 = 0;
                            arrayList.add(fVarB);
                            i12 = i13 + 1;
                            i11 = i10;
                            break;
                        case 'G':
                            fVarB = new h(0, eras);
                            i10 = 0;
                            arrayList.add(fVarB);
                            i12 = i13 + 1;
                            i11 = i10;
                            break;
                        case 'H':
                            fVarB = B(11, length2);
                            i10 = 0;
                            arrayList.add(fVarB);
                            i12 = i13 + 1;
                            i11 = i10;
                            break;
                        default:
                            switch (cCharAt) {
                                case org.objectweb.asm.w.f117764z1 /* 87 */:
                                    fVarB = B(4, length2);
                                    break;
                                case 'X':
                                    fVarB = c.d(length2);
                                    break;
                                case 'Y':
                                    break;
                                case 'Z':
                                    fVarB = length2 != 1 ? length2 != 2 ? i.f94408b : c.f94401d : i.f94409c;
                                    break;
                                default:
                                    throw new IllegalArgumentException("Illegal pattern component: ".concat(strZ));
                            }
                            i10 = 0;
                            arrayList.add(fVarB);
                            i12 = i13 + 1;
                            i11 = i10;
                            break;
                    }
                case org.objectweb.asm.w.f117675h2 /* 121 */:
                    if (length2 == 2) {
                        fVarB = n.f94415a;
                    } else {
                        if (length2 < 4) {
                            length2 = 4;
                        }
                        fVarB = B(1, length2);
                    }
                    i10 = 0;
                    arrayList.add(fVarB);
                    i12 = i13 + 1;
                    i11 = i10;
                    break;
            }
        }
        return arrayList;
    }

    protected String z(String str, int[] iArr) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = iArr[0];
        int length = str.length();
        char cCharAt = str.charAt(i10);
        if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
            sb2.append('\'');
            boolean z10 = false;
            while (i10 < length) {
                char cCharAt2 = str.charAt(i10);
                if (cCharAt2 != '\'') {
                    if (!z10 && ((cCharAt2 >= 'A' && cCharAt2 <= 'Z') || (cCharAt2 >= 'a' && cCharAt2 <= 'z'))) {
                        i10--;
                        break;
                    }
                    sb2.append(cCharAt2);
                } else {
                    int i11 = i10 + 1;
                    if (i11 >= length || str.charAt(i11) != '\'') {
                        z10 = !z10;
                    } else {
                        sb2.append(cCharAt2);
                        i10 = i11;
                    }
                }
                i10++;
            }
        } else {
            sb2.append(cCharAt);
            while (true) {
                int i12 = i10 + 1;
                if (i12 >= length || str.charAt(i12) != cCharAt) {
                    break;
                }
                sb2.append(cCharAt);
                i10 = i12;
            }
        }
        iArr[0] = i10;
        return sb2.toString();
    }
}