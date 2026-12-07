package com.google.android.material.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.dynamicanimation.animation.h;
import androidx.dynamicanimation.animation.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: AnimationCoordinator.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Animator> f77790a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<androidx.dynamicanimation.animation.h<?>> f77791b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<c> f77792c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f77793d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f77794e = false;

    /* JADX INFO: compiled from: AnimationCoordinator.java */
    class a implements h.q {
        a() {
        }

        @Override // androidx.dynamicanimation.animation.h.q
        public void a(androidx.dynamicanimation.animation.h hVar, boolean z10, float f10, float f11) {
            hVar.n(this);
            b.this.g();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.animation.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnimationCoordinator.java */
    class C0827b extends AnimatorListenerAdapter {
        C0827b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            b.this.g();
        }
    }

    /* JADX INFO: compiled from: AnimationCoordinator.java */
    public interface c {
        void a();

        void b();
    }

    private void f() {
        Iterator<c> it = this.f77792c.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        this.f77794e = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        int i10 = this.f77793d - 1;
        this.f77793d = i10;
        if (i10 == 0) {
            f();
        }
    }

    public void b(@o0 Animator animator) {
        this.f77790a.add(animator);
    }

    public void c(@o0 androidx.dynamicanimation.animation.h<?> hVar) {
        this.f77791b.add(hVar);
    }

    public void d(@o0 c cVar) {
        this.f77792c.add(cVar);
    }

    public void e() {
        ArrayList arrayList = new ArrayList(this.f77790a);
        this.f77790a.clear();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((Animator) obj).end();
        }
        ArrayList arrayList2 = new ArrayList(this.f77791b);
        this.f77791b.clear();
        int size2 = arrayList2.size();
        int i11 = 0;
        while (i11 < size2) {
            Object obj2 = arrayList2.get(i11);
            i11++;
            androidx.dynamicanimation.animation.h hVar = (androidx.dynamicanimation.animation.h) obj2;
            if (hVar instanceof n) {
                n nVar = (n) hVar;
                if (nVar.D()) {
                    nVar.H();
                } else {
                    nVar.d();
                }
            } else {
                hVar.d();
            }
        }
        this.f77792c.clear();
        this.f77793d = 0;
        this.f77794e = false;
    }

    public void h(@o0 c cVar) {
        this.f77792c.remove(cVar);
    }

    public void i() {
        if (this.f77794e) {
            return;
        }
        this.f77794e = true;
        Iterator<c> it = this.f77792c.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f77793d = this.f77791b.size();
        if (!this.f77790a.isEmpty()) {
            this.f77793d++;
        }
        if (this.f77793d == 0) {
            f();
            return;
        }
        a aVar = new a();
        for (androidx.dynamicanimation.animation.h<?> hVar : this.f77791b) {
            hVar.b(aVar);
            hVar.z();
        }
        if (this.f77790a.isEmpty()) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        d.a(animatorSet, new ArrayList(this.f77790a));
        animatorSet.addListener(new C0827b());
        animatorSet.start();
    }
}