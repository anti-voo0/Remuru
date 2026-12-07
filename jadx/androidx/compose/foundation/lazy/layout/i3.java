package androidx.compose.foundation.lazy.layout;

import android.os.Build;
import android.view.View;
import androidx.compose.foundation.x5;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PrefetchScheduler.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006*\u0001\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\"\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u0012\u0004\b\u0004\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/lazy/layout/h3;", "b", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/layout/h3;", "androidx/compose/foundation/lazy/layout/i3$a", "a", "Landroidx/compose/foundation/lazy/layout/i3$a;", "()V", "RobolectricImpl", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPrefetchScheduler.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrefetchScheduler.android.kt\nandroidx/compose/foundation/lazy/layout/PrefetchScheduler_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,302:1\n75#2:303\n1047#3,6:304\n*S KotlinDebug\n*F\n+ 1 PrefetchScheduler.android.kt\nandroidx/compose/foundation/lazy/layout/PrefetchScheduler_androidKt\n*L\n41#1:303\n42#1:304,6\n*E\n"})
public final class i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private static final a f11500a;

    /* JADX INFO: compiled from: PrefetchScheduler.android.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/foundation/lazy/layout/i3$a", "Landroidx/compose/foundation/lazy/layout/h3;", "Landroidx/compose/foundation/lazy/layout/f3;", "prefetchRequest", "", "a", "(Landroidx/compose/foundation/lazy/layout/f3;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements h3 {
        a() {
        }

        @Override // androidx.compose.foundation.lazy.layout.h3
        public void a(f3 f3Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    static {
        a aVar;
        String str = Build.FINGERPRINT;
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.o(lowerCase, "toLowerCase(...)");
            aVar = lowerCase.equals("robolectric") ? new a() : null;
        }
        f11500a = aVar;
    }

    @androidx.compose.foundation.w2
    private static /* synthetic */ void a() {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 1842, key = 1141871251, startOffset = 1273)
    @qd.l
    @androidx.compose.foundation.w2
    @androidx.compose.runtime.q
    public static final h3 b(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1141871251, i10, -1, "androidx.compose.foundation.lazy.layout.rememberDefaultPrefetchScheduler (PrefetchScheduler.android.kt:36)");
        }
        h3 h3Var = f11500a;
        if (h3Var != null) {
            h0Var.N(1345554384);
        } else {
            h0Var.N(1345603457);
            View view = (View) h0Var.f0(AndroidCompositionLocals_androidKt.i());
            boolean zM = h0Var.M(view);
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                Object tag = view.getTag(x5.a.f16187a);
                Object bVar = tag instanceof h3 ? (h3) tag : null;
                if (bVar == null) {
                    bVar = new b(view);
                    view.setTag(x5.a.f16187a, bVar);
                }
                objR0 = bVar;
                h0Var.h0(objR0);
            }
            h3Var = (h3) objR0;
        }
        h0Var.J();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return h3Var;
    }
}