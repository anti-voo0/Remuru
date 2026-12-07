package com.bumptech.glide.load.model.stream;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.bumptech.glide.load.data.j;
import com.bumptech.glide.load.model.m;
import com.bumptech.glide.load.model.n;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.load.model.r;
import java.io.InputStream;

/* JADX INFO: compiled from: HttpGlideUrlLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements n<com.bumptech.glide.load.model.g, InputStream> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.bumptech.glide.load.h<Integer> f75593b = com.bumptech.glide.load.h.g("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final m<com.bumptech.glide.load.model.g, com.bumptech.glide.load.model.g> f75594a;

    /* JADX INFO: compiled from: HttpGlideUrlLoader.java */
    public static class a implements o<com.bumptech.glide.load.model.g, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m<com.bumptech.glide.load.model.g, com.bumptech.glide.load.model.g> f75595a = new m<>(500);

        @Override // com.bumptech.glide.load.model.o
        public void b() {
        }

        @Override // com.bumptech.glide.load.model.o
        @o0
        public n<com.bumptech.glide.load.model.g, InputStream> c(r rVar) {
            return new b(this.f75595a);
        }
    }

    public b() {
        this(null);
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ boolean b(@o0 com.bumptech.glide.load.model.g gVar) {
        return true;
    }

    @Override // com.bumptech.glide.load.model.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> a(@o0 com.bumptech.glide.load.model.g gVar, int i10, int i11, @o0 com.bumptech.glide.load.i iVar) {
        m<com.bumptech.glide.load.model.g, com.bumptech.glide.load.model.g> mVar = this.f75594a;
        if (mVar != null) {
            com.bumptech.glide.load.model.g gVarB = mVar.b(gVar, 0, 0);
            if (gVarB == null) {
                this.f75594a.c(gVar, 0, 0, gVar);
            } else {
                gVar = gVarB;
            }
        }
        return new n.a<>(gVar, new j(gVar, ((Integer) iVar.a(f75593b)).intValue()));
    }

    public boolean d(@o0 com.bumptech.glide.load.model.g gVar) {
        return true;
    }

    public b(@q0 m<com.bumptech.glide.load.model.g, com.bumptech.glide.load.model.g> mVar) {
        this.f75594a = mVar;
    }
}