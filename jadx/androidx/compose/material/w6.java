package androidx.compose.material;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class w6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final w6 f19679a = new w6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static Function3<tj, androidx.compose.runtime.h0, Integer, Unit> f19680b = new androidx.compose.runtime.internal.z(1890101041, false, new v6());

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 6561, key = 1890101041, startOffset = 6545)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit c(tj tjVar, androidx.compose.runtime.h0 h0Var, int i10) {
        int i11;
        if ((i10 & 6) == 0) {
            i11 = i10 | ((i10 & 8) == 0 ? h0Var.M(tjVar) : h0Var.t0(tjVar) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if (h0Var.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1890101041, i11, -1, "androidx.compose.material.ComposableSingletons$SnackbarHostKt.lambda$1890101041.<anonymous> (SnackbarHost.kt:154)");
            }
            uk.r(tjVar, null, false, null, 0L, 0L, 0L, 0.0f, h0Var, i11 & 14, 254);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    @qd.l
    public final Function3<tj, androidx.compose.runtime.h0, Integer, Unit> b() {
        return f19680b;
    }
}