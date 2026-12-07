package e3;

import androidx.activity.compose.i0;
import androidx.activity.m;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.i;
import qd.l;

/* JADX INFO: compiled from: NavComposeUtils.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aV\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002;\u0010\f\u001a7\b\u0001\u0012\u001d\u0012\u001b\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011*\f\b\u0000\u0010\u0012\"\u00020\u00042\u00020\u0004¨\u0006\u0013"}, d2 = {"", "enabled", "Lkotlin/Function2;", "Lkotlinx/coroutines/flow/i;", "Landroidx/activity/m;", "Landroidx/navigation/compose/internal/BackEventCompat;", "Lkotlin/ParameterName;", "name", "progress", "Lkotlin/coroutines/Continuation;", "", "", "onBack", "b", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "", "d", "()Ljava/lang/String;", "BackEventCompat", "navigation-compose_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b {
    @q
    public static final void b(final boolean z10, @l final Function2<? super i<m>, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.m h0 h0Var, final int i10, final int i11) {
        int i12;
        h0 h0VarA0 = h0Var.a0(1818896922);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && h0VarA0.n()) {
            h0VarA0.E();
        } else {
            if (i13 != 0) {
                z10 = true;
            }
            if (j0.G()) {
                j0.Q(1818896922, i12, -1, "androidx.navigation.compose.internal.PredictiveBackHandler (NavComposeUtils.android.kt:30)");
            }
            i0.g(z10, function2, h0VarA0, i12 & 126, 0);
            if (j0.G()) {
                j0.P();
            }
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: e3.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return b.c(z10, function2, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(boolean z10, Function2 function2, int i10, int i11, h0 h0Var, int i12) {
        b(z10, function2, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @l
    public static final String d() {
        return UUID.randomUUID().toString();
    }
}