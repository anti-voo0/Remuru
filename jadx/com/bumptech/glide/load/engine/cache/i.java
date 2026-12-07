package com.bumptech.glide.load.engine.cache;

import android.annotation.SuppressLint;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.bumptech.glide.load.engine.cache.j;
import com.bumptech.glide.load.engine.u;

/* JADX INFO: compiled from: LruResourceCache.java */
/* JADX INFO: loaded from: classes3.dex */
public class i extends com.bumptech.glide.util.h<com.bumptech.glide.load.f, u<?>> implements j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j.a f75209e;

    public i(long j10) {
        super(j10);
    }

    @Override // com.bumptech.glide.load.engine.cache.j
    @SuppressLint({"InlinedApi"})
    public void b(int i10) {
        if (i10 >= 40) {
            c();
        } else if (i10 >= 20 || i10 == 15) {
            q(a() / 2);
        }
    }

    @Override // com.bumptech.glide.load.engine.cache.j
    @q0
    public /* bridge */ /* synthetic */ u f(@o0 com.bumptech.glide.load.f fVar, @q0 u uVar) {
        return (u) super.o(fVar, uVar);
    }

    @Override // com.bumptech.glide.load.engine.cache.j
    @q0
    public /* bridge */ /* synthetic */ u g(@o0 com.bumptech.glide.load.f fVar) {
        return (u) super.p(fVar);
    }

    @Override // com.bumptech.glide.load.engine.cache.j
    public void h(@o0 j.a aVar) {
        this.f75209e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.util.h
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public int m(@q0 u<?> uVar) {
        if (uVar == null) {
            return 1;
        }
        return uVar.m();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.util.h
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void n(@o0 com.bumptech.glide.load.f fVar, @q0 u<?> uVar) {
        j.a aVar = this.f75209e;
        if (aVar == null || uVar == null) {
            return;
        }
        aVar.d(uVar);
    }
}