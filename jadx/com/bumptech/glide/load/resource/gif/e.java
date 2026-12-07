package com.bumptech.glide.load.resource.gif;

import androidx.annotation.o0;
import com.bumptech.glide.load.engine.q;

/* JADX INFO: compiled from: GifDrawableResource.java */
/* JADX INFO: loaded from: classes3.dex */
public class e extends com.bumptech.glide.load.resource.drawable.b<c> implements q {
    public e(c cVar) {
        super(cVar);
    }

    @Override // com.bumptech.glide.load.engine.u
    public void a() {
        ((c) this.f75800a).stop();
        ((c) this.f75800a).p();
    }

    @Override // com.bumptech.glide.load.resource.drawable.b, com.bumptech.glide.load.engine.q
    public void b() {
        ((c) this.f75800a).h().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.u
    @o0
    public Class<c> c() {
        return c.class;
    }

    @Override // com.bumptech.glide.load.engine.u
    public int m() {
        return ((c) this.f75800a).m();
    }
}