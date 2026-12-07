package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.annotation.o0;
import androidx.core.view.o3;
import androidx.core.view.r2;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: InsetsAnimationCallback.java */
/* JADX INFO: loaded from: classes4.dex */
class f extends r2.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final View f78281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f78282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f78283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f78284h;

    public f(View view) {
        super(0);
        this.f78284h = new int[2];
        this.f78281e = view;
    }

    @Override // androidx.core.view.r2.b
    public void b(@o0 r2 r2Var) {
        this.f78281e.setTranslationY(0.0f);
    }

    @Override // androidx.core.view.r2.b
    public void c(@o0 r2 r2Var) {
        this.f78281e.getLocationOnScreen(this.f78284h);
        this.f78282f = this.f78284h[1];
    }

    @Override // androidx.core.view.r2.b
    @o0
    public o3 d(@o0 o3 o3Var, @o0 List<r2> list) {
        Iterator<r2> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if ((it.next().f() & 8) != 0) {
                this.f78281e.setTranslationY(com.google.android.material.animation.c.c(this.f78283g, 0, r0.d()));
                break;
            }
        }
        return o3Var;
    }

    @Override // androidx.core.view.r2.b
    @o0
    public r2.a e(@o0 r2 r2Var, @o0 r2.a aVar) {
        this.f78281e.getLocationOnScreen(this.f78284h);
        int i10 = this.f78282f - this.f78284h[1];
        this.f78283g = i10;
        this.f78281e.setTranslationY(i10);
        return aVar;
    }
}