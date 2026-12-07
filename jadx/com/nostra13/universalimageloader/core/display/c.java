package com.nostra13.universalimageloader.core.display;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: compiled from: FadeInBitmapDisplayer.java */
/* JADX INFO: loaded from: classes5.dex */
public class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f93232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f93233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f93234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f93235d;

    public c(int i10) {
        this(i10, true, true, true);
    }

    public static void b(View view, int i10) {
        if (view != null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(i10);
            alphaAnimation.setInterpolator(new DecelerateInterpolator());
            view.startAnimation(alphaAnimation);
        }
    }

    @Override // com.nostra13.universalimageloader.core.display.a
    public void a(Bitmap bitmap, com.nostra13.universalimageloader.core.imageaware.a aVar, com.nostra13.universalimageloader.core.assist.f fVar) {
        aVar.b(bitmap);
        if ((this.f93233b && fVar == com.nostra13.universalimageloader.core.assist.f.NETWORK) || ((this.f93234c && fVar == com.nostra13.universalimageloader.core.assist.f.DISC_CACHE) || (this.f93235d && fVar == com.nostra13.universalimageloader.core.assist.f.MEMORY_CACHE))) {
            b(aVar.c(), this.f93232a);
        }
    }

    public c(int i10, boolean z10, boolean z11, boolean z12) {
        this.f93232a = i10;
        this.f93233b = z10;
        this.f93234c = z11;
        this.f93235d = z12;
    }
}