package androidx.compose.material;

import androidx.compose.runtime.h0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ExposedDropdownMenu.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u0004*\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJW\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/material/ka;", "", "<init>", "()V", "Landroidx/compose/ui/g0;", "", "matchTextFieldWidth", "h", "(Landroidx/compose/ui/g0;Z)Landroidx/compose/ui/g0;", "expanded", "Lkotlin/Function0;", "", "onDismissRequest", "modifier", "Landroidx/compose/foundation/m6;", "scrollState", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s0;", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "d", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/m6;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@ga
@SourceDebugExtension({"SMAP\nExposedDropdownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material/ExposedDropdownMenuBoxScope\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,671:1\n1047#2,6:672\n1047#2,6:678\n1047#2,6:685\n75#3:684\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material/ExposedDropdownMenuBoxScope\n*L\n197#1:672,6\n201#1:678,6\n204#1:685,6\n202#1:684\n*E\n"})
public abstract class ka {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f17918a = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(androidx.compose.runtime.e5 e5Var, androidx.compose.ui.unit.t tVar, androidx.compose.ui.unit.t tVar2) {
        e5Var.setValue(androidx.compose.ui.graphics.s5.b(id.v(tVar, tVar2)));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 9305, key = 1604457564, startOffset = 8968)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit f(androidx.compose.animation.core.y1 y1Var, androidx.compose.runtime.e5 e5Var, androidx.compose.foundation.m6 m6Var, ka kaVar, androidx.compose.ui.g0 g0Var, Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1604457564, i10, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.kt:211)");
            }
            id.i(y1Var, e5Var, m6Var, i(kaVar, g0Var, false, 1, null), function3, h0Var, androidx.compose.animation.core.y1.f7022e | 48, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(ka kaVar, boolean z10, Function0 function0, androidx.compose.ui.g0 g0Var, androidx.compose.foundation.m6 m6Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        kaVar.d(z10, function0, g0Var, m6Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    public static /* synthetic */ androidx.compose.ui.g0 i(ka kaVar, androidx.compose.ui.g0 g0Var, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exposedDropdownSize");
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return kaVar.h(g0Var, z10);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01b1  */
    @androidx.compose.runtime.internal.k0(endOffset = 9321, key = -1576205770, startOffset = 7576)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(final boolean z10, @qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.foundation.m6 m6Var, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        Function0<Unit> function02;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.foundation.m6 m6Var2;
        Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.foundation.m6 m6Var3;
        androidx.compose.runtime.o7 o7VarC0;
        final androidx.compose.foundation.m6 m6VarF;
        Object objR0;
        h0.a aVar;
        final androidx.compose.animation.core.y1 y1Var;
        Object objR02;
        Object objR03;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1576205770);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            function02 = function0;
            i12 |= h0VarA0.t0(function02) ? 32 : 16;
        } else {
            function02 = function0;
        }
        int i13 = i11 & 4;
        if (i13 == 0) {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            if ((i10 & 3072) != 0) {
                if ((i11 & 8) == 0) {
                    m6Var2 = m6Var;
                    int i14 = h0VarA0.M(m6Var2) ? 2048 : 1024;
                    i12 |= i14;
                } else {
                    m6Var2 = m6Var;
                }
                i12 |= i14;
            } else {
                m6Var2 = m6Var;
            }
            if ((i10 & 24576) != 0) {
                function32 = function3;
                i12 |= h0VarA0.t0(function32) ? 16384 : 8192;
            } else {
                function32 = function3;
            }
            if ((196608 & i10) == 0) {
                i12 |= h0VarA0.M(this) ? 131072 : 65536;
            }
            if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
                m6Var3 = m6Var2;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var4 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        g0Var3 = g0Var4;
                        m6VarF = androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1);
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-1576205770, i12, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:186)");
                        }
                        objR0 = h0VarA0.r0();
                        aVar = androidx.compose.runtime.h0.f30440a;
                        if (objR0 == aVar.a()) {
                            objR0 = new androidx.compose.animation.core.y1(Boolean.FALSE);
                            h0VarA0.h0(objR0);
                        }
                        y1Var = (androidx.compose.animation.core.y1) objR0;
                        y1Var.f(Boolean.valueOf(z10));
                        if (!((Boolean) y1Var.a()).booleanValue() || ((Boolean) y1Var.b()).booleanValue()) {
                            h0VarA0.N(132200795);
                            objR02 = h0VarA0.r0();
                            if (objR02 == aVar.a()) {
                                androidx.compose.ui.graphics.s5.f32902b.getClass();
                                objR02 = androidx.compose.runtime.y8.g(androidx.compose.ui.graphics.s5.b(androidx.compose.ui.graphics.s5.f32903c), null, 2, null);
                                h0VarA0.h0(objR02);
                            }
                            final androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR02;
                            androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                            androidx.compose.ui.unit.k.f37240b.getClass();
                            long j10 = androidx.compose.ui.unit.k.f37241c;
                            objR03 = h0VarA0.r0();
                            if (objR03 == aVar.a()) {
                                objR03 = new Function2() { // from class: androidx.compose.material.ha
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return ka.e(e5Var, (androidx.compose.ui.unit.t) obj, (androidx.compose.ui.unit.t) obj2);
                                    }
                                };
                                h0VarA0.h0(objR03);
                            }
                            final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33 = function32;
                            androidx.compose.material.internal.n.k(function02, new z9(j10, eVar, (Function2) objR03, null), androidx.compose.runtime.internal.a0.e(1604457564, true, new Function2() { // from class: androidx.compose.material.ia
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ka.f(y1Var, e5Var, m6VarF, this, g0Var3, function33, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            }, h0VarA0, 54), h0VarA0, ((i12 >> 3) & 14) | androidx.media3.exoplayer.i5.R0, 0);
                            h0VarA0.J();
                        } else {
                            h0VarA0.N(133078188);
                            h0VarA0.J();
                        }
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        m6Var3 = m6VarF;
                    } else {
                        g0Var3 = g0Var4;
                    }
                } else {
                    h0VarA0.E();
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                    }
                    g0Var3 = g0Var2;
                }
                m6VarF = m6Var2;
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                objR0 = h0VarA0.r0();
                aVar = androidx.compose.runtime.h0.f30440a;
                if (objR0 == aVar.a()) {
                }
                y1Var = (androidx.compose.animation.core.y1) objR0;
                y1Var.f(Boolean.valueOf(z10));
                if (((Boolean) y1Var.a()).booleanValue()) {
                    h0VarA0.N(132200795);
                    objR02 = h0VarA0.r0();
                    if (objR02 == aVar.a()) {
                    }
                    final androidx.compose.runtime.e5 e5Var2 = (androidx.compose.runtime.e5) objR02;
                    androidx.compose.ui.unit.e eVar2 = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                    androidx.compose.ui.unit.k.f37240b.getClass();
                    long j102 = androidx.compose.ui.unit.k.f37241c;
                    objR03 = h0VarA0.r0();
                    if (objR03 == aVar.a()) {
                    }
                    final Function3 function332 = function32;
                    androidx.compose.material.internal.n.k(function02, new z9(j102, eVar2, (Function2) objR03, null), androidx.compose.runtime.internal.a0.e(1604457564, true, new Function2() { // from class: androidx.compose.material.ia
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ka.f(y1Var, e5Var2, m6VarF, this, g0Var3, function332, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    }, h0VarA0, 54), h0VarA0, ((i12 >> 3) & 14) | androidx.media3.exoplayer.i5.R0, 0);
                    h0VarA0.J();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    m6Var3 = m6VarF;
                }
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                final androidx.compose.ui.g0 g0Var5 = g0Var3;
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.ja
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ka.g(this.f17802a, z10, function0, g0Var5, m6Var3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= androidx.media3.exoplayer.i5.R0;
        g0Var2 = g0Var;
        if ((i10 & 3072) != 0) {
        }
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) == 0) {
        }
        if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    @qd.l
    public abstract androidx.compose.ui.g0 h(@qd.l androidx.compose.ui.g0 g0Var, boolean z10);
}