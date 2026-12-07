package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import androidx.annotation.q0;

/* JADX INFO: compiled from: AnimatorTracker.java */
/* JADX INFO: loaded from: classes4.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private Animator f79332a;

    a() {
    }

    public void a() {
        Animator animator = this.f79332a;
        if (animator != null) {
            animator.cancel();
        }
    }

    public void b() {
        this.f79332a = null;
    }

    public void c(Animator animator) {
        a();
        this.f79332a = animator;
    }
}