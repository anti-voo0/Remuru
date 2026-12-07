package androidx.compose.material3;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Divider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\b\u001a-\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/unit/i;", "thickness", "Landroidx/compose/ui/graphics/h2;", "color", "", "h", "(Landroidx/compose/ui/g0;FJLandroidx/compose/runtime/h0;II)V", "k", "f", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDivider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Divider.kt\nandroidx/compose/material3/DividerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,119:1\n1282#2,6:120\n1282#2,6:126\n75#3:132\n123#4:133\n30#5:134\n30#5:141\n30#5:145\n30#5:152\n53#6,3:135\n60#6:139\n53#6,3:142\n53#6,3:146\n70#6:150\n53#6,3:153\n57#7:138\n61#7:149\n22#8:140\n22#8:151\n*S KotlinDebug\n*F\n+ 1 Divider.kt\nandroidx/compose/material3/DividerKt\n*L\n54#1:120,6\n82#1:126,6\n103#1:132\n103#1:133\n58#1:134\n59#1:141\n86#1:145\n87#1:152\n58#1:135,3\n59#1:139\n59#1:142,3\n86#1:146,3\n87#1:150\n87#1:153,3\n59#1:138\n87#1:149\n59#1:140\n87#1:151\n*E\n"})
public final class od {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    @Deprecated(message = "Renamed to HorizontalDivider", replaceWith = @ReplaceWith(expression = "HorizontalDivider(modifier, thickness, color)", imports = {}))
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(@qd.m androidx.compose.ui.g0 g0Var, float f10, long j10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        float f11;
        long j11;
        androidx.compose.ui.g0 g0Var3;
        float fB;
        long jA;
        androidx.compose.runtime.o7 o7VarC0;
        float fA;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1562471785);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i12 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 == 0) {
            if ((i10 & 48) == 0) {
                f11 = f10;
                i12 |= h0VarA0.R(f11) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    j11 = j10;
                    int i15 = h0VarA0.U(j11) ? 256 : 128;
                    i12 |= i15;
                } else {
                    j11 = j10;
                }
                i12 |= i15;
            } else {
                j11 = j10;
            }
            if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) == 146, i12 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
                fB = f11;
                jA = j11;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    g0Var3 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    fB = i14 != 0 ? id.f22922a.b() : f11;
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = id.f22922a.a(h0VarA0, 6);
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(1562471785, i12, -1, "androidx.compose.material3.Divider (Divider.kt:99)");
                    }
                    androidx.compose.ui.unit.i.f37235b.getClass();
                    if (androidx.compose.ui.unit.i.l(fB, androidx.compose.ui.unit.i.f37236c)) {
                        h0VarA0.N(-1258183496);
                        h0VarA0.J();
                        fA = fB;
                    } else {
                        h0VarA0.N(-1258250053);
                        fA = 1.0f / ((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).a();
                        h0VarA0.J();
                    }
                    androidx.compose.foundation.layout.c0.b(androidx.compose.foundation.y.d(androidx.compose.foundation.layout.u9.i(androidx.compose.foundation.layout.u9.h(g0Var3, 0.0f, 1, null), fA), jA, null, 2, null), h0VarA0, 0);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                } else {
                    h0VarA0.E();
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    g0Var3 = g0Var2;
                    fB = f11;
                }
                jA = j11;
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                androidx.compose.ui.unit.i.f37235b.getClass();
                if (androidx.compose.ui.unit.i.l(fB, androidx.compose.ui.unit.i.f37236c)) {
                }
                androidx.compose.foundation.layout.c0.b(androidx.compose.foundation.y.d(androidx.compose.foundation.layout.u9.i(androidx.compose.foundation.layout.u9.h(g0Var3, 0.0f, 1, null), fA), jA, null, 2, null), h0VarA0, 0);
                if (androidx.compose.runtime.j0.G()) {
                }
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                final androidx.compose.ui.g0 g0Var4 = g0Var3;
                final float f12 = fB;
                final long j12 = jA;
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.jd
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return od.g(g0Var4, f12, j12, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 48;
        f11 = f10;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) == 146, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(androidx.compose.ui.g0 g0Var, float f10, long j10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        f(g0Var, f10, j10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(@qd.m androidx.compose.ui.g0 g0Var, float f10, long j10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        float f11;
        final long jA;
        androidx.compose.ui.g0 g0Var3;
        final float fB;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(75144485);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i12 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 == 0) {
            if ((i10 & 48) == 0) {
                f11 = f10;
                i12 |= h0VarA0.R(f11) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                jA = j10;
                i12 |= ((i11 & 4) == 0 && h0VarA0.U(jA)) ? 256 : 128;
            } else {
                jA = j10;
            }
            boolean z10 = true;
            if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) == 146, i12 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
                fB = f11;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    g0Var3 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    fB = i14 != 0 ? id.f22922a.b() : f11;
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = id.f22922a.a(h0VarA0, 6);
                    }
                } else {
                    h0VarA0.E();
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    g0Var3 = g0Var2;
                    fB = f11;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(75144485, i12, -1, "androidx.compose.material3.HorizontalDivider (Divider.kt:53)");
                }
                androidx.compose.ui.g0 g0VarI = androidx.compose.foundation.layout.u9.i(androidx.compose.foundation.layout.u9.h(g0Var3, 0.0f, 1, null), fB);
                boolean z11 = (i12 & org.objectweb.asm.w.Y1) == 32;
                if ((((i12 & 896) ^ androidx.media3.exoplayer.i5.R0) <= 256 || !h0VarA0.U(jA)) && (i12 & androidx.media3.exoplayer.i5.R0) != 256) {
                    z10 = false;
                }
                boolean z12 = z11 | z10;
                Object objR0 = h0VarA0.r0();
                if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new Function1() { // from class: androidx.compose.material3.md
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return od.i(fB, jA, (androidx.compose.ui.graphics.drawscope.f) obj);
                        }
                    };
                    h0VarA0.h0(objR0);
                }
                androidx.compose.foundation.q1.e(g0VarI, (Function1) objR0, h0VarA0, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                final androidx.compose.ui.g0 g0Var4 = g0Var3;
                final float f12 = fB;
                final long j11 = jA;
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.nd
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return od.j(g0Var4, f12, j11, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 48;
        f11 = f10;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        boolean z102 = true;
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) == 146, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(float f10, long j10, androidx.compose.ui.graphics.drawscope.f fVar) {
        float fVa = fVar.va(f10);
        float f11 = 2;
        androidx.compose.ui.graphics.drawscope.f.Y2(fVar, j10, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fVar.va(f10) / f11)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.e() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fVar.va(f10) / f11)) & 4294967295L), fVa, 0, null, 0.0f, null, 0, 496, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(androidx.compose.ui.g0 g0Var, float f10, long j10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        h(g0Var, f10, j10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(@qd.m androidx.compose.ui.g0 g0Var, float f10, long j10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        float f11;
        final long jA;
        androidx.compose.ui.g0 g0Var3;
        final float fB;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1534852205);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i12 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 == 0) {
            if ((i10 & 48) == 0) {
                f11 = f10;
                i12 |= h0VarA0.R(f11) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                jA = j10;
                i12 |= ((i11 & 4) == 0 && h0VarA0.U(jA)) ? 256 : 128;
            } else {
                jA = j10;
            }
            boolean z10 = true;
            if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) == 146, i12 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
                fB = f11;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    g0Var3 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    fB = i14 != 0 ? id.f22922a.b() : f11;
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = id.f22922a.a(h0VarA0, 6);
                    }
                } else {
                    h0VarA0.E();
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    g0Var3 = g0Var2;
                    fB = f11;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1534852205, i12, -1, "androidx.compose.material3.VerticalDivider (Divider.kt:81)");
                }
                androidx.compose.ui.g0 g0VarB = androidx.compose.foundation.layout.u9.B(androidx.compose.foundation.layout.u9.d(g0Var3, 0.0f, 1, null), fB);
                boolean z11 = (i12 & org.objectweb.asm.w.Y1) == 32;
                if ((((i12 & 896) ^ androidx.media3.exoplayer.i5.R0) <= 256 || !h0VarA0.U(jA)) && (i12 & androidx.media3.exoplayer.i5.R0) != 256) {
                    z10 = false;
                }
                boolean z12 = z11 | z10;
                Object objR0 = h0VarA0.r0();
                if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new Function1() { // from class: androidx.compose.material3.kd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return od.l(fB, jA, (androidx.compose.ui.graphics.drawscope.f) obj);
                        }
                    };
                    h0VarA0.h0(objR0);
                }
                androidx.compose.foundation.q1.e(g0VarB, (Function1) objR0, h0VarA0, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                final androidx.compose.ui.g0 g0Var4 = g0Var3;
                final float f12 = fB;
                final long j11 = jA;
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ld
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return od.m(g0Var4, f12, j11, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 48;
        f11 = f10;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        boolean z102 = true;
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) == 146, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(float f10, long j10, androidx.compose.ui.graphics.drawscope.f fVar) {
        float fVa = fVar.va(f10);
        float f11 = 2;
        androidx.compose.ui.graphics.drawscope.f.Y2(fVar, j10, (((long) Float.floatToRawIntBits(fVar.va(f10) / f11)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(fVar.va(f10) / f11)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.e() & 4294967295L)))) & 4294967295L), fVa, 0, null, 0.0f, null, 0, 496, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.ui.g0 g0Var, float f10, long j10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        k(g0Var, f10, j10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}