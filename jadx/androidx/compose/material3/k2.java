package androidx.compose.material3;

import androidx.compose.material3.k2;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Badge.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aU\u0010\t\u001a\u00020\u00022\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u001c\u0010\b\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001aO\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2 \b\u0002\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0011\u001a\u00020\u0006*\u00020\u0006H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\"\u001a\u0010\u0018\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u001a\u0010\u001b\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017\"\u001a\u0010\u001e\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017\"\u001a\u0010!\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\u0017\"\u001a\u0010'\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u001a\u0010,\u001a\u00020(8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/foundation/layout/h0;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "badge", "Landroidx/compose/ui/g0;", "modifier", "content", "h", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "Landroidx/compose/foundation/layout/f9;", "f", "(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "j", "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/i;", "a", "F", "r", "()F", "BadgeWithContentHorizontalPadding", "b", "q", "BadgeWithContentHorizontalOffset", "c", "s", "BadgeWithContentVerticalOffset", "d", "o", "BadgeOffset", "Landroidx/compose/ui/layout/v;", "e", "Landroidx/compose/ui/layout/v;", "p", "()Landroidx/compose/ui/layout/v;", "BadgeTopRuler", "Landroidx/compose/ui/layout/u3;", "Landroidx/compose/ui/layout/u3;", "n", "()Landroidx/compose/ui/layout/u3;", "BadgeEndRuler", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBadge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Badge.kt\nandroidx/compose/material3/BadgeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,235:1\n1282#2,6:236\n79#3,6:242\n86#3,3:257\n89#3,2:266\n79#3,6:278\n86#3,3:293\n89#3,2:302\n93#3:307\n79#3,6:319\n86#3,3:334\n89#3,2:343\n93#3:348\n93#3:352\n79#3,6:359\n86#3,3:374\n89#3,2:383\n93#3:388\n347#4,9:248\n356#4:268\n347#4,9:284\n356#4,3:304\n347#4,9:325\n356#4,3:345\n357#4,2:350\n347#4,9:365\n356#4,3:385\n4206#5,6:260\n4206#5,6:296\n4206#5,6:337\n4206#5,6:377\n70#6:269\n68#6,8:270\n77#6:308\n70#6:309\n67#6,9:310\n77#6:349\n99#7,6:353\n106#7:389\n54#8:390\n85#9:391\n113#10:392\n113#10:393\n113#10:394\n113#10:395\n*S KotlinDebug\n*F\n+ 1 Badge.kt\nandroidx/compose/material3/BadgeKt\n*L\n79#1:236,6\n69#1:242,6\n69#1:257,3\n69#1:266,2\n72#1:278,6\n72#1:293,3\n72#1:302,2\n72#1:307\n77#1:319,6\n77#1:334,3\n77#1:343,2\n77#1:348\n69#1:352\n166#1:359,6\n166#1:374,3\n166#1:383,2\n166#1:388\n69#1:248,9\n69#1:268\n72#1:284,9\n72#1:304,3\n77#1:325,9\n77#1:345,3\n69#1:350,2\n166#1:365,9\n166#1:385,3\n69#1:260,6\n72#1:296,6\n77#1:337,6\n166#1:377,6\n72#1:269\n72#1:270,8\n72#1:308\n77#1:309\n77#1:310,9\n77#1:349\n166#1:353,6\n166#1:389\n228#1:390\n228#1:391\n201#1:392\n207#1:393\n208#1:394\n214#1:395\n*E\n"})
public final class k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f24115a = 4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f24116b = 12;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f24117c = 14;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f24118d = 6;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.layout.v f24119e = new androidx.compose.ui.layout.v(null, 0 == true ? 1 : 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.layout.u3 f24120f = new androidx.compose.ui.layout.u3(0 == true ? 1 : 0, 0 == true ? 1 : 0);

    /* JADX INFO: compiled from: Badge.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> f24121a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.f9 f24122b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, androidx.compose.foundation.layout.f9 f9Var) {
            this.f24121a = function3;
            this.f24122b = f9Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(541712501, i10, -1, "androidx.compose.material3.Badge.<anonymous>.<anonymous> (Badge.kt:184)");
            }
            this.f24121a.r(this.f24122b, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Badge.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBadge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Badge.kt\nandroidx/compose/material3/BadgeKt$BadgedBox$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,235:1\n563#2,2:236\n34#2,6:238\n565#2:244\n563#2,2:245\n34#2,6:247\n565#2:253\n*S KotlinDebug\n*F\n+ 1 Badge.kt\nandroidx/compose/material3/BadgeKt$BadgedBox$1$1\n*L\n82#1:236,2\n82#1:238,6\n82#1:244\n90#1:245,2\n90#1:247,6\n90#1:253\n*E\n"})
    static final class b implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f24123a = new b();

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.t2 t2Var2, t2.a aVar) {
            boolean z10 = t2Var.w1() > h1Var.f8(c0.h.f67192a.h());
            float fQ = z10 ? k2.q() : k2.o();
            float fS = z10 ? k2.s() : k2.o();
            t2.a.e0(aVar, t2Var2, 0, 0, 0.0f, 4, null);
            t2.a.e0(aVar, t2Var, Math.min(t2Var2.w1() - h1Var.f8(fQ), ((int) aVar.z(k2.n(), Float.POSITIVE_INFINITY)) - t2Var.w1()), Math.max(h1Var.f8(fS) + (-t2Var.t1()), (int) aVar.z(k2.p(), Float.NEGATIVE_INFINITY)), 0.0f, 4, null);
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(final androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.compose.ui.layout.e1 e1Var = list.get(i10);
                if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "badge")) {
                    final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 11, null));
                    int size2 = list.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        androidx.compose.ui.layout.e1 e1Var2 = list.get(i11);
                        if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), "anchor")) {
                            final androidx.compose.ui.layout.t2 t2VarZ02 = e1Var2.Z0(j10);
                            return h1Var.k9(t2VarZ02.w1(), t2VarZ02.t1(), MapsKt.W(new Pair(androidx.compose.ui.layout.b.a(), Integer.valueOf(t2VarZ02.L(androidx.compose.ui.layout.b.a()))), new Pair(androidx.compose.ui.layout.b.b(), Integer.valueOf(t2VarZ02.L(androidx.compose.ui.layout.b.b())))), new Function1() { // from class: androidx.compose.material3.l2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return k2.b.g(t2VarZ0, h1Var, t2VarZ02, (t2.a) obj);
                                }
                            });
                        }
                    }
                    throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
                }
            }
            throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(@qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, @qd.m Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        long jA;
        long jG;
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.ui.graphics.j5 j5VarI;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1428256508);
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
        if ((i10 & 48) == 0) {
            jA = j10;
            i12 |= ((i11 & 2) == 0 && h0VarA0.U(jA)) ? 32 : 16;
        } else {
            jA = j10;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            jG = j11;
            i12 |= ((i11 & 4) == 0 && h0VarA0.U(jG)) ? 256 : 128;
        } else {
            jG = j11;
        }
        int i14 = i11 & 8;
        if (i14 == 0) {
            if ((i10 & 3072) == 0) {
                function32 = function3;
                i12 |= h0VarA0.t0(function32) ? 2048 : 1024;
            }
            if (h0VarA0.r((i12 & 1171) == 1170, i12 & 1)) {
                h0Var2 = h0VarA0;
                h0Var2.E();
                g0Var3 = g0Var2;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    g0Var4 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i11 & 2) != 0) {
                        jA = e2.f21559a.a(h0VarA0, 6);
                        i12 &= -113;
                    }
                    if ((i11 & 4) != 0) {
                        jG = r6.g(jA, h0VarA0, (i12 >> 3) & 14);
                        i12 &= -897;
                    }
                    if (i14 != 0) {
                        function32 = null;
                    }
                } else {
                    h0VarA0.E();
                    if ((i11 & 2) != 0) {
                        i12 &= -113;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    g0Var4 = g0Var2;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1428256508, i12, -1, "androidx.compose.material3.Badge (Badge.kt:155)");
                }
                c0.h hVar = c0.h.f67192a;
                float f10 = function32 != null ? hVar.f() : hVar.h();
                if (function32 != null) {
                    h0VarA0.N(-1051012910);
                    j5VarI = dx.i(c0.h.f67192a.e(), h0VarA0, 6);
                    h0VarA0.J();
                } else {
                    h0VarA0.N(-1050955529);
                    j5VarI = dx.i(c0.h.f67192a.g(), h0VarA0, 6);
                    h0VarA0.J();
                }
                androidx.compose.ui.g0 g0VarW3 = androidx.compose.foundation.y.c(androidx.compose.foundation.layout.u9.a(g0Var4, f10, f10), jA, j5VarI).w3(function32 != null ? androidx.compose.foundation.layout.d8.u(androidx.compose.ui.g0.O, f24115a, 0.0f, 2, null) : androidx.compose.ui.g0.O);
                androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.m(), androidx.compose.ui.e.f31990a.q(), h0VarA0, 54);
                int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarW3);
                g.a aVar = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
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
                Function2 function2A = androidx.compose.material.n.a(aVar, h0VarA0, f1VarE, h0VarA0, z0VarU);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
                androidx.compose.foundation.layout.h9 h9Var = androidx.compose.foundation.layout.h9.f10034a;
                if (function32 != null) {
                    h0VarA0.N(1345815094);
                    androidx.compose.material3.internal.k3.b(jG, ma0.e(c0.h.f67192a.d(), h0VarA0, 6), androidx.compose.runtime.internal.a0.e(541712501, true, new a(function32, h9Var), h0VarA0, 54), h0VarA0, ((i12 >> 6) & 14) | androidx.media3.exoplayer.i5.R0);
                    h0Var2 = h0VarA0;
                    h0Var2.J();
                } else {
                    h0Var2 = h0VarA0;
                    h0Var2.N(1346141834);
                    h0Var2.J();
                }
                h0Var2.y();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var3 = g0Var4;
            }
            final long j12 = jA;
            final long j13 = jG;
            final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33 = function32;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.h2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return k2.g(g0Var3, j12, j13, function33, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 3072;
        function32 = function3;
        if (h0VarA0.r((i12 & 1171) == 1170, i12 & 1)) {
        }
        final long j122 = jA;
        final long j132 = jG;
        final Function3 function332 = function32;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(androidx.compose.ui.g0 g0Var, long j10, long j11, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        f(g0Var, j10, j11, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(@qd.l final Function3<? super androidx.compose.foundation.layout.h0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.ui.g0 g0Var, @qd.l final Function3<? super androidx.compose.foundation.layout.h0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1693825945);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function3) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 == 0) {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i11 & 4) == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i12 |= h0VarA0.t0(function32) ? 256 : 128;
            }
            if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) == 146, i12 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
            } else {
                g0Var3 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1693825945, i12, -1, "androidx.compose.material3.BadgedBox (Badge.kt:67)");
                }
                Object objR0 = h0VarA0.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = b.f24123a;
                    h0VarA0.h0(objR0);
                }
                androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR0;
                int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var3);
                g.a aVar = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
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
                Function2 function2A = androidx.compose.material.n.a(aVar, h0VarA0, f1Var, h0VarA0, z0VarU);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
                g0.a aVar2 = androidx.compose.ui.g0.O;
                androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(aVar2, "anchor");
                e.a aVar3 = androidx.compose.ui.e.f31990a;
                int i14 = ((i12 << 3) & 7168) | 54;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar3.i(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarB);
                Function0<androidx.compose.ui.node.g> function0B2 = aVar.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B2);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A2 = androidx.compose.material.n.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU2);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                    androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A2);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar.g());
                androidx.compose.foundation.layout.i0 i0Var = androidx.compose.foundation.layout.i0.f10045a;
                function32.r(i0Var, h0VarA0, Integer.valueOf(((i14 >> 6) & org.objectweb.asm.w.Y1) | 6));
                h0VarA0.y();
                androidx.compose.ui.g0 g0VarB2 = androidx.compose.ui.layout.n0.b(aVar2, "badge");
                int i15 = ((i12 << 9) & 7168) | 6;
                androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
                int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarB2);
                Function0<androidx.compose.ui.node.g> function0B3 = aVar.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B3);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A3 = androidx.compose.material.n.a(aVar, h0VarA0, f1VarK2, h0VarA0, z0VarU3);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                    androidx.compose.material.o.a(iJ3, h0VarA0, iJ3, function2A3);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN3, aVar.g());
                function3.r(i0Var, h0VarA0, Integer.valueOf(((i15 >> 6) & org.objectweb.asm.w.Y1) | 6));
                h0VarA0.y();
                h0VarA0.y();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                final androidx.compose.ui.g0 g0Var4 = g0Var3;
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.f2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return k2.i(function3, g0Var4, function32, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 48;
        g0Var2 = g0Var;
        if ((i11 & 4) == 0) {
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) == 146, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Function3 function3, androidx.compose.ui.g0 g0Var, Function3 function32, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        h(function3, g0Var, function32, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.ui.g0 j(@qd.l androidx.compose.ui.g0 g0Var) {
        return androidx.compose.ui.layout.v0.a(g0Var, new g2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 k(androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(cVar.x());
        return androidx.compose.ui.layout.h1.m6(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new i2(), new Function1() { // from class: androidx.compose.material3.j2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return k2.m(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(androidx.compose.ui.layout.f3 f3Var) {
        f3Var.Q2(f24120f, (int) (f3Var.X().b() >> 32));
        f3Var.Q2(f24119e, 0.0f);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.ui.layout.u3 n() {
        return f24120f;
    }

    public static final float o() {
        return f24118d;
    }

    @qd.l
    public static final androidx.compose.ui.layout.v p() {
        return f24119e;
    }

    public static final float q() {
        return f24116b;
    }

    public static final float r() {
        return f24115a;
    }

    public static final float s() {
        return f24117c;
    }
}