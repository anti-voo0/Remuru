package androidx.compose.runtime.retain;

import androidx.compose.runtime.e9;
import androidx.compose.runtime.g6;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.h6;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LocalRetainedValuesStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a*\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\"\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Landroidx/compose/runtime/retain/z;", "store", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "d", "(Landroidx/compose/runtime/retain/z;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/runtime/g6;", "a", "Landroidx/compose/runtime/g6;", "f", "()Landroidx/compose/runtime/g6;", "LocalRetainedValuesStore", "runtime-retain"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocalRetainedValuesStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalRetainedValuesStore.kt\nandroidx/compose/runtime/retain/LocalRetainedValuesStoreKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,128:1\n1047#2,6:129\n*S KotlinDebug\n*F\n+ 1 LocalRetainedValuesStore.kt\nandroidx/compose/runtime/retain/LocalRetainedValuesStoreKt\n*L\n84#1:129,6\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final g6<z> f31058a = new e9(new d(), null);

    public static z b() {
        return b.f31050a;
    }

    private static final z c() {
        return b.f31050a;
    }

    @k0(endOffset = 4419, key = -358532755, startOffset = 3732)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    public static final void d(@qd.l final z zVar, @qd.l final Function2<? super h0, ? super Integer, Unit> function2, @qd.m h0 h0Var, final int i10) {
        int i11;
        h0 h0VarA0 = h0Var.a0(-358532755);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0VarA0.M(zVar) : h0VarA0.t0(zVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        boolean z10 = true;
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (j0.G()) {
                j0.Q(-358532755, i11, -1, "androidx.compose.runtime.retain.LocalRetainedValuesStoreProvider (LocalRetainedValuesStore.kt:77)");
            }
            y0.f(f31058a.e(zVar), function2, h0VarA0, h6.f30453i | (i11 & org.objectweb.asm.w.Y1));
            if ((i11 & 14) != 4 && ((i11 & 8) == 0 || !h0VarA0.M(zVar))) {
                z10 = false;
            }
            Object objR0 = h0VarA0.r0();
            if (z10 || objR0 == h0.f30440a.a()) {
                objR0 = new k(zVar, h0VarA0);
                h0VarA0.h0(objR0);
            }
            ((k) objR0).d(h0VarA0);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.runtime.retain.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return e.e(zVar, function2, i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(z zVar, Function2 function2, int i10, h0 h0Var, int i11) {
        d(zVar, function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @qd.l
    public static final g6<z> f() {
        return f31058a;
    }
}