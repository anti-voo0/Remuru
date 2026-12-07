package androidx.compose.material;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RadioButton.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u001aQ\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0016\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014\"\u0014\u0010\u001a\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014\"\u0014\u0010\u001c\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0014\"\u0014\u0010\u001e\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0014¨\u0006\u001f"}, d2 = {"", "selected", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/g0;", "modifier", "enabled", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/material/zg;", "colors", "c", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/zg;Landroidx/compose/runtime/h0;II)V", "", "a", "I", "RadioAnimationDuration", "Landroidx/compose/ui/unit/i;", "b", "F", "RadioButtonRippleRadius", "RadioButtonPadding", "d", "RadioButtonSize", "e", "RadioRadius", "f", "RadioButtonDotSize", "g", "RadioStrokeWidth", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRadioButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RadioButton.kt\nandroidx/compose/material/RadioButtonKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,223:1\n60#2:224\n60#2:236\n113#3:225\n113#3:232\n113#3:233\n113#3:234\n113#3:235\n113#3:237\n113#3:238\n1047#4,6:226\n*S KotlinDebug\n*F\n+ 1 RadioButton.kt\nandroidx/compose/material/RadioButtonKt\n*L\n84#1:224\n220#1:236\n84#1:225\n122#1:232\n217#1:233\n218#1:234\n219#1:235\n221#1:237\n222#1:238\n114#1:226,6\n*E\n"})
public final class dh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f16696a = 100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f16698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f16699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f16700e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f16702g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f16697b = 24;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f16701f = 12;

    static {
        float f10 = 2;
        f16698c = f10;
        float f11 = 20;
        f16699d = f11;
        f16700e = f11 / f10;
        f16702g = f10;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b1  */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v9 */
    @androidx.compose.runtime.internal.k0(endOffset = 5184, key = 1314435585, startOffset = 3420)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final boolean z10, @qd.m final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m zg zgVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z12;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        zg zgVar2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z13;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        boolean z14;
        androidx.compose.runtime.h0 h0Var2;
        int i15;
        zg zgVarA;
        androidx.compose.foundation.interaction.j jVar4;
        int i16;
        float f10;
        ?? r11;
        androidx.compose.ui.g0 g0Var5;
        int i17;
        androidx.compose.ui.g0 g0VarB;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1314435585);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        int i18 = i11 & 4;
        if (i18 != 0) {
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
                i14 = i11 & 16;
                if (i14 == 0) {
                    if ((i10 & 24576) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 16384 : 8192;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            zgVar2 = zgVar;
                            int i19 = h0VarA0.M(zgVar2) ? 131072 : 65536;
                            i12 |= i19;
                        } else {
                            zgVar2 = zgVar;
                        }
                        i12 |= i19;
                    } else {
                        zgVar2 = zgVar;
                    }
                    if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        z13 = z12;
                        jVar3 = jVar2;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            g0Var4 = i18 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            z14 = i13 != 0 ? true : z12;
                            androidx.compose.foundation.interaction.j jVar5 = i14 != 0 ? null : jVar2;
                            if ((i11 & 32) != 0) {
                                h0Var2 = h0VarA0;
                                i15 = i12 & (-458753);
                                zgVarA = ah.f16295a.a(0L, 0L, 0L, h0Var2, 3072, 7);
                            } else {
                                h0Var2 = h0VarA0;
                                i15 = i12;
                                zgVarA = zgVar2;
                            }
                            jVar4 = jVar5;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 32) != 0) {
                                i12 &= -458753;
                            }
                            i15 = i12;
                            g0Var4 = g0Var2;
                            z14 = z12;
                            jVar4 = jVar2;
                            h0Var2 = h0VarA0;
                            zgVarA = zgVar2;
                        }
                        h0Var2.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(1314435585, i15, -1, "androidx.compose.material.RadioButton (RadioButton.kt:80)");
                        }
                        if (z10) {
                            i16 = 2;
                            f10 = f16701f / 2;
                        } else {
                            i16 = 2;
                            f10 = 0;
                        }
                        int i20 = i16;
                        int i21 = i15;
                        h0VarA0 = h0Var2;
                        final androidx.compose.runtime.d9 d9VarD = androidx.compose.animation.core.f.d(f10, androidx.compose.animation.core.o.t(100, 0, null, 6, null), null, null, h0VarA0, 48, 12);
                        int i22 = i21 >> 9;
                        final androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarA = zgVarA.a(z14, z10, h0VarA0, ((i21 << 3) & org.objectweb.asm.w.Y1) | (i22 & 14) | (i22 & 896));
                        if (function0 != null) {
                            g0.a aVar = androidx.compose.ui.g0.O;
                            androidx.compose.ui.semantics.n.f35988b.getClass();
                            int i23 = androidx.compose.ui.semantics.n.f35992f;
                            androidx.compose.foundation.e4 e4VarH = jh.h(false, f16697b, 0L, 4, null);
                            androidx.compose.ui.semantics.n nVarJ = androidx.compose.ui.semantics.n.j(i23);
                            zgVar2 = zgVarA;
                            g0Var5 = g0Var4;
                            i17 = i20;
                            r11 = 0;
                            z13 = z14;
                            g0VarB = androidx.compose.foundation.selection.e.b(aVar, z10, jVar4, e4VarH, z13, nVarJ, function0);
                        } else {
                            zgVar2 = zgVarA;
                            r11 = 0;
                            g0Var5 = g0Var4;
                            z13 = z14;
                            i17 = i20;
                            g0VarB = androidx.compose.ui.g0.O;
                        }
                        androidx.compose.ui.g0 g0VarO = androidx.compose.foundation.layout.u9.o(androidx.compose.foundation.layout.d8.s(androidx.compose.foundation.layout.u9.H(g0Var5.w3(function0 != null ? ec.h(androidx.compose.ui.g0.O) : androidx.compose.ui.g0.O).w3(g0VarB), androidx.compose.ui.e.f31990a.i(), r11, i17, null), f16698c), f16699d);
                        boolean zM = h0VarA0.M(d9VarA) | h0VarA0.M(d9VarD);
                        Object objR0 = h0VarA0.r0();
                        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR0 = new Function1() { // from class: androidx.compose.material.bh
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return dh.d(d9VarA, d9VarD, (androidx.compose.ui.graphics.drawscope.f) obj);
                                }
                            };
                            h0VarA0.h0(objR0);
                        }
                        androidx.compose.foundation.q1.e(g0VarO, (Function1) objR0, h0VarA0, r11);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        jVar3 = jVar4;
                        g0Var3 = g0Var5;
                    }
                    final zg zgVar3 = zgVar2;
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.ch
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return dh.e(z10, function0, g0Var3, z13, jVar3, zgVar3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 24576;
                jVar2 = jVar;
                if ((196608 & i10) != 0) {
                }
                if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                }
                final zg zgVar32 = zgVar2;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            z12 = z11;
            i14 = i11 & 16;
            if (i14 == 0) {
            }
            jVar2 = jVar;
            if ((196608 & i10) != 0) {
            }
            if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
            }
            final zg zgVar322 = zgVar2;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z12 = z11;
        i14 = i11 & 16;
        if (i14 == 0) {
        }
        jVar2 = jVar;
        if ((196608 & i10) != 0) {
        }
        if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
        }
        final zg zgVar3222 = zgVar2;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(androidx.compose.runtime.d9 d9Var, androidx.compose.runtime.d9 d9Var2, androidx.compose.ui.graphics.drawscope.f fVar) {
        float fVa = fVar.va(f16702g);
        float f10 = fVa / 2;
        androidx.compose.ui.graphics.drawscope.f.X5(fVar, ((androidx.compose.ui.graphics.h2) d9Var.getValue()).M(), fVar.va(f16700e) - f10, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.n(fVa, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
        if (androidx.compose.ui.unit.i.f(((androidx.compose.ui.unit.i) d9Var2.getValue()).u(), 0) > 0) {
            androidx.compose.ui.graphics.drawscope.f.X5(fVar, ((androidx.compose.ui.graphics.h2) d9Var.getValue()).M(), fVar.va(((androidx.compose.ui.unit.i) d9Var2.getValue()).u()) - f10, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.m.f32414b, null, 0, 108, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(boolean z10, Function0 function0, androidx.compose.ui.g0 g0Var, boolean z11, androidx.compose.foundation.interaction.j jVar, zg zgVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        c(z10, function0, g0Var, z11, jVar, zgVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}