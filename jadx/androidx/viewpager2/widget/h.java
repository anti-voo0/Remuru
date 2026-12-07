package androidx.viewpager2.widget;

import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.view.View;
import androidx.annotation.o0;
import androidx.core.view.d1;
import androidx.core.view.o3;
import androidx.core.view.y1;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: WindowInsetsApplier.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements d1 {
    private h() {
    }

    private o3 a(@o0 o3 o3Var) {
        o3 o3Var2 = o3.f44128c;
        return o3Var2.K() != null ? o3Var2 : o3Var.c().b();
    }

    public static boolean b(@o0 ViewPager2 viewPager2) {
        ApplicationInfo applicationInfo = viewPager2.getContext().getApplicationInfo();
        if (Build.VERSION.SDK_INT >= 30 && applicationInfo.targetSdkVersion >= 30) {
            return false;
        }
        y1.l2(viewPager2, new h());
        return true;
    }

    @Override // androidx.core.view.d1
    @o0
    public o3 onApplyWindowInsets(@o0 View view, @o0 o3 o3Var) {
        ViewPager2 viewPager2 = (ViewPager2) view;
        o3 o3VarL1 = y1.l1(viewPager2, o3Var);
        if (o3VarL1.A()) {
            return o3VarL1;
        }
        RecyclerView recyclerView = viewPager2.f64063j;
        int childCount = recyclerView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            y1.q(recyclerView.getChildAt(i10), new o3(o3VarL1));
        }
        return a(o3VarL1);
    }
}