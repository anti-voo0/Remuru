package androidx.compose.material3;

import androidx.compose.ui.g0;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RadioButton.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aQ\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010\"\u0014\u0010\u0014\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010¨\u0006\u0015"}, d2 = {"", "selected", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/g0;", "modifier", "enabled", "Landroidx/compose/material3/rs;", "colors", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "c", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/rs;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/unit/i;", "a", "F", "RadioButtonPadding", "b", "RadioButtonDotSize", "RadioStrokeWidth", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRadioButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RadioButton.kt\nandroidx/compose/material3/RadioButtonKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,267:1\n60#2:268\n60#2:270\n60#2:277\n113#3:269\n113#3:278\n113#3:279\n113#3:280\n113#3:281\n1282#4,6:271\n*S KotlinDebug\n*F\n+ 1 RadioButton.kt\nandroidx/compose/material3/RadioButtonKt\n*L\n84#1:268\n97#1:270\n120#1:277\n84#1:269\n123#1:278\n264#1:279\n265#1:280\n266#1:281\n115#1:271,6\n*E\n"})
public final class vs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f28269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f28270b = 12;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f28271c;

    static {
        float f10 = 2;
        f28269a = f10;
        f28271c = f10;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0116  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean, int] */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final boolean z10, @qd.m final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m rs rsVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z12;
        rs rsVarA;
        int i14;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z13;
        final rs rsVar2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.foundation.interaction.j jVar3;
        int i15;
        boolean z14;
        rs rsVar3;
        final androidx.compose.runtime.d9 d9VarD;
        final androidx.compose.runtime.d9 d9VarG;
        ?? r10;
        androidx.compose.ui.g0 g0Var5;
        rs rsVar4;
        androidx.compose.ui.g0 g0VarB;
        boolean zM;
        Object objR0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(408580840);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        int i16 = i11 & 4;
        if (i16 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z12 = z11;
                    i12 |= h0VarA0.P(z12) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        rsVarA = rsVar;
                        int i17 = h0VarA0.M(rsVarA) ? 16384 : 8192;
                        i12 |= i17;
                    } else {
                        rsVarA = rsVar;
                    }
                    i12 |= i17;
                } else {
                    rsVarA = rsVar;
                }
                i14 = i11 & 32;
                if (i14 == 0) {
                    if ((196608 & i10) == 0) {
                        i12 |= h0VarA0.M(jVar) ? 131072 : 65536;
                    }
                    if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                        h0VarA0.E();
                        jVar2 = jVar;
                        g0Var3 = g0Var2;
                        z13 = z12;
                        rsVar2 = rsVarA;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            g0Var4 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if (i13 != 0) {
                                z12 = true;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                rsVarA = ss.f27235a.a(h0VarA0, 6);
                            }
                            if (i14 != 0) {
                                i15 = i12;
                                z14 = z12;
                                rsVar3 = rsVarA;
                                jVar3 = null;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(408580840, i15, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:80)");
                                }
                                d9VarD = androidx.compose.animation.core.f.d(!z10 ? f28270b / 2 : 0, jm.b(c0.h1.FastSpatial, h0VarA0, 6), null, null, h0VarA0, 0, 12);
                                d9VarG = rsVar3.g(z14, z10, h0VarA0, ((i15 >> 6) & 896) | ((i15 >> 9) & 14) | ((i15 << 3) & org.objectweb.asm.w.Y1));
                                if (function0 == null) {
                                    g0.a aVar = androidx.compose.ui.g0.O;
                                    androidx.compose.ui.semantics.n.f35988b.getClass();
                                    int i18 = androidx.compose.ui.semantics.n.f35992f;
                                    androidx.compose.foundation.e4 e4VarE = ht.e(false, c0.d2.f66918a.h() / 2, 0L, 4, null);
                                    androidx.compose.ui.semantics.n nVarJ = androidx.compose.ui.semantics.n.j(i18);
                                    g0Var5 = g0Var4;
                                    z13 = z14;
                                    rsVar4 = rsVar3;
                                    r10 = 0;
                                    g0VarB = androidx.compose.foundation.selection.e.b(aVar, z10, jVar3, e4VarE, z13, nVarJ, function0);
                                } else {
                                    r10 = 0;
                                    g0Var5 = g0Var4;
                                    rsVar4 = rsVar3;
                                    z13 = z14;
                                    g0VarB = androidx.compose.ui.g0.O;
                                }
                                androidx.compose.ui.g0 g0VarO = androidx.compose.foundation.layout.u9.o(androidx.compose.foundation.layout.d8.s(androidx.compose.foundation.layout.u9.H(g0Var5.w3(function0 == null ? xi.j(androidx.compose.ui.g0.O) : androidx.compose.ui.g0.O).w3(g0VarB), androidx.compose.ui.e.f31990a.i(), r10, 2, null), f28269a), c0.d2.f66918a.c());
                                zM = h0VarA0.M(d9VarG) | h0VarA0.M(d9VarD);
                                objR0 = h0VarA0.r0();
                                if (!zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = new Function1() { // from class: androidx.compose.material3.ts
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return vs.d(d9VarG, d9VarD, (androidx.compose.ui.graphics.drawscope.f) obj);
                                        }
                                    };
                                    h0VarA0.h0(objR0);
                                }
                                androidx.compose.foundation.q1.e(g0VarO, (Function1) objR0, h0VarA0, r10);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                jVar2 = jVar3;
                                rsVar2 = rsVar4;
                                g0Var3 = g0Var5;
                            } else {
                                jVar3 = jVar;
                                i15 = i12;
                            }
                        } else {
                            h0VarA0.E();
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                            }
                            jVar3 = jVar;
                            i15 = i12;
                            g0Var4 = g0Var2;
                        }
                        z14 = z12;
                        rsVar3 = rsVarA;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        d9VarD = androidx.compose.animation.core.f.d(!z10 ? f28270b / 2 : 0, jm.b(c0.h1.FastSpatial, h0VarA0, 6), null, null, h0VarA0, 0, 12);
                        d9VarG = rsVar3.g(z14, z10, h0VarA0, ((i15 >> 6) & 896) | ((i15 >> 9) & 14) | ((i15 << 3) & org.objectweb.asm.w.Y1));
                        if (function0 == null) {
                        }
                        androidx.compose.ui.g0 g0VarO2 = androidx.compose.foundation.layout.u9.o(androidx.compose.foundation.layout.d8.s(androidx.compose.foundation.layout.u9.H(g0Var5.w3(function0 == null ? xi.j(androidx.compose.ui.g0.O) : androidx.compose.ui.g0.O).w3(g0VarB), androidx.compose.ui.e.f31990a.i(), r10, 2, null), f28269a), c0.d2.f66918a.c());
                        zM = h0VarA0.M(d9VarG) | h0VarA0.M(d9VarD);
                        objR0 = h0VarA0.r0();
                        if (!zM) {
                            objR0 = new Function1() { // from class: androidx.compose.material3.ts
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return vs.d(d9VarG, d9VarD, (androidx.compose.ui.graphics.drawscope.f) obj);
                                }
                            };
                            h0VarA0.h0(objR0);
                            androidx.compose.foundation.q1.e(g0VarO2, (Function1) objR0, h0VarA0, r10);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            jVar2 = jVar3;
                            rsVar2 = rsVar4;
                            g0Var3 = g0Var5;
                        }
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.us
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return vs.e(z10, function0, g0Var3, z13, rsVar2, jVar2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= n.c.f61245m;
                if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            z12 = z11;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 == 0) {
            }
            if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z12 = z11;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 == 0) {
        }
        if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(androidx.compose.runtime.d9 d9Var, androidx.compose.runtime.d9 d9Var2, androidx.compose.ui.graphics.drawscope.f fVar) {
        float fVa = fVar.va(f28271c);
        float f10 = 2;
        float f11 = fVa / f10;
        androidx.compose.ui.graphics.drawscope.f.X5(fVar, ((androidx.compose.ui.graphics.h2) d9Var.getValue()).M(), fVar.va(c0.d2.f66918a.c() / f10) - f11, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.n(fVa, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
        if (androidx.compose.ui.unit.i.f(((androidx.compose.ui.unit.i) d9Var2.getValue()).u(), 0) > 0) {
            androidx.compose.ui.graphics.drawscope.f.X5(fVar, ((androidx.compose.ui.graphics.h2) d9Var.getValue()).M(), fVar.va(((androidx.compose.ui.unit.i) d9Var2.getValue()).u()) - f11, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.m.f32414b, null, 0, 108, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(boolean z10, Function0 function0, androidx.compose.ui.g0 g0Var, boolean z11, rs rsVar, androidx.compose.foundation.interaction.j jVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        c(z10, function0, g0Var, z11, rsVar, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}