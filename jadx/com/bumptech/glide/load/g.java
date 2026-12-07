package com.bumptech.glide.load;

import android.content.Context;
import androidx.annotation.o0;
import com.bumptech.glide.load.engine.u;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: MultiTransformation.java */
/* JADX INFO: loaded from: classes3.dex */
public class g<T> implements m<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Collection<? extends m<T>> f75492c;

    @SafeVarargs
    public g(@o0 m<T>... mVarArr) {
        if (mVarArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.f75492c = Arrays.asList(mVarArr);
    }

    @Override // com.bumptech.glide.load.f
    public boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f75492c.equals(((g) obj).f75492c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.f
    public int hashCode() {
        return this.f75492c.hashCode();
    }

    @Override // com.bumptech.glide.load.m
    @o0
    public u<T> transform(@o0 Context context, @o0 u<T> uVar, int i10, int i11) {
        Iterator<? extends m<T>> it = this.f75492c.iterator();
        u<T> uVar2 = uVar;
        while (it.hasNext()) {
            u<T> uVarTransform = it.next().transform(context, uVar2, i10, i11);
            if (uVar2 != null && !uVar2.equals(uVar) && !uVar2.equals(uVarTransform)) {
                uVar2.a();
            }
            uVar2 = uVarTransform;
        }
        return uVar2;
    }

    @Override // com.bumptech.glide.load.f
    public void updateDiskCacheKey(@o0 MessageDigest messageDigest) {
        Iterator<? extends m<T>> it = this.f75492c.iterator();
        while (it.hasNext()) {
            it.next().updateDiskCacheKey(messageDigest);
        }
    }

    public g(@o0 Collection<? extends m<T>> collection) {
        if (!collection.isEmpty()) {
            this.f75492c = collection;
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }
}