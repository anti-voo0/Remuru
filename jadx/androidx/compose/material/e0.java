package androidx.compose.material;

import androidx.compose.material.l;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidAlertDialog.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a§\u0001\u0010\u0011\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0015\b\u0002\u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\u0002\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0090\u0001\u0010\u0014\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0015\b\u0002\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/runtime/q;", "confirmButton", "Landroidx/compose/ui/g0;", "modifier", "dismissButton", "title", "text", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "backgroundColor", "contentColor", "Landroidx/compose/ui/window/l;", "properties", "c", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/ui/window/l;Landroidx/compose/runtime/h0;II)V", "buttons", "d", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/ui/window/l;Landroidx/compose/runtime/h0;II)V", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidAlertDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAlertDialog.android.kt\nandroidx/compose/material/AndroidAlertDialog_androidKt\n+ 2 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt\n*L\n1#1,78:1\n148#2,19:79\n181#2,11:98\n*S KotlinDebug\n*F\n+ 1 AndroidAlertDialog.android.kt\nandroidx/compose/material/AndroidAlertDialog_androidKt\n*L\n42#1:79,19\n67#1:98,11\n*E\n"})
public final class e0 {
    /* JADX WARN: Removed duplicated region for block: B:106:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0110  */
    @androidx.compose.runtime.internal.k0(endOffset = 1844, key = 1967984963, startOffset = 1132)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(@qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, @qd.m androidx.compose.ui.window.l lVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        int i15;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        androidx.compose.ui.graphics.j5 j5VarD;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j12;
        final long j13;
        final androidx.compose.ui.window.l lVar2;
        androidx.compose.runtime.o7 o7VarC0;
        int i21;
        long jN;
        long jD;
        androidx.compose.ui.window.l lVar3;
        long j14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        int i22;
        long j15;
        androidx.compose.ui.g0 g0Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        androidx.compose.ui.graphics.j5 j5Var3;
        int i23;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1967984963);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        int i24 = i11 & 4;
        if (i24 != 0) {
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
                    function25 = function22;
                    i12 |= h0VarA0.t0(function25) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        function26 = function23;
                        i12 |= h0VarA0.t0(function26) ? 16384 : 8192;
                    }
                    i15 = i11 & 32;
                    if (i15 == 0) {
                        i12 |= n.c.f61245m;
                    } else {
                        if ((196608 & i10) == 0) {
                            function27 = function24;
                            i12 |= h0VarA0.t0(function27) ? 131072 : 65536;
                        }
                        if ((1572864 & i10) == 0) {
                            if ((i11 & 64) == 0) {
                                j5VarD = j5Var;
                                int i25 = h0VarA0.M(j5VarD) ? 1048576 : 524288;
                                i12 |= i25;
                            } else {
                                j5VarD = j5Var;
                            }
                            i12 |= i25;
                        } else {
                            j5VarD = j5Var;
                        }
                        if ((i10 & 12582912) == 0) {
                            if ((i11 & 128) == 0) {
                                i23 = i12;
                                i17 = i24;
                                int i26 = h0VarA0.U(j10) ? 8388608 : 4194304;
                                i16 = i23 | i26;
                            } else {
                                i23 = i12;
                                i17 = i24;
                            }
                            i16 = i23 | i26;
                        } else {
                            i16 = i12;
                            i17 = i24;
                        }
                        if ((i10 & 100663296) == 0) {
                            i16 |= ((i11 & 256) == 0 && h0VarA0.U(j11)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i18 = i16;
                        i19 = i11 & 512;
                        if (i19 == 0) {
                            if ((i10 & 805306368) == 0) {
                                i20 = i19;
                                i18 |= h0VarA0.M(lVar) ? 536870912 : 268435456;
                            }
                            if (h0VarA0.r((i18 & 306783379) == 306783378, i18 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                g0Var3 = g0Var2;
                                function28 = function25;
                                function29 = function26;
                                function210 = function27;
                                j5Var2 = j5VarD;
                                j12 = j10;
                                j13 = j11;
                                lVar2 = lVar;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    if (i17 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if (i13 != 0) {
                                        function25 = null;
                                    }
                                    if (i14 != 0) {
                                        function26 = null;
                                    }
                                    if (i15 != 0) {
                                        function27 = null;
                                    }
                                    if ((i11 & 64) != 0) {
                                        i18 &= -3670017;
                                        j5VarD = sc.f19294a.b(h0VarA0, 6).d();
                                    }
                                    if ((i11 & 128) != 0) {
                                        i18 &= -29360129;
                                        i21 = -234881025;
                                        jN = sc.f19294a.a(h0VarA0, 6).n();
                                    } else {
                                        i21 = -234881025;
                                        jN = j10;
                                    }
                                    if ((i11 & 256) != 0) {
                                        jD = c6.d(jN, h0VarA0, (i18 >> 21) & 14);
                                        i18 &= i21;
                                    } else {
                                        jD = j11;
                                    }
                                    lVar3 = i20 != 0 ? new androidx.compose.ui.window.l(false, false, false, 7, (DefaultConstructorMarker) null) : lVar;
                                    j14 = jN;
                                    function211 = function26;
                                    i22 = i18;
                                    j15 = jD;
                                    g0Var4 = g0Var2;
                                    function212 = function27;
                                    j5Var3 = j5VarD;
                                } else {
                                    h0VarA0.E();
                                    if ((i11 & 64) != 0) {
                                        i18 &= -3670017;
                                    }
                                    if ((i11 & 128) != 0) {
                                        i18 &= -29360129;
                                    }
                                    if ((i11 & 256) != 0) {
                                        i18 &= -234881025;
                                    }
                                    j14 = j10;
                                    j15 = j11;
                                    lVar3 = lVar;
                                    function211 = function26;
                                    function212 = function27;
                                    j5Var3 = j5VarD;
                                    i22 = i18;
                                    g0Var4 = g0Var2;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(1967984963, i22, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                                }
                                int i27 = (2147483646 & i22) >> 3;
                                h0Var2 = h0VarA0;
                                d(function0, androidx.compose.runtime.internal.a0.e(-309297447, true, new l.c(function25, function2), h0VarA0, 54), g0Var4, function211, function212, j5Var3, j14, j15, lVar3, h0Var2, (i22 & 896) | (i22 & 14) | 48 | (i27 & 7168) | (57344 & i27) | (458752 & i27) | (3670016 & i27) | (29360128 & i27) | (i27 & 234881024), 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                function28 = function25;
                                g0Var3 = g0Var4;
                                function29 = function211;
                                function210 = function212;
                                j5Var2 = j5Var3;
                                j12 = j14;
                                j13 = j15;
                                lVar2 = lVar3;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.c0
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return e0.e(function0, function2, g0Var3, function28, function29, function210, j5Var2, j12, j13, lVar2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i18 |= 805306368;
                        i20 = i19;
                        if (h0VarA0.r((i18 & 306783379) == 306783378, i18 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    function27 = function24;
                    if ((1572864 & i10) == 0) {
                    }
                    if ((i10 & 12582912) == 0) {
                    }
                    if ((i10 & 100663296) == 0) {
                    }
                    i18 = i16;
                    i19 = i11 & 512;
                    if (i19 == 0) {
                    }
                    i20 = i19;
                    if (h0VarA0.r((i18 & 306783379) == 306783378, i18 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function26 = function23;
                i15 = i11 & 32;
                if (i15 == 0) {
                }
                function27 = function24;
                if ((1572864 & i10) == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                i18 = i16;
                i19 = i11 & 512;
                if (i19 == 0) {
                }
                i20 = i19;
                if (h0VarA0.r((i18 & 306783379) == 306783378, i18 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            function25 = function22;
            i14 = i11 & 16;
            if (i14 != 0) {
            }
            function26 = function23;
            i15 = i11 & 32;
            if (i15 == 0) {
            }
            function27 = function24;
            if ((1572864 & i10) == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            i18 = i16;
            i19 = i11 & 512;
            if (i19 == 0) {
            }
            i20 = i19;
            if (h0VarA0.r((i18 & 306783379) == 306783378, i18 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        function25 = function22;
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        function26 = function23;
        i15 = i11 & 32;
        if (i15 == 0) {
        }
        function27 = function24;
        if ((1572864 & i10) == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        i18 = i16;
        i19 = i11 & 512;
        if (i19 == 0) {
        }
        i20 = i19;
        if (h0VarA0.r((i18 & 306783379) == 306783378, i18 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011c  */
    @androidx.compose.runtime.internal.k0(endOffset = 2474, key = 1409209698, startOffset = 1865)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(@qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, @qd.m androidx.compose.ui.window.l lVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        androidx.compose.ui.graphics.j5 j5VarD;
        long jN;
        int i15;
        int i16;
        int i17;
        int i18;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j12;
        final androidx.compose.ui.window.l lVar2;
        androidx.compose.runtime.o7 o7VarC0;
        long jD;
        androidx.compose.ui.window.l lVar3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1409209698);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            function24 = function2;
            i12 |= h0VarA0.t0(function24) ? 32 : 16;
        } else {
            function24 = function2;
        }
        int i19 = i11 & 4;
        if (i19 != 0) {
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
                    function25 = function22;
                    i12 |= h0VarA0.t0(function25) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 == 0) {
                    if ((i10 & 24576) == 0) {
                        function26 = function23;
                        i12 |= h0VarA0.t0(function26) ? 16384 : 8192;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            j5VarD = j5Var;
                            int i20 = h0VarA0.M(j5VarD) ? 131072 : 65536;
                            i12 |= i20;
                        } else {
                            j5VarD = j5Var;
                        }
                        i12 |= i20;
                    } else {
                        j5VarD = j5Var;
                    }
                    if ((1572864 & i10) != 0) {
                        if ((i11 & 64) == 0) {
                            jN = j10;
                            int i21 = h0VarA0.U(jN) ? 1048576 : 524288;
                            i12 |= i21;
                        } else {
                            jN = j10;
                        }
                        i12 |= i21;
                    } else {
                        jN = j10;
                    }
                    if ((i10 & 12582912) != 0) {
                        i15 = i12 | (((i11 & 128) == 0 && h0VarA0.U(j11)) ? 8388608 : 4194304);
                    } else {
                        i15 = i12;
                    }
                    int i22 = i15;
                    i16 = i11 & 256;
                    if (i16 == 0) {
                        i18 = i22 | 100663296;
                        i17 = i16;
                    } else if ((i10 & 100663296) == 0) {
                        i17 = i16;
                        i18 = i22 | (h0VarA0.M(lVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c);
                    } else {
                        i17 = i16;
                        i18 = i22;
                    }
                    if (h0VarA0.r((i18 & 38347923) == 38347922, i18 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var3 = g0Var2;
                        function27 = function26;
                        j5Var2 = j5VarD;
                        j12 = j11;
                        lVar2 = lVar;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i19 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if (i13 != 0) {
                                function25 = null;
                            }
                            if (i14 != 0) {
                                function26 = null;
                            }
                            if ((i11 & 32) != 0) {
                                i18 &= -458753;
                                j5VarD = sc.f19294a.b(h0VarA0, 6).d();
                            }
                            if ((i11 & 64) != 0) {
                                jN = sc.f19294a.a(h0VarA0, 6).n();
                                i18 &= -3670017;
                            }
                            if ((i11 & 128) != 0) {
                                jD = c6.d(jN, h0VarA0, (i18 >> 18) & 14);
                                i18 &= -29360129;
                            } else {
                                jD = j11;
                            }
                            if (i17 != 0) {
                                lVar3 = new androidx.compose.ui.window.l(false, false, false, 7, (DefaultConstructorMarker) null);
                            }
                            int i23 = i18;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1409209698, i23, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:66)");
                            }
                            androidx.compose.ui.window.l lVar4 = lVar3;
                            androidx.compose.ui.window.b.a(function0, lVar4, androidx.compose.runtime.internal.a0.e(-488319269, true, new l.d(function24, g0Var2, function25, function26, j5VarD, jN, jD), h0VarA0, 54), h0VarA0, (i23 & 14) | androidx.media3.exoplayer.i5.R0 | (((268435454 & i23) >> 21) & org.objectweb.asm.w.Y1), 0);
                            h0Var2 = h0VarA0;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var2;
                            function27 = function26;
                            j5Var2 = j5VarD;
                            j12 = jD;
                            lVar2 = lVar4;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 32) != 0) {
                                i18 &= -458753;
                            }
                            if ((i11 & 64) != 0) {
                                i18 &= -3670017;
                            }
                            if ((i11 & 128) != 0) {
                                i18 &= -29360129;
                            }
                            jD = j11;
                        }
                        lVar3 = lVar;
                        int i232 = i18;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        androidx.compose.ui.window.l lVar42 = lVar3;
                        androidx.compose.ui.window.b.a(function0, lVar42, androidx.compose.runtime.internal.a0.e(-488319269, true, new l.d(function24, g0Var2, function25, function26, j5VarD, jN, jD), h0VarA0, 54), h0VarA0, (i232 & 14) | androidx.media3.exoplayer.i5.R0 | (((268435454 & i232) >> 21) & org.objectweb.asm.w.Y1), 0);
                        h0Var2 = h0VarA0;
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        g0Var3 = g0Var2;
                        function27 = function26;
                        j5Var2 = j5VarD;
                        j12 = jD;
                        lVar2 = lVar42;
                    }
                    final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28 = function25;
                    final long j13 = jN;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.d0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return e0.f(function0, function2, g0Var3, function28, function27, j5Var2, j13, j12, lVar2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 24576;
                function26 = function23;
                if ((196608 & i10) != 0) {
                }
                if ((1572864 & i10) != 0) {
                }
                if ((i10 & 12582912) != 0) {
                }
                int i222 = i15;
                i16 = i11 & 256;
                if (i16 == 0) {
                }
                if (h0VarA0.r((i18 & 38347923) == 38347922, i18 & 1)) {
                }
                final Function2 function282 = function25;
                final long j132 = jN;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            function25 = function22;
            i14 = i11 & 16;
            if (i14 == 0) {
            }
            function26 = function23;
            if ((196608 & i10) != 0) {
            }
            if ((1572864 & i10) != 0) {
            }
            if ((i10 & 12582912) != 0) {
            }
            int i2222 = i15;
            i16 = i11 & 256;
            if (i16 == 0) {
            }
            if (h0VarA0.r((i18 & 38347923) == 38347922, i18 & 1)) {
            }
            final Function2 function2822 = function25;
            final long j1322 = jN;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        function25 = function22;
        i14 = i11 & 16;
        if (i14 == 0) {
        }
        function26 = function23;
        if ((196608 & i10) != 0) {
        }
        if ((1572864 & i10) != 0) {
        }
        if ((i10 & 12582912) != 0) {
        }
        int i22222 = i15;
        i16 = i11 & 256;
        if (i16 == 0) {
        }
        if (h0VarA0.r((i18 & 38347923) == 38347922, i18 & 1)) {
        }
        final Function2 function28222 = function25;
        final long j13222 = jN;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Function0 function0, Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function2 function23, Function2 function24, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, androidx.compose.ui.window.l lVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        c(function0, function2, g0Var, function22, function23, function24, j5Var, j10, j11, lVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function0 function0, Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function2 function23, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, androidx.compose.ui.window.l lVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        d(function0, function2, g0Var, function22, function23, j5Var, j10, j11, lVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}