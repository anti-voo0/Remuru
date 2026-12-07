package com.bumptech.glide.load.model;

import androidx.annotation.o0;
import androidx.annotation.q0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ModelLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public interface n<Model, Data> {

    /* JADX INFO: compiled from: ModelLoader.java */
    public static class a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.bumptech.glide.load.f f75559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<com.bumptech.glide.load.f> f75560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.bumptech.glide.load.data.d<Data> f75561c;

        public a(@o0 com.bumptech.glide.load.f fVar, @o0 com.bumptech.glide.load.data.d<Data> dVar) {
            this(fVar, Collections.EMPTY_LIST, dVar);
        }

        public a(@o0 com.bumptech.glide.load.f fVar, @o0 List<com.bumptech.glide.load.f> list, @o0 com.bumptech.glide.load.data.d<Data> dVar) {
            com.bumptech.glide.util.k.e(fVar, "Argument must not be null");
            this.f75559a = fVar;
            com.bumptech.glide.util.k.e(list, "Argument must not be null");
            this.f75560b = list;
            com.bumptech.glide.util.k.e(dVar, "Argument must not be null");
            this.f75561c = dVar;
        }
    }

    @q0
    a<Data> a(@o0 Model model, int i10, int i11, @o0 com.bumptech.glide.load.i iVar);

    boolean b(@o0 Model model);
}