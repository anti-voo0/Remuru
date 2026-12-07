package com.bumptech.glide.load.engine;

import androidx.annotation.o0;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.f;
import com.bumptech.glide.load.model.n;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: ResourceCacheGenerator.java */
/* JADX INFO: loaded from: classes3.dex */
class v implements f, d.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f.a f75458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<?> f75459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f75460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f75461d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.bumptech.glide.load.f f75462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<com.bumptech.glide.load.model.n<File, ?>> f75463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f75464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile n.a<?> f75465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private File f75466i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private w f75467j;

    v(g<?> gVar, f.a aVar) {
        this.f75459b = gVar;
        this.f75458a = aVar;
    }

    private boolean b() {
        return this.f75464g < this.f75463f.size();
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean a() {
        List listC = this.f75459b.c();
        boolean z10 = false;
        if (!listC.isEmpty()) {
            List listM = this.f75459b.m();
            if (!listM.isEmpty()) {
                while (true) {
                    if (this.f75463f != null && b()) {
                        this.f75465h = null;
                        while (!z10 && b()) {
                            List<com.bumptech.glide.load.model.n<File, ?>> list = this.f75463f;
                            int i10 = this.f75464g;
                            this.f75464g = i10 + 1;
                            this.f75465h = list.get(i10).a(this.f75466i, this.f75459b.s(), this.f75459b.f(), this.f75459b.k());
                            if (this.f75465h != null && this.f75459b.t(this.f75465h.f75561c.a())) {
                                this.f75465h.f75561c.d(this.f75459b.l(), this);
                                z10 = true;
                            }
                        }
                        return z10;
                    }
                    int i11 = this.f75461d + 1;
                    this.f75461d = i11;
                    if (i11 >= listM.size()) {
                        int i12 = this.f75460c + 1;
                        this.f75460c = i12;
                        if (i12 >= listC.size()) {
                            break;
                        }
                        this.f75461d = 0;
                    }
                    com.bumptech.glide.load.f fVar = (com.bumptech.glide.load.f) listC.get(this.f75460c);
                    Class cls = (Class) listM.get(this.f75461d);
                    this.f75467j = new w(this.f75459b.b(), fVar, this.f75459b.o(), this.f75459b.s(), this.f75459b.f(), this.f75459b.r(cls), cls, this.f75459b.k());
                    File fileB = this.f75459b.d().b(this.f75467j);
                    this.f75466i = fileB;
                    if (fileB != null) {
                        this.f75462e = fVar;
                        this.f75463f = this.f75459b.j(fileB);
                        this.f75464g = 0;
                    }
                }
            } else if (!File.class.equals(this.f75459b.q())) {
                throw new IllegalStateException("Failed to find any load path from " + this.f75459b.i() + " to " + this.f75459b.q());
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        n.a<?> aVar = this.f75465h;
        if (aVar != null) {
            aVar.f75561c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void e(Object obj) {
        this.f75458a.d(this.f75462e, obj, this.f75465h.f75561c, com.bumptech.glide.load.a.RESOURCE_DISK_CACHE, this.f75467j);
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void f(@o0 Exception exc) {
        this.f75458a.b(this.f75467j, exc, this.f75465h.f75561c, com.bumptech.glide.load.a.RESOURCE_DISK_CACHE);
    }
}