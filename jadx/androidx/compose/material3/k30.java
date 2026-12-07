package androidx.compose.material3;

import androidx.compose.material3.k30;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJA\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0012\u0010\fJ\u001b\u0010\u0015\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u001a\u0010\"\u001a\u00020\b8GX\u0087\u0004¢\u0006\f\u0012\u0004\b!\u0010\u0003\u001a\u0004\b\u001f\u0010 R\u001a\u0010%\u001a\u00020\b8GX\u0087\u0004¢\u0006\f\u0012\u0004\b$\u0010\u0003\u001a\u0004\b#\u0010 R\u0011\u0010'\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b&\u0010 R\u0011\u0010)\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b(\u0010 R\u0011\u0010+\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b*\u0010 R\u0011\u0010-\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b,\u0010 ¨\u00060²\u0006\f\u0010.\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010/\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material3/k30;", "", "<init>", "()V", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/unit/i;", "height", "Landroidx/compose/ui/graphics/h2;", "color", "", "d", "(Landroidx/compose/ui/g0;FJLandroidx/compose/runtime/h0;II)V", "width", "Landroidx/compose/ui/graphics/j5;", "shape", "f", "(Landroidx/compose/ui/g0;FFJLandroidx/compose/ui/graphics/j5;Landroidx/compose/runtime/h0;II)V", "h", "Landroidx/compose/material3/f30;", "currentTabPosition", "t", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/f30;)Landroidx/compose/ui/g0;", "b", "F", "q", "()F", "ScrollableTabRowMinTabWidth", "c", "p", "ScrollableTabRowEdgeStartPadding", "j", "(Landroidx/compose/runtime/h0;I)J", "k", "containerColor", "l", "m", "contentColor", "n", "primaryContainerColor", "r", "secondaryContainerColor", "o", "primaryContentColor", "s", "secondaryContentColor", "currentTabWidth", "indicatorOffset", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,1427:1\n113#2:1428\n113#2:1430\n113#2:1431\n110#3:1429\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowDefaults\n*L\n1056#1:1428\n981#1:1430\n987#1:1431\n1103#1:1429\n*E\n"})
public final class k30 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final k30 f24185a = new k30();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f24186b = 90;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f24187c = 52;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f24188d = 0;

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 TabRow.kt\nandroidx/compose/material3/TabRowDefaults\n*L\n1#1,110:1\n1104#2,3:111\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f30 f24189b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(f30 f30Var) {
            super(1);
            this.f24189b = f30Var;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("tabIndicatorOffset");
            n2Var.e(this.f24189b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowDefaults$tabIndicatorOffset$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1427:1\n1282#2,6:1428\n85#3:1434\n85#3:1435\n32#4:1436\n80#5:1437\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowDefaults$tabIndicatorOffset$2\n*L\n1121#1:1428,6\n1110#1:1434\n1115#1:1435\n1121#1:1436\n1121#1:1437\n*E\n"})
    static final class b implements Function3<androidx.compose.ui.g0, androidx.compose.runtime.h0, Integer, androidx.compose.ui.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f30 f24190a;

        b(f30 f30Var) {
            this.f24190a = f30Var;
        }

        private static final float h(androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9Var) {
            return d9Var.getValue().u();
        }

        private static final float i(androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9Var) {
            return d9Var.getValue().u();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final androidx.compose.ui.unit.r j(androidx.compose.runtime.d9 d9Var, androidx.compose.ui.unit.e eVar) {
            return androidx.compose.ui.unit.r.c((((long) eVar.f8(i(d9Var))) << 32) | (((long) 0) & 4294967295L));
        }

        @androidx.compose.runtime.q
        public final androidx.compose.ui.g0 e(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(-1541271084);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1541271084, i10, -1, "androidx.compose.material3.TabRowDefaults.tabIndicatorOffset.<anonymous> (TabRow.kt:1108)");
            }
            float fD = this.f24190a.d();
            c0.h1 h1Var = c0.h1.DefaultSpatial;
            androidx.compose.runtime.d9 d9VarD = androidx.compose.animation.core.f.d(fD, jm.b(h1Var, h0Var, 6), null, null, h0Var, 0, 12);
            final androidx.compose.runtime.d9 d9VarD2 = androidx.compose.animation.core.f.d(this.f24190a.b(), jm.b(h1Var, h0Var, 6), null, null, h0Var, 0, 12);
            androidx.compose.ui.g0 g0VarH = androidx.compose.foundation.layout.u9.H(androidx.compose.foundation.layout.u9.h(g0Var, 0.0f, 1, null), androidx.compose.ui.e.f31990a.g(), false, 2, null);
            boolean zM = h0Var.M(d9VarD2);
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.l30
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return k30.b.j(d9VarD2, (androidx.compose.ui.unit.e) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarB = androidx.compose.foundation.layout.u9.B(androidx.compose.foundation.layout.q7.j(g0VarH, (Function1) objR0), h(d9VarD));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return g0VarB;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.ui.g0 r(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            return e(g0Var, h0Var, num.intValue());
        }
    }

    private k30() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(k30 k30Var, androidx.compose.ui.g0 g0Var, float f10, long j10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        k30Var.d(g0Var, f10, j10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(k30 k30Var, androidx.compose.ui.g0 g0Var, float f10, float f11, long j10, androidx.compose.ui.graphics.j5 j5Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        k30Var.f(g0Var, f10, f11, j10, j5Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(k30 k30Var, androidx.compose.ui.g0 g0Var, float f10, long j10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        k30Var.h(g0Var, f10, j10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @Deprecated(message = "Use TabRowDefaults.primaryContainerColor instead", replaceWith = @ReplaceWith(expression = "primaryContainerColor", imports = {}))
    public static /* synthetic */ void k() {
    }

    @Deprecated(message = "Use TabRowDefaults.primaryContentColor instead", replaceWith = @ReplaceWith(expression = "primaryContentColor", imports = {}))
    public static /* synthetic */ void m() {
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    @Deprecated(message = "Use SecondaryIndicator instead.", replaceWith = @ReplaceWith(expression = "SecondaryIndicator(modifier, height, color)", imports = {}))
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(@qd.m androidx.compose.ui.g0 g0Var, float f10, long j10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        float f11;
        long j11;
        final androidx.compose.ui.g0 g0Var3;
        final float fG;
        final long j12;
        androidx.compose.runtime.o7 o7VarC0;
        long jO;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1454716052);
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
                fG = f11;
                j12 = j11;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    g0Var3 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    fG = i14 != 0 ? c0.b2.f66734a.g() : f11;
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jO = r6.o(qj.f26453a.a(h0VarA0, 6), c0.b2.f66734a.f());
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(1454716052, i12, -1, "androidx.compose.material3.TabRowDefaults.Indicator (TabRow.kt:1038)");
                    }
                    androidx.compose.foundation.layout.c0.b(androidx.compose.foundation.y.d(androidx.compose.foundation.layout.u9.i(androidx.compose.foundation.layout.u9.h(g0Var3, 0.0f, 1, null), fG), jO, null, 2, null), h0VarA0, 0);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    j12 = jO;
                } else {
                    h0VarA0.E();
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    g0Var3 = g0Var2;
                    fG = f11;
                }
                jO = j11;
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                androidx.compose.foundation.layout.c0.b(androidx.compose.foundation.y.d(androidx.compose.foundation.layout.u9.i(androidx.compose.foundation.layout.u9.h(g0Var3, 0.0f, 1, null), fG), jO, null, 2, null), h0VarA0, 0);
                if (androidx.compose.runtime.j0.G()) {
                }
                j12 = jO;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.h30
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return k30.e(this.f22425a, g0Var3, fG, j12, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(@qd.m androidx.compose.ui.g0 g0Var, float f10, float f11, long j10, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        float f12;
        int i13;
        float fG;
        long jR;
        int i14;
        androidx.compose.ui.graphics.j5 j5VarH;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1895596205);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i12 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                f12 = f10;
                i12 |= h0VarA0.R(f12) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    fG = f11;
                    i12 |= h0VarA0.R(fG) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        jR = j10;
                        int i17 = h0VarA0.U(jR) ? 2048 : 1024;
                        i12 |= i17;
                    } else {
                        jR = j10;
                    }
                    i12 |= i17;
                } else {
                    jR = j10;
                }
                i14 = i11 & 16;
                if (i14 == 0) {
                    if ((i10 & 24576) == 0) {
                        j5VarH = j5Var;
                        i12 |= h0VarA0.M(j5VarH) ? 16384 : 8192;
                    }
                    if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            g0Var3 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if (i16 != 0) {
                                f12 = 24;
                            }
                            if (i13 != 0) {
                                fG = c0.b2.f66734a.g();
                            }
                            if ((i11 & 8) != 0) {
                                jR = r6.r(c0.b2.f66734a.f(), h0VarA0, 6);
                                i12 &= -7169;
                            }
                            if (i14 != 0) {
                                j5VarH = c0.b2.f66734a.h();
                            }
                        } else {
                            h0VarA0.E();
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                            g0Var3 = g0Var2;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-1895596205, i12, -1, "androidx.compose.material3.TabRowDefaults.PrimaryIndicator (TabRow.kt:1059)");
                        }
                        androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.y.c(androidx.compose.foundation.layout.u9.t(androidx.compose.foundation.layout.u9.l(g0Var3, fG), f12), jR, j5VarH), h0VarA0, 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                    }
                    final float f13 = f12;
                    final float f14 = fG;
                    final long j11 = jR;
                    final androidx.compose.ui.graphics.j5 j5Var2 = j5VarH;
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.i30
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return k30.g(this.f22764a, g0Var3, f13, f14, j11, j5Var2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 24576;
                j5VarH = j5Var;
                if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
                }
                final float f132 = f12;
                final float f142 = fG;
                final long j112 = jR;
                final androidx.compose.ui.graphics.j5 j5Var22 = j5VarH;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            fG = f11;
            if ((i10 & 3072) == 0) {
            }
            i14 = i11 & 16;
            if (i14 == 0) {
            }
            j5VarH = j5Var;
            if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
            }
            final float f1322 = f12;
            final float f1422 = fG;
            final long j1122 = jR;
            final androidx.compose.ui.graphics.j5 j5Var222 = j5VarH;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        f12 = f10;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        fG = f11;
        if ((i10 & 3072) == 0) {
        }
        i14 = i11 & 16;
        if (i14 == 0) {
        }
        j5VarH = j5Var;
        if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
        }
        final float f13222 = f12;
        final float f14222 = fG;
        final long j11222 = jR;
        final androidx.compose.ui.graphics.j5 j5Var2222 = j5VarH;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(@qd.m androidx.compose.ui.g0 g0Var, float f10, long j10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        float f11;
        long j11;
        final androidx.compose.ui.g0 g0Var3;
        final float fG;
        final long j12;
        androidx.compose.runtime.o7 o7VarC0;
        long jR;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1498258020);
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
                fG = f11;
                j12 = j11;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    g0Var3 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    fG = i14 != 0 ? c0.b2.f66734a.g() : f11;
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jR = r6.r(c0.b2.f66734a.f(), h0VarA0, 6);
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(-1498258020, i12, -1, "androidx.compose.material3.TabRowDefaults.SecondaryIndicator (TabRow.kt:1081)");
                    }
                    androidx.compose.foundation.layout.c0.b(androidx.compose.foundation.y.d(androidx.compose.foundation.layout.u9.i(androidx.compose.foundation.layout.u9.h(g0Var3, 0.0f, 1, null), fG), jR, null, 2, null), h0VarA0, 0);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    j12 = jR;
                } else {
                    h0VarA0.E();
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    g0Var3 = g0Var2;
                    fG = f11;
                }
                jR = j11;
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                androidx.compose.foundation.layout.c0.b(androidx.compose.foundation.y.d(androidx.compose.foundation.layout.u9.i(androidx.compose.foundation.layout.u9.h(g0Var3, 0.0f, 1, null), fG), jR, null, 2, null), h0VarA0, 0);
                if (androidx.compose.runtime.j0.G()) {
                }
                j12 = jR;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.j30
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return k30.i(this.f23712a, g0Var3, fG, j12, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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

    @androidx.compose.runtime.q
    @JvmName(name = "getContainerColor")
    public final long j(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2026555673, i10, -1, "androidx.compose.material3.TabRowDefaults.<get-containerColor> (TabRow.kt:994)");
        }
        long jR = r6.r(c0.b2.f66734a.l(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getContentColor")
    public final long l(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1163072359, i10, -1, "androidx.compose.material3.TabRowDefaults.<get-contentColor> (TabRow.kt:1010)");
        }
        long jR = r6.r(c0.b2.f66734a.i(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getPrimaryContainerColor")
    public final long n(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2069154037, i10, -1, "androidx.compose.material3.TabRowDefaults.<get-primaryContainerColor> (TabRow.kt:998)");
        }
        long jR = r6.r(c0.b2.f66734a.l(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getPrimaryContentColor")
    public final long o(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1410362619, i10, -1, "androidx.compose.material3.TabRowDefaults.<get-primaryContentColor> (TabRow.kt:1014)");
        }
        long jR = r6.r(c0.b2.f66734a.i(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    public final float p() {
        return f24187c;
    }

    public final float q() {
        return f24186b;
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getSecondaryContainerColor")
    public final long r(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1938007129, i10, -1, "androidx.compose.material3.TabRowDefaults.<get-secondaryContainerColor> (TabRow.kt:1002)");
        }
        long jR = r6.r(c0.i2.f67301a.c(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getSecondaryContentColor")
    public final long s(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1166419479, i10, -1, "androidx.compose.material3.TabRowDefaults.<get-secondaryContentColor> (TabRow.kt:1018)");
        }
        long jR = r6.r(c0.i2.f67301a.b(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Solely for use alongside deprecated TabRowDefaults.Indicator method. For recommended PrimaryIndicator and SecondaryIndicator methods, please use TabIndicatorScope.tabIndicatorOffset method.")
    @qd.l
    public final androidx.compose.ui.g0 t(@qd.l androidx.compose.ui.g0 g0Var, @qd.l f30 f30Var) {
        return androidx.compose.ui.n.f(g0Var, androidx.compose.ui.platform.l2.e() ? new a(f30Var) : androidx.compose.ui.platform.l2.b(), new b(f30Var));
    }
}