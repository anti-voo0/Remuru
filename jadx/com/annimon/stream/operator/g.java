package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: DoubleGenerate.java */
/* JADX INFO: loaded from: classes3.dex */
public class g extends g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.annimon.stream.function.m f73305a;

    public g(com.annimon.stream.function.m mVar) {
        this.f73305a = mVar;
    }

    @Override // com.annimon.stream.iterator.g.a
    public double b() {
        return this.f73305a.a();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return true;
    }
}