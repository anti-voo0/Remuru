package androidx.compose.material;

import androidx.compose.runtime.h0;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidMenu.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001aa\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001ak\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\n\u001a\u00020\t2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001ae\u0010\u001d\u001a\u00020\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\"\u001a\u0010#\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"", "expanded", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/unit/k;", "offset", "Landroidx/compose/ui/window/w;", "properties", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s0;", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "g", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;JLandroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/m6;", "scrollState", "f", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/m6;Landroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "onClick", "enabled", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/layout/f9;", "h", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "a", "Landroidx/compose/ui/window/w;", "n", "()Landroidx/compose/ui/window/w;", "DefaultMenuProperties", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidMenu.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidMenu.android.kt\nandroidx/compose/material/AndroidMenu_androidKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,123:1\n113#2:124\n188#2:125\n113#2:129\n188#2:130\n53#3,3:126\n53#3,3:131\n1047#4,6:134\n1047#4,6:140\n1047#4,6:147\n75#5:146\n*S KotlinDebug\n*F\n+ 1 AndroidMenu.android.kt\nandroidx/compose/material/AndroidMenu_androidKt\n*L\n53#1:124\n53#1:125\n123#1:129\n123#1:130\n53#1:126,3\n123#1:131,3\n77#1:134,6\n81#1:140,6\n84#1:147,6\n82#1:146\n*E\n"})
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.window.w f17897a = new androidx.compose.ui.window.w(true, false, false, false, 14, (DefaultConstructorMarker) null);

    /* JADX WARN: Removed duplicated region for block: B:101:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0138  */
    @androidx.compose.runtime.internal.k0(endOffset = 3711, key = 1275450738, startOffset = 2468)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(final boolean z10, @qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, long j10, @qd.m androidx.compose.foundation.m6 m6Var, @qd.m androidx.compose.ui.window.w wVar, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        long jFloatToRawIntBits;
        androidx.compose.foundation.m6 m6VarF;
        int i14;
        androidx.compose.ui.window.w wVar2;
        int i15;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.foundation.m6 m6Var2;
        final androidx.compose.ui.window.w wVar3;
        androidx.compose.runtime.o7 o7VarC0;
        int i16;
        int i17;
        androidx.compose.ui.window.w wVar4;
        final androidx.compose.ui.g0 g0Var4;
        final androidx.compose.foundation.m6 m6Var3;
        Object objR0;
        h0.a aVar;
        final androidx.compose.animation.core.y1 y1Var;
        Object objR02;
        Object objR03;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1275450738);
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
                    jFloatToRawIntBits = j10;
                    i12 |= h0VarA0.U(jFloatToRawIntBits) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        m6VarF = m6Var;
                        int i19 = h0VarA0.M(m6VarF) ? 16384 : 8192;
                        i12 |= i19;
                    } else {
                        m6VarF = m6Var;
                    }
                    i12 |= i19;
                } else {
                    m6VarF = m6Var;
                }
                i14 = i11 & 32;
                if (i14 == 0) {
                    if ((196608 & i10) == 0) {
                        wVar2 = wVar;
                        i12 |= h0VarA0.M(wVar2) ? 131072 : 65536;
                    }
                    if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                    }
                    i15 = i12;
                    if (h0VarA0.r((i12 & 599187) == 599186, i15 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        m6Var2 = m6VarF;
                        wVar3 = wVar2;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i18 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if (i13 != 0) {
                                float f10 = 0;
                                i16 = -57345;
                                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f10)) & 4294967295L) | (((long) Float.floatToRawIntBits(f10)) << 32);
                            } else {
                                i16 = -57345;
                            }
                            if ((i11 & 16) != 0) {
                                m6VarF = androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1);
                                i17 = i15 & i16;
                            } else {
                                i17 = i15;
                            }
                            if (i14 != 0) {
                                wVar4 = f17897a;
                                g0Var4 = g0Var2;
                                m6Var3 = m6VarF;
                            } else {
                                g0Var4 = g0Var2;
                                m6Var3 = m6VarF;
                                wVar4 = wVar2;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1275450738, i17, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:75)");
                            }
                            objR0 = h0VarA0.r0();
                            aVar = androidx.compose.runtime.h0.f30440a;
                            if (objR0 == aVar.a()) {
                                objR0 = new androidx.compose.animation.core.y1(Boolean.FALSE);
                                h0VarA0.h0(objR0);
                            }
                            y1Var = (androidx.compose.animation.core.y1) objR0;
                            y1Var.f(Boolean.valueOf(z10));
                            if (((Boolean) y1Var.a()).booleanValue() || ((Boolean) y1Var.b()).booleanValue()) {
                                h0VarA0.N(-622294666);
                                objR02 = h0VarA0.r0();
                                if (objR02 == aVar.a()) {
                                    androidx.compose.ui.graphics.s5.f32902b.getClass();
                                    objR02 = androidx.compose.runtime.y8.g(androidx.compose.ui.graphics.s5.b(androidx.compose.ui.graphics.s5.f32903c), null, 2, null);
                                    h0VarA0.h0(objR02);
                                }
                                final androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR02;
                                androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                                objR03 = h0VarA0.r0();
                                if (objR03 == aVar.a()) {
                                    objR03 = new Function2() { // from class: androidx.compose.material.g0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return k0.j(e5Var, (androidx.compose.ui.unit.t) obj, (androidx.compose.ui.unit.t) obj2);
                                        }
                                    };
                                    h0VarA0.h0(objR03);
                                }
                                androidx.compose.ui.window.c.a(new z9(jFloatToRawIntBits, eVar, (Function2) objR03, null), function0, wVar4, androidx.compose.runtime.internal.a0.e(1788768427, true, new Function2() { // from class: androidx.compose.material.h0
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return k0.k(y1Var, e5Var, m6Var3, g0Var4, function3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                }, h0VarA0, 54), h0VarA0, (i17 & org.objectweb.asm.w.Y1) | 3072 | ((i17 >> 9) & 896), 0);
                                h0VarA0.J();
                            } else {
                                h0VarA0.N(-621500880);
                                h0VarA0.J();
                            }
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            wVar3 = wVar4;
                            m6Var2 = m6Var3;
                            g0Var3 = g0Var4;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 16) != 0) {
                                i17 = i15 & (-57345);
                                g0Var4 = g0Var2;
                                m6Var3 = m6VarF;
                                wVar4 = wVar2;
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
                                    h0VarA0.N(-622294666);
                                    objR02 = h0VarA0.r0();
                                    if (objR02 == aVar.a()) {
                                    }
                                    final androidx.compose.runtime.e5 e5Var2 = (androidx.compose.runtime.e5) objR02;
                                    androidx.compose.ui.unit.e eVar2 = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                                    objR03 = h0VarA0.r0();
                                    if (objR03 == aVar.a()) {
                                    }
                                    androidx.compose.ui.window.c.a(new z9(jFloatToRawIntBits, eVar2, (Function2) objR03, null), function0, wVar4, androidx.compose.runtime.internal.a0.e(1788768427, true, new Function2() { // from class: androidx.compose.material.h0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return k0.k(y1Var, e5Var2, m6Var3, g0Var4, function3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    }, h0VarA0, 54), h0VarA0, (i17 & org.objectweb.asm.w.Y1) | 3072 | ((i17 >> 9) & 896), 0);
                                    h0VarA0.J();
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    wVar3 = wVar4;
                                    m6Var2 = m6Var3;
                                    g0Var3 = g0Var4;
                                }
                            } else {
                                g0Var4 = g0Var2;
                                m6Var3 = m6VarF;
                                wVar4 = wVar2;
                                i17 = i15;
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
                                }
                            }
                        }
                    }
                    final long j11 = jFloatToRawIntBits;
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.i0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return k0.l(z10, function0, g0Var3, j11, m6Var2, wVar3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= n.c.f61245m;
                wVar2 = wVar;
                if ((i10 & 1572864) == 0) {
                }
                i15 = i12;
                if (h0VarA0.r((i12 & 599187) == 599186, i15 & 1)) {
                }
                final long j112 = jFloatToRawIntBits;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            jFloatToRawIntBits = j10;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 == 0) {
            }
            wVar2 = wVar;
            if ((i10 & 1572864) == 0) {
            }
            i15 = i12;
            if (h0VarA0.r((i12 & 599187) == 599186, i15 & 1)) {
            }
            final long j1122 = jFloatToRawIntBits;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        jFloatToRawIntBits = j10;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 == 0) {
        }
        wVar2 = wVar;
        if ((i10 & 1572864) == 0) {
        }
        i15 = i12;
        if (h0VarA0.r((i12 & 599187) == 599186, i15 & 1)) {
        }
        final long j11222 = jFloatToRawIntBits;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 2447, key = -2042390678, startOffset = 1914)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced by a DropdownMenu function with a ScrollState parameter", replaceWith = @ReplaceWith(expression = "DropdownMenu(expanded,onDismissRequest, modifier, offset, rememberScrollState(), properties, content)", imports = {"androidx.compose.foundation.rememberScrollState"}))
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(final boolean z10, final Function0 function0, androidx.compose.ui.g0 g0Var, long j10, androidx.compose.ui.window.w wVar, final Function3 function3, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        int i14;
        Function3 function32;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.h0 h0Var2;
        final long j11;
        final androidx.compose.ui.window.w wVar2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0Var3;
        long jFloatToRawIntBits;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2042390678);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        int i15 = i11 & 4;
        if (i15 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                i12 |= h0VarA0.U(j10) ? 2048 : 1024;
            }
            i14 = i11 & 16;
            if (i14 != 0) {
                if ((i10 & 24576) == 0) {
                    i12 |= h0VarA0.M(wVar) ? 16384 : 8192;
                }
                if ((196608 & i10) == 0) {
                    function32 = function3;
                    i12 |= h0VarA0.t0(function32) ? 131072 : 65536;
                } else {
                    function32 = function3;
                }
                int i16 = 0;
                if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
                    androidx.compose.ui.g0 g0Var4 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if (i13 != 0) {
                        float f10 = 0;
                        h0Var3 = h0VarA0;
                        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f10)) & 4294967295L) | (((long) Float.floatToRawIntBits(f10)) << 32);
                        i16 = 0;
                    } else {
                        h0Var3 = h0VarA0;
                        jFloatToRawIntBits = j10;
                    }
                    androidx.compose.ui.window.w wVar3 = i14 != 0 ? new androidx.compose.ui.window.w(true, false, false, false, 14, (DefaultConstructorMarker) null) : wVar;
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(-2042390678, i12, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:56)");
                    }
                    int i17 = i16;
                    androidx.compose.foundation.m6 m6VarF = androidx.compose.foundation.b6.f(i17, h0Var3, i17, 1);
                    int i18 = i12 & 8190;
                    int i19 = i12 << 3;
                    f(z10, function0, g0Var4, jFloatToRawIntBits, m6VarF, wVar3, function32, h0Var3, i18 | (458752 & i19) | (i19 & 3670016), 0);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    h0Var2 = h0Var3;
                    g0Var3 = g0Var4;
                    j11 = jFloatToRawIntBits;
                    wVar2 = wVar3;
                } else {
                    h0VarA0.E();
                    g0Var3 = g0Var2;
                    h0Var2 = h0VarA0;
                    j11 = j10;
                    wVar2 = wVar;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.j0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return k0.m(z10, function0, g0Var3, j11, wVar2, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 24576;
            if ((196608 & i10) == 0) {
            }
            int i162 = 0;
            if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        if ((196608 & i10) == 0) {
        }
        int i1622 = 0;
        if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 4130, key = 670540513, startOffset = 3732)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        int i14;
        int i15;
        final androidx.compose.foundation.layout.g8 g8Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(670540513);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        i12 |= h0VarA0.M(g8Var) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 != 0) {
                        if ((i10 & 24576) == 0) {
                            i12 |= h0VarA0.M(jVar) ? 16384 : 8192;
                        }
                        if ((196608 & i10) == 0) {
                            i12 |= h0VarA0.t0(function3) ? 131072 : 65536;
                        }
                        if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
                            androidx.compose.ui.g0 g0Var4 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            boolean z13 = i13 != 0 ? true : z11;
                            androidx.compose.foundation.layout.g8 g8VarA = i14 != 0 ? zc.f20088a.a() : g8Var;
                            androidx.compose.foundation.interaction.j jVar3 = i15 != 0 ? null : jVar;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(670540513, i12, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:112)");
                            }
                            id.q(function0, g0Var4, z13, g8VarA, jVar3, function3, h0VarA0, i12 & 524286, 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            z12 = z13;
                            g8Var2 = g8VarA;
                            jVar2 = jVar3;
                        } else {
                            h0VarA0.E();
                            g8Var2 = g8Var;
                            g0Var3 = g0Var2;
                            z12 = z11;
                            jVar2 = jVar;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.f0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return k0.i(function0, g0Var3, z12, g8Var2, jVar2, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 24576;
                    if ((196608 & i10) == 0) {
                    }
                    if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i15 = i11 & 16;
                if (i15 != 0) {
                }
                if ((196608 & i10) == 0) {
                }
                if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            z11 = z10;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            i15 = i11 & 16;
            if (i15 != 0) {
            }
            if ((196608 & i10) == 0) {
            }
            if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        z11 = z10;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        i15 = i11 & 16;
        if (i15 != 0) {
        }
        if ((196608 & i10) == 0) {
        }
        if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.interaction.j jVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        h(function0, g0Var, z10, g8Var, jVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(androidx.compose.runtime.e5 e5Var, androidx.compose.ui.unit.t tVar, androidx.compose.ui.unit.t tVar2) {
        e5Var.setValue(androidx.compose.ui.graphics.s5.b(id.v(tVar, tVar2)));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 3703, key = 1788768427, startOffset = 3420)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit k(androidx.compose.animation.core.y1 y1Var, androidx.compose.runtime.e5 e5Var, androidx.compose.foundation.m6 m6Var, androidx.compose.ui.g0 g0Var, Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1788768427, i10, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:92)");
            }
            id.i(y1Var, e5Var, m6Var, g0Var, function3, h0Var, androidx.compose.animation.core.y1.f7022e | 48, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(boolean z10, Function0 function0, androidx.compose.ui.g0 g0Var, long j10, androidx.compose.foundation.m6 m6Var, androidx.compose.ui.window.w wVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        f(z10, function0, g0Var, j10, m6Var, wVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(boolean z10, Function0 function0, androidx.compose.ui.g0 g0Var, long j10, androidx.compose.ui.window.w wVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        g(z10, function0, g0Var, j10, wVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.ui.window.w n() {
        return f17897a;
    }
}