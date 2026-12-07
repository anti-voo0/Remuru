package coil3.compose;

import android.content.Context;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.j6;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import coil3.g0;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: singletonImageLoaders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a6\u0010\t\u001a\u00020\b2%\u0010\u0007\u001a!\u0012\u0017\u0012\u00150\u0001j\u0002`\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u0000H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlin/Function1;", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "Lkotlin/ParameterName;", "name", "context", "Lcoil3/t;", "factory", "", "b", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V", "coil-compose_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c0 {

    /* JADX INFO: compiled from: singletonImageLoaders.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements g0.a, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function1 f68694a;

        a(Function1 function1) {
            this.f68694a = function1;
        }

        @Override // coil3.g0.a
        public final /* synthetic */ coil3.t a(Context context) {
            return (coil3.t) this.f68694a.invoke(context);
        }

        public final boolean equals(@qd.m Object obj) {
            if ((obj instanceof g0.a) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.g(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @qd.l
        public final Function<?> getFunctionDelegate() {
            return this.f68694a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    @j6
    @androidx.compose.runtime.q
    public static final void b(@qd.l final Function1<? super Context, ? extends coil3.t> function1, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(505499498);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function1) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && h0VarA0.n()) {
            h0VarA0.E();
        } else {
            if (j0.G()) {
                j0.Q(505499498, i11, -1, "coil3.compose.setSingletonImageLoaderFactory (singletonImageLoaders.kt:13)");
            }
            coil3.g0.e(new a(function1));
            if (j0.G()) {
                j0.P();
            }
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: coil3.compose.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return c0.c(function1, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Function1 function1, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        b(function1, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }
}