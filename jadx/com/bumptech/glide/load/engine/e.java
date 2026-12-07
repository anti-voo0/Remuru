package com.bumptech.glide.load.engine;

import androidx.annotation.o0;
import com.bumptech.glide.load.engine.cache.a;
import java.io.File;

/* JADX INFO: compiled from: DataCacheWriter.java */
/* JADX INFO: loaded from: classes3.dex */
class e<DataType> implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.d<DataType> f75239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataType f75240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.i f75241c;

    e(com.bumptech.glide.load.d<DataType> dVar, DataType datatype, com.bumptech.glide.load.i iVar) {
        this.f75239a = dVar;
        this.f75240b = datatype;
        this.f75241c = iVar;
    }

    @Override // com.bumptech.glide.load.engine.cache.a.b
    public boolean a(@o0 File file) {
        return this.f75239a.a(this.f75240b, file, this.f75241c);
    }
}