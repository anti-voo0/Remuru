package com.google.android.material.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import androidx.annotation.c1;
import androidx.annotation.o0;
import java.util.List;

/* JADX INFO: compiled from: AnimatorSetCompat.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class d {
    public static void a(@o0 AnimatorSet animatorSet, @o0 List<Animator> list) {
        int size = list.size();
        long jMax = 0;
        for (int i10 = 0; i10 < size; i10++) {
            Animator animator = list.get(i10);
            jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        list.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(list);
    }
}