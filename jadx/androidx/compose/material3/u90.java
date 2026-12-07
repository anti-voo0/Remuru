package androidx.compose.material3;

import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Tooltip.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u001al\u0010\u0011\u001a\u00020\u000e*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001av\u0010\u0014\u001a\u00020\u000e*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0090\u0001\u0010\u001b\u001a\u00020\u000e*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0002\b\u000f2\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0002\b\u000f2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u009a\u0001\u0010\u001d\u001a\u00020\u000e*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0002\b\u000f2\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0002\b\u000f2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroidx/compose/material3/l90;", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/unit/m;", "caretSize", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "contentColor", "containerColor", "Landroidx/compose/ui/unit/i;", "tonalElevation", "shadowElevation", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "f", "(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "maxWidth", "e", "(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "title", "action", "Landroidx/compose/material3/dt;", "colors", "text", "j", "(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "i", "(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JFLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTooltip.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.android.kt\nandroidx/compose/material3/Tooltip_androidKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,216:1\n113#2:217\n113#2:218\n113#2:219\n113#2:220\n*S KotlinDebug\n*F\n+ 1 Tooltip.android.kt\nandroidx/compose/material3/Tooltip_androidKt\n*L\n58#1:217\n59#1:218\n102#1:219\n103#1:220\n*E\n"})
public final class u90 {
    /* JADX WARN: Removed duplicated region for block: B:103:0x011d A[PHI: r19
      0x011d: PHI (r19v9 int) = (r19v4 int), (r19v6 int), (r19v7 int) binds: [B:102:0x011b, B:110:0x0131, B:109:0x012e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0102  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @af
    @JvmName(name = "PlainTooltip")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility.")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(final l90 l90Var, androidx.compose.ui.g0 g0Var, long j10, float f10, androidx.compose.ui.graphics.j5 j5Var, long j11, long j12, float f11, float f12, final Function2 function2, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        long j13;
        int i13;
        float f13;
        androidx.compose.ui.graphics.j5 j5Var2;
        long j14;
        int i14;
        int i15;
        final float f14;
        int i16;
        int i17;
        int i18;
        final androidx.compose.ui.g0 g0Var3;
        final long j15;
        final float f15;
        final androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.runtime.h0 h0Var2;
        final long j16;
        final long j17;
        final float f16;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        long j18;
        float fJ;
        androidx.compose.ui.graphics.j5 j5VarH;
        long jI;
        long jG;
        long j19;
        androidx.compose.ui.graphics.j5 j5Var4;
        long j20;
        int i19;
        float f17;
        float f18;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1456881596);
        if ((Integer.MIN_VALUE & i11) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? h0VarA0.M(l90Var) : h0VarA0.t0(l90Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i20 = i11 & 1;
        if (i20 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 2) == 0) {
                    j13 = j10;
                    int i21 = h0VarA0.U(j13) ? 256 : 128;
                    i12 |= i21;
                } else {
                    j13 = j10;
                }
                i12 |= i21;
            } else {
                j13 = j10;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    f13 = f10;
                    i12 |= h0VarA0.R(f13) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 8) == 0) {
                        j5Var2 = j5Var;
                        int i22 = h0VarA0.M(j5Var2) ? 16384 : 8192;
                        i12 |= i22;
                    } else {
                        j5Var2 = j5Var;
                    }
                    i12 |= i22;
                } else {
                    j5Var2 = j5Var;
                }
                if ((196608 & i10) == 0) {
                    j14 = j11;
                    i12 |= ((i11 & 16) == 0 && h0VarA0.U(j14)) ? 131072 : 65536;
                } else {
                    j14 = j11;
                }
                if ((1572864 & i10) == 0) {
                    i14 = i12 | (((i11 & 32) == 0 && h0VarA0.U(j12)) ? 1048576 : 524288);
                } else {
                    i14 = i12;
                }
                i15 = i11 & 64;
                if (i15 != 0) {
                    i14 |= 12582912;
                    f14 = f11;
                } else {
                    f14 = f11;
                    if ((i10 & 12582912) == 0) {
                        i14 |= h0VarA0.R(f14) ? 8388608 : 4194304;
                    }
                }
                i16 = i11 & 128;
                if (i16 == 0) {
                    if ((i10 & 100663296) == 0) {
                        i17 = i16;
                        i14 |= h0VarA0.R(f12) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    int i23 = 805306368;
                    if ((i11 & 256) != 0) {
                        i14 |= i23;
                    } else if ((i10 & 805306368) == 0) {
                        i23 = h0VarA0.t0(function2) ? 536870912 : 268435456;
                        i14 |= i23;
                    }
                    i18 = i14;
                    if (h0VarA0.r((i18 & 306783379) == 306783378, i18 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        j15 = j13;
                        f15 = f13;
                        j5Var3 = j5Var2;
                        h0Var2 = h0VarA0;
                        j16 = j14;
                        j17 = j12;
                        f16 = f12;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            g0Var4 = i20 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if ((i11 & 2) != 0) {
                                androidx.compose.ui.unit.m.f37250b.getClass();
                                j18 = androidx.compose.ui.unit.m.f37252d;
                                i18 &= -897;
                            } else {
                                j18 = j13;
                            }
                            fJ = i13 != 0 ? v80.f28161a.j() : f13;
                            if ((i11 & 8) != 0) {
                                j5VarH = v80.f28161a.h(h0VarA0, 6);
                                i18 &= -57345;
                            } else {
                                j5VarH = j5Var2;
                            }
                            if ((i11 & 16) != 0) {
                                jI = v80.f28161a.i(h0VarA0, 6);
                                i18 &= -458753;
                            } else {
                                jI = j14;
                            }
                            if ((i11 & 32) != 0) {
                                jG = v80.f28161a.g(h0VarA0, 6);
                                i18 &= -3670017;
                            } else {
                                jG = j12;
                            }
                            float f19 = i15 != 0 ? 0 : f14;
                            if (i17 != 0) {
                                f14 = f19;
                                i19 = i18;
                                f17 = 0;
                                j19 = j18;
                                j5Var4 = j5VarH;
                                j20 = jG;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    f18 = f17;
                                } else {
                                    f18 = f17;
                                    androidx.compose.runtime.j0.Q(1456881596, i19, -1, "androidx.compose.material3.PlainTooltipAndroid (Tooltip.android.kt:104)");
                                }
                                int i24 = 2147482750 & i19;
                                long j21 = j19;
                                float f20 = fJ;
                                long j22 = jI;
                                float f21 = f14;
                                float f22 = f18;
                                i90.m(l90Var, g0Var4, v80.f28161a.b(j19), f20, j5Var4, j22, j20, f21, f22, function2, h0VarA0, i24, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var3 = g0Var4;
                                f14 = f21;
                                h0Var2 = h0VarA0;
                                f16 = f22;
                                j17 = j20;
                                j16 = j22;
                                f15 = f20;
                                j5Var3 = j5Var4;
                                j15 = j21;
                            } else {
                                f14 = f19;
                                j19 = j18;
                                j5Var4 = j5VarH;
                                j20 = jG;
                            }
                        } else {
                            h0VarA0.E();
                            if ((i11 & 2) != 0) {
                                i18 &= -897;
                            }
                            if ((i11 & 8) != 0) {
                                i18 &= -57345;
                            }
                            if ((i11 & 16) != 0) {
                                i18 &= -458753;
                            }
                            if ((i11 & 32) != 0) {
                                i18 &= -3670017;
                            }
                            g0Var4 = g0Var2;
                            j19 = j13;
                            fJ = f13;
                            j5Var4 = j5Var2;
                            jI = j14;
                            j20 = j12;
                        }
                        i19 = i18;
                        f17 = f12;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        int i242 = 2147482750 & i19;
                        long j212 = j19;
                        float f202 = fJ;
                        long j222 = jI;
                        float f212 = f14;
                        float f222 = f18;
                        i90.m(l90Var, g0Var4, v80.f28161a.b(j19), f202, j5Var4, j222, j20, f212, f222, function2, h0VarA0, i242, 0);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        g0Var3 = g0Var4;
                        f14 = f212;
                        h0Var2 = h0VarA0;
                        f16 = f222;
                        j17 = j20;
                        j16 = j222;
                        f15 = f202;
                        j5Var3 = j5Var4;
                        j15 = j212;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.t90
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return u90.h(l90Var, g0Var3, j15, f15, j5Var3, j16, j17, f14, f16, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i14 |= 100663296;
                i17 = i16;
                int i232 = 805306368;
                if ((i11 & 256) != 0) {
                }
                i18 = i14;
                if (h0VarA0.r((i18 & 306783379) == 306783378, i18 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            f13 = f10;
            if ((i10 & 24576) == 0) {
            }
            if ((196608 & i10) == 0) {
            }
            if ((1572864 & i10) == 0) {
            }
            i15 = i11 & 64;
            if (i15 != 0) {
            }
            i16 = i11 & 128;
            if (i16 == 0) {
            }
            i17 = i16;
            int i2322 = 805306368;
            if ((i11 & 256) != 0) {
            }
            i18 = i14;
            if (h0VarA0.r((i18 & 306783379) == 306783378, i18 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        f13 = f10;
        if ((i10 & 24576) == 0) {
        }
        if ((196608 & i10) == 0) {
        }
        if ((1572864 & i10) == 0) {
        }
        i15 = i11 & 64;
        if (i15 != 0) {
        }
        i16 = i11 & 128;
        if (i16 == 0) {
        }
        i17 = i16;
        int i23222 = 805306368;
        if ((i11 & 256) != 0) {
        }
        i18 = i14;
        if (h0VarA0.r((i18 & 306783379) == 306783378, i18 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fd  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @af
    @JvmName(name = "PlainTooltip")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with maxWidth parameter.")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(final l90 l90Var, androidx.compose.ui.g0 g0Var, long j10, androidx.compose.ui.graphics.j5 j5Var, long j11, long j12, float f10, float f11, final Function2 function2, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        long j13;
        androidx.compose.ui.graphics.j5 j5VarH;
        long jI;
        long jG;
        int i13;
        int i14;
        final float f12;
        final androidx.compose.ui.g0 g0Var3;
        final long j14;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j15;
        final long j16;
        final float f13;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.ui.graphics.j5 j5Var3;
        long j17;
        float f14;
        float f15;
        int i15;
        long j18;
        long j19;
        long j20;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2114904198);
        if ((Integer.MIN_VALUE & i11) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? h0VarA0.M(l90Var) : h0VarA0.t0(l90Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i16 = i11 & 1;
        if (i16 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 2) == 0) {
                    j13 = j10;
                    int i17 = h0VarA0.U(j13) ? 256 : 128;
                    i12 |= i17;
                } else {
                    j13 = j10;
                }
                i12 |= i17;
            } else {
                j13 = j10;
            }
            if ((i10 & 3072) != 0) {
                if ((i11 & 4) == 0) {
                    j5VarH = j5Var;
                    int i18 = h0VarA0.M(j5VarH) ? 2048 : 1024;
                    i12 |= i18;
                } else {
                    j5VarH = j5Var;
                }
                i12 |= i18;
            } else {
                j5VarH = j5Var;
            }
            if ((i10 & 24576) != 0) {
                if ((i11 & 8) == 0) {
                    jI = j11;
                    int i19 = h0VarA0.U(jI) ? 16384 : 8192;
                    i12 |= i19;
                } else {
                    jI = j11;
                }
                i12 |= i19;
            } else {
                jI = j11;
            }
            if ((196608 & i10) != 0) {
                jG = j12;
                i12 |= ((i11 & 16) == 0 && h0VarA0.U(jG)) ? 131072 : 65536;
            } else {
                jG = j12;
            }
            i13 = i11 & 32;
            if (i13 == 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                i12 |= h0VarA0.R(f10) ? 1048576 : 524288;
            }
            i14 = i11 & 64;
            if (i14 == 0) {
                i12 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                i12 |= h0VarA0.R(f11) ? 8388608 : 4194304;
            }
            if ((i11 & 128) != 0) {
                if ((i10 & 100663296) == 0) {
                    i12 |= h0VarA0.t0(function2) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                }
                if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        if (i16 != 0) {
                            g0Var2 = androidx.compose.ui.g0.O;
                        }
                        if ((i11 & 2) != 0) {
                            androidx.compose.ui.unit.m.f37250b.getClass();
                            j13 = androidx.compose.ui.unit.m.f37252d;
                            i12 &= -897;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -7169;
                            j5VarH = v80.f28161a.h(h0VarA0, 6);
                        }
                        if ((i11 & 8) != 0) {
                            jI = v80.f28161a.i(h0VarA0, 6);
                            i12 &= -57345;
                        }
                        if ((i11 & 16) != 0) {
                            jG = v80.f28161a.g(h0VarA0, 6);
                            i12 &= -458753;
                        }
                        float f16 = i13 != 0 ? 0 : f10;
                        if (i14 != 0) {
                            j5Var3 = j5VarH;
                            j17 = jI;
                            f15 = f16;
                            f14 = 0;
                            i15 = i12;
                            g0Var4 = g0Var2;
                        } else {
                            g0Var4 = g0Var2;
                            j5Var3 = j5VarH;
                            j17 = jI;
                            f14 = f11;
                            f15 = f16;
                            i15 = i12;
                        }
                        j18 = j13;
                        j19 = j17;
                        j20 = jG;
                    } else {
                        h0VarA0.E();
                        if ((i11 & 2) != 0) {
                            i12 &= -897;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -7169;
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -57345;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -458753;
                        }
                        i15 = i12;
                        g0Var4 = g0Var2;
                        j18 = j13;
                        j5Var3 = j5VarH;
                        j19 = jI;
                        j20 = jG;
                        f15 = f10;
                        f14 = f11;
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(2114904198, i15, -1, "androidx.compose.material3.PlainTooltipAndroid (Tooltip.android.kt:61)");
                    }
                    v80 v80Var = v80.f28161a;
                    long j21 = j18;
                    androidx.compose.ui.graphics.j5 j5VarB = v80Var.b(j21);
                    float fJ = v80Var.j();
                    int i20 = (i15 & 14) | 3072 | (i15 & org.objectweb.asm.w.Y1);
                    int i21 = i15 << 3;
                    i90.m(l90Var, g0Var4, j5VarB, fJ, j5Var3, j19, j20, f15, f14, function2, h0VarA0, (i21 & androidx.media3.common.z.J) | i20 | (i21 & 57344) | (i21 & org.objectweb.asm.w.f117652d) | (i21 & 3670016) | (i21 & 29360128) | (i21 & 234881024), 0);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    g0Var3 = g0Var4;
                    f12 = f14;
                    f13 = f15;
                    j16 = j20;
                    j15 = j19;
                    j5Var2 = j5Var3;
                    j14 = j21;
                } else {
                    h0VarA0.E();
                    f12 = f11;
                    g0Var3 = g0Var2;
                    j14 = j13;
                    j5Var2 = j5VarH;
                    j15 = jI;
                    j16 = jG;
                    f13 = f10;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.s90
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return u90.g(l90Var, g0Var3, j14, j5Var2, j15, j16, f13, f12, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 100663296;
            if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i10 & 3072) != 0) {
        }
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        i13 = i11 & 32;
        if (i13 == 0) {
        }
        i14 = i11 & 64;
        if (i14 == 0) {
        }
        if ((i11 & 128) != 0) {
        }
        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(l90 l90Var, androidx.compose.ui.g0 g0Var, long j10, androidx.compose.ui.graphics.j5 j5Var, long j11, long j12, float f10, float f11, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        f(l90Var, g0Var, j10, j5Var, j11, j12, f10, f11, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(l90 l90Var, androidx.compose.ui.g0 g0Var, long j10, float f10, androidx.compose.ui.graphics.j5 j5Var, long j11, long j12, float f11, float f12, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        e(l90Var, g0Var, j10, f10, j5Var, j11, j12, f11, f12, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0100  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @af
    @JvmName(name = "RichTooltip")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility.")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(final l90 l90Var, androidx.compose.ui.g0 g0Var, Function2 function2, Function2 function22, long j10, float f10, androidx.compose.ui.graphics.j5 j5Var, dt dtVar, float f11, float f12, final Function2 function23, androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        Function2 function24;
        int i15;
        Function2 function25;
        long j11;
        int i16;
        float fL;
        dt dtVarQ;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final float f13;
        final androidx.compose.ui.g0 g0Var3;
        final Function2 function26;
        androidx.compose.runtime.h0 h0Var2;
        final float f14;
        final float f15;
        final dt dtVar2;
        final Function2 function27;
        final long j12;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        long j13;
        androidx.compose.ui.graphics.j5 j5VarK;
        int i22;
        Function2 function28;
        float f16;
        float fG;
        float f17;
        dt dtVar3;
        long j14;
        Function2 function29;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-905938553);
        if ((Integer.MIN_VALUE & i12) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = ((i10 & 8) == 0 ? h0VarA0.M(l90Var) : h0VarA0.t0(l90Var) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i23 = i12 & 1;
        if (i23 != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i14 = i12 & 2;
            if (i14 == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function24 = function2;
                    i13 |= h0VarA0.t0(function24) ? 256 : 128;
                }
                i15 = i12 & 4;
                if (i15 != 0) {
                    i13 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function25 = function22;
                        i13 |= h0VarA0.t0(function25) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i12 & 8) == 0) {
                            j11 = j10;
                            int i24 = h0VarA0.U(j11) ? 16384 : 8192;
                            i13 |= i24;
                        } else {
                            j11 = j10;
                        }
                        i13 |= i24;
                    } else {
                        j11 = j10;
                    }
                    i16 = i12 & 16;
                    if (i16 == 0) {
                        i13 |= n.c.f61245m;
                        fL = f10;
                    } else {
                        fL = f10;
                        if ((i10 & n.c.f61245m) == 0) {
                            i13 |= h0VarA0.R(fL) ? 131072 : 65536;
                        }
                    }
                    if ((i10 & 1572864) == 0) {
                        i13 |= ((i12 & 32) == 0 && h0VarA0.M(j5Var)) ? 1048576 : 524288;
                    }
                    if ((i10 & 12582912) != 0) {
                        dtVarQ = dtVar;
                        i13 |= ((i12 & 64) == 0 && h0VarA0.M(dtVarQ)) ? 8388608 : 4194304;
                    } else {
                        dtVarQ = dtVar;
                    }
                    i17 = i12 & 128;
                    if (i17 == 0) {
                        i13 |= 100663296;
                    } else {
                        if ((i10 & 100663296) == 0) {
                            i18 = i17;
                            i13 |= h0VarA0.R(f11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i19 = i12 & 256;
                        if (i19 == 0) {
                            if ((i10 & 805306368) == 0) {
                                i20 = i19;
                                i13 |= h0VarA0.R(f12) ? 536870912 : 268435456;
                            }
                            if ((i12 & 512) == 0) {
                                i21 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                i21 = i11 | (h0VarA0.t0(function23) ? 4 : 2);
                            } else {
                                i21 = i11;
                            }
                            if (h0VarA0.r((i13 & 306783379) == 306783378 || (i21 & 3) != 2, i13 & 1)) {
                                h0VarA0.E();
                                j5Var2 = j5Var;
                                f13 = f11;
                                g0Var3 = g0Var2;
                                function26 = function24;
                                h0Var2 = h0VarA0;
                                f14 = f12;
                                f15 = fL;
                                dtVar2 = dtVarQ;
                                function27 = function25;
                                j12 = j11;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    g0Var4 = i23 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    if (i14 != 0) {
                                        function24 = null;
                                    }
                                    Function2 function210 = i15 == 0 ? function25 : null;
                                    if ((i12 & 8) != 0) {
                                        androidx.compose.ui.unit.m.f37250b.getClass();
                                        j13 = androidx.compose.ui.unit.m.f37252d;
                                        i13 &= -57345;
                                    } else {
                                        j13 = j11;
                                    }
                                    if (i16 != 0) {
                                        fL = v80.f28161a.l();
                                    }
                                    if ((i12 & 32) != 0) {
                                        j5VarK = v80.f28161a.k(h0VarA0, 6);
                                        i13 &= -3670017;
                                    } else {
                                        j5VarK = j5Var;
                                    }
                                    if ((i12 & 64) != 0) {
                                        dtVarQ = v80.f28161a.q(h0VarA0, 6);
                                        i13 = (-29360129) & i13;
                                    }
                                    float fA = i18 != 0 ? c0.e0.f67017a.a() : f11;
                                    if (i20 != 0) {
                                        long j15 = j13;
                                        f17 = fA;
                                        dtVar3 = dtVarQ;
                                        function29 = function24;
                                        fG = c0.e2.f67034a.g();
                                        i22 = i13;
                                        function28 = function210;
                                        f16 = fL;
                                        j14 = j15;
                                    } else {
                                        i22 = i13;
                                        function28 = function210;
                                        f16 = fL;
                                        Function2 function211 = function24;
                                        fG = f12;
                                        long j16 = j13;
                                        f17 = fA;
                                        dtVar3 = dtVarQ;
                                        j14 = j16;
                                        function29 = function211;
                                    }
                                } else {
                                    h0VarA0.E();
                                    if ((i12 & 8) != 0) {
                                        i13 &= -57345;
                                    }
                                    if ((i12 & 32) != 0) {
                                        i13 &= -3670017;
                                    }
                                    if ((i12 & 64) != 0) {
                                        i13 &= -29360129;
                                    }
                                    Function2 function212 = function25;
                                    i22 = i13;
                                    function28 = function212;
                                    j5VarK = j5Var;
                                    f17 = f11;
                                    f16 = fL;
                                    g0Var4 = g0Var2;
                                    function29 = function24;
                                    fG = f12;
                                    dtVar3 = dtVarQ;
                                    j14 = j11;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-905938553, i22, i21, "androidx.compose.material3.RichTooltipAndroid (Tooltip.android.kt:201)");
                                }
                                long j17 = j14;
                                float f18 = f16;
                                androidx.compose.ui.graphics.j5 j5Var3 = j5VarK;
                                i90.r(l90Var, g0Var4, function29, function28, v80.f28161a.b(j14), f18, j5Var3, dtVar3, f17, fG, function23, h0VarA0, i22 & 2147426302, i21 & 14, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                function27 = function28;
                                f13 = f17;
                                h0Var2 = h0VarA0;
                                function26 = function29;
                                j5Var2 = j5Var3;
                                f14 = fG;
                                g0Var3 = g0Var4;
                                dtVar2 = dtVar3;
                                f15 = f18;
                                j12 = j17;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.q90
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return u90.k(l90Var, g0Var3, function26, function27, j12, f15, j5Var2, dtVar2, f13, f14, function23, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i13 |= 805306368;
                        i20 = i19;
                        if ((i12 & 512) == 0) {
                        }
                        if (h0VarA0.r((i13 & 306783379) == 306783378 || (i21 & 3) != 2, i13 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i18 = i17;
                    i19 = i12 & 256;
                    if (i19 == 0) {
                    }
                    i20 = i19;
                    if ((i12 & 512) == 0) {
                    }
                    if (h0VarA0.r((i13 & 306783379) == 306783378 || (i21 & 3) != 2, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function25 = function22;
                if ((i10 & 24576) != 0) {
                }
                i16 = i12 & 16;
                if (i16 == 0) {
                }
                if ((i10 & 1572864) == 0) {
                }
                if ((i10 & 12582912) != 0) {
                }
                i17 = i12 & 128;
                if (i17 == 0) {
                }
                i18 = i17;
                i19 = i12 & 256;
                if (i19 == 0) {
                }
                i20 = i19;
                if ((i12 & 512) == 0) {
                }
                if (h0VarA0.r((i13 & 306783379) == 306783378 || (i21 & 3) != 2, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            function24 = function2;
            i15 = i12 & 4;
            if (i15 != 0) {
            }
            function25 = function22;
            if ((i10 & 24576) != 0) {
            }
            i16 = i12 & 16;
            if (i16 == 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            if ((i10 & 12582912) != 0) {
            }
            i17 = i12 & 128;
            if (i17 == 0) {
            }
            i18 = i17;
            i19 = i12 & 256;
            if (i19 == 0) {
            }
            i20 = i19;
            if ((i12 & 512) == 0) {
            }
            if (h0VarA0.r((i13 & 306783379) == 306783378 || (i21 & 3) != 2, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 2;
        if (i14 == 0) {
        }
        function24 = function2;
        i15 = i12 & 4;
        if (i15 != 0) {
        }
        function25 = function22;
        if ((i10 & 24576) != 0) {
        }
        i16 = i12 & 16;
        if (i16 == 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        if ((i10 & 12582912) != 0) {
        }
        i17 = i12 & 128;
        if (i17 == 0) {
        }
        i18 = i17;
        i19 = i12 & 256;
        if (i19 == 0) {
        }
        i20 = i19;
        if ((i12 & 512) == 0) {
        }
        if (h0VarA0.r((i13 & 306783379) == 306783378 || (i21 & 3) != 2, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0103  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @af
    @JvmName(name = "RichTooltip")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with maxWidth parameter.")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(final l90 l90Var, androidx.compose.ui.g0 g0Var, Function2 function2, Function2 function22, long j10, androidx.compose.ui.graphics.j5 j5Var, dt dtVar, float f10, float f11, final Function2 function23, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function2 function24;
        int i14;
        Function2 function25;
        long j11;
        androidx.compose.ui.graphics.j5 j5VarK;
        int i15;
        dt dtVarQ;
        int i16;
        float fA;
        int i17;
        int i18;
        final Function2 function26;
        final Function2 function27;
        final dt dtVar2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final float f12;
        final float f13;
        final androidx.compose.ui.g0 g0Var3;
        final long j12;
        androidx.compose.runtime.o7 o7VarC0;
        float fG;
        int i19;
        Function2 function28;
        float f14;
        androidx.compose.ui.g0 g0Var4;
        Function2 function29;
        dt dtVar3;
        long j13;
        androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-244908363);
        if ((Integer.MIN_VALUE & i11) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? h0VarA0.M(l90Var) : h0VarA0.t0(l90Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i20 = i11 & 1;
        if (i20 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 2;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function24 = function2;
                    i12 |= h0VarA0.t0(function24) ? 256 : 128;
                }
                i14 = i11 & 4;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function25 = function22;
                        i12 |= h0VarA0.t0(function25) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        j11 = j10;
                        i12 |= ((i11 & 8) == 0 && h0VarA0.U(j11)) ? 16384 : 8192;
                    } else {
                        j11 = j10;
                    }
                    if ((i10 & n.c.f61245m) != 0) {
                        if ((i11 & 16) == 0) {
                            j5VarK = j5Var;
                            int i21 = h0VarA0.M(j5VarK) ? 131072 : 65536;
                            i12 |= i21;
                        } else {
                            j5VarK = j5Var;
                        }
                        i12 |= i21;
                    } else {
                        j5VarK = j5Var;
                    }
                    if ((i10 & 1572864) != 0) {
                        i15 = 196608;
                        dtVarQ = dtVar;
                        i12 |= ((i11 & 32) == 0 && h0VarA0.M(dtVarQ)) ? 1048576 : 524288;
                    } else {
                        i15 = 196608;
                        dtVarQ = dtVar;
                    }
                    i16 = i11 & 64;
                    if (i16 == 0) {
                        i12 |= 12582912;
                        fA = f10;
                    } else {
                        fA = f10;
                        if ((i10 & 12582912) == 0) {
                            i12 |= h0VarA0.R(fA) ? 8388608 : 4194304;
                        }
                    }
                    i17 = i11 & 128;
                    if (i17 == 0) {
                        i12 |= 100663296;
                    } else {
                        if ((i10 & 100663296) == 0) {
                            i18 = i17;
                            i12 |= h0VarA0.R(f11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i11 & 256) == 0) {
                            if ((i10 & 805306368) == 0) {
                                i12 |= h0VarA0.t0(function23) ? 536870912 : 268435456;
                            }
                            if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                                h0VarA0.E();
                                function26 = function24;
                                function27 = function25;
                                dtVar2 = dtVarQ;
                                j5Var2 = j5VarK;
                                f12 = f11;
                                f13 = fA;
                                g0Var3 = g0Var2;
                                j12 = j11;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    if (i20 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if (i13 != 0) {
                                        function24 = null;
                                    }
                                    if (i14 != 0) {
                                        function25 = null;
                                    }
                                    if ((i11 & 8) != 0) {
                                        androidx.compose.ui.unit.m.f37250b.getClass();
                                        j11 = androidx.compose.ui.unit.m.f37252d;
                                        i12 &= -57345;
                                    }
                                    if ((i11 & 16) != 0) {
                                        i12 &= -458753;
                                        j5VarK = v80.f28161a.k(h0VarA0, 6);
                                    }
                                    if ((i11 & 32) != 0) {
                                        dtVarQ = v80.f28161a.q(h0VarA0, 6);
                                        i12 = (-3670017) & i12;
                                    }
                                    if (i16 != 0) {
                                        fA = c0.e0.f67017a.a();
                                    }
                                    if (i18 != 0) {
                                        Function2 function210 = function25;
                                        fG = c0.e2.f67034a.g();
                                        i19 = i12;
                                        function28 = function210;
                                        f14 = fA;
                                        g0Var4 = g0Var2;
                                        function29 = function24;
                                        dtVar3 = dtVarQ;
                                        j13 = j11;
                                        j5Var3 = j5VarK;
                                    }
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-244908363, i19, -1, "androidx.compose.material3.RichTooltipAndroid (Tooltip.android.kt:154)");
                                    }
                                    v80 v80Var = v80.f28161a;
                                    long j14 = j13;
                                    int i22 = i19 << 3;
                                    i90.r(l90Var, g0Var4, function29, function28, v80Var.b(j14), v80Var.l(), j5Var3, dtVar3, f14, fG, function23, h0VarA0, (i19 & 14) | i15 | (i19 & org.objectweb.asm.w.Y1) | (i19 & 896) | (i19 & 7168) | (i22 & 3670016) | (i22 & 29360128) | (i22 & 234881024) | (i22 & androidx.media3.common.z.J), (i19 >> 27) & 14, 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    function27 = function28;
                                    f12 = fG;
                                    function26 = function29;
                                    f13 = f14;
                                    g0Var3 = g0Var4;
                                    dtVar2 = dtVar3;
                                    j5Var2 = j5Var3;
                                    j12 = j14;
                                } else {
                                    h0VarA0.E();
                                    if ((i11 & 8) != 0) {
                                        i12 &= -57345;
                                    }
                                    if ((i11 & 16) != 0) {
                                        i12 &= -458753;
                                    }
                                    if ((i11 & 32) != 0) {
                                        i12 &= -3670017;
                                    }
                                }
                                f14 = fA;
                                i19 = i12;
                                g0Var4 = g0Var2;
                                function29 = function24;
                                function28 = function25;
                                dtVar3 = dtVarQ;
                                j13 = j11;
                                j5Var3 = j5VarK;
                                fG = f11;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                v80 v80Var2 = v80.f28161a;
                                long j142 = j13;
                                int i222 = i19 << 3;
                                i90.r(l90Var, g0Var4, function29, function28, v80Var2.b(j142), v80Var2.l(), j5Var3, dtVar3, f14, fG, function23, h0VarA0, (i19 & 14) | i15 | (i19 & org.objectweb.asm.w.Y1) | (i19 & 896) | (i19 & 7168) | (i222 & 3670016) | (i222 & 29360128) | (i222 & 234881024) | (i222 & androidx.media3.common.z.J), (i19 >> 27) & 14, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                function27 = function28;
                                f12 = fG;
                                function26 = function29;
                                f13 = f14;
                                g0Var3 = g0Var4;
                                dtVar2 = dtVar3;
                                j5Var2 = j5Var3;
                                j12 = j142;
                            }
                            o7VarC0 = h0VarA0.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.r90
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return u90.l(l90Var, g0Var3, function26, function27, j12, j5Var2, dtVar2, f13, f12, function23, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 805306368;
                        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i18 = i17;
                    if ((i11 & 256) == 0) {
                    }
                    if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function25 = function22;
                if ((i10 & 24576) != 0) {
                }
                if ((i10 & n.c.f61245m) != 0) {
                }
                if ((i10 & 1572864) != 0) {
                }
                i16 = i11 & 64;
                if (i16 == 0) {
                }
                i17 = i11 & 128;
                if (i17 == 0) {
                }
                i18 = i17;
                if ((i11 & 256) == 0) {
                }
                if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            function24 = function2;
            i14 = i11 & 4;
            if (i14 != 0) {
            }
            function25 = function22;
            if ((i10 & 24576) != 0) {
            }
            if ((i10 & n.c.f61245m) != 0) {
            }
            if ((i10 & 1572864) != 0) {
            }
            i16 = i11 & 64;
            if (i16 == 0) {
            }
            i17 = i11 & 128;
            if (i17 == 0) {
            }
            i18 = i17;
            if ((i11 & 256) == 0) {
            }
            if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 2;
        if (i13 == 0) {
        }
        function24 = function2;
        i14 = i11 & 4;
        if (i14 != 0) {
        }
        function25 = function22;
        if ((i10 & 24576) != 0) {
        }
        if ((i10 & n.c.f61245m) != 0) {
        }
        if ((i10 & 1572864) != 0) {
        }
        i16 = i11 & 64;
        if (i16 == 0) {
        }
        i17 = i11 & 128;
        if (i17 == 0) {
        }
        i18 = i17;
        if ((i11 & 256) == 0) {
        }
        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(l90 l90Var, androidx.compose.ui.g0 g0Var, Function2 function2, Function2 function22, long j10, float f10, androidx.compose.ui.graphics.j5 j5Var, dt dtVar, float f11, float f12, Function2 function23, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        i(l90Var, g0Var, function2, function22, j10, f10, j5Var, dtVar, f11, f12, function23, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(l90 l90Var, androidx.compose.ui.g0 g0Var, Function2 function2, Function2 function22, long j10, androidx.compose.ui.graphics.j5 j5Var, dt dtVar, float f10, float f11, Function2 function23, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        j(l90Var, g0Var, function2, function22, j10, j5Var, dtVar, f10, f11, function23, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}