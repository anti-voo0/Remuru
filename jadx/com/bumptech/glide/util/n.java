package com.bumptech.glide.util;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.bumptech.glide.e;
import com.bumptech.glide.request.target.o;
import java.util.Arrays;

/* JADX INFO: compiled from: ViewPreloadSizeProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public class n<T> implements e.b<T>, o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f76151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f76152b;

    /* JADX INFO: compiled from: ViewPreloadSizeProvider.java */
    static final class a extends com.bumptech.glide.request.target.f<View, Object> {
        a(@o0 View view) {
            super(view);
        }

        @Override // com.bumptech.glide.request.target.f
        protected void f(@q0 Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.p
        public void onLoadFailed(@q0 Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.p
        public void onResourceReady(@o0 Object obj, @q0 com.bumptech.glide.request.transition.f<? super Object> fVar) {
        }
    }

    public n() {
    }

    @Override // com.bumptech.glide.e.b
    @q0
    public int[] a(@o0 T t10, int i10, int i11) {
        int[] iArr = this.f76151a;
        if (iArr == null) {
            return null;
        }
        return Arrays.copyOf(iArr, iArr.length);
    }

    public void b(@o0 View view) {
        if (this.f76151a == null && this.f76152b == null) {
            a aVar = new a(view);
            this.f76152b = aVar;
            aVar.getSize(this);
        }
    }

    @Override // com.bumptech.glide.request.target.o
    public void e(int i10, int i11) {
        this.f76151a = new int[]{i10, i11};
        this.f76152b = null;
    }

    public n(@o0 View view) {
        a aVar = new a(view);
        this.f76152b = aVar;
        aVar.getSize(this);
    }
}