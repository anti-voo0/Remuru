package org.jsoup.parser;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;

/* JADX INFO: compiled from: CharacterReader.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l implements AutoCloseable {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final char f117020n = 65535;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f117021o = 12;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f117022p = 512;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final int f117024r = 2048;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final int f117025s = 1024;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f117026t = 1024;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String[] f117028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Reader f117029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private char[] f117030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f117031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f117032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f117033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f117034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f117035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f117036i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<Integer> f117037j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f117038k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f117039l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f117040m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final org.jsoup.internal.q<String[]> f117023q = new org.jsoup.internal.q<>(new org.jsoup.parser.a());

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final org.jsoup.internal.q<char[]> f117027u = new org.jsoup.internal.q<>(new c());

    /* JADX INFO: compiled from: CharacterReader.java */
    @FunctionalInterface
    interface a {
        boolean a(char c10);
    }

    public l(Reader reader, int i10) {
        this(reader);
    }

    static boolean N0(char[] cArr, int i10, int i11, String str) {
        if (i11 != str.length()) {
            return false;
        }
        int i12 = 0;
        while (true) {
            int i13 = i11 - 1;
            if (i11 == 0) {
                return true;
            }
            int i14 = i10 + 1;
            int i15 = i12 + 1;
            if (cArr[i10] != str.charAt(i12)) {
                return false;
            }
            i10 = i14;
            i11 = i13;
            i12 = i15;
        }
    }

    private void U0() {
        if (c0()) {
            if (this.f117037j.size() > 0) {
                int iD0 = d0(this.f117034g);
                if (iD0 == -1) {
                    iD0 = 0;
                }
                Integer num = this.f117037j.get(iD0);
                num.intValue();
                this.f117038k += iD0;
                this.f117037j.clear();
                this.f117037j.add(num);
            }
            for (int i10 = this.f117031d; i10 < this.f117032e; i10++) {
                if (this.f117030c[i10] == '\n') {
                    this.f117037j.add(Integer.valueOf(this.f117034g + 1 + i10));
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
    
        r4.f117036i = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void Z() {
        int i10 = this.f117034g;
        int i11 = this.f117031d;
        this.f117034g = i10 + i11;
        int i12 = this.f117032e - i11;
        this.f117032e = i12;
        if (i12 > 0) {
            char[] cArr = this.f117030c;
            System.arraycopy(cArr, i11, cArr, 0, i12);
        }
        this.f117031d = 0;
        while (true) {
            int i13 = this.f117032e;
            if (i13 >= 2048) {
                break;
            }
            try {
                Reader reader = this.f117029b;
                char[] cArr2 = this.f117030c;
                int i14 = reader.read(cArr2, i13, cArr2.length - i13);
                if (i14 == -1) {
                    break;
                } else {
                    this.f117032e += i14;
                }
            } catch (IOException e10) {
                throw new UncheckedIOException(e10);
            }
        }
        this.f117033f = Math.min(this.f117032e, 1024);
        U0();
        this.f117039l = null;
    }

    public static /* synthetic */ boolean a(char c10) {
        return (c10 == '\t' || c10 == '\n' || c10 == '\f' || c10 == '\r' || c10 == ' ' || c10 == '/' || c10 == '>') ? false : true;
    }

    public static /* synthetic */ boolean b(boolean z10, char c10) {
        if (c10 == 0 || c10 == '&') {
            return false;
        }
        return z10 ? c10 != '\'' : c10 != '\"';
    }

    private boolean b0() {
        return this.f117031d >= this.f117032e;
    }

    public static /* synthetic */ boolean c(char c10) {
        return c10 >= '0' && c10 <= '9';
    }

    public static /* synthetic */ boolean d(char[] cArr, char c10) {
        for (char c11 : cArr) {
            if (c10 == c11) {
                return false;
            }
        }
        return true;
    }

    private int d0(int i10) {
        if (!c0()) {
            return 0;
        }
        int iBinarySearch = Collections.binarySearch(this.f117037j, Integer.valueOf(i10));
        return iBinarySearch < -1 ? Math.abs(iBinarySearch) - 2 : iBinarySearch;
    }

    public static /* synthetic */ char[] e() {
        return new char[2048];
    }

    public static /* synthetic */ boolean f(char c10) {
        return (c10 == '&' || c10 == '<' || c10 == 0) ? false : true;
    }

    public static /* synthetic */ boolean g(char c10) {
        return (c10 == '<' || c10 == 0) ? false : true;
    }

    public static /* synthetic */ boolean h(char[] cArr, char c10) {
        return Arrays.binarySearch(cArr, c10) < 0;
    }

    public static /* synthetic */ String[] i() {
        return new String[512];
    }

    private void o() {
        if (this.f117036i || this.f117031d < this.f117033f || this.f117035h != -1) {
            return;
        }
        Z();
    }

    private static String p(char[] cArr, String[] strArr, int i10, int i11) {
        if (i11 > 12) {
            return new String(cArr, i10, i11);
        }
        if (i11 < 1) {
            return "";
        }
        int i12 = i11 + i10;
        int i13 = 0;
        for (int i14 = i10; i14 < i12; i14++) {
            i13 = (i13 * 31) + cArr[i14];
        }
        int i15 = i13 & 511;
        String str = strArr[i15];
        if (str != null && N0(cArr, i10, i11, str)) {
            return str;
        }
        String str2 = new String(cArr, i10, i11);
        strArr[i15] = str2;
        return str2;
    }

    String A() {
        return H(new b(), -1);
    }

    String C() {
        o();
        int i10 = this.f117031d;
        while (true) {
            int i11 = this.f117031d;
            if (i11 >= this.f117032e || !org.jsoup.internal.w.j(this.f117030c[i11])) {
                break;
            }
            this.f117031d++;
        }
        while (!b0() && org.jsoup.internal.w.l(this.f117030c[this.f117031d])) {
            this.f117031d++;
        }
        return p(this.f117030c, this.f117028a, i10, this.f117031d - i10);
    }

    String D(a aVar) {
        return H(aVar, -1);
    }

    int E0(CharSequence charSequence) {
        o();
        char cCharAt = charSequence.charAt(0);
        int i10 = this.f117031d;
        while (i10 < this.f117032e) {
            if (cCharAt != this.f117030c[i10]) {
                do {
                    i10++;
                    if (i10 >= this.f117032e) {
                        break;
                    }
                } while (cCharAt != this.f117030c[i10]);
            }
            int i11 = i10 + 1;
            int length = (charSequence.length() + i11) - 1;
            int i12 = this.f117032e;
            if (i10 < i12 && length <= i12) {
                int i13 = i11;
                for (int i14 = 1; i13 < length && charSequence.charAt(i14) == this.f117030c[i13]; i14++) {
                    i13++;
                }
                if (i13 == length) {
                    return i10 - this.f117031d;
                }
            }
            i10 = i11;
        }
        return -1;
    }

    String H(a aVar, int i10) {
        o();
        int i11 = this.f117031d;
        int i12 = this.f117032e;
        char[] cArr = this.f117030c;
        int i13 = i11;
        while (i13 < i12 && ((i10 == -1 || i13 - i11 < i10) && aVar.a(cArr[i13]))) {
            i13++;
        }
        this.f117031d = i13;
        return i13 > i11 ? p(this.f117030c, this.f117028a, i11, i13 - i11) : "";
    }

    public int H0() {
        return this.f117034g + this.f117031d;
    }

    String K() {
        return H(new e(), -1);
    }

    String K0() {
        return e0() + ":" + r();
    }

    String L() {
        return H(new g(), -1);
    }

    boolean M0(int i10, int i11, String str) {
        return N0(this.f117030c, i10, i11, str);
    }

    public String N(char c10) {
        int iW0 = w0(c10);
        if (iW0 == -1) {
            return T();
        }
        String strP = p(this.f117030c, this.f117028a, this.f117031d, iW0);
        this.f117031d += iW0;
        return strP;
    }

    public String P(String str) {
        int iE0 = E0(str);
        if (iE0 != -1) {
            String strP = p(this.f117030c, this.f117028a, this.f117031d, iE0);
            this.f117031d += iE0;
            return strP;
        }
        if (this.f117032e - this.f117031d < str.length()) {
            return T();
        }
        int length = (this.f117032e - str.length()) + 1;
        char[] cArr = this.f117030c;
        String[] strArr = this.f117028a;
        int i10 = this.f117031d;
        String strP2 = p(cArr, strArr, i10, length - i10);
        this.f117031d = length;
        return strP2;
    }

    public String Q(final char... cArr) {
        return H(new a() { // from class: org.jsoup.parser.d
            @Override // org.jsoup.parser.l.a
            public final boolean a(char c10) {
                return l.d(cArr, c10);
            }
        }, -1);
    }

    String R(final char... cArr) {
        return H(new a() { // from class: org.jsoup.parser.f
            @Override // org.jsoup.parser.l.a
            public final boolean a(char c10) {
                return l.h(cArr, c10);
            }
        }, -1);
    }

    boolean R0() {
        return this.f117036i;
    }

    void S0() {
        int i10 = this.f117035h;
        if (i10 == -1) {
            throw new UncheckedIOException(new IOException("Mark invalid"));
        }
        this.f117031d = i10;
        this.f117035h = -1;
    }

    String T() {
        o();
        char[] cArr = this.f117030c;
        String[] strArr = this.f117028a;
        int i10 = this.f117031d;
        String strP = p(cArr, strArr, i10, this.f117032e - i10);
        this.f117031d = this.f117032e;
        return strP;
    }

    boolean V(String str) {
        if (str.equals(this.f117039l)) {
            int i10 = this.f117040m;
            if (i10 == -1) {
                return false;
            }
            if (i10 >= this.f117031d) {
                return true;
            }
        }
        this.f117039l = str;
        Locale locale = Locale.ENGLISH;
        int iE0 = E0(str.toLowerCase(locale));
        if (iE0 > -1) {
            this.f117040m = this.f117031d + iE0;
            return true;
        }
        int iE02 = E0(str.toUpperCase(locale));
        boolean z10 = iE02 > -1;
        this.f117040m = z10 ? this.f117031d + iE02 : -1;
        return z10;
    }

    public void V0(boolean z10) {
        if (z10 && this.f117037j == null) {
            this.f117037j = new ArrayList<>(25);
            U0();
        } else {
            if (z10) {
                return;
            }
            this.f117037j = null;
        }
    }

    public char W() {
        o();
        return b0() ? f117020n : this.f117030c[this.f117031d];
    }

    void W0() {
        int i10 = this.f117031d;
        if (i10 < 1) {
            throw new UncheckedIOException(new IOException("WTF: No buffer left to unconsume."));
        }
        this.f117031d = i10 - 1;
    }

    public boolean a0() {
        o();
        return this.f117031d >= this.f117032e;
    }

    void b1() {
        this.f117035h = -1;
    }

    public boolean c0() {
        return this.f117037j != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.AutoCloseable
    public void close() {
        Reader reader = this.f117029b;
        if (reader == null) {
            return;
        }
        try {
            reader.close();
        } catch (IOException unused) {
        } finally {
            this.f117029b = null;
            Arrays.fill(this.f117030c, (char) 0);
            f117027u.d(this.f117030c);
            this.f117030c = null;
            f117023q.d(this.f117028a);
            this.f117028a = null;
        }
    }

    public int e0() {
        return f0(H0());
    }

    int f0(int i10) {
        if (!c0()) {
            return 1;
        }
        int iD0 = d0(i10);
        return iD0 == -1 ? this.f117038k : iD0 + this.f117038k + 1;
    }

    void g0() {
        if (this.f117032e - this.f117031d < 1024) {
            this.f117033f = 0;
        }
        o();
        this.f117035h = this.f117031d;
    }

    public void k() {
        this.f117031d++;
    }

    boolean k0(String str) {
        o();
        if (!n0(str)) {
            return false;
        }
        this.f117031d = str.length() + this.f117031d;
        return true;
    }

    boolean l0(String str) {
        if (!v0(str)) {
            return false;
        }
        this.f117031d = str.length() + this.f117031d;
        return true;
    }

    boolean m0(char c10) {
        return !a0() && this.f117030c[this.f117031d] == c10;
    }

    boolean n0(String str) {
        o();
        int length = str.length();
        if (length > this.f117032e - this.f117031d) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (str.charAt(i10) != this.f117030c[this.f117031d + i10]) {
                return false;
            }
        }
        return true;
    }

    boolean o0(char... cArr) {
        if (a0()) {
            return false;
        }
        o();
        char c10 = this.f117030c[this.f117031d];
        for (char c11 : cArr) {
            if (c11 == c10) {
                return true;
            }
        }
        return false;
    }

    boolean p0(char[] cArr) {
        o();
        return !a0() && Arrays.binarySearch(cArr, this.f117030c[this.f117031d]) >= 0;
    }

    boolean q0() {
        if (a0()) {
            return false;
        }
        return org.jsoup.internal.w.j(this.f117030c[this.f117031d]);
    }

    public int r() {
        return t(H0());
    }

    int t(int i10) {
        if (!c0()) {
            return i10 + 1;
        }
        int iD0 = d0(i10);
        return iD0 == -1 ? i10 + 1 : (i10 - this.f117037j.get(iD0).intValue()) + 1;
    }

    boolean t0() {
        if (a0()) {
            return false;
        }
        return org.jsoup.internal.w.l(this.f117030c[this.f117031d]);
    }

    public String toString() {
        int i10 = this.f117032e;
        int i11 = this.f117031d;
        return i10 - i11 < 0 ? "" : new String(this.f117030c, i11, i10 - i11);
    }

    public char u() {
        o();
        char c10 = b0() ? f117020n : this.f117030c[this.f117031d];
        this.f117031d++;
        return c10;
    }

    String v(final boolean z10) {
        return H(new a() { // from class: org.jsoup.parser.i
            @Override // org.jsoup.parser.l.a
            public final boolean a(char c10) {
                return l.b(z10, c10);
            }
        }, -1);
    }

    boolean v0(String str) {
        o();
        int length = str.length();
        if (length > this.f117032e - this.f117031d) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            char c10 = this.f117030c[this.f117031d + i10];
            if (cCharAt != c10 && Character.toUpperCase(cCharAt) != Character.toUpperCase(c10)) {
                return false;
            }
        }
        return true;
    }

    int w0(char c10) {
        o();
        for (int i10 = this.f117031d; i10 < this.f117032e; i10++) {
            if (c10 == this.f117030c[i10]) {
                return i10 - this.f117031d;
            }
        }
        return -1;
    }

    String x() {
        return H(new h(), -1);
    }

    String y() {
        return H(new j(), -1);
    }

    String z() {
        return H(new k(), -1);
    }

    public l(Reader reader) {
        this.f117033f = 0;
        this.f117035h = -1;
        this.f117037j = null;
        this.f117038k = 1;
        org.jsoup.helper.k.q(reader);
        this.f117029b = reader;
        this.f117030c = f117027u.b();
        this.f117028a = f117023q.b();
        o();
    }

    public l(String str) {
        this(new StringReader(str));
    }
}