package com.bumptech.glide.load.model.stream;

import androidx.annotation.o0;
import com.bumptech.glide.load.model.n;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.load.model.r;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: compiled from: UrlLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class i implements n<URL, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n<com.bumptech.glide.load.model.g, InputStream> f75619a;

    /* JADX INFO: compiled from: UrlLoader.java */
    public static class a implements o<URL, InputStream> {
        @Override // com.bumptech.glide.load.model.o
        public void b() {
        }

        @Override // com.bumptech.glide.load.model.o
        @o0
        public n<URL, InputStream> c(r rVar) {
            return new i(rVar.d(com.bumptech.glide.load.model.g.class, InputStream.class));
        }
    }

    public i(n<com.bumptech.glide.load.model.g, InputStream> nVar) {
        this.f75619a = nVar;
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ boolean b(@o0 URL url) {
        return true;
    }

    @Override // com.bumptech.glide.load.model.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> a(@o0 URL url, int i10, int i11, @o0 com.bumptech.glide.load.i iVar) {
        return this.f75619a.a(new com.bumptech.glide.load.model.g(url), i10, i11, iVar);
    }

    public boolean d(@o0 URL url) {
        return true;
    }
}