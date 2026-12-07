package com.bumptech.glide.util;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.bumptech.glide.e;

/* JADX INFO: compiled from: FixedPreloadSizeProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public class f<T> implements e.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f76134a;

    public f(int i10, int i11) {
        this.f76134a = new int[]{i10, i11};
    }

    @Override // com.bumptech.glide.e.b
    @q0
    public int[] a(@o0 T t10, int i10, int i11) {
        return this.f76134a;
    }
}