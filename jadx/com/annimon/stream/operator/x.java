package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: IntCodePoints.java */
/* JADX INFO: loaded from: classes3.dex */
public class x extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f73467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f73468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f73469c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f73470d = -1;

    public x(CharSequence charSequence) {
        this.f73467a = charSequence;
        this.f73468b = charSequence instanceof String;
    }

    private int c() {
        if (!this.f73468b) {
            return this.f73467a.length();
        }
        if (this.f73470d == -1) {
            this.f73470d = this.f73467a.length();
        }
        return this.f73470d;
    }

    @Override // com.annimon.stream.iterator.g.b
    public int b() {
        int i10;
        int iC = c();
        int i11 = this.f73469c;
        if (i11 >= iC) {
            throw new NoSuchElementException();
        }
        CharSequence charSequence = this.f73467a;
        this.f73469c = i11 + 1;
        char cCharAt = charSequence.charAt(i11);
        if (Character.isHighSurrogate(cCharAt) && (i10 = this.f73469c) < iC) {
            char cCharAt2 = this.f73467a.charAt(i10);
            if (Character.isLowSurrogate(cCharAt2)) {
                this.f73469c++;
                return Character.toCodePoint(cCharAt, cCharAt2);
            }
        }
        return cCharAt;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73469c < c();
    }
}