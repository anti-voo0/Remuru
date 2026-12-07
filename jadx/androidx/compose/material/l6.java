package androidx.compose.material;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: BottomSheetScaffold.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class l6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final l6 f18031a = new l6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static Function3<gk, androidx.compose.runtime.h0, Integer, Unit> f18032b = new androidx.compose.runtime.internal.z(937349512, false, new i6());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static Function2<androidx.compose.runtime.h0, Integer, Unit> f18033c = new androidx.compose.runtime.internal.z(-505419337, false, new j6());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static Function2<androidx.compose.runtime.h0, Integer, Unit> f18034d = new androidx.compose.runtime.internal.z(687232378, false, new k6());

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 19958, key = 687232378, startOffset = 19956)
    @androidx.compose.runtime.q
    public static final Unit g(androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(687232378, i10, -1, "androidx.compose.material.ComposableSingletons$BottomSheetScaffoldKt.lambda$687232378.<anonymous> (BottomSheetScaffold.kt:476)");
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 13555, key = 937349512, startOffset = 13535)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit h(gk gkVar, androidx.compose.runtime.h0 h0Var, int i10) {
        if ((i10 & 6) == 0) {
            i10 |= h0Var.M(gkVar) ? 4 : 2;
        }
        if (h0Var.r((i10 & 19) != 18, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(937349512, i10, -1, "androidx.compose.material.ComposableSingletons$BottomSheetScaffoldKt.lambda$937349512.<anonymous> (BottomSheetScaffold.kt:324)");
            }
            fk.r(gkVar, null, null, h0Var, i10 & 14, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 19863, key = -505419337, startOffset = 19861)
    @androidx.compose.runtime.q
    public static final Unit i(androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-505419337, i10, -1, "androidx.compose.material.ComposableSingletons$BottomSheetScaffoldKt.lambda$-505419337.<anonymous> (BottomSheetScaffold.kt:473)");
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    @qd.l
    public final Function2<androidx.compose.runtime.h0, Integer, Unit> d() {
        return f18033c;
    }

    @qd.l
    public final Function2<androidx.compose.runtime.h0, Integer, Unit> e() {
        return f18034d;
    }

    @qd.l
    public final Function3<gk, androidx.compose.runtime.h0, Integer, Unit> f() {
        return f18032b;
    }
}