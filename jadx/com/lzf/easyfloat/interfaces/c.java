package com.lzf.easyfloat.interfaces;

import android.animation.Animator;
import android.view.View;
import android.view.WindowManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: OnFloatAnimator.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/lzf/easyfloat/interfaces/c;", "", "Landroid/view/View;", "view", "Landroid/view/WindowManager$LayoutParams;", "params", "Landroid/view/WindowManager;", "windowManager", "Ly7/b;", "sidePattern", "Landroid/animation/Animator;", "b", "(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;Ly7/b;)Landroid/animation/Animator;", "a", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface c {

    /* JADX INFO: compiled from: OnFloatAnimator.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class a {
        @m
        public static Animator a(@l c cVar, @l View view, @l WindowManager.LayoutParams params, @l WindowManager windowManager, @l y7.b sidePattern) {
            Intrinsics.p(cVar, "this");
            Intrinsics.p(view, "view");
            Intrinsics.p(params, "params");
            Intrinsics.p(windowManager, "windowManager");
            Intrinsics.p(sidePattern, "sidePattern");
            return null;
        }

        @m
        public static Animator b(@l c cVar, @l View view, @l WindowManager.LayoutParams params, @l WindowManager windowManager, @l y7.b sidePattern) {
            Intrinsics.p(cVar, "this");
            Intrinsics.p(view, "view");
            Intrinsics.p(params, "params");
            Intrinsics.p(windowManager, "windowManager");
            Intrinsics.p(sidePattern, "sidePattern");
            return null;
        }
    }

    @m
    Animator a(@l View view, @l WindowManager.LayoutParams layoutParams, @l WindowManager windowManager, @l y7.b bVar);

    @m
    Animator b(@l View view, @l WindowManager.LayoutParams layoutParams, @l WindowManager windowManager, @l y7.b bVar);
}