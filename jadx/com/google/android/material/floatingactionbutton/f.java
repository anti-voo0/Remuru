package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.material.animation.j;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.util.List;

/* JADX INFO: compiled from: MotionStrategy.java */
/* JADX INFO: loaded from: classes4.dex */
interface f {
    void a();

    j b();

    @q0
    j c();

    boolean d();

    void e(@o0 Animator.AnimatorListener animatorListener);

    @androidx.annotation.b
    int f();

    AnimatorSet g();

    void h(@q0 ExtendedFloatingActionButton.l lVar);

    List<Animator.AnimatorListener> i();

    void j();

    void k();

    void l(@o0 Animator.AnimatorListener animatorListener);

    void m(@q0 j jVar);

    void onAnimationStart(Animator animator);
}