package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: SubcomposeLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final m f34208a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static Function2<androidx.compose.runtime.h0, Integer, Unit> f34209b = new androidx.compose.runtime.internal.z(641200809, false, a.f34210b);

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f34210b = new a(2);

        a() {
            super(2);
        }

        @androidx.compose.runtime.internal.k0(endOffset = 29534, key = 641200809, startOffset = 29532)
        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(641200809, i10, -1, "androidx.compose.ui.layout.ComposableSingletons$SubcomposeLayoutKt.lambda$641200809.<anonymous> (SubcomposeLayout.kt:640)");
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    @qd.l
    public final Function2<androidx.compose.runtime.h0, Integer, Unit> a() {
        return f34209b;
    }
}