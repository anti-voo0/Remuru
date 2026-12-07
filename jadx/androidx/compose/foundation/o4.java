package androidx.compose.foundation;

import android.os.Build;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Magnifier.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0091\u0001\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u00042\u001b\b\u0002\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001¢\u0006\u0002\b\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00012\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a©\u0001\u0010\u0018\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u00042\u001b\b\u0002\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001¢\u0006\u0002\b\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00012\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\u00102\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u00102\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001c\u001a\u00020\u00102\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010\u001f\u001a\u00020\u0010*\u00020\n2\u0006\u0010\u001e\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001f\u0010 \"&\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\"0!8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010#\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/e;", "Lo0/g;", "Lkotlin/ExtensionFunctionType;", "sourceCenter", "magnifierCenter", "Landroidx/compose/ui/unit/m;", "", "onSizeChanged", "", "zoom", "size", "Landroidx/compose/ui/unit/i;", "cornerRadius", "elevation", "", "clip", "e", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FJFFZ)Landroidx/compose/ui/g0;", "useTextDefault", "clippingEnabled", "Landroidx/compose/foundation/m5;", "platformMagnifierFactory", "g", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/m5;)Landroidx/compose/ui/g0;", "", "sdkVersion", "c", "(I)Z", "other", "a", "(FF)Z", "Landroidx/compose/ui/semantics/j0;", "Lkotlin/Function0;", "Landroidx/compose/ui/semantics/j0;", "b", "()Landroidx/compose/ui/semantics/j0;", "MagnifierPositionInRoot", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class o4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.semantics.j0<Function0<o0.g>> f12290a = new androidx.compose.ui.semantics.j0<>("MagnifierPositionInRoot", (Function2) null, 2, (DefaultConstructorMarker) (0 == true ? 1 : 0));

    public static final boolean a(float f10, float f11) {
        return (Float.isNaN(f10) && Float.isNaN(f11)) || f10 == f11;
    }

    @qd.l
    public static final androidx.compose.ui.semantics.j0<Function0<o0.g>> b() {
        return f12290a;
    }

    @androidx.annotation.k(api = 28)
    public static final boolean c(int i10) {
        return i10 >= 28;
    }

    public static /* synthetic */ boolean d(int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = Build.VERSION.SDK_INT;
        }
        return c(i10);
    }

    @qd.l
    public static final androidx.compose.ui.g0 e(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function1<? super androidx.compose.ui.unit.e, o0.g> function1, @qd.m Function1<? super androidx.compose.ui.unit.e, o0.g> function12, @qd.m Function1<? super androidx.compose.ui.unit.m, Unit> function13, float f10, long j10, float f11, float f12, boolean z10) {
        return h(g0Var, function1, function12, function13, f10, false, j10, f11, f12, z10, null, 512, null);
    }

    public static androidx.compose.ui.g0 f(androidx.compose.ui.g0 g0Var, Function1 function1, Function1 function12, Function1 function13, float f10, long j10, float f11, float f12, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function12 = null;
        }
        if ((i10 & 4) != 0) {
            function13 = null;
        }
        if ((i10 & 8) != 0) {
            f10 = Float.NaN;
        }
        if ((i10 & 16) != 0) {
            androidx.compose.ui.unit.m.f37250b.getClass();
            j10 = androidx.compose.ui.unit.m.f37252d;
        }
        if ((i10 & 32) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f11 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 64) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f12 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 128) != 0) {
            z10 = true;
        }
        return e(g0Var, function1, function12, function13, f10, j10, f11, f12, z10);
    }

    @qd.l
    public static final androidx.compose.ui.g0 g(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function1<? super androidx.compose.ui.unit.e, o0.g> function1, @qd.m Function1<? super androidx.compose.ui.unit.e, o0.g> function12, @qd.m Function1<? super androidx.compose.ui.unit.m, Unit> function13, float f10, boolean z10, long j10, float f11, float f12, boolean z11, @qd.m m5 m5Var) {
        if (d(0, 1, null)) {
            return g0Var.w3(new i4(function1, function12, function13, f10, z10, j10, f11, f12, z11, m5Var == null ? m5.f12218a.a() : m5Var, null));
        }
        return g0Var;
    }

    public static androidx.compose.ui.g0 h(androidx.compose.ui.g0 g0Var, Function1 function1, Function1 function12, Function1 function13, float f10, boolean z10, long j10, float f11, float f12, boolean z11, m5 m5Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function12 = null;
        }
        if ((i10 & 4) != 0) {
            function13 = null;
        }
        if ((i10 & 8) != 0) {
            f10 = Float.NaN;
        }
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        if ((i10 & 32) != 0) {
            androidx.compose.ui.unit.m.f37250b.getClass();
            j10 = androidx.compose.ui.unit.m.f37252d;
        }
        if ((i10 & 64) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f11 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 128) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f12 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 256) != 0) {
            z11 = true;
        }
        if ((i10 & 512) != 0) {
            m5Var = null;
        }
        return g(g0Var, function1, function12, function13, f10, z10, j10, f11, f12, z11, m5Var);
    }
}