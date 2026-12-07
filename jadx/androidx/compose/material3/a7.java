package androidx.compose.material3;

import androidx.constraintlayout.core.motion.utils.v;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class a7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a7 f20179a = new a7();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static Function3<t00, androidx.compose.runtime.h0, Integer, Unit> f20180b = new androidx.compose.runtime.internal.z(-1548712596, false, a.f20181a);

    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<t00, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f20181a = new a();

        a() {
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(t00 t00Var, androidx.compose.runtime.h0 h0Var, int i10) {
            t00 t00Var2;
            int i11;
            if ((i10 & 6) == 0) {
                t00Var2 = t00Var;
                i11 = i10 | (h0Var.M(t00Var2) ? 4 : 2);
            } else {
                t00Var2 = t00Var;
                i11 = i10;
            }
            if (!h0Var.r((i11 & 19) != 18, i11 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1548712596, i11, -1, "androidx.compose.material3.ComposableSingletons$SnackbarHostKt.lambda$-1548712596.<anonymous> (SnackbarHost.kt:219)");
            }
            k10.j(t00Var2, null, false, null, 0L, 0L, 0L, 0L, 0L, h0Var, i11 & 14, v.g.f39488r);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(t00 t00Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(t00Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    @qd.l
    public final Function3<t00, androidx.compose.runtime.h0, Integer, Unit> a() {
        return f20180b;
    }
}