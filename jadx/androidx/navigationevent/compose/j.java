package androidx.navigationevent.compose;

import android.view.View;
import androidx.compose.runtime.j0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LocalNavigationEventDispatcherOwner.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/navigationevent/d;", "a", "(Landroidx/compose/runtime/h0;I)Landroidx/navigationevent/d;", "navigationevent-compose"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocalNavigationEventDispatcherOwner.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalNavigationEventDispatcherOwner.android.kt\nandroidx/navigationevent/compose/LocalNavigationEventDispatcherOwner_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,27:1\n75#2:28\n*S KotlinDebug\n*F\n+ 1 LocalNavigationEventDispatcherOwner.android.kt\nandroidx/navigationevent/compose/LocalNavigationEventDispatcherOwner_androidKt\n*L\n26#1:28\n*E\n"})
public final class j {
    @qd.m
    @androidx.compose.runtime.q
    public static final androidx.navigationevent.d a(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-334864187, i10, -1, "androidx.navigationevent.compose.findViewTreeNavigationEventDispatcherOwner (LocalNavigationEventDispatcherOwner.android.kt:25)");
        }
        androidx.navigationevent.d dVarA = androidx.navigationevent.r.a((View) h0Var.f0(AndroidCompositionLocals_androidKt.i()));
        if (j0.G()) {
            j0.P();
        }
        return dVarA;
    }
}