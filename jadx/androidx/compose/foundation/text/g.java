package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.x9;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidCursorHandle.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\r\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0017\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0016\"\u001a\u0010\u001a\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0016¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/text/selection/a0;", "offsetProvider", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/unit/m;", "minTouchTargetSize", "", "g", "(Landroidx/compose/foundation/text/selection/a0;Landroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V", "k", "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/graphics/h2;", "handleColor", "m", "(Landroidx/compose/ui/g0;J)Landroidx/compose/ui/g0;", "", "a", "F", "Sqrt2", "Landroidx/compose/ui/unit/i;", "b", "p", "()F", "CursorHandleHeight", "c", "q", "CursorHandleWidth", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidCursorHandle.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 9 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 12 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,106:1\n1047#2,6:107\n75#3:113\n368#4:114\n118#4:167\n70#5:115\n68#5,8:116\n77#5:149\n81#6,6:124\n88#6,6:139\n96#6:148\n402#7,9:130\n411#7,3:145\n249#8,14:150\n57#9:164\n60#10:165\n23#11:166\n66#12:168\n58#12:169\n*S KotlinDebug\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt\n*L\n54#1:107,6\n87#1:113\n64#1:114\n44#1:167\n65#1:115\n65#1:116,8\n65#1:149\n65#1:124,6\n65#1:139,6\n65#1:148\n65#1:130,9\n65#1:145,3\n98#1:150,14\n93#1:164\n93#1:165\n93#1:166\n45#1:168\n45#1:169\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f13599a = 1.4142135f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f13600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f13601c;

    static {
        float f10 = 25;
        f13600b = f10;
        f13601c = (f10 * 2.0f) / 2.4142137f;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00db  */
    @androidx.compose.runtime.internal.k0(endOffset = 3102, key = 1776202187, startOffset = 2042)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(@qd.l final androidx.compose.foundation.text.selection.a0 a0Var, @qd.l final androidx.compose.ui.g0 g0Var, final long j10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        boolean z10;
        Object objR0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1776202187);
        if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? h0VarA0.M(a0Var) : h0VarA0.t0(a0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= ((i11 & 4) == 0 && h0VarA0.U(j10)) ? 256 : 128;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            h0VarA0.u0();
            if ((i10 & 1) == 0 || h0VarA0.H()) {
                if ((i11 & 4) != 0) {
                    androidx.compose.ui.unit.m.f37250b.getClass();
                    j10 = androidx.compose.ui.unit.m.f37252d;
                    i12 &= -897;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1776202187, i12, -1, "androidx.compose.foundation.text.CursorHandle (AndroidCursorHandle.android.kt:51)");
                }
                int i13 = i12 & 14;
                z10 = i13 != 4 || ((i12 & 8) != 0 && h0VarA0.t0(a0Var));
                objR0 = h0VarA0.r0();
                if (!z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new Function1() { // from class: androidx.compose.foundation.text.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return g.h(a0Var, (androidx.compose.ui.semantics.k0) obj);
                        }
                    };
                    h0VarA0.h0(objR0);
                }
                final androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0Var, false, (Function1) objR0, 1, null);
                androidx.compose.foundation.text.selection.l.l(a0Var, androidx.compose.ui.e.f31990a.y(), androidx.compose.runtime.internal.a0.e(-1653527038, true, new Function2() { // from class: androidx.compose.foundation.text.e
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return g.i(j10, g0VarF, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                }, h0VarA0, 54), h0VarA0, i13 | 432);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0VarA0.E();
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                int i132 = i12 & 14;
                if (i132 != 4) {
                    objR0 = h0VarA0.r0();
                    if (!z10) {
                        objR0 = new Function1() { // from class: androidx.compose.foundation.text.d
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return g.h(a0Var, (androidx.compose.ui.semantics.k0) obj);
                            }
                        };
                        h0VarA0.h0(objR0);
                        final androidx.compose.ui.g0 g0VarF2 = androidx.compose.ui.semantics.y.f(g0Var, false, (Function1) objR0, 1, null);
                        androidx.compose.foundation.text.selection.l.l(a0Var, androidx.compose.ui.e.f31990a.y(), androidx.compose.runtime.internal.a0.e(-1653527038, true, new Function2() { // from class: androidx.compose.foundation.text.e
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return g.i(j10, g0VarF2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        }, h0VarA0, 54), h0VarA0, i132 | 432);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                    }
                }
            }
        } else {
            h0VarA0.E();
        }
        final long j11 = j10;
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return g.j(a0Var, g0Var, j11, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(androidx.compose.foundation.text.selection.a0 a0Var, androidx.compose.ui.semantics.k0 k0Var) {
        k0Var.b(androidx.compose.foundation.text.selection.d2.d(), new androidx.compose.foundation.text.selection.c2(m4.Cursor, a0Var.a(), androidx.compose.foundation.text.selection.b2.Middle, true, null));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 3100, key = -1653527038, startOffset = 2608)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit i(long j10, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1653527038, i10, -1, "androidx.compose.foundation.text.CursorHandle.<anonymous> (AndroidCursorHandle.android.kt:63)");
            }
            if (j10 != o0.d.f114479d) {
                h0Var.N(-1244013944);
                androidx.compose.ui.g0 g0VarS = androidx.compose.foundation.layout.u9.s(g0Var, androidx.compose.ui.unit.m.p(j10), androidx.compose.ui.unit.m.m(j10), 0.0f, 0.0f, 12, null);
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.y(), false);
                int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var, 0));
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarS);
                g.a aVar = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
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
                androidx.compose.animation.h0.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
                androidx.compose.runtime.q9.o(h0Var, g0VarN, androidx.compose.foundation.q0.a(aVar, h0Var, Integer.valueOf(iHashCode), h0Var));
                k(null, h0Var, 0, 1);
                h0Var.y();
                h0Var.J();
            } else {
                h0Var.N(-1243644858);
                k(g0Var, h0Var, 0, 0);
                h0Var.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(androidx.compose.foundation.text.selection.a0 a0Var, androidx.compose.ui.g0 g0Var, long j10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        g(a0Var, g0Var, j10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 3373, key = 694251107, startOffset = 3147)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void k(final androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(694251107);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if (h0VarA0.r((i12 & 3) != 2, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(694251107, i12, -1, "androidx.compose.foundation.text.DefaultCursorHandle (AndroidCursorHandle.android.kt:82)");
            }
            x9.a(m(androidx.compose.foundation.layout.u9.y(g0Var, f13601c, f13600b), ((androidx.compose.foundation.text.selection.v5) h0VarA0.f0(androidx.compose.foundation.text.selection.x5.c())).b()), h0VarA0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return g.l(g0Var, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(androidx.compose.ui.g0 g0Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        k(g0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.g0 m(androidx.compose.ui.g0 g0Var, final long j10) {
        return androidx.compose.ui.draw.q.c(g0Var, new Function1() { // from class: androidx.compose.foundation.text.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return g.n(j10, (androidx.compose.ui.draw.k) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.draw.r n(long j10, androidx.compose.ui.draw.k kVar) {
        final float fIntBitsToFloat = Float.intBitsToFloat((int) (kVar.e() >> 32)) / 2.0f;
        final androidx.compose.ui.graphics.l3 l3VarW = androidx.compose.foundation.text.selection.l.w(kVar, fIntBitsToFloat);
        final androidx.compose.ui.graphics.i2 i2VarD = i2.a.d(androidx.compose.ui.graphics.i2.f32542b, j10, 0, 2, null);
        return kVar.O(new Function1() { // from class: androidx.compose.foundation.text.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return g.o(fIntBitsToFloat, l3VarW, i2VarD, (androidx.compose.ui.graphics.drawscope.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(float f10, androidx.compose.ui.graphics.l3 l3Var, androidx.compose.ui.graphics.i2 i2Var, androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = cVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            androidx.compose.ui.graphics.drawscope.j jVarJ = dVarJ5.j();
            androidx.compose.ui.graphics.drawscope.j.j(jVarJ, f10, 0.0f, 2, null);
            o0.g.f114490b.getClass();
            jVarJ.h(45.0f, o0.g.f114491c);
            androidx.compose.ui.graphics.drawscope.f.B3(cVar, l3Var, 0L, 0.0f, null, i2Var, 0, 46, null);
            androidx.compose.animation.f1.a(dVarJ5, jE);
            return Unit.f107790a;
        } catch (Throwable th) {
            androidx.compose.animation.f1.a(dVarJ5, jE);
            throw th;
        }
    }

    public static final float p() {
        return f13600b;
    }

    public static final float q() {
        return f13601c;
    }
}