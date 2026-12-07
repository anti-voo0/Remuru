package androidx.core.text;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.Locale;
import kotlin.text.Typography;

/* JADX INFO: compiled from: BidiFormatter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final d0 f43457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char f43458e = 8234;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final char f43459f = 8235;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final char f43460g = 8236;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final char f43461h = 8206;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final char f43462i = 8207;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f43463j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f43464k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f43465l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f43466m = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f43467n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final a f43468o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final a f43469p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f43470q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f43471r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f43472s = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f43473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f43474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f43475c;

    /* JADX INFO: compiled from: BidiFormatter.java */
    private static class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f43479f = 1792;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final byte[] f43480g = new byte[f43479f];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f43481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f43482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f43483c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f43484d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private char f43485e;

        static {
            for (int i10 = 0; i10 < f43479f; i10++) {
                f43480g[i10] = Character.getDirectionality(i10);
            }
        }

        b(CharSequence charSequence, boolean z10) {
            this.f43481a = charSequence;
            this.f43482b = z10;
            this.f43483c = charSequence.length();
        }

        private static byte c(char c10) {
            return c10 < f43479f ? f43480g[c10] : Character.getDirectionality(c10);
        }

        private byte f() {
            char cCharAt;
            int i10 = this.f43484d;
            do {
                int i11 = this.f43484d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f43481a;
                int i12 = i11 - 1;
                this.f43484d = i12;
                cCharAt = charSequence.charAt(i12);
                this.f43485e = cCharAt;
                if (cCharAt == '&') {
                    return com.google.common.base.c.f81823n;
                }
            } while (cCharAt != ';');
            this.f43484d = i10;
            this.f43485e = ';';
            return (byte) 13;
        }

        private byte g() {
            char cCharAt;
            do {
                int i10 = this.f43484d;
                if (i10 >= this.f43483c) {
                    return com.google.common.base.c.f81823n;
                }
                CharSequence charSequence = this.f43481a;
                this.f43484d = i10 + 1;
                cCharAt = charSequence.charAt(i10);
                this.f43485e = cCharAt;
            } while (cCharAt != ';');
            return com.google.common.base.c.f81823n;
        }

        private byte h() {
            char cCharAt;
            int i10 = this.f43484d;
            while (true) {
                int i11 = this.f43484d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f43481a;
                int i12 = i11 - 1;
                this.f43484d = i12;
                char cCharAt2 = charSequence.charAt(i12);
                this.f43485e = cCharAt2;
                if (cCharAt2 == '<') {
                    return com.google.common.base.c.f81823n;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i13 = this.f43484d;
                        if (i13 > 0) {
                            CharSequence charSequence2 = this.f43481a;
                            int i14 = i13 - 1;
                            this.f43484d = i14;
                            cCharAt = charSequence2.charAt(i14);
                            this.f43485e = cCharAt;
                        }
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f43484d = i10;
            this.f43485e = Typography.f108791f;
            return (byte) 13;
        }

        private byte i() {
            char cCharAt;
            int i10 = this.f43484d;
            while (true) {
                int i11 = this.f43484d;
                if (i11 >= this.f43483c) {
                    this.f43484d = i10;
                    this.f43485e = Typography.f108790e;
                    return (byte) 13;
                }
                CharSequence charSequence = this.f43481a;
                this.f43484d = i11 + 1;
                char cCharAt2 = charSequence.charAt(i11);
                this.f43485e = cCharAt2;
                if (cCharAt2 == '>') {
                    return com.google.common.base.c.f81823n;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i12 = this.f43484d;
                        if (i12 < this.f43483c) {
                            CharSequence charSequence2 = this.f43481a;
                            this.f43484d = i12 + 1;
                            cCharAt = charSequence2.charAt(i12);
                            this.f43485e = cCharAt;
                        }
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        byte a() {
            char cCharAt = this.f43481a.charAt(this.f43484d - 1);
            this.f43485e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f43481a, this.f43484d);
                this.f43484d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f43484d--;
            byte bC = c(this.f43485e);
            if (!this.f43482b) {
                return bC;
            }
            char c10 = this.f43485e;
            return c10 == '>' ? h() : c10 == ';' ? f() : bC;
        }

        byte b() {
            char cCharAt = this.f43481a.charAt(this.f43484d);
            this.f43485e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f43481a, this.f43484d);
                this.f43484d = Character.charCount(iCodePointAt) + this.f43484d;
                return Character.getDirectionality(iCodePointAt);
            }
            this.f43484d++;
            byte bC = c(this.f43485e);
            if (!this.f43482b) {
                return bC;
            }
            char c10 = this.f43485e;
            if (c10 == '<') {
                return i();
            }
            if (c10 != '&') {
                return bC;
            }
            g();
            return com.google.common.base.c.f81823n;
        }

        int d() {
            this.f43484d = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (this.f43484d < this.f43483c && i10 == 0) {
                byte b10 = b();
                if (b10 != 0) {
                    if (b10 == 1 || b10 == 2) {
                        if (i12 == 0) {
                            return 1;
                        }
                    } else if (b10 != 9) {
                        switch (b10) {
                            case 14:
                            case 15:
                                i12++;
                                i11 = -1;
                                continue;
                            case 16:
                            case 17:
                                i12++;
                                i11 = 1;
                                continue;
                            case 18:
                                i12--;
                                i11 = 0;
                                continue;
                        }
                    }
                } else if (i12 == 0) {
                    return -1;
                }
                i10 = i12;
            }
            if (i10 == 0) {
                return 0;
            }
            if (i11 != 0) {
                return i11;
            }
            while (this.f43484d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i10 == i12) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i10 == i12) {
                            return 1;
                        }
                        break;
                    case 18:
                        i12++;
                        continue;
                }
                i12--;
            }
            return 0;
        }

        int e() {
            this.f43484d = this.f43483c;
            int i10 = 0;
            while (true) {
                int i11 = i10;
                while (this.f43484d > 0) {
                    byte bA = a();
                    if (bA == 0) {
                        if (i10 == 0) {
                            return -1;
                        }
                        if (i11 == 0) {
                            break;
                        }
                    } else if (bA == 1 || bA == 2) {
                        if (i10 == 0) {
                            return 1;
                        }
                        if (i11 == 0) {
                            break;
                        }
                    } else if (bA != 9) {
                        switch (bA) {
                            case 14:
                            case 15:
                                if (i11 == i10) {
                                    return -1;
                                }
                                i10--;
                                break;
                            case 16:
                            case 17:
                                if (i11 == i10) {
                                    return 1;
                                }
                                i10--;
                                break;
                            case 18:
                                i10++;
                                break;
                            default:
                                if (i11 != 0) {
                                }
                                break;
                        }
                    } else {
                        continue;
                    }
                }
                return 0;
            }
        }
    }

    static {
        d0 d0Var = e0.f43502c;
        f43457d = d0Var;
        f43463j = Character.toString(f43461h);
        f43464k = Character.toString(f43462i);
        f43468o = new a(false, 2, d0Var);
        f43469p = new a(true, 2, d0Var);
    }

    a(boolean z10, int i10, d0 d0Var) {
        this.f43473a = z10;
        this.f43474b = i10;
        this.f43475c = d0Var;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0361a().a();
    }

    public static a d(Locale locale) {
        return new C0361a(locale).a();
    }

    public static a e(boolean z10) {
        return new C0361a(z10).a();
    }

    static boolean j(Locale locale) {
        return TextUtils.getLayoutDirectionFromLocale(locale) == 1;
    }

    private String k(CharSequence charSequence, d0 d0Var) {
        boolean zA = d0Var.a(charSequence, 0, charSequence.length());
        return (this.f43473a || !(zA || b(charSequence) == 1)) ? this.f43473a ? (!zA || b(charSequence) == -1) ? f43464k : "" : "" : f43463j;
    }

    private String l(CharSequence charSequence, d0 d0Var) {
        boolean zA = d0Var.a(charSequence, 0, charSequence.length());
        return (this.f43473a || !(zA || a(charSequence) == 1)) ? this.f43473a ? (!zA || a(charSequence) == -1) ? f43464k : "" : "" : f43463j;
    }

    public boolean f() {
        return (this.f43474b & 2) != 0;
    }

    public boolean g(CharSequence charSequence) {
        return this.f43475c.a(charSequence, 0, charSequence.length());
    }

    public boolean h(String str) {
        return g(str);
    }

    public boolean i() {
        return this.f43473a;
    }

    public CharSequence m(CharSequence charSequence) {
        return o(charSequence, this.f43475c, true);
    }

    public CharSequence n(CharSequence charSequence, d0 d0Var) {
        return o(charSequence, d0Var, true);
    }

    public CharSequence o(CharSequence charSequence, d0 d0Var, boolean z10) {
        if (charSequence == null) {
            return null;
        }
        boolean zA = d0Var.a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (f() && z10) {
            spannableStringBuilder.append((CharSequence) l(charSequence, zA ? e0.f43501b : e0.f43500a));
        }
        if (zA != this.f43473a) {
            spannableStringBuilder.append(zA ? f43459f : f43458e);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append(f43460g);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z10) {
            spannableStringBuilder.append((CharSequence) k(charSequence, zA ? e0.f43501b : e0.f43500a));
        }
        return spannableStringBuilder;
    }

    public CharSequence p(CharSequence charSequence, boolean z10) {
        return o(charSequence, this.f43475c, z10);
    }

    public String q(String str) {
        return s(str, this.f43475c, true);
    }

    public String r(String str, d0 d0Var) {
        return s(str, d0Var, true);
    }

    public String s(String str, d0 d0Var, boolean z10) {
        if (str == null) {
            return null;
        }
        return ((SpannableStringBuilder) o(str, d0Var, z10)).toString();
    }

    public String t(String str, boolean z10) {
        return s(str, this.f43475c, z10);
    }

    /* JADX INFO: renamed from: androidx.core.text.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BidiFormatter.java */
    public static final class C0361a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f43476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f43477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d0 f43478c;

        public C0361a() {
            c(a.j(Locale.getDefault()));
        }

        private static a b(boolean z10) {
            return z10 ? a.f43469p : a.f43468o;
        }

        private void c(boolean z10) {
            this.f43476a = z10;
            this.f43478c = a.f43457d;
            this.f43477b = 2;
        }

        public a a() {
            return (this.f43477b == 2 && this.f43478c == a.f43457d) ? b(this.f43476a) : new a(this.f43476a, this.f43477b, this.f43478c);
        }

        public C0361a d(d0 d0Var) {
            this.f43478c = d0Var;
            return this;
        }

        public C0361a e(boolean z10) {
            if (z10) {
                this.f43477b |= 2;
                return this;
            }
            this.f43477b &= -3;
            return this;
        }

        public C0361a(boolean z10) {
            c(z10);
        }

        public C0361a(Locale locale) {
            c(a.j(locale));
        }
    }
}