package net.minidev.json.parser;

import androidx.collection.n3;
import com.google.android.material.internal.g0;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import net.minidev.json.writer.i;
import net.minidev.json.writer.j;
import org.apache.commons.io.m;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: JSONParserBase.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class b {
    protected static boolean[] A = null;
    protected static boolean[] B = null;
    protected static boolean[] C = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f112415v = 400;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final byte f112416w = 26;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected static final char f112417x = '~';

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected static boolean[] f112418y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected static boolean[] f112419z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected char f112420a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    i f112422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f112423d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Object f112425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f112426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f112427h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final boolean f112428i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final boolean f112429j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final boolean f112430k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final boolean f112431l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final boolean f112432m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected final boolean f112433n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final boolean f112434o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final boolean f112435p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final boolean f112436q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final boolean f112437r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected final boolean f112438s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected final boolean f112439t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected final boolean f112440u;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f112421b = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final a f112424e = new a(15);

    /* JADX INFO: compiled from: JSONParserBase.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        char[] f112441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f112442b = -1;

        public a(int i10) {
            this.f112441a = new char[i10];
        }

        public void a(char c10) {
            int i10 = this.f112442b + 1;
            this.f112442b = i10;
            char[] cArr = this.f112441a;
            if (cArr.length <= i10) {
                char[] cArr2 = new char[(cArr.length * 2) + 1];
                System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                this.f112441a = cArr2;
            }
            this.f112441a[this.f112442b] = c10;
        }

        public void b(int i10) {
            int i11 = this.f112442b + 1;
            this.f112442b = i11;
            char[] cArr = this.f112441a;
            if (cArr.length <= i11) {
                char[] cArr2 = new char[(cArr.length * 2) + 1];
                System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                this.f112441a = cArr2;
            }
            this.f112441a[this.f112442b] = (char) i10;
        }

        public void c() {
            this.f112442b = -1;
        }

        public String toString() {
            return new String(this.f112441a, 0, this.f112442b + 1);
        }
    }

    static {
        boolean[] zArr = new boolean[126];
        f112418y = zArr;
        boolean[] zArr2 = new boolean[126];
        f112419z = zArr2;
        boolean[] zArr3 = new boolean[126];
        A = zArr3;
        boolean[] zArr4 = new boolean[126];
        B = zArr4;
        boolean[] zArr5 = new boolean[126];
        C = zArr5;
        zArr3[26] = true;
        zArr3[58] = true;
        zArr4[26] = true;
        zArr4[125] = true;
        zArr4[44] = true;
        zArr2[26] = true;
        zArr2[93] = true;
        zArr2[44] = true;
        zArr5[26] = true;
        zArr[58] = true;
        zArr[44] = true;
        zArr[26] = true;
        zArr[125] = true;
        zArr[93] = true;
    }

    public b(int i10) {
        this.f112429j = (i10 & 4) > 0;
        this.f112430k = (i10 & 2) > 0;
        this.f112431l = (i10 & 1) > 0;
        this.f112435p = (i10 & 8) > 0;
        this.f112437r = (i10 & 16) > 0;
        this.f112428i = (i10 & 32) > 0;
        this.f112432m = (i10 & 64) > 0;
        this.f112436q = (i10 & 128) > 0;
        this.f112433n = (i10 & g0.f79620a) != 768;
        this.f112434o = (i10 & 512) == 0;
        this.f112438s = (i10 & 1024) > 0;
        this.f112439t = (i10 & 2048) > 0;
        this.f112440u = (i10 & 4096) > 0;
    }

    private boolean c(String str, String str2) {
        char[] charArray = str.toCharArray();
        char[] charArray2 = str2.toCharArray();
        if (charArray.length > charArray2.length) {
            return false;
        }
        int i10 = 0;
        for (char c10 : charArray) {
            if (c10 < '0' || c10 > '9') {
                char c11 = charArray2[i10];
                if (c11 >= '0' && c11 <= '9') {
                    return false;
                }
                int i11 = i10 + 1;
                i10 = charArray2[i11] == '+' ? i10 + 2 : i11;
            } else {
                if (c10 != charArray2[i10]) {
                    return false;
                }
                i10++;
            }
        }
        return i10 == charArray2.length;
    }

    public void a() throws ParseException {
        if (this.f112435p) {
            return;
        }
        int length = this.f112426g.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = this.f112426g.charAt(i10);
            if (cCharAt >= 0) {
                if (cCharAt <= 31) {
                    throw new ParseException(this.f112427h + i10, 0, Character.valueOf(cCharAt));
                }
                if (cCharAt == 127 && this.f112438s) {
                    throw new ParseException(this.f112427h + i10, 0, Character.valueOf(cCharAt));
                }
            }
        }
    }

    public void b() throws ParseException {
        int length = this.f112426g.length();
        if (length == 1) {
            return;
        }
        if (length == 2) {
            if (this.f112426g.equals("00")) {
                throw new ParseException(this.f112427h, 6, this.f112426g);
            }
            return;
        }
        char cCharAt = this.f112426g.charAt(0);
        char cCharAt2 = this.f112426g.charAt(1);
        if (cCharAt != '-') {
            if (cCharAt == '0' && cCharAt2 >= '0' && cCharAt2 <= '9') {
                throw new ParseException(this.f112427h, 6, this.f112426g);
            }
            return;
        }
        char cCharAt3 = this.f112426g.charAt(2);
        if (cCharAt2 == '0' && cCharAt3 >= '0' && cCharAt3 <= '9') {
            throw new ParseException(this.f112427h, 6, this.f112426g);
        }
    }

    protected Number d() throws ParseException {
        if (!this.f112428i) {
            b();
        }
        try {
            if (!this.f112436q) {
                return Float.valueOf(Float.parseFloat(this.f112426g));
            }
            if (this.f112426g.length() <= 18) {
                return Double.valueOf(Double.parseDouble(this.f112426g));
            }
            if (!this.f112439t) {
                double d10 = Double.parseDouble(this.f112426g);
                if (c(String.valueOf(d10), this.f112426g)) {
                    return Double.valueOf(d10);
                }
            }
            return new BigDecimal(this.f112426g);
        } catch (NumberFormatException unused) {
            throw new ParseException(this.f112427h, 1, this.f112426g);
        }
    }

    protected <T> T e(j<T> jVar) throws ParseException {
        this.f112427h = -1;
        try {
            g();
            T t10 = (T) i(jVar);
            if (this.f112433n) {
                if (!this.f112434o) {
                    u();
                }
                if (this.f112420a != 26) {
                    throw new ParseException(this.f112427h - 1, 1, Character.valueOf(this.f112420a));
                }
            }
            this.f112426g = null;
            this.f112425f = null;
            return t10;
        } catch (IOException e10) {
            throw new ParseException(this.f112427h, e10);
        }
    }

    protected Number f(String str) throws ParseException {
        int i10;
        int i11;
        int length = str.length();
        boolean z10 = false;
        if (str.charAt(0) == '-') {
            if (!this.f112428i && length >= 3 && str.charAt(1) == '0') {
                throw new ParseException(this.f112427h, 6, str);
            }
            i10 = 20;
            i11 = 1;
        } else {
            if (!this.f112428i && length >= 2 && str.charAt(0) == '0') {
                throw new ParseException(this.f112427h, 6, str);
            }
            i10 = 19;
            i11 = 0;
        }
        int i12 = i11;
        if (length >= i10) {
            if (length > i10) {
                return new BigInteger(str, 10);
            }
            length--;
            z10 = true;
        }
        long jCharAt = 0;
        while (i11 < length) {
            jCharAt = (jCharAt * 10) + ((long) ('0' - str.charAt(i11)));
            i11++;
        }
        if (z10) {
            if (jCharAt <= okio.internal.a.f115782c) {
                if (jCharAt >= okio.internal.a.f115782c) {
                    if (i12 != 0) {
                    }
                }
                return new BigInteger(str, 10);
            }
            jCharAt = (jCharAt * 10) + ((long) ('0' - str.charAt(i11)));
        }
        if (i12 != 0) {
            return (!this.f112437r || jCharAt < n3.f6108h) ? Long.valueOf(jCharAt) : Integer.valueOf((int) jCharAt);
        }
        long j10 = -jCharAt;
        return (!this.f112437r || j10 > n3.f6103c) ? Long.valueOf(j10) : Integer.valueOf((int) j10);
    }

    protected abstract void g() throws IOException;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0060, code lost:
    
        if (r5 == ':') goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r5 == ']') goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0068, code lost:
    
        if (r5 == '}') goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0074, code lost:
    
        if (r2 == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0078, code lost:
    
        if (r7.f112432m == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0088, code lost:
    
        throw new net.minidev.json.parser.ParseException(r7.f112427h, 0, java.lang.Character.valueOf(r7.f112420a));
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0089, code lost:
    
        r7.f112421b--;
        g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0095, code lost:
    
        return r8.b(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a3, code lost:
    
        throw new net.minidev.json.parser.ParseException(r7.f112427h, 0, java.lang.Character.valueOf(r7.f112420a));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected <T> T h(j<T> jVar) throws ParseException, IOException {
        if (this.f112420a != '[') {
            throw new RuntimeException("Internal Error");
        }
        if (this.f112440u) {
            int i10 = this.f112421b + 1;
            this.f112421b = i10;
            if (i10 > 400) {
                throw new ParseException(this.f112427h, 7, Character.valueOf(this.f112420a));
            }
        }
        Object objC = jVar.c();
        g();
        if (this.f112420a == ',' && !this.f112432m) {
            throw new ParseException(this.f112427h, 0, Character.valueOf(this.f112420a));
        }
        while (true) {
            boolean z10 = false;
            while (true) {
                char c10 = this.f112420a;
                if (c10 != '\t' && c10 != '\n' && c10 != '\r') {
                    if (c10 == 26) {
                        throw new ParseException(this.f112427h - 1, 3, "EOF");
                    }
                    if (c10 != ' ') {
                        if (c10 != ',') {
                            break;
                        }
                        if (z10 && !this.f112432m) {
                            throw new ParseException(this.f112427h, 0, Character.valueOf(this.f112420a));
                        }
                        g();
                        z10 = true;
                    }
                }
                g();
            }
            jVar.a(objC, j(jVar, f112419z));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ba, code lost:
    
        throw new net.minidev.json.parser.ParseException(r3.f112427h, 0, java.lang.Character.valueOf(r3.f112420a));
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00fd, code lost:
    
        r0 = m(net.minidev.json.parser.b.C);
        r3.f112425f = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0109, code lost:
    
        return r4.b(r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected <T> T i(j<T> jVar) throws ParseException, IOException {
        while (true) {
            char c10 = this.f112420a;
            if (c10 != '\t' && c10 != '\n') {
                switch (c10) {
                    case '\r':
                    case ' ':
                        break;
                    case '\"':
                    case '\'':
                        p();
                        return jVar.b(this.f112426g);
                    case '-':
                        break;
                    case androidx.media3.container.b.f49507r /* 78 */:
                        k(C);
                        if (!this.f112429j) {
                            throw new ParseException(this.f112427h, 1, this.f112426g);
                        }
                        if ("NaN".equals(this.f112426g)) {
                            return jVar.b(Float.valueOf(Float.NaN));
                        }
                        if (this.f112430k) {
                            return jVar.b(this.f112426g);
                        }
                        throw new ParseException(this.f112427h, 1, this.f112426g);
                    case w.D1 /* 91 */:
                        return (T) h(jVar);
                    case w.F1 /* 93 */:
                    case '}':
                        break;
                    case 'f':
                        k(C);
                        if ("false".equals(this.f112426g)) {
                            return jVar.b(Boolean.FALSE);
                        }
                        if (this.f112430k) {
                            return jVar.b(this.f112426g);
                        }
                        throw new ParseException(this.f112427h, 1, this.f112426g);
                    case w.W1 /* 110 */:
                        k(C);
                        if ("null".equals(this.f112426g)) {
                            return null;
                        }
                        if (this.f112430k) {
                            return jVar.b(this.f112426g);
                        }
                        throw new ParseException(this.f112427h, 1, this.f112426g);
                    case 't':
                        k(C);
                        if ("true".equals(this.f112426g)) {
                            return jVar.b(Boolean.TRUE);
                        }
                        if (this.f112430k) {
                            return jVar.b(this.f112426g);
                        }
                        throw new ParseException(this.f112427h, 1, this.f112426g);
                    case w.f117685j2 /* 123 */:
                        return (T) n(jVar);
                    default:
                        switch (c10) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                break;
                            case ':':
                                break;
                            default:
                                k(C);
                                if (this.f112430k) {
                                    return jVar.b(this.f112426g);
                                }
                                throw new ParseException(this.f112427h, 1, this.f112426g);
                        }
                        break;
                }
            }
            g();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a0, code lost:
    
        throw new net.minidev.json.parser.ParseException(r2.f112427h, 0, java.lang.Character.valueOf(r2.f112420a));
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e3, code lost:
    
        return m(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected Object j(j<?> jVar, boolean[] zArr) throws ParseException, IOException {
        while (true) {
            char c10 = this.f112420a;
            if (c10 != '\t' && c10 != '\n') {
                switch (c10) {
                    case '\r':
                    case ' ':
                        break;
                    case '\"':
                    case '\'':
                        p();
                        return this.f112426g;
                    case '-':
                        break;
                    case androidx.media3.container.b.f49507r /* 78 */:
                        k(zArr);
                        if (!this.f112429j) {
                            throw new ParseException(this.f112427h, 1, this.f112426g);
                        }
                        if ("NaN".equals(this.f112426g)) {
                            return Float.valueOf(Float.NaN);
                        }
                        if (this.f112430k) {
                            return this.f112426g;
                        }
                        throw new ParseException(this.f112427h, 1, this.f112426g);
                    case w.D1 /* 91 */:
                        return h(jVar.h(this.f112423d));
                    case w.F1 /* 93 */:
                    case '}':
                        break;
                    case 'f':
                        k(zArr);
                        if ("false".equals(this.f112426g)) {
                            return Boolean.FALSE;
                        }
                        if (this.f112430k) {
                            return this.f112426g;
                        }
                        throw new ParseException(this.f112427h, 1, this.f112426g);
                    case w.W1 /* 110 */:
                        k(zArr);
                        if ("null".equals(this.f112426g)) {
                            return null;
                        }
                        if (this.f112430k) {
                            return this.f112426g;
                        }
                        throw new ParseException(this.f112427h, 1, this.f112426g);
                    case 't':
                        k(zArr);
                        if ("true".equals(this.f112426g)) {
                            return Boolean.TRUE;
                        }
                        if (this.f112430k) {
                            return this.f112426g;
                        }
                        throw new ParseException(this.f112427h, 1, this.f112426g);
                    case w.f117685j2 /* 123 */:
                        return n(jVar.i(this.f112423d));
                    default:
                        switch (c10) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                break;
                            case ':':
                                break;
                            default:
                                k(zArr);
                                if (this.f112430k) {
                                    return this.f112426g;
                                }
                                throw new ParseException(this.f112427h, 1, this.f112426g);
                        }
                        break;
                }
            }
            g();
        }
    }

    protected abstract void k(boolean[] zArr) throws IOException;

    protected abstract void l() throws ParseException, IOException;

    protected abstract Object m(boolean[] zArr) throws ParseException, IOException;

    /* JADX WARN: Code restructure failed: missing block: B:69:0x010e, code lost:
    
        throw new net.minidev.json.parser.ParseException(r12.f112427h, 0, java.lang.Character.valueOf(r12.f112420a));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected <T> T n(j<T> jVar) throws ParseException, IOException {
        if (this.f112420a != '{') {
            throw new RuntimeException("Internal Error");
        }
        if (this.f112440u) {
            int i10 = this.f112421b + 1;
            this.f112421b = i10;
            if (i10 > 400) {
                throw new ParseException(this.f112427h, 7, Character.valueOf(this.f112420a));
            }
        }
        Object objD = jVar.d();
        boolean z10 = false;
        while (true) {
            g();
            char c10 = this.f112420a;
            if (c10 != '\t' && c10 != '\n' && c10 != '\r' && c10 != ' ') {
                if (c10 != ',') {
                    if (c10 == ':' || c10 == '[' || c10 == ']' || c10 == '{') {
                        break;
                    }
                    if (c10 == '}') {
                        if (z10 && !this.f112432m) {
                            throw new ParseException(this.f112427h, 0, Character.valueOf(this.f112420a));
                        }
                        this.f112421b--;
                        g();
                        return jVar.b(objD);
                    }
                    if (c10 == '\"' || c10 == '\'') {
                        p();
                    } else {
                        k(A);
                        if (!this.f112430k) {
                            throw new ParseException(this.f112427h, 1, this.f112426g);
                        }
                    }
                    String str = this.f112426g;
                    u();
                    char c11 = this.f112420a;
                    if (c11 != ':') {
                        if (c11 == 26) {
                            throw new ParseException(this.f112427h - 1, 3, null);
                        }
                        throw new ParseException(this.f112427h - 1, 0, Character.valueOf(this.f112420a));
                    }
                    l();
                    this.f112423d = str;
                    jVar.g(objD, str, j(jVar, B));
                    this.f112423d = null;
                    u();
                    char c12 = this.f112420a;
                    if (c12 == '}') {
                        this.f112421b--;
                        g();
                        return jVar.b(objD);
                    }
                    if (c12 == 26) {
                        throw new ParseException(this.f112427h - 1, 3, null);
                    }
                    if (c12 != ',') {
                        throw new ParseException(this.f112427h - 1, 1, Character.valueOf(this.f112420a));
                    }
                } else if (z10 && !this.f112432m) {
                    throw new ParseException(this.f112427h, 0, Character.valueOf(this.f112420a));
                }
                z10 = true;
            }
        }
    }

    abstract void o() throws IOException;

    protected abstract void p() throws ParseException, IOException;

    protected void q() throws ParseException, IOException {
        char c10 = this.f112420a;
        while (true) {
            g();
            char c11 = this.f112420a;
            if (c11 == '\"' || c11 == '\'') {
                if (c10 == c11) {
                    g();
                    this.f112426g = this.f112424e.toString();
                    return;
                }
                this.f112424e.a(c11);
            } else if (c11 == '\\') {
                g();
                char c12 = this.f112420a;
                if (c12 == '\"') {
                    this.f112424e.a('\"');
                } else if (c12 == '\'') {
                    this.f112424e.a('\'');
                } else if (c12 == '/') {
                    this.f112424e.a('/');
                } else if (c12 == '\\') {
                    this.f112424e.a(m.f116259c);
                } else if (c12 == 'b') {
                    this.f112424e.a('\b');
                } else if (c12 == 'f') {
                    this.f112424e.a('\f');
                } else if (c12 == 'n') {
                    this.f112424e.a('\n');
                } else if (c12 == 'r') {
                    this.f112424e.a('\r');
                } else if (c12 == 'x') {
                    this.f112424e.a(r(2));
                } else if (c12 == 't') {
                    this.f112424e.a('\t');
                } else if (c12 == 'u') {
                    this.f112424e.a(r(4));
                }
            } else if (c11 != 127) {
                switch (c11) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case '\b':
                    case '\t':
                    case '\n':
                    case 11:
                    case '\f':
                    case '\r':
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                        if (!this.f112435p) {
                            throw new ParseException(this.f112427h, 0, Character.valueOf(this.f112420a));
                        }
                        continue;
                        break;
                    case 26:
                        throw new ParseException(this.f112427h - 1, 3, null);
                }
                this.f112424e.a(c11);
            } else if (this.f112435p) {
                continue;
            } else {
                if (this.f112438s) {
                    throw new ParseException(this.f112427h, 0, Character.valueOf(this.f112420a));
                }
                this.f112424e.a(c11);
            }
        }
    }

    protected char r(int i10) throws ParseException, IOException {
        int i11;
        int i12 = 0;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = i12 * 16;
            g();
            char c10 = this.f112420a;
            if (c10 <= '9' && c10 >= '0') {
                i11 = c10 - '0';
            } else if (c10 <= 'F' && c10 >= 'A') {
                i11 = c10 - '7';
            } else {
                if (c10 < 'a' || c10 > 'f') {
                    if (c10 == 26) {
                        throw new ParseException(this.f112427h, 3, "EOF");
                    }
                    throw new ParseException(this.f112427h, 4, Character.valueOf(this.f112420a));
                }
                i11 = c10 - 'W';
            }
            i12 = i11 + i14;
        }
        return (char) i12;
    }

    protected void s() throws IOException {
        while (true) {
            char c10 = this.f112420a;
            if (c10 < '0' || c10 > '9') {
                return;
            } else {
                o();
            }
        }
    }

    protected void t(boolean[] zArr) throws IOException {
        while (true) {
            char c10 = this.f112420a;
            if (c10 == 26) {
                return;
            }
            if (c10 >= 0 && c10 < '~' && zArr[c10]) {
                return;
            } else {
                o();
            }
        }
    }

    protected void u() throws IOException {
        while (true) {
            char c10 = this.f112420a;
            if (c10 > ' ' || c10 == 26) {
                return;
            } else {
                o();
            }
        }
    }
}