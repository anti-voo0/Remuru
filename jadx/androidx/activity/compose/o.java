package androidx.activity.compose;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.q2;
import androidx.lifecycle.s2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ComponentActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a0\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\f¨\u0006\u000e"}, d2 = {"Landroidx/activity/ComponentActivity;", "Landroidx/compose/runtime/m0;", "parent", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "a", "(Landroidx/activity/ComponentActivity;Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V", "c", "(Landroidx/activity/ComponentActivity;)V", "Landroid/view/ViewGroup$LayoutParams;", "Landroid/view/ViewGroup$LayoutParams;", "DefaultActivityContentLayoutParams", "activity-compose"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final ViewGroup.LayoutParams f1324a = new ViewGroup.LayoutParams(-2, -2);

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final void a(@qd.l ComponentActivity componentActivity, @qd.m androidx.compose.runtime.m0 m0Var, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
        View childAt = ((ViewGroup) componentActivity.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        ComposeView composeView = childAt instanceof ComposeView ? (ComposeView) childAt : null;
        if (composeView != null) {
            composeView.D(m0Var);
            composeView.K(function2);
            return;
        }
        ComposeView composeView2 = new ComposeView(componentActivity, null, 0, 6, null);
        composeView2.D(m0Var);
        composeView2.K(function2);
        c(componentActivity);
        componentActivity.setContentView(composeView2, f1324a);
    }

    public static /* synthetic */ void b(ComponentActivity componentActivity, androidx.compose.runtime.m0 m0Var, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            m0Var = null;
        }
        a(componentActivity, m0Var, function2);
    }

    private static final void c(ComponentActivity componentActivity) {
        View decorView = componentActivity.getWindow().getDecorView();
        if (q2.a(decorView) == null) {
            q2.b(decorView, componentActivity);
        }
        if (s2.a(decorView) == null) {
            s2.b(decorView, componentActivity);
        }
        if (androidx.savedstate.r.a(decorView) == null) {
            androidx.savedstate.r.b(decorView, componentActivity);
        }
    }
}