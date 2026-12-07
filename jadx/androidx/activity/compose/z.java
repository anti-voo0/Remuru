package androidx.activity.compose;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.activity.l1;
import androidx.activity.w1;
import androidx.compose.runtime.g6;
import androidx.compose.runtime.h6;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BackHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00048G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/activity/compose/z;", "", "<init>", "()V", "Landroidx/activity/l1;", "dispatcherOwner", "Landroidx/compose/runtime/h6;", "d", "(Landroidx/activity/l1;)Landroidx/compose/runtime/h6;", "Landroidx/compose/runtime/g6;", "b", "Landroidx/compose/runtime/g6;", "LocalOnBackPressedDispatcherOwner", "c", "(Landroidx/compose/runtime/h0;I)Landroidx/activity/l1;", "current", "activity-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nBackHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackHandler.kt\nandroidx/activity/compose/LocalOnBackPressedDispatcherOwner\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ActivityComposeUtils.kt\nandroidx/activity/compose/ActivityComposeUtilsKt\n*L\n1#1,176:1\n75#2:177\n75#2:178\n75#2:179\n23#3,8:180\n*S KotlinDebug\n*F\n+ 1 BackHandler.kt\nandroidx/activity/compose/LocalOnBackPressedDispatcherOwner\n*L\n60#1:177\n61#1:178\n62#1:179\n62#1:180,8\n*E\n"})
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final z f1358a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final g6<l1> f1359b = androidx.compose.runtime.y0.l(null, new y(), 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1360c = 0;

    private z() {
    }

    public static /* synthetic */ l1 a() {
        return null;
    }

    private static final l1 b() {
        return null;
    }

    @qd.m
    @androidx.compose.runtime.q
    @JvmName(name = "getCurrent")
    public final l1 c(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2068013981, i10, -1, "androidx.activity.compose.LocalOnBackPressedDispatcherOwner.<get-current> (BackHandler.kt:59)");
        }
        l1 l1VarA = (l1) h0Var.f0(f1359b);
        if (l1VarA == null) {
            h0Var.N(1208426157);
            l1VarA = w1.a((View) h0Var.f0(AndroidCompositionLocals_androidKt.i()));
            h0Var.J();
        } else {
            h0Var.N(1208423708);
            h0Var.J();
        }
        if (l1VarA == null) {
            h0Var.N(1208428160);
            Object baseContext = (Context) h0Var.f0(AndroidCompositionLocals_androidKt.c());
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof l1) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            l1VarA = (l1) baseContext;
            h0Var.J();
        } else {
            h0Var.N(1208423789);
            h0Var.J();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l1VarA;
    }

    @qd.l
    public final h6<l1> d(@qd.l l1 l1Var) {
        return f1359b.e(l1Var);
    }
}