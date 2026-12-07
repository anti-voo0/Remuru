package androidx.compose.ui.autofill;

import androidx.compose.ui.g0;
import androidx.compose.ui.semantics.h0;
import androidx.compose.ui.semantics.k0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: AutofillModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/ui/autofill/z;", "contentType", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/autofill/z;)Landroidx/compose/ui/g0;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class r {

    /* JADX INFO: compiled from: AutofillModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/k0;", "", "d", "(Landroidx/compose/ui/semantics/k0;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<k0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z f31741b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(z zVar) {
            super(1);
            this.f31741b = zVar;
        }

        public final void d(k0 k0Var) {
            h0.E1(k0Var, this.f31741b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(k0 k0Var) {
            d(k0Var);
            return Unit.f107790a;
        }
    }

    @qd.l
    public static final g0 a(@qd.l g0 g0Var, @qd.l z zVar) {
        return androidx.compose.ui.semantics.y.f(g0Var, false, new a(zVar), 1, null);
    }
}