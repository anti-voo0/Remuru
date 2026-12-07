package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.StateSet;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.util.ArrayList;

/* JADX INFO: compiled from: StateListAnimator.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<b> f79692a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private b f79693b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    ValueAnimator f79694c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Animator.AnimatorListener f79695d = new a();

    /* JADX INFO: compiled from: StateListAnimator.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            x xVar = x.this;
            if (xVar.f79694c == animator) {
                xVar.f79694c = null;
            }
        }
    }

    /* JADX INFO: compiled from: StateListAnimator.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int[] f79697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ValueAnimator f79698b;

        b(int[] iArr, ValueAnimator valueAnimator) {
            this.f79697a = iArr;
            this.f79698b = valueAnimator;
        }
    }

    private void b() {
        ValueAnimator valueAnimator = this.f79694c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f79694c = null;
        }
    }

    private void e(@o0 b bVar) {
        ValueAnimator valueAnimator = bVar.f79698b;
        this.f79694c = valueAnimator;
        valueAnimator.start();
    }

    public void a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f79695d);
        this.f79692a.add(bVar);
    }

    public void c() {
        ValueAnimator valueAnimator = this.f79694c;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f79694c = null;
        }
    }

    public void d(int[] iArr) {
        b bVar;
        int size = this.f79692a.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                bVar = null;
                break;
            }
            bVar = this.f79692a.get(i10);
            if (StateSet.stateSetMatches(bVar.f79697a, iArr)) {
                break;
            } else {
                i10++;
            }
        }
        b bVar2 = this.f79693b;
        if (bVar == bVar2) {
            return;
        }
        if (bVar2 != null) {
            b();
        }
        this.f79693b = bVar;
        if (bVar != null) {
            ValueAnimator valueAnimator = bVar.f79698b;
            this.f79694c = valueAnimator;
            valueAnimator.start();
        }
    }
}