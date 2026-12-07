package x7;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.WindowManager;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: DefaultAnimator.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JA\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f0\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Lx7/c;", "Lcom/lzf/easyfloat/interfaces/c;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/view/WindowManager$LayoutParams;", "params", "Landroid/view/WindowManager;", "windowManager", "Ly7/b;", "sidePattern", "", "isExit", "Landroid/animation/Animator;", "d", "(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;Ly7/b;Z)Landroid/animation/Animator;", "Lkotlin/Triple;", "", "g", "(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;Ly7/b;)Lkotlin/Triple;", "f", "(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;)I", "b", "(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;Ly7/b;)Landroid/animation/Animator;", "a", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class c implements com.lzf.easyfloat.interfaces.c {

    /* JADX INFO: compiled from: DefaultAnimator.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f119676a;

        static {
            int[] iArr = new int[y7.b.values().length];
            iArr[y7.b.LEFT.ordinal()] = 1;
            iArr[y7.b.RESULT_LEFT.ordinal()] = 2;
            iArr[y7.b.RIGHT.ordinal()] = 3;
            iArr[y7.b.RESULT_RIGHT.ordinal()] = 4;
            iArr[y7.b.TOP.ordinal()] = 5;
            iArr[y7.b.RESULT_TOP.ordinal()] = 6;
            iArr[y7.b.BOTTOM.ordinal()] = 7;
            iArr[y7.b.RESULT_BOTTOM.ordinal()] = 8;
            iArr[y7.b.DEFAULT.ordinal()] = 9;
            iArr[y7.b.AUTO_HORIZONTAL.ordinal()] = 10;
            iArr[y7.b.RESULT_HORIZONTAL.ordinal()] = 11;
            iArr[y7.b.AUTO_VERTICAL.ordinal()] = 12;
            iArr[y7.b.RESULT_VERTICAL.ordinal()] = 13;
            f119676a = iArr;
        }
    }

    private final Animator d(final View view, final WindowManager.LayoutParams layoutParams, final WindowManager windowManager, y7.b bVar, boolean z10) {
        final Triple<Integer, Integer, Boolean> tripleG = g(view, layoutParams, windowManager, bVar);
        final ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt((z10 ? tripleG.g() : tripleG.f()).intValue(), (z10 ? tripleG.f() : tripleG.g()).intValue());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: x7.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                c.e(tripleG, layoutParams, windowManager, view, valueAnimatorOfInt, valueAnimator);
            }
        });
        return valueAnimatorOfInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(Triple triple, WindowManager.LayoutParams params, WindowManager windowManager, View view, ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        Intrinsics.p(triple, "$triple");
        Intrinsics.p(params, "$params");
        Intrinsics.p(windowManager, "$windowManager");
        Intrinsics.p(view, "$view");
        try {
            Object animatedValue = valueAnimator2.getAnimatedValue();
            if (animatedValue == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
            int iIntValue = ((Integer) animatedValue).intValue();
            if (((Boolean) triple.h()).booleanValue()) {
                params.x = iIntValue;
            } else {
                params.y = iIntValue;
            }
            windowManager.updateViewLayout(view, params);
        } catch (Exception unused) {
            valueAnimator.cancel();
        }
    }

    private final int f(View view, WindowManager.LayoutParams layoutParams) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        if (iArr[1] == layoutParams.y) {
            return com.lzf.easyfloat.utils.b.f92955a.q(view);
        }
        return 0;
    }

    private final Triple<Integer, Integer, Boolean> g(View view, WindowManager.LayoutParams layoutParams, WindowManager windowManager, y7.b bVar) {
        int i10;
        int right;
        int i11;
        int i12;
        int i13;
        int iF;
        int bottom;
        Rect rect = new Rect();
        windowManager.getDefaultDisplay().getRectSize(rect);
        int i14 = layoutParams.x;
        int right2 = rect.right - (view.getRight() + i14);
        int i15 = layoutParams.y;
        int bottom2 = rect.bottom - (view.getBottom() + i15);
        int iMin = Math.min(i14, right2);
        int iMin2 = Math.min(i15, bottom2);
        boolean z10 = false;
        switch (a.f119676a[bVar.ordinal()]) {
            case 1:
            case 2:
                i10 = layoutParams.x;
                right = view.getRight();
                i11 = -right;
                z10 = true;
                break;
            case 3:
            case 4:
                i10 = layoutParams.x;
                i11 = rect.right;
                z10 = true;
                break;
            case 5:
            case 6:
                i10 = layoutParams.y;
                i11 = -view.getBottom();
                break;
            case 7:
            case 8:
                i12 = layoutParams.y;
                i13 = rect.bottom;
                iF = f(view, layoutParams);
                i11 = iF + i13;
                i10 = i12;
                break;
            case 9:
            case 10:
            case 11:
                i10 = layoutParams.x;
                if (i14 >= right2) {
                    i11 = rect.right;
                    z10 = true;
                } else {
                    right = view.getRight();
                    i11 = -right;
                    z10 = true;
                }
                break;
            case 12:
            case 13:
                i12 = layoutParams.y;
                if (i15 >= bottom2) {
                    i13 = rect.bottom;
                    iF = f(view, layoutParams);
                    i11 = iF + i13;
                    i10 = i12;
                } else {
                    bottom = view.getBottom();
                    i11 = -bottom;
                    i10 = i12;
                }
                break;
            default:
                if (iMin > iMin2) {
                    i12 = layoutParams.y;
                    if (i15 >= bottom2) {
                        i13 = rect.bottom;
                        iF = f(view, layoutParams);
                        i11 = iF + i13;
                        i10 = i12;
                    } else {
                        bottom = view.getBottom();
                        i11 = -bottom;
                        i10 = i12;
                    }
                } else {
                    i10 = layoutParams.x;
                    if (i14 >= right2) {
                        i11 = rect.right;
                        z10 = true;
                    } else {
                        right = view.getRight();
                        i11 = -right;
                        z10 = true;
                    }
                }
                break;
        }
        return new Triple<>(Integer.valueOf(i11), Integer.valueOf(i10), Boolean.valueOf(z10));
    }

    @Override // com.lzf.easyfloat.interfaces.c
    @m
    public Animator a(@l View view, @l WindowManager.LayoutParams params, @l WindowManager windowManager, @l y7.b sidePattern) {
        Intrinsics.p(view, "view");
        Intrinsics.p(params, "params");
        Intrinsics.p(windowManager, "windowManager");
        Intrinsics.p(sidePattern, "sidePattern");
        return d(view, params, windowManager, sidePattern, true);
    }

    @Override // com.lzf.easyfloat.interfaces.c
    @m
    public Animator b(@l View view, @l WindowManager.LayoutParams params, @l WindowManager windowManager, @l y7.b sidePattern) {
        Intrinsics.p(view, "view");
        Intrinsics.p(params, "params");
        Intrinsics.p(windowManager, "windowManager");
        Intrinsics.p(sidePattern, "sidePattern");
        return d(view, params, windowManager, sidePattern, false);
    }
}