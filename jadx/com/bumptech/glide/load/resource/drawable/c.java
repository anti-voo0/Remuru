package com.bumptech.glide.load.resource.drawable;

import android.graphics.drawable.Drawable;
import androidx.annotation.o0;
import com.bumptech.glide.l;
import com.bumptech.glide.request.transition.c;
import com.bumptech.glide.request.transition.g;

/* JADX INFO: compiled from: DrawableTransitionOptions.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends l<c, Drawable> {
    @o0
    public static c l(@o0 g<Drawable> gVar) {
        c cVar = new c();
        cVar.f(gVar);
        return cVar;
    }

    @o0
    public static c m() {
        c cVar = new c();
        cVar.h();
        return cVar;
    }

    @o0
    public static c n(int i10) {
        c cVar = new c();
        cVar.i(i10);
        return cVar;
    }

    @o0
    public static c o(@o0 c.a aVar) {
        c cVar = new c();
        cVar.j(aVar);
        return cVar;
    }

    @o0
    public static c p(@o0 com.bumptech.glide.request.transition.c cVar) {
        c cVar2 = new c();
        cVar2.f(cVar);
        return cVar2;
    }

    @o0
    public c h() {
        f(new c.a().a());
        return this;
    }

    @o0
    public c i(int i10) {
        f(new c.a(i10).a());
        return this;
    }

    @o0
    public c j(@o0 c.a aVar) {
        f(aVar.a());
        return this;
    }

    @o0
    public c k(@o0 com.bumptech.glide.request.transition.c cVar) {
        f(cVar);
        return this;
    }
}