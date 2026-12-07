package androidx.compose.material3;

import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.i2;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Icon.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a5\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a5\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0016\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/graphics/vector/d;", "imageVector", "", "contentDescription", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/h2;", "tint", "", "p", "(Landroidx/compose/ui/graphics/vector/d;Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/graphics/l3;", "bitmap", "n", "(Landroidx/compose/ui/graphics/l3;Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/graphics/painter/e;", "painter", "o", "(Landroidx/compose/ui/graphics/painter/e;Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/graphics/o2;", "i", "(Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/o2;Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V", "u", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/painter/e;)Landroidx/compose/ui/g0;", "Lo0/n;", "", "v", "(J)Z", "a", "Landroidx/compose/ui/g0;", "DefaultIconSizeModifier", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIcon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Icon.kt\nandroidx/compose/material3/IconKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,220:1\n75#2:221\n75#2:222\n75#2:229\n1282#3,6:223\n1282#3,6:230\n1282#3,6:236\n1282#3,6:242\n57#4:248\n61#4:251\n60#5:249\n70#5:252\n22#6:250\n1#7:253\n*S KotlinDebug\n*F\n+ 1 Icon.kt\nandroidx/compose/material3/IconKt\n*L\n69#1:221\n105#1:222\n142#1:229\n107#1:223,6\n145#1:230,6\n148#1:236,6\n196#1:242,6\n216#1:248\n216#1:251\n216#1:249\n216#1:252\n216#1:250\n*E\n"})
public final class ni {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.g0 f25187a = androidx.compose.foundation.layout.u9.w(androidx.compose.ui.g0.O, c0.n2.f67572a.f());

    public static Unit c(androidx.compose.ui.graphics.layer.c cVar, androidx.compose.ui.graphics.drawscope.c cVar2) {
        androidx.compose.ui.graphics.layer.e.a(cVar2, cVar);
        return Unit.f107790a;
    }

