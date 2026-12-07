package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.o0;
import com.bumptech.glide.request.transition.c;

/* JADX INFO: compiled from: BitmapTransitionOptions.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends com.bumptech.glide.l<i, Bitmap> {
    @o0
    public static i m(@o0 com.bumptech.glide.request.transition.g<Bitmap> gVar) {
        i iVar = new i();
        iVar.f(gVar);
        return iVar;
    }

    @o0
    public static i n() {
        i iVar = new i();
        iVar.h();
        return iVar;
    }

    @o0
    public static i o(int i10) {
        i iVar = new i();
        iVar.i(i10);
        return iVar;
    }

    @o0
    public static i p(@o0 c.a aVar) {
        i iVar = new i();
        iVar.j(aVar);
        return iVar;
    }

    @o0
    public static i q(@o0 com.bumptech.glide.request.transition.c cVar) {
        i iVar = new i();
        iVar.l(cVar);
        return iVar;
    }

    @o0
    public static i r(@o0 com.bumptech.glide.request.transition.g<Drawable> gVar) {
        i iVar = new i();
        iVar.l(gVar);
        return iVar;
    }

    @o0
    public i h() {
        l(new c.a().a());
        return this;
    }

    @o0
    public i i(int i10) {
        l(new c.a(i10).a());
        return this;
    }

    @o0
    public i j(@o0 c.a aVar) {
        l(aVar.a());
        return this;
    }

    @o0
    public i k(@o0 com.bumptech.glide.request.transition.c cVar) {
        l(cVar);
        return this;
    }

    @o0
    public i l(@o0 com.bumptech.glide.request.transition.g<Drawable> gVar) {
        f(new com.bumptech.glide.request.transition.b(gVar));
        return this;
    }
}