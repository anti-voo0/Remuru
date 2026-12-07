package androidx.navigation.compose;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.navigation.a2;
import androidx.navigation.t2;
import androidx.navigation.t3;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavHostController.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0005\u001a\u00020\u00042\"\u0010\u0003\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00010\u0000\"\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\f\u001a\f\u0012\u0004\u0012\u00020\u0004\u0012\u0002\b\u00030\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "Landroidx/navigation/t3;", "Landroidx/navigation/a2;", "navigators", "Landroidx/navigation/t2;", "h", "([Landroidx/navigation/t3;Landroidx/compose/runtime/h0;I)Landroidx/navigation/t2;", "Landroid/content/Context;", "context", "g", "(Landroid/content/Context;)Landroidx/navigation/t2;", "Landroidx/compose/runtime/saveable/d0;", "d", "(Landroid/content/Context;)Landroidx/compose/runtime/saveable/d0;", "navigation-compose_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/navigation/compose/NavHostControllerKt")
@SourceDebugExtension({"SMAP\nNavHostController.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavHostController.android.kt\nandroidx/navigation/compose/NavHostControllerKt__NavHostController_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n77#2:60\n1225#3,6:61\n1#4:67\n*S KotlinDebug\n*F\n+ 1 NavHostController.android.kt\nandroidx/navigation/compose/NavHostControllerKt__NavHostController_androidKt\n*L\n35#1:60\n36#1:61,6\n*E\n"})
final /* synthetic */ class z {
    public static t2 a(Context context) {
        return g(context);
    }

    public static Bundle c(androidx.compose.runtime.saveable.h0 h0Var, t2 t2Var) {
        return t2Var.T0();
    }

    private static final androidx.compose.runtime.saveable.d0<t2, ?> d(final Context context) {
        return androidx.compose.runtime.saveable.g0.e(new x(), new Function1() { // from class: androidx.navigation.compose.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return z.f(context, (Bundle) obj);
            }
        });
    }

    private static final Bundle e(androidx.compose.runtime.saveable.h0 h0Var, t2 t2Var) {
        return t2Var.T0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t2 f(Context context, Bundle bundle) {
        t2 t2VarG = g(context);
        t2VarG.S0(bundle);
        return t2VarG;
    }

    private static final t2 g(Context context) {
        t2 t2Var = new t2(context);
        t2Var.P().b(new d(t2Var.P()));
        t2Var.P().b(new e());
        t2Var.P().b(new n());
        return t2Var;
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final t2 h(@qd.l t3<? extends a2>[] t3VarArr, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-342848815, i10, -1, "androidx.navigation.compose.rememberNavController (NavHostController.android.kt:33)");
        }
        final Context context = (Context) h0Var.f0(AndroidCompositionLocals_androidKt.c());
        Object[] objArrCopyOf = Arrays.copyOf(t3VarArr, t3VarArr.length);
        androidx.compose.runtime.saveable.d0<t2, ?> d0VarD = d(context);
        boolean zT0 = h0Var.t0(context);
        Object objR0 = h0Var.r0();
        if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.navigation.compose.w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return z.a(context);
                }
            };
            h0Var.h0(objR0);
        }
        t2 t2Var = (t2) androidx.compose.runtime.saveable.j.k(objArrCopyOf, d0VarD, null, (Function0) objR0, h0Var, 0, 4);
        for (t3<? extends a2> t3Var : t3VarArr) {
            t2Var.P().b(t3Var);
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return t2Var;
    }

    private static final t2 i(Context context) {
        return g(context);
    }
}