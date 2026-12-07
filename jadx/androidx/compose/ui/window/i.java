package androidx.compose.ui.window;

import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.internal.z;
import androidx.compose.runtime.j0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: AndroidDialog.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final i f37522a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static Function2<h0, Integer, Unit> f37523b = new z(210148896, false, a.f37524b);

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f37524b = new a(2);

        a() {
            super(2);
        }

        @k0(endOffset = 13583, key = 210148896, startOffset = 13581)
        @androidx.compose.runtime.q
        public final void d(h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (j0.G()) {
                j0.Q(210148896, i10, -1, "androidx.compose.ui.window.ComposableSingletons$AndroidDialog_androidKt.lambda$210148896.<anonymous> (AndroidDialog.android.kt:301)");
            }
            if (j0.G()) {
                j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    @qd.l
    public final Function2<h0, Integer, Unit> a() {
        return f37523b;
    }
}