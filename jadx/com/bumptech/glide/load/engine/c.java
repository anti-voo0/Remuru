package com.bumptech.glide.load.engine;

import androidx.annotation.o0;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.f;
import com.bumptech.glide.load.model.n;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: DataCacheGenerator.java */
/* JADX INFO: loaded from: classes3.dex */
class c implements f, d.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<com.bumptech.glide.load.f> f75172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<?> f75173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.a f75174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f75175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.bumptech.glide.load.f f75176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<com.bumptech.glide.load.model.n<File, ?>> f75177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f75178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile n.a<?> f75179h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private File f75180i;

    c(g<?> gVar, f.a aVar) {
        this(gVar.c(), gVar, aVar);
    }

    private boolean b() {
        return this.f75178g < this.f75177f.size();
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean a() {
        while (true) {
            boolean z10 = false;
            if (this.f75177f != null && b()) {
                this.f75179h = null;
                while (!z10 && b()) {
                    List<com.bumptech.glide.load.model.n<File, ?>> list = this.f75177f;
                    int i10 = this.f75178g;
                    this.f75178g = i10 + 1;
                    this.f75179h = list.get(i10).a(this.f75180i, this.f75173b.s(), this.f75173b.f(), this.f75173b.k());
                    if (this.f75179h != null && this.f75173b.t(this.f75179h.f75561c.a())) {
                        this.f75179h.f75561c.d(this.f75173b.l(), this);
                        z10 = true;
                    }
                }
                return z10;
            }
            int i11 = this.f75175d + 1;
            this.f75175d = i11;
            if (i11 >= this.f75172a.size()) {
                return false;
            }
            com.bumptech.glide.load.f fVar = this.f75172a.get(this.f75175d);
            File fileB = this.f75173b.d().b(new d(fVar, this.f75173b.o()));
            this.f75180i = fileB;
            if (fileB != null) {
                this.f75176e = fVar;
                this.f75177f = this.f75173b.j(fileB);
                this.f75178g = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        n.a<?> aVar = this.f75179h;
        if (aVar != null) {
            aVar.f75561c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void e(Object obj) {
        this.f75174c.d(this.f75176e, obj, this.f75179h.f75561c, com.bumptech.glide.load.a.DATA_DISK_CACHE, this.f75176e);
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void f(@o0 Exception exc) {
        this.f75174c.b(this.f75176e, exc, this.f75179h.f75561c, com.bumptech.glide.load.a.DATA_DISK_CACHE);
    }

    c(List<com.bumptech.glide.load.f> list, g<?> gVar, f.a aVar) {
        this.f75175d = -1;
        this.f75172a = list;
        this.f75173b = gVar;
        this.f75174c = aVar;
    }
}