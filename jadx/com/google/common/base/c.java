package com.google.common.base;

/* JADX INFO: compiled from: Ascii.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b
@k
public final class c {
    public static final byte A = 23;
    public static final byte B = 24;
    public static final byte C = 25;
    public static final byte D = 26;
    public static final byte E = 27;
    public static final byte F = 28;
    public static final byte G = 29;
    public static final byte H = 30;
    public static final byte I = 31;
    public static final byte J = 32;
    public static final byte K = 32;
    public static final byte L = 127;
    public static final char M = 0;
    public static final char N = 127;
    private static final char O = ' ';

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte f81810a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte f81811b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte f81812c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte f81813d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte f81814e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte f81815f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte f81816g = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte f81817h = 7;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte f81818i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte f81819j = 9;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final byte f81820k = 10;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final byte f81821l = 10;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final byte f81822m = 11;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final byte f81823n = 12;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final byte f81824o = 13;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final byte f81825p = 14;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final byte f81826q = 15;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final byte f81827r = 16;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final byte f81828s = 17;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final byte f81829t = 17;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final byte f81830u = 18;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final byte f81831v = 19;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final byte f81832w = 19;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final byte f81833x = 20;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final byte f81834y = 21;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final byte f81835z = 22;

    private c() {
    }

    public static boolean a(CharSequence s12, CharSequence s22) {
        int iB;
        int length = s12.length();
        if (s12 == s22) {
            return true;
        }
        if (length != s22.length()) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = s12.charAt(i10);
            char cCharAt2 = s22.charAt(i10);
            if (cCharAt != cCharAt2 && ((iB = b(cCharAt)) >= 26 || iB != b(cCharAt2))) {
                return false;
            }
        }
        return true;
    }

    private static int b(char c10) {
        return (char) ((c10 | ' ') - 97);
    }

    public static boolean c(char c10) {
        return c10 >= 'a' && c10 <= 'z';
    }

    public static boolean d(char c10) {
        return c10 >= 'A' && c10 <= 'Z';
    }

    public static char e(char c10) {
        return d(c10) ? (char) (c10 ^ ' ') : c10;
    }

    public static String f(CharSequence chars) {
        if (chars instanceof String) {
            return g((String) chars);
        }
        int length = chars.length();
        char[] cArr = new char[length];
        for (int i10 = 0; i10 < length; i10++) {
            cArr[i10] = e(chars.charAt(i10));
        }
        return String.valueOf(cArr);
    }

    public static String g(String string) {
        int length = string.length();
        int i10 = 0;
        while (i10 < length) {
            if (d(string.charAt(i10))) {
                char[] charArray = string.toCharArray();
                while (i10 < length) {
                    char c10 = charArray[i10];
                    if (d(c10)) {
                        charArray[i10] = (char) (c10 ^ ' ');
                    }
                    i10++;
                }
                return String.valueOf(charArray);
            }
            i10++;
        }
        return string;
    }

    public static char h(char c10) {
        return c(c10) ? (char) (c10 ^ ' ') : c10;
    }

    public static String i(CharSequence chars) {
        if (chars instanceof String) {
            return j((String) chars);
        }
        int length = chars.length();
        char[] cArr = new char[length];
        for (int i10 = 0; i10 < length; i10++) {
            cArr[i10] = h(chars.charAt(i10));
        }
        return String.valueOf(cArr);
    }

    public static String j(String string) {
        int length = string.length();
        int i10 = 0;
        while (i10 < length) {
            if (c(string.charAt(i10))) {
                char[] charArray = string.toCharArray();
                while (i10 < length) {
                    char c10 = charArray[i10];
                    if (c(c10)) {
                        charArray[i10] = (char) (c10 ^ ' ');
                    }
                    i10++;
                }
                return String.valueOf(charArray);
            }
            i10++;
        }
        return string;
    }

    public static String k(CharSequence charSequence, int i10, String str) {
        charSequence.getClass();
        int length = i10 - str.length();
        j0.m(length >= 0, "maxLength (%s) must be >= length of the truncation indicator (%s)", i10, str.length());
        int length2 = charSequence.length();
        CharSequence charSequence2 = charSequence;
        if (length2 <= i10) {
            String string = charSequence.toString();
            int length3 = string.length();
            charSequence2 = string;
            if (length3 <= i10) {
                return string;
            }
        }
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(charSequence2, 0, length);
        sb2.append(str);
        return sb2.toString();
    }
}