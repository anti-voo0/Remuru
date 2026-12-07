package com.google.common.escape;

import java.util.Map;
import kotlin.jvm.internal.CharCompanionObject;

/* JADX INFO: compiled from: ArrayBasedUnicodeEscaper.java */
/* JADX INFO: loaded from: classes4.dex */
@f
@com.google.common.annotations.b
public abstract class c extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final char[][] f83751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f83752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f83753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f83754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final char f83755g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final char f83756h;

    protected c(b escaperMap, int safeMin, int safeMax, String unsafeReplacement) {
        escaperMap.getClass();
        char[][] cArrC = escaperMap.c();
        this.f83751c = cArrC;
        this.f83752d = cArrC.length;
        if (safeMax < safeMin) {
            safeMax = -1;
            safeMin = Integer.MAX_VALUE;
        }
        this.f83753e = safeMin;
        this.f83754f = safeMax;
        if (safeMin >= 55296) {
            this.f83755g = CharCompanionObject.f108275c;
            this.f83756h = (char) 0;
        } else {
            this.f83755g = (char) safeMin;
            this.f83756h = (char) Math.min(safeMax, 55295);
        }
    }

    @Override // com.google.common.escape.l, com.google.common.escape.h
    public final String b(String s10) {
        s10.getClass();
        for (int i10 = 0; i10 < s10.length(); i10++) {
            char cCharAt = s10.charAt(i10);
            if ((cCharAt < this.f83752d && this.f83751c[cCharAt] != null) || cCharAt > this.f83756h || cCharAt < this.f83755g) {
                return e(s10, i10);
            }
        }
        return s10;
    }

    @Override // com.google.common.escape.l
    @tb.a
    protected final char[] d(int cp) {
        char[] cArr;
        if (cp < this.f83752d && (cArr = this.f83751c[cp]) != null) {
            return cArr;
        }
        if (cp < this.f83753e || cp > this.f83754f) {
            return h(cp);
        }
        return null;
    }

    @Override // com.google.common.escape.l
    protected final int g(CharSequence csq, int index, int end) {
        while (index < end) {
            char cCharAt = csq.charAt(index);
            if ((cCharAt < this.f83752d && this.f83751c[cCharAt] != null) || cCharAt > this.f83756h || cCharAt < this.f83755g) {
                break;
            }
            index++;
        }
        return index;
    }

    @tb.a
    protected abstract char[] h(int cp);

    protected c(Map<Character, String> replacementMap, int safeMin, int safeMax, String unsafeReplacement) {
        this(b.a(replacementMap), safeMin, safeMax, unsafeReplacement);
    }
}