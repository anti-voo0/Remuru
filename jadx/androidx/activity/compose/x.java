package androidx.activity.compose;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.activity.v1;
import androidx.activity.z0;
import androidx.compose.runtime.g6;
import androidx.compose.runtime.h6;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ReportDrawn.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00048G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/activity/compose/x;", "", "<init>", "()V", "Landroidx/activity/z0;", "fullyDrawnReporterOwner", "Landroidx/compose/runtime/h6;", "d", "(Landroidx/activity/z0;)Landroidx/compose/runtime/h6;", "Landroidx/compose/runtime/g6;", "b", "Landroidx/compose/runtime/g6;", "LocalFullyDrawnReporterOwner", "c", "(Landroidx/compose/runtime/h0;I)Landroidx/activity/z0;", "current", "activity-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nReportDrawn.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReportDrawn.kt\nandroidx/activity/compose/LocalFullyDrawnReporterOwner\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ActivityComposeUtils.kt\nandroidx/activity/compose/ActivityComposeUtilsKt\n*L\n1#1,153:1\n75#2:154\n75#2:155\n75#2:156\n23#3,8:157\n*S KotlinDebug\n*F\n+ 1 ReportDrawn.kt\nandroidx/activity/compose/LocalFullyDrawnReporterOwner\n*L\n96#1:154\n97#1:155\n98#1:156\n98#1:157,8\n*E\n"})
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final x f1355a = new x();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final g6<z0> f1356b = androidx.compose.runtime.y0.l(null, new w(), 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1357c = 0;

    private x() {
    }

    public static /* synthetic */ z0 a() {
        return null;
    }

    private static final z0 b() {
        return null;
    }

    @qd.m
    @androidx.compose.runtime.q
    @JvmName(name = "getCurrent")
    public final z0 c(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(540186968, i10, -1, "androidx.activity.compose.LocalFullyDrawnReporterOwner.<get-current> (ReportDrawn.kt:95)");
        }
        z0 z0VarA = (z0) h0Var.f0(f1356b);
        if (z0VarA == null) {
            h0Var.N(-571362883);
            z0VarA = v1.a((View) h0Var.f0(AndroidCompositionLocals_androidKt.i()));
            h0Var.J();
        } else {
            h0Var.N(-571365177);
            h0Var.J();
        }
        if (z0VarA == null) {
            h0Var.N(-571361040);
            Object baseContext = (Context) h0Var.f0(AndroidCompositionLocals_androidKt.c());
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof z0) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            z0VarA = (z0) baseContext;
            h0Var.J();
        } else {
            h0Var.N(-571365101);
            h0Var.J();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return z0VarA;
    }

    @qd.l
    public final h6<z0> d(@qd.l z0 z0Var) {
        return f1356b.e(z0Var);
    }
}