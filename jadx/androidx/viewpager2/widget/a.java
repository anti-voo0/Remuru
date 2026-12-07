package androidx.viewpager2.widget;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: AnimateLayoutChangeDetector.java */
/* JADX INFO: loaded from: classes3.dex */
final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ViewGroup.MarginLayoutParams f64093b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinearLayoutManager f64094a;

    /* JADX INFO: renamed from: androidx.viewpager2.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnimateLayoutChangeDetector.java */
    class C0623a implements Comparator<int[]> {
        C0623a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(int[] iArr, int[] iArr2) {
            return iArr[0] - iArr2[0];
        }
    }

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        f64093b = marginLayoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
    }

    a(@o0 LinearLayoutManager linearLayoutManager) {
        this.f64094a = linearLayoutManager;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a0, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean a() {
        int top;
        int i10;
        int bottom;
        int i11;
        int iV = this.f64094a.V();
        if (iV != 0) {
            boolean z10 = this.f64094a.Q2() == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iV, 2);
            for (int i12 = 0; i12 < iV; i12++) {
                View viewU = this.f64094a.U(i12);
                if (viewU == null) {
                    throw new IllegalStateException("null view contained in the view hierarchy");
                }
                ViewGroup.LayoutParams layoutParams = viewU.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f64093b;
                int[] iArr2 = iArr[i12];
                if (z10) {
                    top = viewU.getLeft();
                    i10 = marginLayoutParams.leftMargin;
                } else {
                    top = viewU.getTop();
                    i10 = marginLayoutParams.topMargin;
                }
                iArr2[0] = top - i10;
                int[] iArr3 = iArr[i12];
                if (z10) {
                    bottom = viewU.getRight();
                    i11 = marginLayoutParams.rightMargin;
                } else {
                    bottom = viewU.getBottom();
                    i11 = marginLayoutParams.bottomMargin;
                }
                iArr3[1] = bottom + i11;
            }
            Arrays.sort(iArr, new C0623a());
            int i13 = 1;
            while (true) {
                if (i13 >= iV) {
                    int[] iArr4 = iArr[0];
                    int i14 = iArr4[1];
                    int i15 = iArr4[0];
                    int i16 = i14 - i15;
                    if (i15 > 0 || iArr[iV - 1][1] < i16) {
                        break;
                    }
                } else {
                    if (iArr[i13 - 1][1] != iArr[i13][0]) {
                        break;
                    }
                    i13++;
                }
            }
        }
        return true;
    }

    private boolean b() {
        int iV = this.f64094a.V();
        for (int i10 = 0; i10 < iV; i10++) {
            if (c(this.f64094a.U(i10))) {
                return true;
            }
        }
        return false;
    }

    private static boolean c(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (c(viewGroup.getChildAt(i10))) {
                    return true;
                }
            }
        }
        return false;
    }

    boolean d() {
        return (!a() || this.f64094a.V() <= 1) && b();
    }
}