package androidx.compose.material3;

import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AndroidAlertDialog.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÜ\u0001\u0010\u0016\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0015\b\u0002\u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\u0002\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/runtime/q;", "confirmButton", "Landroidx/compose/ui/g0;", "modifier", "dismissButton", "icon", "title", "text", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "containerColor", "iconContentColor", "titleContentColor", "textContentColor", "Landroidx/compose/ui/unit/i;", "tonalElevation", "Landroidx/compose/ui/window/l;", "properties", "b", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JJJJFLandroidx/compose/ui/window/l;Landroidx/compose/runtime/h0;III)V", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class m {
    /* JADX WARN: Removed duplicated region for block: B:100:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:230:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0113  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(@qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, long j12, long j13, float f10, @qd.m androidx.compose.ui.window.l lVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        int i16;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        int i17;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        int i18;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        androidx.compose.ui.graphics.j5 j5VarC;
        int i19;
        long j14;
        int i20;
        int i21;
        int i22;
        androidx.compose.runtime.h0 h0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        final float f11;
        final androidx.compose.ui.window.l lVar2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j15;
        final long j16;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        final long j17;
        final long j18;
        androidx.compose.runtime.o7 o7VarC0;
        long jA;
        long jB;
        long jE;
        long jD;
        androidx.compose.ui.window.l lVar3;
        float f12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214;
        androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.ui.g0 g0Var4;
        int i23;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function215;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function216;
        long j19;
        long j20;
        int i24;
        int i25;
        long j21;
        long j22;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(94478519);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i13 |= h0VarA0.t0(function2) ? 32 : 16;
            }
            i14 = i12 & 4;
            if (i14 == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    g0Var2 = g0Var;
                    i13 |= h0VarA0.M(g0Var2) ? 256 : 128;
                }
                i15 = i12 & 8;
                if (i15 != 0) {
                    i13 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        i13 |= h0VarA0.t0(function22) ? 2048 : 1024;
                    }
                    i16 = i12 & 16;
                    if (i16 == 0) {
                        i13 |= 24576;
                    } else {
                        if ((i10 & 24576) == 0) {
                            function26 = function23;
                            i13 |= h0VarA0.t0(function26) ? 16384 : 8192;
                        }
                        i17 = i12 & 32;
                        if (i17 != 0) {
                            i13 |= n.c.f61245m;
                            function27 = function24;
                        } else {
                            function27 = function24;
                            if ((i10 & n.c.f61245m) == 0) {
                                i13 |= h0VarA0.t0(function27) ? 131072 : 65536;
                            }
                        }
                        i18 = i12 & 64;
                        if (i18 != 0) {
                            i13 |= 1572864;
                            function28 = function25;
                        } else {
                            function28 = function25;
                            if ((i10 & 1572864) == 0) {
                                i13 |= h0VarA0.t0(function28) ? 1048576 : 524288;
                            }
                        }
                        if ((i10 & 12582912) == 0) {
                            if ((i12 & 128) == 0) {
                                j5VarC = j5Var;
                                int i26 = h0VarA0.M(j5VarC) ? 8388608 : 4194304;
                                i13 |= i26;
                            } else {
                                j5VarC = j5Var;
                            }
                            i13 |= i26;
                        } else {
                            j5VarC = j5Var;
                        }
                        if ((i10 & 100663296) == 0) {
                            i13 |= ((i12 & 256) == 0 && h0VarA0.U(j10)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((805306368 & i10) == 0) {
                            i13 |= ((i12 & 512) == 0 && h0VarA0.U(j11)) ? 536870912 : 268435456;
                        }
                        if ((i11 & 6) == 0) {
                            i19 = i11 | (((i12 & 1024) == 0 && h0VarA0.U(j12)) ? 4 : 2);
                        } else {
                            i19 = i11;
                        }
                        if ((i11 & 48) == 0) {
                            j14 = j13;
                            i19 |= ((i12 & 2048) == 0 && h0VarA0.U(j14)) ? 32 : 16;
                        } else {
                            j14 = j13;
                        }
                        i20 = i12 & 4096;
                        if (i20 != 0) {
                            i19 |= androidx.media3.exoplayer.i5.R0;
                        } else {
                            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i19 |= h0VarA0.R(f10) ? 256 : 128;
                            }
                            i21 = i12 & 8192;
                            if (i21 != 0) {
                                i22 = i21;
                                if ((i11 & 3072) == 0) {
                                    i19 |= h0VarA0.M(lVar) ? 2048 : 1024;
                                }
                                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i19 & 1171) == 1170) ? false : true, i13 & 1)) {
                                    h0VarA0.u0();
                                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                                        if (i14 != 0) {
                                            g0Var2 = androidx.compose.ui.g0.O;
                                        }
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function217 = i15 != 0 ? null : function22;
                                        if (i16 != 0) {
                                            function26 = null;
                                        }
                                        if (i17 != 0) {
                                            function27 = null;
                                        }
                                        if (i18 != 0) {
                                            function28 = null;
                                        }
                                        if ((i12 & 128) != 0) {
                                            i13 &= -29360129;
                                            j5VarC = a.f20137a.c(h0VarA0, 6);
                                        }
                                        if ((i12 & 256) != 0) {
                                            jA = a.f20137a.a(h0VarA0, 6);
                                            i13 &= -234881025;
                                        } else {
                                            jA = j10;
                                        }
                                        if ((i12 & 512) != 0) {
                                            jB = a.f20137a.b(h0VarA0, 6);
                                            i13 &= -1879048193;
                                        } else {
                                            jB = j11;
                                        }
                                        if ((i12 & 1024) != 0) {
                                            jE = a.f20137a.e(h0VarA0, 6);
                                            i19 &= -15;
                                        } else {
                                            jE = j12;
                                        }
                                        if ((i12 & 2048) != 0) {
                                            jD = a.f20137a.d(h0VarA0, 6);
                                            i19 &= -113;
                                        } else {
                                            jD = j14;
                                        }
                                        float f13 = i20 != 0 ? a.f20137a.f() : f10;
                                        if (i22 != 0) {
                                            f12 = f13;
                                            lVar3 = new androidx.compose.ui.window.l(false, false, false, 7, (DefaultConstructorMarker) null);
                                        } else {
                                            lVar3 = lVar;
                                            f12 = f13;
                                        }
                                        function213 = function27;
                                        function214 = function28;
                                        j5Var3 = j5VarC;
                                        g0Var4 = g0Var2;
                                        i23 = 94478519;
                                        int i27 = i13;
                                        function215 = function26;
                                        function216 = function217;
                                        j19 = jA;
                                        j20 = jD;
                                        i24 = i27;
                                        i25 = i19;
                                        j21 = jB;
                                        j22 = jE;
                                    } else {
                                        h0VarA0.E();
                                        if ((i12 & 128) != 0) {
                                            i13 &= -29360129;
                                        }
                                        if ((i12 & 256) != 0) {
                                            i13 &= -234881025;
                                        }
                                        if ((i12 & 512) != 0) {
                                            i13 &= -1879048193;
                                        }
                                        if ((i12 & 1024) != 0) {
                                            i19 &= -15;
                                        }
                                        if ((i12 & 2048) != 0) {
                                            i19 &= -113;
                                        }
                                        j22 = j12;
                                        f12 = f10;
                                        lVar3 = lVar;
                                        j20 = j14;
                                        i24 = i13;
                                        function213 = function27;
                                        function214 = function28;
                                        j5Var3 = j5VarC;
                                        i25 = i19;
                                        g0Var4 = g0Var2;
                                        i23 = 94478519;
                                        j19 = j10;
                                        j21 = j11;
                                        function215 = function26;
                                        function216 = function22;
                                    }
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(i23, i24, i25, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                                    }
                                    h0Var2 = h0VarA0;
                                    i.m(function0, function2, g0Var4, function216, function215, function213, function214, j5Var3, j19, j21, j22, j20, f12, lVar3, h0Var2, i24 & 2147483646, i25 & 8190);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var3 = g0Var4;
                                    function29 = function216;
                                    function210 = function215;
                                    function211 = function213;
                                    function212 = function214;
                                    j5Var2 = j5Var3;
                                    j17 = j19;
                                    j18 = j21;
                                    j15 = j22;
                                    j16 = j20;
                                    f11 = f12;
                                    lVar2 = lVar3;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    function29 = function22;
                                    f11 = f10;
                                    lVar2 = lVar;
                                    j5Var2 = j5VarC;
                                    g0Var3 = g0Var2;
                                    j15 = j12;
                                    j16 = j14;
                                    function210 = function26;
                                    function211 = function27;
                                    function212 = function28;
                                    j17 = j10;
                                    j18 = j11;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.l
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return m.c(function0, function2, g0Var3, function29, function210, function211, function212, j5Var2, j17, j18, j15, j16, f11, lVar2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i19 |= 3072;
                            i22 = i21;
                            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i19 & 1171) == 1170) ? false : true, i13 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        i21 = i12 & 8192;
                        if (i21 != 0) {
                        }
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i19 & 1171) == 1170) ? false : true, i13 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    function26 = function23;
                    i17 = i12 & 32;
                    if (i17 != 0) {
                    }
                    i18 = i12 & 64;
                    if (i18 != 0) {
                    }
                    if ((i10 & 12582912) == 0) {
                    }
                    if ((i10 & 100663296) == 0) {
                    }
                    if ((805306368 & i10) == 0) {
                    }
                    if ((i11 & 6) == 0) {
                    }
                    if ((i11 & 48) == 0) {
                    }
                    i20 = i12 & 4096;
                    if (i20 != 0) {
                    }
                    i21 = i12 & 8192;
                    if (i21 != 0) {
                    }
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i19 & 1171) == 1170) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i16 = i12 & 16;
                if (i16 == 0) {
                }
                function26 = function23;
                i17 = i12 & 32;
                if (i17 != 0) {
                }
                i18 = i12 & 64;
                if (i18 != 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                if ((805306368 & i10) == 0) {
                }
                if ((i11 & 6) == 0) {
                }
                if ((i11 & 48) == 0) {
                }
                i20 = i12 & 4096;
                if (i20 != 0) {
                }
                i21 = i12 & 8192;
                if (i21 != 0) {
                }
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i19 & 1171) == 1170) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            g0Var2 = g0Var;
            i15 = i12 & 8;
            if (i15 != 0) {
            }
            i16 = i12 & 16;
            if (i16 == 0) {
            }
            function26 = function23;
            i17 = i12 & 32;
            if (i17 != 0) {
            }
            i18 = i12 & 64;
            if (i18 != 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            if ((805306368 & i10) == 0) {
            }
            if ((i11 & 6) == 0) {
            }
            if ((i11 & 48) == 0) {
            }
            i20 = i12 & 4096;
            if (i20 != 0) {
            }
            i21 = i12 & 8192;
            if (i21 != 0) {
            }
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i19 & 1171) == 1170) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        i14 = i12 & 4;
        if (i14 == 0) {
        }
        g0Var2 = g0Var;
        i15 = i12 & 8;
        if (i15 != 0) {
        }
        i16 = i12 & 16;
        if (i16 == 0) {
        }
        function26 = function23;
        i17 = i12 & 32;
        if (i17 != 0) {
        }
        i18 = i12 & 64;
        if (i18 != 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        if ((805306368 & i10) == 0) {
        }
        if ((i11 & 6) == 0) {
        }
        if ((i11 & 48) == 0) {
        }
        i20 = i12 & 4096;
        if (i20 != 0) {
        }
        i21 = i12 & 8192;
        if (i21 != 0) {
        }
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i19 & 1171) == 1170) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Function0 function0, Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function2 function23, Function2 function24, Function2 function25, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, long j12, long j13, float f10, androidx.compose.ui.window.l lVar, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        b(function0, function2, g0Var, function22, function23, function24, function25, j5Var, j10, j11, j12, j13, f10, lVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }
}