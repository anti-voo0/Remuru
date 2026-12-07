package androidx.compose.foundation.text;

import android.os.Build;
import android.os.Trace;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.y;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BasicText.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a=\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\r\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\nH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\"\u001f\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0014\u0010\u001e\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\"\u0014\u0010 \u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d\"\u0014\u0010!\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u001d\"\u0018\u0010#\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\"\"\u001a\u0010(\u001a\u00020\u00128@X\u0081\u0004¢\u0006\f\u0012\u0004\b&\u0010'\u001a\u0004\b$\u0010%¨\u0006)"}, d2 = {"", "text", "Landroidx/compose/ui/text/v4;", "style", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "", "e", "(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/text/f;", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/w0;", "placeholders", "d", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Landroidx/compose/runtime/h0;I)V", "", "textLength", "", "l", "(I)Z", "Landroidx/compose/runtime/g6;", "Ljava/util/concurrent/Executor;", "a", "Landroidx/compose/runtime/g6;", "k", "()Landroidx/compose/runtime/g6;", "LocalBackgroundTextMeasurementExecutor", "b", "I", "PrefetchTextMinimumCoreCount", "c", "MinTextLengthThreshold", "MaxTextLengthThreshold", "Ljava/lang/Boolean;", "backingCoreCountSatisfactory", "i", "()Z", "j", "()V", "coreCountSatisfactory", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicText.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicText.android.kt\nandroidx/compose/foundation/text/BasicText_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n*L\n1#1,187:1\n75#2:188\n75#2:189\n75#2:190\n75#2:191\n75#2:192\n75#2:193\n27#3,3:194\n31#3:221\n27#3,3:222\n31#3:249\n454#4,4:197\n462#4,5:206\n458#4,10:211\n454#4,4:225\n462#4,5:234\n458#4,10:239\n150#5,5:201\n150#5,5:229\n*S KotlinDebug\n*F\n+ 1 BasicText.android.kt\nandroidx/compose/foundation/text/BasicText_androidKt\n*L\n70#1:188\n72#1:189\n73#1:190\n114#1:191\n116#1:192\n117#1:193\n77#1:194,3\n77#1:221\n121#1:222,3\n121#1:249\n78#1:197,4\n78#1:206,5\n78#1:211,10\n122#1:225,4\n122#1:234,5\n122#1:239,10\n78#1:201,5\n122#1:229,5\n*E\n"})
public final class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<Executor> f13203a = new androidx.compose.runtime.e9(new a2(), null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f13204b = 4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f13205c = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f13206d = 1000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private static Boolean f13207e;

    public static /* synthetic */ Executor c() {
        return null;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7048, key = -650368117, startOffset = 5019)
    @androidx.compose.runtime.q
    public static final void d(@qd.l final androidx.compose.ui.text.f fVar, @qd.l final androidx.compose.ui.text.v4 v4Var, @qd.l final y.b bVar, @qd.m final List<f.e<androidx.compose.ui.text.w0>> list, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-650368117, i10, -1, "androidx.compose.foundation.text.BackgroundTextMeasurement (BasicText.android.kt:112)");
        }
        Executor executor = (Executor) h0Var.f0(f13203a);
        if (executor == null || !l(fVar.length())) {
            h0Var.N(-517090505);
            h0Var.J();
        } else {
            h0Var.N(-518737659);
            final androidx.compose.ui.unit.x xVar = (androidx.compose.ui.unit.x) h0Var.f0(androidx.compose.ui.platform.o1.u());
            final androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
            try {
                executor.execute(new Runnable() { // from class: androidx.compose.foundation.text.z1
                    @Override // java.lang.Runnable
                    public final void run() {
                        c2.g(v4Var, xVar, list, fVar, eVar, bVar);
                    }
                });
            } catch (RejectedExecutionException unused) {
            }
            h0Var.J();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4963, key = 1589371739, startOffset = 3037)
    @androidx.compose.runtime.q
    public static final void e(@qd.l final String str, @qd.l final androidx.compose.ui.text.v4 v4Var, @qd.l final y.b bVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1589371739, i10, -1, "androidx.compose.foundation.text.BackgroundTextMeasurement (BasicText.android.kt:68)");
        }
        Executor executor = (Executor) h0Var.f0(f13203a);
        if (executor == null || !l(str.length())) {
            h0Var.N(1255914055);
            h0Var.J();
        } else {
            h0Var.N(1254298614);
            final androidx.compose.ui.unit.x xVar = (androidx.compose.ui.unit.x) h0Var.f0(androidx.compose.ui.platform.o1.u());
            final androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
            try {
                executor.execute(new Runnable() { // from class: androidx.compose.foundation.text.b2
                    @Override // java.lang.Runnable
                    public final void run() {
                        c2.f(v4Var, xVar, str, eVar, bVar);
                    }
                });
            } catch (RejectedExecutionException unused) {
            }
            h0Var.J();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(androidx.compose.ui.text.v4 v4Var, androidx.compose.ui.unit.x xVar, String str, androidx.compose.ui.unit.e eVar, y.b bVar) {
        Trace.beginSection("BackgroundTextMeasurement");
        try {
            androidx.compose.runtime.snapshots.e eVarC = m.a.C(androidx.compose.runtime.snapshots.m.f31262e, null, null, 3, null);
            try {
                androidx.compose.runtime.snapshots.m mVarU = eVarC.u();
                try {
                    androidx.compose.ui.text.platform.h hVar = (androidx.compose.ui.text.platform.h) androidx.compose.ui.text.s0.d(str, androidx.compose.ui.text.w4.d(v4Var, xVar), EmptyList.f107855a, eVar, bVar, null, 32, null);
                    hVar.e();
                    hVar.b();
                    Unit unit = Unit.f107790a;
                    eVarC.B(mVarU);
                    eVarC.P().a();
                    eVarC.d();
                } catch (Throwable th) {
                    eVarC.B(mVarU);
                    throw th;
                }
            } finally {
            }
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(androidx.compose.ui.text.v4 v4Var, androidx.compose.ui.unit.x xVar, List list, androidx.compose.ui.text.f fVar, androidx.compose.ui.unit.e eVar, y.b bVar) {
        Trace.beginSection("BackgroundTextMeasurement");
        try {
            androidx.compose.runtime.snapshots.e eVarC = m.a.C(androidx.compose.runtime.snapshots.m.f31262e, null, null, 3, null);
            try {
                androidx.compose.runtime.snapshots.m mVarU = eVarC.u();
                try {
                    androidx.compose.ui.text.v4 v4VarD = androidx.compose.ui.text.w4.d(v4Var, xVar);
                    if (list == null) {
                        list = EmptyList.f107855a;
                    }
                    androidx.compose.ui.text.j0 j0Var = new androidx.compose.ui.text.j0(fVar, v4VarD, (List<f.e<androidx.compose.ui.text.w0>>) list, eVar, bVar);
                    j0Var.e();
                    j0Var.b();
                    Unit unit = Unit.f107790a;
                    eVarC.B(mVarU);
                    eVarC.P().a();
                    eVarC.d();
                } catch (Throwable th) {
                    eVarC.B(mVarU);
                    throw th;
                }
            } finally {
            }
        } finally {
            Trace.endSection();
        }
    }

    private static final Executor h() {
        return null;
    }

    public static final boolean i() {
        if (f13207e == null) {
            f13207e = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
        }
        Boolean bool = f13207e;
        Intrinsics.m(bool);
        return bool.booleanValue();
    }

    @androidx.annotation.m1
    public static /* synthetic */ void j() {
    }

    @qd.l
    public static final androidx.compose.runtime.g6<Executor> k() {
        return f13203a;
    }

    public static final boolean l(int i10) {
        return Build.VERSION.SDK_INT >= 28 && i10 >= 8 && i10 < 1000 && i();
    }
}