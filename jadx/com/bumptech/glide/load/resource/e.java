package com.bumptech.glide.load.resource;

import androidx.annotation.o0;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.util.k;

/* JADX INFO: compiled from: SimpleResource.java */
/* JADX INFO: loaded from: classes3.dex */
public class e<T> implements u<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final T f75809a;

    public e(@o0 T t10) {
        k.e(t10, "Argument must not be null");
        this.f75809a = t10;
    }

    @Override // com.bumptech.glide.load.engine.u
    public void a() {
    }

    @Override // com.bumptech.glide.load.engine.u
    @o0
    public Class<T> c() {
        return (Class<T>) this.f75809a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.u
    @o0
    public final T get() {
        return this.f75809a;
    }

    @Override // com.bumptech.glide.load.engine.u
    public final int m() {
        return 1;
    }
}