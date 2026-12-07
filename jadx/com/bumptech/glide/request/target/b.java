package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import androidx.annotation.q0;

/* JADX INFO: compiled from: BaseTarget.java */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public abstract class b<Z> implements p<Z> {
    private com.bumptech.glide.request.d request;

    @Override // com.bumptech.glide.request.target.p
    @q0
    public com.bumptech.glide.request.d getRequest() {
        return this.request;
    }

    @Override // com.bumptech.glide.manager.i
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.request.target.p
    public void onLoadCleared(@q0 Drawable drawable) {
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
    public void setRequest(@q0 com.bumptech.glide.request.d dVar) {
        this.request = dVar;
    }
}