package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BoxWithConstraints.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aP\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042!\u0010\f\u001a\u001d\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0002\b\n¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/e;", "contentAlignment", "", "propagateMinConstraints", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/n0;", "", "Landroidx/compose/runtime/q;", "Landroidx/compose/ui/n0;", "Lkotlin/ExtensionFunctionType;", "content", "d", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBoxWithConstraints.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoxWithConstraints.kt\nandroidx/compose/foundation/layout/BoxWithConstraintsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n1047#2,6:130\n1#3:136\n*S KotlinDebug\n*F\n+ 1 BoxWithConstraints.kt\nandroidx/compose/foundation/layout/BoxWithConstraintsKt\n*L\n64#1:130,6\n*E\n"})
public final class m0 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 3548, key = 380139498, startOffset = 2911)
    @androidx.compose.runtime.q
    @androidx.compose.ui.n0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(@qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.e eVar, boolean z10, @qd.l final Function3<? super n0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        androidx.compose.ui.e eVar2;
        int i13;
        boolean z11;
        androidx.compose.ui.g0 g0Var3;
        androidx.compose.ui.e eVarC;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(380139498);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i12 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i12 = i10;
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                eVar2 = eVar;
                i12 |= h0VarA0.M(eVar2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    i12 |= h0VarA0.t0(function3) ? 2048 : 1024;
                }
                if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
                    g0Var3 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    eVarC = i15 != 0 ? androidx.compose.ui.e.f31990a.C() : eVar2;
                    if (i13 != 0) {
                        z11 = false;
                    }
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(380139498, i12, -1, "androidx.compose.foundation.layout.BoxWithConstraints (BoxWithConstraints.kt:61)");
                    }
                    final androidx.compose.ui.layout.f1 f1VarK = c0.k(eVarC, z11);
                    boolean zM = h0VarA0.M(f1VarK) | ((i12 & 7168) == 2048);
                    Object objR0 = h0VarA0.r0();
                    if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR0 = new Function2() { // from class: androidx.compose.foundation.layout.j0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return m0.e(f1VarK, function3, (androidx.compose.ui.layout.n3) obj, (androidx.compose.ui.unit.c) obj2);
                            }
                        };
                        h0VarA0.h0(objR0);
                    }
                    androidx.compose.ui.layout.k3.a(g0Var3, (Function2) objR0, h0VarA0, i12 & 14, 0);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                } else {
                    h0VarA0.E();
                    g0Var3 = g0Var2;
                    eVarC = eVar2;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    final androidx.compose.ui.g0 g0Var4 = g0Var3;
                    final androidx.compose.ui.e eVar3 = eVarC;
                    final boolean z12 = z11;
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.layout.k0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return m0.g(g0Var4, eVar3, z12, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= androidx.media3.exoplayer.i5.R0;
            z11 = z10;
            if ((i10 & 3072) == 0) {
            }
            if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        eVar2 = eVar;
        i13 = i11 & 4;
        if (i13 != 0) {
        }
        z11 = z10;
        if ((i10 & 3072) == 0) {
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 e(androidx.compose.ui.layout.f1 f1Var, final Function3 function3, androidx.compose.ui.layout.n3 n3Var, androidx.compose.ui.unit.c cVar) {
        final o0 o0Var = new o0(n3Var, cVar.x(), null);
        return f1Var.a(n3Var, n3Var.w6(Unit.f107790a, new androidx.compose.runtime.internal.z(-431986394, true, new Function2() { // from class: androidx.compose.foundation.layout.l0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return m0.f(function3, o0Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
            }
        })), cVar.x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 3474, key = -431986394, startOffset = 3455)
    @androidx.compose.runtime.q
    public static final Unit f(Function3 function3, o0 o0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-431986394, i10, -1, "androidx.compose.foundation.layout.BoxWithConstraints.<anonymous>.<anonymous>.<anonymous> (BoxWithConstraints.kt:66)");
            }
            function3.r(o0Var, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(androidx.compose.ui.g0 g0Var, androidx.compose.ui.e eVar, boolean z10, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        d(g0Var, eVar, z10, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}