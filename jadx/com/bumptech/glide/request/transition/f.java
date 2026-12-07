package com.bumptech.glide.request.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.q0;

/* JADX INFO: compiled from: Transition.java */
/* JADX INFO: loaded from: classes3.dex */
public interface f<R> {

    /* JADX INFO: compiled from: Transition.java */
    public interface a {
        @q0
        Drawable getCurrentDrawable();

        View getView();

        void setDrawable(Drawable drawable);
    }

    boolean a(R r10, a aVar);
}