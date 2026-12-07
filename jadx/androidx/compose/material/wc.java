package androidx.compose.material;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MaterialTheme.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a@\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/material/a6;", "colors", "Landroidx/compose/material/rq;", "typography", "Landroidx/compose/material/li;", "shapes", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "d", "(Landroidx/compose/material/a6;Landroidx/compose/material/rq;Landroidx/compose/material/li;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaterialTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material/MaterialThemeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1047#2,6:113\n1#3:119\n*S KotlinDebug\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material/MaterialThemeKt\n*L\n65#1:113,6\n*E\n"})
public final class wc {
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0177  */
    @androidx.compose.runtime.internal.k0(endOffset = 3733, key = 53836214, startOffset = 2700)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(@qd.m a6 a6Var, @qd.m rq rqVar, @qd.m li liVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        a6 a6VarA;
        int i12;
        final rq rqVarC;
        li liVarB;
        a6 a6Var2;
        Object objR0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(53836214);
        if ((i10 & 6) == 0) {
            if ((i11 & 1) == 0) {
                a6VarA = a6Var;
                int i13 = h0VarA0.M(a6VarA) ? 4 : 2;
                i12 = i13 | i10;
            } else {
                a6VarA = a6Var;
            }
            i12 = i13 | i10;
        } else {
            a6VarA = a6Var;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                rqVarC = rqVar;
                int i14 = h0VarA0.M(rqVarC) ? 32 : 16;
                i12 |= i14;
            } else {
                rqVarC = rqVar;
            }
            i12 |= i14;
        } else {
            rqVarC = rqVar;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            if ((i11 & 4) == 0) {
                liVarB = liVar;
                int i15 = h0VarA0.M(liVarB) ? 256 : 128;
                i12 |= i15;
            } else {
                liVarB = liVar;
            }
            i12 |= i15;
        } else {
            liVarB = liVar;
        }
        if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.t0(function2) ? 2048 : 1024;
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            h0VarA0.u0();
            if ((i10 & 1) == 0 || h0VarA0.H()) {
                if ((i11 & 1) != 0) {
                    a6VarA = sc.f19294a.a(h0VarA0, 6);
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    rqVarC = sc.f19294a.c(h0VarA0, 6);
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    liVarB = sc.f19294a.b(h0VarA0, 6);
                    i12 &= -897;
                }
                a6Var2 = a6VarA;
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(53836214, i12, -1, "androidx.compose.material.MaterialTheme (MaterialTheme.kt:62)");
                }
                objR0 = h0VarA0.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = a6.b(a6Var2, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, false, 8191, null);
                    h0VarA0.h0(objR0);
                }
                a6 a6Var3 = (a6) objR0;
                c6.k(a6Var3, a6Var2);
                androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{c6.g().e(a6Var3), c7.c().e(Float.valueOf(a7.f16251a.c(h0VarA0, 6))), androidx.compose.foundation.a4.d().e(jh.h(false, 0.0f, 0L, 7, null)), ni.c().e(liVarB), androidx.compose.foundation.text.selection.x5.c().e(rc.e(a6Var3, h0VarA0, 0)), tq.f().e(rqVarC)}, androidx.compose.runtime.internal.a0.e(496803446, true, new Function2() { // from class: androidx.compose.material.tc
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return wc.e(rqVarC, function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                }, h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0VarA0.E();
                if ((i11 & 1) != 0) {
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
                a6Var2 = a6VarA;
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                objR0 = h0VarA0.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                }
                a6 a6Var32 = (a6) objR0;
                c6.k(a6Var32, a6Var2);
                androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{c6.g().e(a6Var32), c7.c().e(Float.valueOf(a7.f16251a.c(h0VarA0, 6))), androidx.compose.foundation.a4.d().e(jh.h(false, 0.0f, 0L, 7, null)), ni.c().e(liVarB), androidx.compose.foundation.text.selection.x5.c().e(rc.e(a6Var32, h0VarA0, 0)), tq.f().e(rqVarC)}, androidx.compose.runtime.internal.a0.e(496803446, true, new Function2() { // from class: androidx.compose.material.tc
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return wc.e(rqVarC, function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                }, h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
                if (androidx.compose.runtime.j0.G()) {
                }
            }
        } else {
            h0VarA0.E();
            a6Var2 = a6VarA;
        }
        final rq rqVar2 = rqVarC;
        final li liVar2 = liVarB;
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            final a6 a6Var4 = a6Var2;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.uc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return wc.g(a6Var4, rqVar2, liVar2, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 3731, key = 496803446, startOffset = 3638)
    @androidx.compose.runtime.q
    public static final Unit e(rq rqVar, final Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(496803446, i10, -1, "androidx.compose.material.MaterialTheme.<anonymous> (MaterialTheme.kt:80)");
            }
            hq.l(rqVar.c(), androidx.compose.runtime.internal.a0.e(905505767, true, new Function2() { // from class: androidx.compose.material.vc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return wc.f(function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 3725, key = 905505767, startOffset = 3691)
    @androidx.compose.runtime.q
    public static final Unit f(Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(905505767, i10, -1, "androidx.compose.material.MaterialTheme.<anonymous>.<anonymous> (MaterialTheme.kt:80)");
            }
            yc.b(function2, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(a6 a6Var, rq rqVar, li liVar, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        d(a6Var, rqVar, liVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}