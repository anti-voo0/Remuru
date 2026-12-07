package com.google.android.material.progressindicator;

import android.animation.Animator;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.vectordrawable.graphics.drawable.b;
import com.google.android.material.progressindicator.k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: IndeterminateAnimatorDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class l<T extends Animator> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected m f80203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final List<k.a> f80204b = new ArrayList();

    protected l(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            this.f80204b.add(new k.a());
        }
    }

    abstract void a();

    protected float b(int i10, int i11, int i12) {
        return o1.a.d((i10 - i11) / i12, 0.0f, 1.0f);
    }

    public abstract void c();

    public abstract void d(@o0 b.a aVar);

    protected void e(@o0 m mVar) {
        this.f80203a = mVar;
    }

    abstract void f();

    @m1
    abstract void g();

    @m1
    abstract void h(float f10);

    abstract void i();

    public abstract void j();
}