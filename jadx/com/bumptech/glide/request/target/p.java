package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: Target.java */
/* JADX INFO: loaded from: classes3.dex */
public interface p<R> extends com.bumptech.glide.manager.i {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final int f76076i1 = Integer.MIN_VALUE;

    @q0
    com.bumptech.glide.request.d getRequest();

    void getSize(@o0 o oVar);

    void onLoadCleared(@q0 Drawable drawable);

    void onLoadFailed(@q0 Drawable drawable);

    void onLoadStarted(@q0 Drawable drawable);

    void onResourceReady(@o0 R r10, @q0 com.bumptech.glide.request.transition.f<? super R> fVar);

    void removeCallback(@o0 o oVar);

    void setRequest(@q0 com.bumptech.glide.request.d dVar);
}