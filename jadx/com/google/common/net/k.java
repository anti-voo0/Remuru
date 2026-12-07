package com.google.common.net;

/* JADX INFO: compiled from: PercentEscaper.java */
/* JADX INFO: loaded from: classes4.dex */
@a
@com.google.common.annotations.b
public final class k extends com.google.common.escape.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char[] f84570e = {'+'};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final char[] f84571f = "0123456789ABCDEF".toCharArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f84572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean[] f84573d;

    public k(String safeChars, boolean plusForSpace) {
        safeChars.getClass();
        if (safeChars.matches(".*[0-9A-Za-z].*")) {
            throw new IllegalArgumentException("Alphanumeric characters are always 'safe' and should not be explicitly specified");
        }
        String strConcat = safeChars.concat("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789");
        if (plusForSpace && strConcat.contains(" ")) {
            throw new IllegalArgumentException("plusForSpace cannot be specified when space is a 'safe' character");
        }
        this.f84572c = plusForSpace;
        this.f84573d = h(strConcat);
    }

    private static boolean[] h(String safeChars) {
        char[] charArray = safeChars.toCharArray();
        int iMax = -1;
        for (char c10 : charArray) {
            iMax = Math.max((int) c10, iMax);
        }
        boolean[] zArr = new boolean[iMax + 1];
        for (char c11 : charArray) {
            zArr[c11] = true;
        }
        return zArr;
    }

    @Override // com.google.common.escape.l, com.google.common.escape.h
    public String b(String s10) {
        s10.getClass();
        int length = s10.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = s10.charAt(i10);
            boolean[] zArr = this.f84573d;
            if (cCharAt >= zArr.length || !zArr[cCharAt]) {
                return e(s10, i10);
            }
        }
        return s10;
    }

    @Override // com.google.common.escape.l
    @tb.a
    protected char[] d(int cp) {
        boolean[] zArr = this.f84573d;
        if (cp < zArr.length && zArr[cp]) {
            return null;
        }
        if (cp == 32 && this.f84572c) {
            return f84570e;
        }
        if (cp <= 127) {
            char[] cArr = f84571f;
            return new char[]{'%', cArr[cp >>> 4], cArr[cp & 15]};
        }
        if (cp <= 2047) {
            char[] cArr2 = f84571f;
            return new char[]{'%', cArr2[(cp >>> 10) | 12], cArr2[(cp >>> 6) & 15], '%', cArr2[((cp >>> 4) & 3) | 8], cArr2[cp & 15]};
        }
        if (cp <= 65535) {
            char[] cArr3 = f84571f;
            return new char[]{'%', 'E', cArr3[cp >>> 12], '%', cArr3[((cp >>> 10) & 3) | 8], cArr3[(cp >>> 6) & 15], '%', cArr3[((cp >>> 4) & 3) | 8], cArr3[cp & 15]};
        }
        if (cp > 1114111) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid unicode character value ", cp));
        }
        char[] cArr4 = f84571f;
        return new char[]{'%', 'F', cArr4[(cp >>> 18) & 7], '%', cArr4[((cp >>> 16) & 3) | 8], cArr4[(cp >>> 12) & 15], '%', cArr4[((cp >>> 10) & 3) | 8], cArr4[(cp >>> 6) & 15], '%', cArr4[((cp >>> 4) & 3) | 8], cArr4[cp & 15]};
    }

    @Override // com.google.common.escape.l
    protected int g(CharSequence csq, int index, int end) {
        csq.getClass();
        while (index < end) {
            char cCharAt = csq.charAt(index);
            boolean[] zArr = this.f84573d;
            if (cCharAt >= zArr.length || !zArr[cCharAt]) {
                break;
            }
            index++;
        }
        return index;
    }
}