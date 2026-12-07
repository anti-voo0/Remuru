package u9;

import androidx.compose.foundation.a2;
import androidx.compose.foundation.layout.c9;
import androidx.compose.foundation.layout.d8;
import androidx.compose.foundation.layout.p0;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.layout.u9;
import androidx.compose.foundation.q0;
import androidx.compose.foundation.r0;
import androidx.compose.foundation.s0;
import androidx.compose.material3.qj;
import androidx.compose.material3.t10;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.z0;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.layout.f1;
import androidx.compose.ui.node.g;
import androidx.media3.exoplayer.i5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MainAppDialogConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0004\u001ab\u0010\u0014\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u000f\u0010\u0016\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\"\u0017\u0010\u001c\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0017\u0010\u001f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b¨\u0006!²\u0006\f\u0010 \u001a\u00020\f8\nX\u008a\u0084\u0002"}, d2 = {"Lu9/g;", "config", "", "o", "(Lu9/g;Landroidx/compose/runtime/h0;I)V", "u", "Lkotlin/Function0;", "onClick", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/unit/i;", "height", "", "enabled", "Landroidx/compose/ui/graphics/j5;", "cornerShape", "Landroidx/compose/ui/graphics/h2;", "pressedOverlayColor", "Landroidx/compose/runtime/q;", "content", "k", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;FZLandroidx/compose/ui/graphics/j5;JLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "y", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;", "a", "F", "z", "()F", "MAX_DROPDOWN_TABLET_WIDTH", "b", "A", "MAX_IN_DROPDOWN_TABLET_HEIGHT", "isPressed", "common_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMainAppDialogConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainAppDialogConfig.kt\ncom/sand/airdroidkid/common/ui/chatui/component/MainAppDialogConfigKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,151:1\n118#2:152\n118#2:165\n118#2:201\n118#2:202\n118#2:203\n118#2:316\n118#2:317\n1047#3,6:153\n1047#3,6:159\n70#4:166\n68#4,8:167\n77#4:200\n81#5,6:175\n88#5,6:190\n96#5:199\n81#5,6:215\n88#5,6:230\n96#5:239\n81#5,6:252\n88#5,6:267\n81#5,6:285\n88#5,6:300\n96#5:309\n96#5:313\n402#6,9:181\n411#6,3:196\n402#6,9:221\n411#6,3:236\n402#6,9:258\n411#6:273\n402#6,9:291\n411#6,3:306\n412#6,2:311\n87#7:204\n83#7,10:205\n94#7:240\n87#7:241\n83#7,10:242\n94#7:314\n99#8:274\n95#8,10:275\n106#8:310\n85#9:315\n*S KotlinDebug\n*F\n+ 1 MainAppDialogConfig.kt\ncom/sand/airdroidkid/common/ui/chatui/component/MainAppDialogConfigKt\n*L\n115#1:152\n130#1:165\n139#1:201\n143#1:202\n144#1:203\n149#1:316\n150#1:317\n121#1:153,6\n129#1:159,6\n124#1:166\n124#1:167,8\n124#1:200\n124#1:175,6\n124#1:190,6\n124#1:199\n71#1:215,6\n71#1:230,6\n71#1:239\n99#1:252,6\n99#1:267,6\n102#1:285,6\n102#1:300,6\n102#1:309\n99#1:313\n124#1:181,9\n124#1:196,3\n71#1:221,9\n71#1:236,3\n99#1:258,9\n99#1:273\n102#1:291,9\n102#1:306,3\n99#1:311,2\n71#1:204\n71#1:205,10\n71#1:240\n99#1:241\n99#1:242,10\n99#1:314\n102#1:274\n102#1:275,10\n102#1:310\n122#1:315\n*E\n"})
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f119001a = 540;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f119002b = 600;

    public static final float A() {
        return f119002b;
    }

    public static Unit e(Function0 function0) {
        function0.invoke();
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00de  */
    @k0(endOffset = 4753, key = 1059840104, startOffset = 3834)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(@qd.l final Function0<Unit> onClick, @qd.m g0 g0Var, float f10, boolean z10, @qd.m j5 j5Var, long j10, @qd.l final Function2<? super h0, ? super Integer, Unit> content, @qd.m h0 h0Var, final int i10, final int i11) {
        int i12;
        g0 g0Var2;
        int i13;
        float f11;
        int i14;
        boolean z11;
        j5 j5VarK;
        long jW;
        int i15;
        final float f12;
        long j11;
        final boolean z12;
        o7 o7VarC0;
        int i16;
        int i17;
        long j12;
        Intrinsics.p(onClick, "onClick");
        Intrinsics.p(content, "content");
        h0 h0VarA0 = h0Var.a0(1059840104);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(onClick) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i18 = i11 & 2;
        if (i18 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= i5.R0;
            } else {
                if ((i10 & i5.R0) == 0) {
                    f11 = f10;
                    i12 |= h0VarA0.R(f11) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 == 0) {
                    if ((i10 & 3072) == 0) {
                        z11 = z10;
                        i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i11 & 16) == 0) {
                            j5VarK = j5Var;
                            int i19 = h0VarA0.M(j5VarK) ? 16384 : 8192;
                            i12 |= i19;
                        } else {
                            j5VarK = j5Var;
                        }
                        i12 |= i19;
                    } else {
                        j5VarK = j5Var;
                    }
                    if ((196608 & i10) != 0) {
                        jW = j10;
                        i12 |= ((i11 & 32) == 0 && h0VarA0.U(jW)) ? 131072 : 65536;
                    } else {
                        jW = j10;
                    }
                    if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.t0(content) ? 1048576 : 524288;
                    }
                    i15 = i12;
                    if (h0VarA0.r((i12 & 599187) == 599186, i15 & 1)) {
                        h0VarA0.E();
                        f12 = f11;
                        j11 = jW;
                        z12 = z11;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i18 != 0) {
                                g0Var2 = g0.O;
                            }
                            if (i13 != 0) {
                                f11 = 26;
                            }
                            if (i14 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 16) != 0) {
                                i16 = i15 & (-57345);
                                j5VarK = androidx.compose.foundation.shape.o.k();
                            } else {
                                i16 = i15;
                            }
                            if ((i11 & 32) != 0) {
                                jW = h2.w(qj.f26453a.a(h0VarA0, qj.f26454b).k0(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i16 & (-458753);
                            } else {
                                i17 = i16;
                            }
                        } else {
                            h0VarA0.E();
                            i17 = (i11 & 16) != 0 ? i15 & (-57345) : i15;
                            if ((i11 & 32) != 0) {
                                i17 &= -458753;
                            }
                        }
                        boolean z13 = z11;
                        h0VarA0.i0();
                        if (j0.G()) {
                            j0.Q(1059840104, i17, -1, "com.sand.airdroidkid.common.ui.chatui.component.DialogButtonContainer (MainAppDialogConfig.kt:119)");
                        }
                        Object objR0 = h0VarA0.r0();
                        h0.a aVar = h0.f30440a;
                        if (objR0 == aVar.a()) {
                            objR0 = androidx.compose.foundation.interaction.i.a();
                            h0VarA0.h0(objR0);
                        }
                        androidx.compose.foundation.interaction.j jVar = (androidx.compose.foundation.interaction.j) objR0;
                        if (l(androidx.compose.foundation.interaction.m.a(jVar, h0VarA0, 6))) {
                            j12 = jW;
                        } else {
                            h2.f32494b.getClass();
                            j12 = h2.f32506n;
                        }
                        g0 g0VarD = androidx.compose.foundation.y.d(androidx.compose.ui.draw.l.a(u9.i(g0Var2, f11), j5VarK), j12, null, 2, null);
                        boolean z14 = (i17 & 14) == 4;
                        Object objR02 = h0VarA0.r0();
                        if (z14 || objR02 == aVar.a()) {
                            objR02 = new Function0() { // from class: u9.h
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return r.e(onClick);
                                }
                            };
                            h0VarA0.h0(objR02);
                        }
                        g0 g0VarU = d8.u(a2.o(g0VarD, jVar, null, z13, null, null, (Function0) objR02, 24, null), 10, 0.0f, 2, null);
                        f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), false);
                        int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                        z0 z0VarU = h0VarA0.u();
                        g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarU);
                        g.a aVar2 = androidx.compose.ui.node.g.S;
                        Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
                        if (h0VarA0.b0() == null) {
                            androidx.compose.runtime.a0.r();
                            throw null;
                        }
                        h0VarA0.A();
                        if (h0VarA0.Y()) {
                            h0VarA0.z0(function0B);
                        } else {
                            h0VarA0.v();
                        }
                        androidx.compose.animation.h0.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU);
                        q9.o(h0VarA0, g0VarN, q0.a(aVar2, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
                        if (r0.a((i17 >> 18) & 14, content, h0VarA0)) {
                            j0.P();
                        }
                        f12 = f11;
                        j11 = jW;
                        z12 = z13;
                    }
                    final j5 j5Var2 = j5VarK;
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        final g0 g0Var3 = g0Var2;
                        final long j13 = j11;
                        ((m6) o7VarC0).a(new Function2() { // from class: u9.i
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return r.n(onClick, g0Var3, f12, z12, j5Var2, j13, content, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 3072;
                z11 = z10;
                if ((i10 & 24576) != 0) {
                }
                if ((196608 & i10) != 0) {
                }
                if ((i10 & 1572864) == 0) {
                }
                i15 = i12;
                if (h0VarA0.r((i12 & 599187) == 599186, i15 & 1)) {
                }
                final j5 j5Var22 = j5VarK;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            f11 = f10;
            i14 = i11 & 8;
            if (i14 == 0) {
            }
            z11 = z10;
            if ((i10 & 24576) != 0) {
            }
            if ((196608 & i10) != 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            i15 = i12;
            if (h0VarA0.r((i12 & 599187) == 599186, i15 & 1)) {
            }
            final j5 j5Var222 = j5VarK;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        f11 = f10;
        i14 = i11 & 8;
        if (i14 == 0) {
        }
        z11 = z10;
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        i15 = i12;
        if (h0VarA0.r((i12 & 599187) == 599186, i15 & 1)) {
        }
        final j5 j5Var2222 = j5VarK;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    private static final boolean l(d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    private static final Unit m(Function0 function0) {
        function0.invoke();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function0 function0, g0 g0Var, float f10, boolean z10, j5 j5Var, long j10, Function2 function2, int i10, int i11, h0 h0Var, int i12) {
        k(function0, g0Var, f10, z10, j5Var, j10, function2, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @k0(endOffset = 2796, key = -1780179775, startOffset = 1814)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void o(@qd.l final g config, @qd.m h0 h0Var, final int i10) {
        int i11;
        h0 h0Var2;
        long jM;
        Intrinsics.p(config, "config");
        h0 h0VarA0 = h0Var.a0(-1780179775);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(config) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (j0.G()) {
                j0.Q(-1780179775, i11, -1, "com.sand.airdroidkid.common.ui.chatui.component.MainAppDialog (MainAppDialogConfig.kt:46)");
            }
            h2 h2VarN = config.n();
            if (h2VarN == null) {
                h0VarA0.N(-1355775285);
                jM = qj.f26453a.a(h0VarA0, qj.f26454b).g();
                h0VarA0.J();
            } else {
                h0VarA0.N(-1355776866);
                h0VarA0.J();
                jM = h2VarN.M();
            }
            long j10 = jM;
            j5 j5VarS = config.s();
            if (j5VarS == null) {
                h0VarA0.N(-1355772757);
                j5VarS = qj.f26453a.d(h0VarA0, qj.f26454b).g();
            } else {
                h0VarA0.N(-1355773904);
            }
            h0VarA0.J();
            j5 j5Var = j5VarS;
            g0 g0VarQ = config.q();
            if (g0VarQ == null) {
                h0VarA0.N(-1355770595);
                g0VarQ = y(h0VarA0, 0);
            } else {
                h0VarA0.N(-1355771184);
            }
            h0VarA0.J();
            h0Var2 = h0VarA0;
            androidx.compose.material3.m.b(config.r(), androidx.compose.runtime.internal.a0.e(-2146820343, true, new Function2() { // from class: u9.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return r.p(config, (h0) obj, ((Integer) obj2).intValue());
                }
            }, h0VarA0, 54), g0VarQ, androidx.compose.runtime.internal.a0.e(1992166411, true, new Function2() { // from class: u9.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return r.q(config, (h0) obj, ((Integer) obj2).intValue());
                }
            }, h0VarA0, 54), null, androidx.compose.runtime.internal.a0.e(1836185869, true, new Function2() { // from class: u9.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return r.r(config, (h0) obj, ((Integer) obj2).intValue());
                }
            }, h0VarA0, 54), androidx.compose.runtime.internal.a0.e(1758195598, true, new Function2() { // from class: u9.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return r.s(config, (h0) obj, ((Integer) obj2).intValue());
                }
            }, h0VarA0, 54), j5Var, j10, 0L, 0L, 0L, 0.0f, new androidx.compose.ui.window.l(config.l(), config.l(), false, 4, (DefaultConstructorMarker) null), h0Var2, 1772592, 0, 7696);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: u9.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return r.t(config, i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = 2636, key = -2146820343, startOffset = 2582)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit p(g gVar, h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-2146820343, i10, -1, "com.sand.airdroidkid.common.ui.chatui.component.MainAppDialog.<anonymous> (MainAppDialogConfig.kt:64)");
            }
            Function2 function2M = gVar.m();
            if (function2M == null) {
                h0Var.N(433202384);
            } else {
                h0Var.N(-1510046383);
                function2M.invoke(h0Var, 0);
            }
            h0Var.J();
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = 2556, key = 1992166411, startOffset = 2502)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit q(g gVar, h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (j0.G()) {
                j0.Q(1992166411, i10, -1, "com.sand.airdroidkid.common.ui.chatui.component.MainAppDialog.<anonymous> (MainAppDialogConfig.kt:61)");
            }
            Function2 function2P = gVar.p();
            if (function2P == null) {
                h0Var.N(771489934);
            } else {
                h0Var.N(-1083491885);
                function2P.invoke(h0Var, 0);
            }
            h0Var.J();
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = 2692, key = 1836185869, startOffset = 2654)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit r(g gVar, h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (j0.G()) {
                j0.Q(1836185869, i10, -1, "com.sand.airdroidkid.common.ui.chatui.component.MainAppDialog.<anonymous> (MainAppDialogConfig.kt:67)");
            }
            if (s0.a(0, gVar.t(), h0Var)) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = 2788, key = 1758195598, startOffset = 2709)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit s(g gVar, h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (j0.G()) {
                j0.Q(1758195598, i10, -1, "com.sand.airdroidkid.common.ui.chatui.component.MainAppDialog.<anonymous> (MainAppDialogConfig.kt:70)");
            }
            g0.a aVar = g0.O;
            f1 f1VarB = p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0Var, 0);
            int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var, 0));
            z0 z0VarU = h0Var.u();
            g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            androidx.compose.animation.h0.a(aVar2, h0Var, f1VarB, h0Var, z0VarU);
            q9.o(h0Var, g0VarN, q0.a(aVar2, h0Var, Integer.valueOf(iHashCode), h0Var));
            if (r0.a(0, gVar.o(), h0Var)) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(g gVar, int i10, h0 h0Var, int i11) {
        o(gVar, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @k0(endOffset = 3820, key = 499924821, startOffset = 2850)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void u(@qd.l final g config, @qd.m h0 h0Var, final int i10) {
        int i11;
        final long jM;
        Intrinsics.p(config, "config");
        h0 h0VarA0 = h0Var.a0(499924821);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(config) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (j0.G()) {
                j0.Q(499924821, i11, -1, "com.sand.airdroidkid.common.ui.chatui.component.MainAppDialogNoPadding (MainAppDialogConfig.kt:81)");
            }
            h2 h2VarN = config.n();
            if (h2VarN == null) {
                h0VarA0.N(-608579201);
                jM = qj.f26453a.a(h0VarA0, qj.f26454b).g();
                h0VarA0.J();
            } else {
                h0VarA0.N(-608580782);
                h0VarA0.J();
                jM = h2VarN.M();
            }
            final j5 j5VarS = config.s();
            if (j5VarS == null) {
                h0VarA0.N(-608576673);
                j5VarS = qj.f26453a.d(h0VarA0, qj.f26454b).g();
            } else {
                h0VarA0.N(-608577820);
            }
            h0VarA0.J();
            g0 g0VarQ = config.q();
            if (g0VarQ == null) {
                h0VarA0.N(-608574511);
                g0VarQ = y(h0VarA0, 0);
            } else {
                h0VarA0.N(-608575100);
            }
            h0VarA0.J();
            androidx.compose.material3.i.o(config.r(), g0VarQ, new androidx.compose.ui.window.l(config.l(), config.l(), false, 4, (DefaultConstructorMarker) null), androidx.compose.runtime.internal.a0.e(-1260461989, true, new Function2() { // from class: u9.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return r.v(j5VarS, jM, config, (h0) obj, ((Integer) obj2).intValue());
                }
            }, h0VarA0, 54), h0VarA0, 3072, 0);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: u9.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return r.x(config, i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = 3818, key = -1260461989, startOffset = 3453)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit v(j5 j5Var, long j10, final g gVar, h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-1260461989, i10, -1, "com.sand.airdroidkid.common.ui.chatui.component.MainAppDialogNoPadding.<anonymous> (MainAppDialogConfig.kt:94)");
            }
            t10.c(null, j5Var, j10, 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.a0.e(69855990, true, new Function2() { // from class: u9.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return r.w(gVar, (h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, 12582912, 121);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = 3812, key = 69855990, startOffset = 3560)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit w(g gVar, h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (j0.G()) {
                j0.Q(69855990, i10, -1, "com.sand.airdroidkid.common.ui.chatui.component.MainAppDialogNoPadding.<anonymous>.<anonymous> (MainAppDialogConfig.kt:98)");
            }
            g0.a aVar = g0.O;
            androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
            t.n nVarY = tVar.y();
            e.a aVar2 = androidx.compose.ui.e.f31990a;
            f1 f1VarB = p0.b(nVarY, aVar2.u(), h0Var, 0);
            int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var, 0));
            z0 z0VarU = h0Var.u();
            g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
            g.a aVar3 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            androidx.compose.animation.h0.a(aVar3, h0Var, f1VarB, h0Var, z0VarU);
            q9.o(h0Var, g0VarN, q0.a(aVar3, h0Var, Integer.valueOf(iHashCode), h0Var));
            gVar.t().invoke(h0Var, 0);
            gVar.o().invoke(h0Var, 0);
            f1 f1VarE = c9.e(tVar.w(), aVar2.w(), h0Var, 0);
            int iHashCode2 = Long.hashCode(androidx.compose.runtime.a0.l(h0Var, 0));
            z0 z0VarU2 = h0Var.u();
            g0 g0VarN2 = androidx.compose.ui.n.n(h0Var, aVar);
            Function0<androidx.compose.ui.node.g> function0B2 = aVar3.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B2);
            } else {
                h0Var.v();
            }
            androidx.compose.animation.h0.a(aVar3, h0Var, f1VarE, h0Var, z0VarU2);
            q9.o(h0Var, g0VarN2, q0.a(aVar3, h0Var, Integer.valueOf(iHashCode2), h0Var));
            Function2 function2P = gVar.p();
            if (function2P == null) {
                h0Var.N(-1224793443);
            } else {
                h0Var.N(2038700516);
                function2P.invoke(h0Var, 0);
            }
            h0Var.J();
            Function2 function2M = gVar.m();
            if (function2M == null) {
                h0Var.N(-1224742851);
            } else {
                h0Var.N(2038702148);
                function2M.invoke(h0Var, 0);
            }
            h0Var.J();
            if (androidx.compose.material3.h.a(h0Var)) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(g gVar, int i10, h0 h0Var, int i11) {
        u(gVar, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @k0(endOffset = 5058, key = -518321648, startOffset = 4767)
    @qd.l
    @androidx.compose.runtime.q
    public static final g0 y(@qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-518321648, i10, -1, "com.sand.airdroidkid.common.ui.chatui.component.getDialogModifierForDevice (MainAppDialogConfig.kt:135)");
        }
        g0 g0VarU = w9.f.a(h0Var, 0) ? d8.u(g0.O, 24, 0.0f, 2, null) : u9.D(d8.u(g0.O, 24, 0.0f, 2, null), 0.0f, 320, 1, null);
        if (j0.G()) {
            j0.P();
        }
        return g0VarU;
    }

    public static final float z() {
        return f119001a;
    }
}