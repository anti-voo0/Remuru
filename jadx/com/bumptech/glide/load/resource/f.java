package com.bumptech.glide.load.resource;

import android.content.Context;
import androidx.annotation.o0;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.m;
import java.security.MessageDigest;

/* JADX INFO: compiled from: UnitTransformation.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f<T> implements m<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final m<?> f75810c = new f();

    private f() {
    }

    @o0
    public static <T> f<T> a() {
        return (f) f75810c;
    }

    @Override // com.bumptech.glide.load.m
    @o0
    public u<T> transform(@o0 Context context, @o0 u<T> uVar, int i10, int i11) {
        return uVar;
    }

    @Override // com.bumptech.glide.load.f
    public void updateDiskCacheKey(@o0 MessageDigest messageDigest) {
    }
}