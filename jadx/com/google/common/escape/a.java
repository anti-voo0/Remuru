package com.google.common.escape;

import java.util.Map;
import kotlin.jvm.internal.CharCompanionObject;

/* JADX INFO: compiled from: ArrayBasedCharEscaper.java */
/* JADX INFO: loaded from: classes4.dex */
@f
@com.google.common.annotations.b
public abstract class a extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final char[][] f83745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f83746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final char f83747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final char f83748f;

    protected a(b escaperMap, char safeMin, char safeMax) {
        escaperMap.getClass();
        char[][] cArrC = escaperMap.c();
        this.f83745c = cArrC;
        this.f83746d = cArrC.length;
        if (safeMax < safeMin) {
            safeMax = 0;
            safeMin = CharCompanionObject.f108275c;
        }
        this.f83747e = safeMin;
        this.f83748f = safeMax;
    }

    @Override // com.google.common.escape.d, com.google.common.escape.h
    public final String b(String s10) {
        s10.getClass();
        for (int i10 = 0; i10 < s10.length(); i10++) {
            char cCharAt = s10.charAt(i10);
            if ((cCharAt < this.f83746d && this.f83745c[cCharAt] != null) || cCharAt > this.f83748f || cCharAt < this.f83747e) {
                return d(s10, i10);
            }
        }
        return s10;
    }

    @Override // com.google.common.escape.d
    @tb.a
    protected final char[] c(char c10) {
        char[] cArr;
        if (c10 < this.f83746d && (cArr = this.f83745c[c10]) != null) {
            return cArr;
        }
        if (c10 < this.f83747e || c10 > this.f83748f) {
            return f(c10);
        }
        return null;
    }

    @tb.a
    protected abstract char[] f(char c10);

    protected a(Map<Character, String> replacementMap, char safeMin, char safeMax) {
        this(b.a(replacementMap), safeMin, safeMax);
    }
}