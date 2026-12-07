package coil3.compose;

import androidx.compose.runtime.j0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: SubcomposeAsyncImage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final k f68842a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static Function3<i0, androidx.compose.runtime.h0, Integer, Unit> f68843b = new androidx.compose.runtime.internal.z(1938077476, false, a.f68844a);

    /* JADX INFO: compiled from: SubcomposeAsyncImage.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<i0, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f68844a = new a();

        a() {
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(i0 i0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = i10 | (h0Var.M(i0Var) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && h0Var.n()) {
                h0Var.E();
                return;
            }
            if (j0.G()) {
                j0.Q(1938077476, i11, -1, "coil3.compose.ComposableSingletons$SubcomposeAsyncImageKt.lambda-1.<anonymous> (SubcomposeAsyncImage.kt:313)");
            }
            g0.f(i0Var, null, null, null, null, null, 0.0f, null, false, h0Var, i11 & 14, 255);
            if (j0.G()) {
                j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(i0 i0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(i0Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    @qd.l
    public final Function3<i0, androidx.compose.runtime.h0, Integer, Unit> a() {
        return f68843b;
    }
}