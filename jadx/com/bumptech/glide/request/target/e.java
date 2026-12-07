package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: CustomTarget.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e<T> implements p<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f76038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f76039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private com.bumptech.glide.request.d f76040c;

    public e() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // com.bumptech.glide.request.target.p
    @q0
    public final com.bumptech.glide.request.d getRequest() {
        return this.f76040c;
    }

    @Override // com.bumptech.glide.request.target.p
    public final void getSize(@o0 o oVar) {
        oVar.e(this.f76038a, this.f76039b);
    }

    @Override // com.bumptech.glide.manager.i
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.request.target.p
    public void onLoadFailed(@q0 Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.p
    public void onLoadStarted(@q0 Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.i
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.i
    public void onStop() {
    }

    @Override // com.bumptech.glide.request.target.p
    public final void removeCallback(@o0 o oVar) {
    }

    @Override // com.bumptech.glide.request.target.p
    public final void setRequest(@q0 com.bumptech.glide.request.d dVar) {
        this.f76040c = dVar;
    }

    public e(int i10, int i11) {
        if (!com.bumptech.glide.util.m.v(i10, i11)) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: ", i10, " and height: ", i11));
        }
        this.f76038a = i10;
        this.f76039b = i11;
    }
}