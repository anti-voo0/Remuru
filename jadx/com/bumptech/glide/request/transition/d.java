package com.bumptech.glide.request.transition;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import com.bumptech.glide.request.transition.f;

/* JADX INFO: compiled from: DrawableCrossFadeTransition.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements f<Drawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f76094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f76095b;

    public d(int i10, boolean z10) {
        this.f76094a = i10;
        this.f76095b = z10;
    }

    @Override // com.bumptech.glide.request.transition.f
    public /* bridge */ /* synthetic */ boolean a(Drawable drawable, f.a aVar) {
        b(drawable, aVar);
        return true;
    }

    public boolean b(Drawable drawable, f.a aVar) {
        Drawable currentDrawable = aVar.getCurrentDrawable();
        if (currentDrawable == null) {
            currentDrawable = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{currentDrawable, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f76095b);
        transitionDrawable.startTransition(this.f76094a);
        aVar.setDrawable(transitionDrawable);
        return true;
    }
}