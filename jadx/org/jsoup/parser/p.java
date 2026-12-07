package org.jsoup.parser;

import java.util.ArrayList;

/* JADX INFO: compiled from: ParseErrorList.java */
/* JADX INFO: loaded from: classes7.dex */
public class p extends ArrayList<o> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f117116c = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f117117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f117118b;

    p(int i10, int i11) {
        super(i10);
        this.f117117a = i10;
        this.f117118b = i11;
    }

    public static p e() {
        return new p(0, 0);
    }

    public static p f(int i10) {
        return new p(16, i10);
    }

    boolean b() {
        return size() < this.f117118b;
    }

    int c() {
        return this.f117118b;
    }

    @Override // java.util.ArrayList
    public Object clone() {
        return super.clone();
    }

    p(p pVar) {
        this(pVar.f117117a, pVar.f117118b);
    }
}