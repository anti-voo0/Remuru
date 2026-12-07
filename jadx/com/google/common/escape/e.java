package com.google.common.escape;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: CharEscaperBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
@f
@com.google.common.annotations.b
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f83759b = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Character, String> f83758a = new HashMap();

    /* JADX INFO: compiled from: CharEscaperBuilder.java */
    private static class a extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final char[][] f83760c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f83761d;

        a(char[][] replacements) {
            this.f83760c = replacements;
            this.f83761d = replacements.length;
        }

        @Override // com.google.common.escape.d, com.google.common.escape.h
        public String b(String s10) {
            int length = s10.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = s10.charAt(i10);
                char[][] cArr = this.f83760c;
                if (cCharAt < cArr.length && cArr[cCharAt] != null) {
                    return d(s10, i10);
                }
            }
            return s10;
        }

        @Override // com.google.common.escape.d
        @tb.a
        protected char[] c(char c10) {
            if (c10 < this.f83761d) {
                return this.f83760c[c10];
            }
            return null;
        }
    }

    @y5.a
    public e a(char c10, String r10) {
        Map<Character, String> map = this.f83758a;
        Character chValueOf = Character.valueOf(c10);
        r10.getClass();
        map.put(chValueOf, r10);
        if (c10 > this.f83759b) {
            this.f83759b = c10;
        }
        return this;
    }

    @y5.a
    public e b(char[] cs, String r10) {
        r10.getClass();
        for (char c10 : cs) {
            a(c10, r10);
        }
        return this;
    }

    public char[][] c() {
        char[][] cArr = new char[this.f83759b + 1][];
        for (Map.Entry<Character, String> entry : this.f83758a.entrySet()) {
            cArr[entry.getKey().charValue()] = entry.getValue().toCharArray();
        }
        return cArr;
    }

    public h d() {
        return new a(c());
    }
}