    public static Unit g(androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@qd.l final androidx.compose.ui.graphics.painter.e eVar, @qd.m final androidx.compose.ui.graphics.o2 o2Var, @qd.m final String str, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        String str2;
        final androidx.compose.ui.g0 g0Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1755070997);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(eVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(o2Var) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
            str2 = str;
        } else {
            str2 = str;
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i12 |= h0VarA0.M(str2) ? 256 : 128;
            }
        }
        int i13 = i11 & 8;
        if (i13 == 0) {
            if ((i10 & 3072) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
            }
            if (h0VarA0.r((i12 & 1171) == 1170, i12 & 1)) {
                h0VarA0.E();
            } else {
                androidx.compose.ui.g0 g0Var3 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1755070997, i12, -1, "androidx.compose.material3.Icon (Icon.kt:189)");
                }
                androidx.compose.ui.graphics.h2.f32494b.getClass();
                long j10 = androidx.compose.ui.graphics.h2.f32507o;
                boolean zT0 = h0VarA0.t0(o2Var);
                Object objR0 = h0VarA0.r0();
                if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new Function1() { // from class: androidx.compose.material3.gi
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ni.j(o2Var, (androidx.compose.ui.draw.k) obj);
                        }
                    };
                    h0VarA0.h0(objR0);
                }
                o(eVar, str2, androidx.compose.ui.draw.q.c(g0Var3, (Function1) objR0), j10, h0VarA0, (i12 & 14) | 3072 | ((i12 >> 3) & org.objectweb.asm.w.Y1), 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var2 = g0Var3;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.hi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ni.m(eVar, o2Var, str, g0Var2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 3072;
        g0Var2 = g0Var;
        if (h0VarA0.r((i12 & 1171) == 1170, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.draw.r j(androidx.compose.ui.graphics.o2 o2Var, androidx.compose.ui.draw.k kVar) {
        final androidx.compose.ui.graphics.layer.c cVarG = kVar.G();
        androidx.compose.ui.draw.k.S(kVar, cVarG, null, null, 0L, new ji(), 7, null);
        if (o2Var != null) {
            cVarG.a0(i2.a.d(androidx.compose.ui.graphics.i2.f32542b, o2Var.a(), 0, 2, null));
        }
        return kVar.O(new Function1() { // from class: androidx.compose.material3.ki
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ni.c(cVarG, (androidx.compose.ui.graphics.drawscope.c) obj);
            }
        });
    }

    private static final Unit k(androidx.compose.ui.graphics.layer.c cVar, androidx.compose.ui.graphics.drawscope.c cVar2) {
        androidx.compose.ui.graphics.layer.e.a(cVar2, cVar);
        return Unit.f107790a;
    }

    private static final Unit l(androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.ui.graphics.painter.e eVar, androidx.compose.ui.graphics.o2 o2Var, String str, androidx.compose.ui.g0 g0Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        i(eVar, o2Var, str, g0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(@qd.l final androidx.compose.ui.graphics.l3 l3Var, @qd.m final String str, @qd.m androidx.compose.ui.g0 g0Var, long j10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        String str2;
        androidx.compose.ui.g0 g0Var2;
        long j11;
        final androidx.compose.ui.g0 g0Var3;
        final long j12;
        androidx.compose.runtime.o7 o7VarC0;
        int i13;
        androidx.compose.ui.g0 g0Var4;
        long jM;
        boolean zM;
        Object objR0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1092052280);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(l3Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            str2 = str;
        } else {
            str2 = str;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.M(str2) ? 32 : 16;
            }
        }
        int i14 = i11 & 4;
        if (i14 == 0) {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            if ((i10 & 3072) != 0) {
                if ((i11 & 8) == 0) {
                    j11 = j10;
                    int i15 = h0VarA0.U(j11) ? 2048 : 1024;
                    i12 |= i15;
                } else {
                    j11 = j10;
                }
                i12 |= i15;
            } else {
                j11 = j10;
            }
            if (h0VarA0.r((i12 & 1171) == 1170, i12 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
                j12 = j11;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var5 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i11 & 8) != 0) {
                        i13 = i12 & (-7169);
                        g0Var4 = g0Var5;
                        jM = ((androidx.compose.ui.graphics.h2) h0VarA0.f0(f7.a())).M();
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-1092052280, i13, -1, "androidx.compose.material3.Icon (Icon.kt:105)");
                        }
                        zM = h0VarA0.M(l3Var);
                        objR0 = h0VarA0.r0();
                        if (!zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            androidx.compose.ui.graphics.painter.a aVar = new androidx.compose.ui.graphics.painter.a(l3Var, 0L, 0L, 6, null);
                            h0VarA0.h0(aVar);
                            objR0 = aVar;
                        }
                        o((androidx.compose.ui.graphics.painter.a) objR0, str2, g0Var4, jM, h0VarA0, i13 & 8176, 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var4;
                        j12 = jM;
                    } else {
                        i13 = i12;
                        g0Var4 = g0Var5;
                    }
                } else {
                    h0VarA0.E();
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                    }
                    i13 = i12;
                    g0Var4 = g0Var2;
                }
                jM = j11;
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                zM = h0VarA0.M(l3Var);
                objR0 = h0VarA0.r0();
                if (!zM) {
                    androidx.compose.ui.graphics.painter.a aVar2 = new androidx.compose.ui.graphics.painter.a(l3Var, 0L, 0L, 6, null);
                    h0VarA0.h0(aVar2);
                    objR0 = aVar2;
                    o((androidx.compose.ui.graphics.painter.a) objR0, str2, g0Var4, jM, h0VarA0, i13 & 8176, 0);
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    g0Var3 = g0Var4;
                    j12 = jM;
                }
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ii
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ni.r(l3Var, str, g0Var3, j12, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
        if (h0VarA0.r((i12 & 1171) == 1170, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0086  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(@qd.l final androidx.compose.ui.graphics.painter.e eVar, @qd.m final String str, @qd.m androidx.compose.ui.g0 g0Var, long j10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        long j11;
        final androidx.compose.ui.g0 g0Var3;
        final long j12;
        androidx.compose.runtime.o7 o7VarC0;
        long jM;
        androidx.compose.ui.g0 g0Var4;
        long j13;
        androidx.compose.ui.g0 g0VarF;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2142239481);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(eVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(str) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 == 0) {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            if ((i10 & 3072) != 0) {
                j11 = j10;
                i12 |= ((i11 & 8) == 0 && h0VarA0.U(j11)) ? 2048 : 1024;
            } else {
                j11 = j10;
            }
            if (h0VarA0.r((i12 & 1171) == 1170, i12 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
                j12 = j11;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var5 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i11 & 8) != 0) {
                        jM = ((androidx.compose.ui.graphics.h2) h0VarA0.f0(f7.a())).M();
                        i12 &= -7169;
                    } else {
                        jM = j11;
                    }
                    g0Var4 = g0Var5;
                } else {
                    h0VarA0.E();
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                    }
                    long j14 = j11;
                    g0Var4 = g0Var2;
                    jM = j14;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-2142239481, i12, -1, "androidx.compose.material3.Icon (Icon.kt:142)");
                }
                boolean z10 = (((i12 & 7168) ^ 3072) > 2048 && h0VarA0.U(jM)) || (i12 & 3072) == 2048;
                Object objR0 = h0VarA0.r0();
                if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    androidx.compose.ui.graphics.h2.f32494b.getClass();
                    if (ULong.o(jM, androidx.compose.ui.graphics.h2.f32507o)) {
                        j13 = jM;
                        objR0 = null;
                    } else {
                        j13 = jM;
                        objR0 = i2.a.d(androidx.compose.ui.graphics.i2.f32542b, j13, 0, 2, null);
                    }
                    h0VarA0.h0(objR0);
                } else {
                    j13 = jM;
                }
                androidx.compose.ui.graphics.i2 i2Var = (androidx.compose.ui.graphics.i2) objR0;
                if (str != null) {
                    h0VarA0.N(-536990979);
                    g0.a aVar = androidx.compose.ui.g0.O;
                    boolean z11 = (i12 & org.objectweb.asm.w.Y1) == 32;
                    Object objR02 = h0VarA0.r0();
                    if (z11 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR02 = new Function1() { // from class: androidx.compose.material3.li
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ni.s(str, (androidx.compose.ui.semantics.k0) obj);
                            }
                        };
                        h0VarA0.h0(objR02);
                    }
                    g0VarF = androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR02, 1, null);
                    h0VarA0.J();
                } else {
                    h0VarA0.N(-536832197);
                    h0VarA0.J();
                    g0VarF = androidx.compose.ui.g0.O;
                }
                androidx.compose.foundation.layout.c0.b(androidx.compose.ui.draw.z.b(u(androidx.compose.ui.graphics.i3.n(g0Var4), eVar), eVar, false, null, androidx.compose.ui.layout.n.f34236a.i(), 0.0f, i2Var, 22, null).w3(g0VarF), h0VarA0, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var3 = g0Var4;
                j12 = j13;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.mi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ni.t(eVar, str, g0Var3, j12, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
        if (h0VarA0.r((i12 & 1171) == 1170, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void p(@qd.l final androidx.compose.ui.graphics.vector.d dVar, @qd.m final String str, @qd.m androidx.compose.ui.g0 g0Var, long j10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        String str2;
        final androidx.compose.ui.g0 g0Var2;
        final long j11;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var3;
        long jM;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-126890956);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(dVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            str2 = str;
        } else {
            str2 = str;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.M(str2) ? 32 : 16;
            }
        }
        int i13 = i11 & 4;
        if (i13 == 0) {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            if ((i10 & 3072) != 0) {
                if ((i11 & 8) == 0) {
                    j11 = j10;
                    int i14 = h0VarA0.U(j11) ? 2048 : 1024;
                    i12 |= i14;
                } else {
                    j11 = j10;
                }
                i12 |= i14;
            } else {
                j11 = j10;
            }
            if (h0VarA0.r((i12 & 1171) == 1170, i12 & 1)) {
                h0VarA0.E();
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var4 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        g0Var3 = g0Var4;
                        jM = ((androidx.compose.ui.graphics.h2) h0VarA0.f0(f7.a())).M();
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-126890956, i12, -1, "androidx.compose.material3.Icon (Icon.kt:69)");
                        }
                        o(androidx.compose.ui.graphics.vector.v.j(dVar, h0VarA0, i12 & 14), str2, g0Var3, jM, h0VarA0, androidx.compose.ui.graphics.vector.u.f33376o | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168), 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var2 = g0Var3;
                        j11 = jM;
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
                jM = j11;
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                o(androidx.compose.ui.graphics.vector.v.j(dVar, h0VarA0, i12 & 14), str2, g0Var3, jM, h0VarA0, androidx.compose.ui.graphics.vector.u.f33376o | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168), 0);
                if (androidx.compose.runtime.j0.G()) {
                }
                g0Var2 = g0Var3;
                j11 = jM;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.fi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ni.q(dVar, str, g0Var2, j11, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
        if (h0VarA0.r((i12 & 1171) == 1170, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(androidx.compose.ui.graphics.vector.d dVar, String str, androidx.compose.ui.g0 g0Var, long j10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        p(dVar, str, g0Var, j10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(androidx.compose.ui.graphics.l3 l3Var, String str, androidx.compose.ui.g0 g0Var, long j10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        n(l3Var, str, g0Var, j10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35994h);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(androidx.compose.ui.graphics.painter.e eVar, String str, androidx.compose.ui.g0 g0Var, long j10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        o(eVar, str, g0Var, j10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.g0 u(androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.painter.e eVar) {
        long jI = eVar.i();
        o0.n.f114514b.getClass();
        return g0Var.w3((o0.n.k(jI, o0.n.f114516d) || v(eVar.i())) ? f25187a : androidx.compose.ui.g0.O);
    }

    private static final boolean v(long j10) {
        return Float.isInfinite(Float.intBitsToFloat((int) (j10 >> 32))) && Float.isInfinite(Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }
}