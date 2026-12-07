package androidx.activity;

import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.insets.ProtectionLayout;
import androidx.core.view.q2;
import androidx.core.view.r4;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EdgeToEdge.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/activity/s0;", "Landroidx/activity/r0;", "<init>", "()V", "Landroidx/activity/u1;", "statusBarStyle", "navigationBarStyle", "Landroid/view/Window;", "window", "Landroid/view/View;", "view", "", "statusBarIsDark", "navigationBarIsDark", "", "b", "(Landroidx/activity/u1;Landroidx/activity/u1;Landroid/view/Window;Landroid/view/View;ZZ)V", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.annotation.x0(35)
final class s0 extends r0 {
    @Override // androidx.activity.q0, androidx.activity.l0, androidx.activity.u0
    @androidx.annotation.u
    public void b(@qd.l u1 statusBarStyle, @qd.l u1 navigationBarStyle, @qd.l Window window, @qd.l View view, boolean z10, boolean z11) {
        Intrinsics.p(statusBarStyle, "statusBarStyle");
        Intrinsics.p(navigationBarStyle, "navigationBarStyle");
        Intrinsics.p(window, "window");
        Intrinsics.p(view, "view");
        q2.c(window, false);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if ((attributes.flags & 256) != 0 || attributes.width != -2 || attributes.height != -2) {
            window.setStatusBarColor(0);
            window.setNavigationBarColor(0);
            int iH = statusBarStyle.h(z10);
            int iH2 = navigationBarStyle.h(z11);
            ViewGroup viewGroup = (ViewGroup) view;
            viewGroup.addView(new ProtectionLayout(viewGroup.getContext(), (List<androidx.core.view.insets.e>) CollectionsKt.Q(new androidx.core.view.insets.a(2, iH), new androidx.core.view.insets.a(1, iH2), new androidx.core.view.insets.a(4, iH2), new androidx.core.view.insets.a(8, iH2))));
        }
        window.setNavigationBarContrastEnforced(navigationBarStyle.f() == 0);
        r4 r4Var = new r4(window, view);
        r4Var.i(!z10);
        r4Var.h(!z11);
    }
}