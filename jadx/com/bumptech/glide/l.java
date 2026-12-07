package com.bumptech.glide;

import androidx.annotation.o0;
import com.bumptech.glide.l;
import com.bumptech.glide.request.transition.j;

/* JADX INFO: compiled from: TransitionOptions.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l<CHILD extends l<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.bumptech.glide.request.transition.g<? super TranscodeType> f75010a = com.bumptech.glide.request.transition.e.c();

    private CHILD d() {
        return this;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    @o0
    public final CHILD b() {
        f(com.bumptech.glide.request.transition.e.c());
        return this;
    }

    final com.bumptech.glide.request.transition.g<? super TranscodeType> c() {
        return this.f75010a;
    }

    @o0
    public final CHILD e(int i10) {
        this.f75010a = new com.bumptech.glide.request.transition.h(i10);
        return this;
    }

    @o0
    public final CHILD f(@o0 com.bumptech.glide.request.transition.g<? super TranscodeType> gVar) {
        com.bumptech.glide.util.k.e(gVar, "Argument must not be null");
        this.f75010a = gVar;
        return this;
    }

    @o0
    public final CHILD g(@o0 j.a aVar) {
        this.f75010a = new com.bumptech.glide.request.transition.i(aVar);
        return this;
    }
}