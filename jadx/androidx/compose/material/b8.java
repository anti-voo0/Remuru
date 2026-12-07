package androidx.compose.material;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Divider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/unit/i;", "thickness", "startIndent", "", "b", "(Landroidx/compose/ui/g0;JFFLandroidx/compose/runtime/h0;II)V", "", "a", "F", "DividerAlpha", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDivider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Divider.kt\nandroidx/compose/material/DividerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,68:1\n113#2:69\n113#2:70\n123#2:72\n75#3:71\n*S KotlinDebug\n*F\n+ 1 Divider.kt\nandroidx/compose/material/DividerKt\n*L\n49#1:69\n50#1:70\n60#1:72\n60#1:71\n*E\n"})
public final class b8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f16358a = 0.12f;

    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 2367, key = -1249392198, startOffset = 1760)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(@qd.m androidx.compose.ui.g0 g0Var, long j10, float f10, float f11, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        long jW;
        float f12;
        int i13;
        float f13;
        androidx.compose.ui.g0 g0Var3;
        final float f14;
        androidx.compose.runtime.o7 o7VarC0;
        float f15;
        float fA;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1249392198);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i12 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            jW = j10;
            i12 |= ((i11 & 2) == 0 && h0VarA0.U(jW)) ? 32 : 16;
        } else {
            jW = j10;
        }
        int i15 = i11 & 4;
        if (i15 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                f12 = f10;
                i12 |= h0VarA0.R(f12) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    f13 = f11;
                    i12 |= h0VarA0.R(f13) ? 2048 : 1024;
                }
                if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        g0Var3 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i11 & 2) != 0) {
                            jW = androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0VarA0, 6).i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                            i12 &= -113;
                        }
                        if (i15 != 0) {
                            f12 = 1;
                        }
                        if (i13 != 0) {
                            f15 = 0;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-1249392198, i12, -1, "androidx.compose.material.Divider (Divider.kt:50)");
                        }
                        androidx.compose.ui.g0 g0VarW = f15 != 0.0f ? androidx.compose.ui.g0.O : androidx.compose.foundation.layout.d8.w(androidx.compose.ui.g0.O, f15, 0.0f, 0.0f, 0.0f, 14, null);
                        androidx.compose.ui.unit.i.f37235b.getClass();
                        if (androidx.compose.ui.unit.i.l(f12, androidx.compose.ui.unit.i.f37236c)) {
                            h0VarA0.N(-455913241);
                            h0VarA0.J();
                            fA = f12;
                        } else {
                            h0VarA0.N(-455979798);
                            fA = 1.0f / ((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).a();
                            h0VarA0.J();
                        }
                        androidx.compose.foundation.layout.c0.b(androidx.compose.foundation.y.d(androidx.compose.foundation.layout.u9.i(androidx.compose.foundation.layout.u9.h(g0Var3.w3(g0VarW), 0.0f, 1, null), fA), jW, null, 2, null), h0VarA0, 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        f14 = f15;
                    } else {
                        h0VarA0.E();
                        if ((i11 & 2) != 0) {
                            i12 &= -113;
                        }
                        g0Var3 = g0Var2;
                    }
                    f15 = f13;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    if (f15 != 0.0f) {
                    }
                    androidx.compose.ui.unit.i.f37235b.getClass();
                    if (androidx.compose.ui.unit.i.l(f12, androidx.compose.ui.unit.i.f37236c)) {
                    }
                    androidx.compose.foundation.layout.c0.b(androidx.compose.foundation.y.d(androidx.compose.foundation.layout.u9.i(androidx.compose.foundation.layout.u9.h(g0Var3.w3(g0VarW), 0.0f, 1, null), fA), jW, null, 2, null), h0VarA0, 0);
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    f14 = f15;
                } else {
                    h0VarA0.E();
                    g0Var3 = g0Var2;
                    f14 = f13;
                }
                final float f16 = f12;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    final androidx.compose.ui.g0 g0Var4 = g0Var3;
                    final long j11 = jW;
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.a8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return b8.c(g0Var4, j11, f16, f14, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 3072;
            f13 = f11;
            if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            }
            final float f162 = f12;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        f12 = f10;
        i13 = i11 & 8;
        if (i13 != 0) {
        }
        f13 = f11;
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
        }
        final float f1622 = f12;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(androidx.compose.ui.g0 g0Var, long j10, float f10, float f11, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        b(g0Var, j10, f10, f11, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}