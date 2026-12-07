package com.google.common.escape;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.CharCompanionObject;

/* JADX INFO: compiled from: Escapers.java */
/* JADX INFO: loaded from: classes4.dex */
@f
@com.google.common.annotations.b
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final h f83764a = new a();

    /* JADX INFO: compiled from: Escapers.java */
    class a extends d {
        a() {
        }

        @Override // com.google.common.escape.d, com.google.common.escape.h
        public String b(String string) {
            string.getClass();
            return string;
        }

        @Override // com.google.common.escape.d
        @tb.a
        protected char[] c(char c10) {
            return null;
        }
    }

    /* JADX INFO: compiled from: Escapers.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<Character, String> f83765a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private char f83766b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private char f83767c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.a
        private String f83768d;

        /* JADX INFO: compiled from: Escapers.java */
        class a extends com.google.common.escape.a {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            @tb.a
            private final char[] f83769g;

            a(Map replacementMap, char safeMin, char safeMax) {
                super((Map<Character, String>) replacementMap, safeMin, safeMax);
                this.f83769g = b.this.f83768d != null ? b.this.f83768d.toCharArray() : null;
            }

            @Override // com.google.common.escape.a
            @tb.a
            protected char[] f(char c10) {
                return this.f83769g;
            }
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        @y5.a
        public b b(char c10, String replacement) {
            replacement.getClass();
            this.f83765a.put(Character.valueOf(c10), replacement);
            return this;
        }

        public h c() {
            return new a(this.f83765a, this.f83766b, this.f83767c);
        }

        @y5.a
        public b d(char safeMin, char safeMax) {
            this.f83766b = safeMin;
            this.f83767c = safeMax;
            return this;
        }

        @y5.a
        public b e(String unsafeReplacement) {
            this.f83768d = unsafeReplacement;
            return this;
        }

        private b() {
            this.f83765a = new HashMap();
            this.f83766b = (char) 0;
            this.f83767c = CharCompanionObject.f108275c;
            this.f83768d = null;
        }
    }

    private i() {
    }

    public static b a() {
        return new b(null);
    }

    @tb.a
    public static String b(d escaper, char c10) {
        return e(escaper.c(c10));
    }

    @tb.a
    public static String c(l escaper, int cp) {
        return e(escaper.d(cp));
    }

    public static h d() {
        return f83764a;
    }

    @tb.a
    private static String e(@tb.a char[] in) {
        if (in == null) {
            return null;
        }
        return new String(in);
    }
}