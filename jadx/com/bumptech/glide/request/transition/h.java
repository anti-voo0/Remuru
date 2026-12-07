package com.bumptech.glide.request.transition;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.bumptech.glide.request.transition.k;

/* JADX INFO: compiled from: ViewAnimationFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class h<R> implements g<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k.a f76098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f<R> f76099b;

    /* JADX INFO: compiled from: ViewAnimationFactory.java */
    private static class a implements k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Animation f76100a;

        a(Animation animation) {
            this.f76100a = animation;
        }

        @Override // com.bumptech.glide.request.transition.k.a
        public Animation a(Context context) {
            return this.f76100a;
        }
    }

    /* JADX INFO: compiled from: ViewAnimationFactory.java */
    private static class b implements k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f76101a;

        b(int i10) {
            this.f76101a = i10;
        }

        @Override // com.bumptech.glide.request.transition.k.a
        public Animation a(Context context) {
            return AnimationUtils.loadAnimation(context, this.f76101a);
        }
    }

    public h(Animation animation) {
        this(new a(animation));
    }

    @Override // com.bumptech.glide.request.transition.g
    public f<R> a(com.bumptech.glide.load.a aVar, boolean z10) {
        if (aVar == com.bumptech.glide.load.a.MEMORY_CACHE || !z10) {
            return e.f76096a;
        }
        if (this.f76099b == null) {
            this.f76099b = new k(this.f76098a);
        }
        return this.f76099b;
    }

    public h(int i10) {
        this(new b(i10));
    }

    h(k.a aVar) {
        this.f76098a = aVar;
    }
}