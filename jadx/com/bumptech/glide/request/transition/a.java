package com.bumptech.glide.request.transition;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.request.transition.f;

/* JADX INFO: compiled from: BitmapContainerTransitionFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<R> implements g<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g<Drawable> f76085a;

    /* JADX INFO: renamed from: com.bumptech.glide.request.transition.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BitmapContainerTransitionFactory.java */
    private final class C0802a implements f<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f<Drawable> f76086a;

        C0802a(f<Drawable> fVar) {
            this.f76086a = fVar;
        }

        @Override // com.bumptech.glide.request.transition.f
        public boolean a(R r10, f.a aVar) {
            return this.f76086a.a(new BitmapDrawable(aVar.getView().getResources(), a.this.b(r10)), aVar);
        }
    }

    public a(g<Drawable> gVar) {
        this.f76085a = gVar;
    }

    @Override // com.bumptech.glide.request.transition.g
    public f<R> a(com.bumptech.glide.load.a aVar, boolean z10) {
        return new C0802a(this.f76085a.a(aVar, z10));
    }

    protected abstract Bitmap b(R r10);
}