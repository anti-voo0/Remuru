package androidx.compose.material;

import androidx.compose.material.t2;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\u001aU\u0010\t\u001a\u00020\u00022\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u001c\u0010\b\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001aO\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2 \b\u0002\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0016\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u001a\u0010\u0019\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\"\u001a\u0010 \u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010\u0015\"\u001a\u0010\"\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b!\u0010\u0015\"\u001a\u0010%\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010\u0013\u001a\u0004\b$\u0010\u0015¨\u0006&"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/foundation/layout/h0;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "badge", "Landroidx/compose/ui/g0;", "modifier", "content", "i", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/graphics/h2;", "backgroundColor", "contentColor", "Landroidx/compose/foundation/layout/f9;", "e", "(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/unit/i;", "a", "F", "l", "()F", "BadgeRadius", "b", "o", "BadgeWithContentRadius", "Landroidx/compose/ui/unit/a0;", "c", "J", "BadgeContentFontSize", "d", "n", "BadgeWithContentHorizontalPadding", "m", "BadgeWithContentHorizontalOffset", "f", "k", "BadgeHorizontalOffset", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBadge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Badge.kt\nandroidx/compose/material/BadgeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,173:1\n1047#2,6:174\n79#3,6:180\n86#3,3:195\n89#3,2:204\n79#3,6:216\n86#3,3:231\n89#3,2:240\n93#3:245\n79#3,6:257\n86#3,3:272\n89#3,2:281\n93#3:286\n93#3:290\n79#3,6:298\n86#3,3:313\n89#3,2:322\n93#3:327\n347#4,9:186\n356#4:206\n347#4,9:222\n356#4,3:242\n347#4,9:263\n356#4,3:283\n357#4,2:288\n347#4,9:304\n356#4,3:324\n4206#5,6:198\n4206#5,6:234\n4206#5,6:275\n4206#5,6:316\n70#6:207\n68#6,8:208\n77#6:246\n70#6:247\n67#6,9:248\n77#6:287\n68#7:291\n55#7:333\n55#7:335\n99#8,6:292\n106#8:328\n113#9:329\n113#9:330\n113#9:331\n113#9:332\n113#9:334\n*S KotlinDebug\n*F\n+ 1 Badge.kt\nandroidx/compose/material/BadgeKt\n*L\n73#1:174,6\n63#1:180,6\n63#1:195,3\n63#1:204,2\n65#1:216,6\n65#1:231,3\n65#1:240,2\n65#1:245\n70#1:257,6\n70#1:272,3\n70#1:281,2\n70#1:286\n63#1:290\n135#1:298,6\n135#1:313,3\n135#1:322,2\n135#1:327\n63#1:186,9\n63#1:206\n65#1:222,9\n65#1:242,3\n70#1:263,9\n70#1:283,3\n63#1:288,2\n135#1:304,9\n135#1:324,3\n63#1:198,6\n65#1:234,6\n70#1:275,6\n135#1:316,6\n65#1:207\n65#1:208,8\n65#1:246\n70#1:247\n70#1:248,9\n70#1:287\n138#1:291\n168#1:333\n172#1:335\n135#1:292,6\n135#1:328\n155#1:329\n158#1:330\n164#1:331\n168#1:332\n172#1:334\n*E\n"})
public final class t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f19355a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f19358d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f19360f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f19356b = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f19357c = androidx.compose.ui.unit.b0.m(10);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f19359e = -6;

    /* JADX INFO: compiled from: Badge.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBadge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Badge.kt\nandroidx/compose/material/BadgeKt$BadgedBox$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,173:1\n563#2,2:174\n34#2,6:176\n565#2:182\n563#2,2:183\n34#2,6:185\n565#2:191\n*S KotlinDebug\n*F\n+ 1 Badge.kt\nandroidx/compose/material/BadgeKt$BadgedBox$2$1\n*L\n76#1:174,2\n76#1:176,6\n76#1:182\n84#1:183,2\n84#1:185,6\n84#1:191\n*E\n"})
    static final class a implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f19361a = new a();

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.t2 t2Var2, t2.a aVar) {
            float fM = t2Var.w1() > h1Var.f8(t2.l()) * 2 ? t2.m() : t2.k();
            t2.a.e0(aVar, t2Var2, 0, 0, 0.0f, 4, null);
            t2.a.e0(aVar, t2Var, h1Var.f8(fM) + t2Var2.w1(), (-t2Var.t1()) / 2, 0.0f, 4, null);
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
                            return h1Var.k9(t2VarZ02.w1(), t2VarZ02.t1(), MapsKt.W(new Pair(androidx.compose.ui.layout.b.a(), Integer.valueOf(t2VarZ02.L(androidx.compose.ui.layout.b.a()))), new Pair(androidx.compose.ui.layout.b.b(), Integer.valueOf(t2VarZ02.L(androidx.compose.ui.layout.b.b())))), new Function1() { // from class: androidx.compose.material.r2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return t2.a.g(t2VarZ0, h1Var, t2VarZ02, (t2.a) obj);
                                }
                            });
                        }
                    }
                    throw s2.a("Collection contains no element matching the predicate.");
                }
            }
            throw s2.a("Collection contains no element matching the predicate.");
        }
    }

    static {
        float f10 = 4;
        f19355a = f10;
        f19358d = f10;
        f19360f = -f10;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0089  */
    @androidx.compose.runtime.internal.k0(endOffset = 6234, key = -1356170301, startOffset = 5132)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(@qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, @qd.m Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        long jD;
        long jD2;
        final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1356170301);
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
            jD = j10;
            i12 |= ((i11 & 2) == 0 && h0VarA0.U(jD)) ? 32 : 16;
        } else {
            jD = j10;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            jD2 = j11;
            i12 |= ((i11 & 4) == 0 && h0VarA0.U(jD2)) ? 256 : 128;
        } else {
            jD2 = j11;
        }
        int i14 = i11 & 8;
        if (i14 == 0) {
            if ((i10 & 3072) == 0) {
                function32 = function3;
                i12 |= h0VarA0.t0(function32) ? 2048 : 1024;
            }
            if (h0VarA0.r((i12 & 1171) == 1170, i12 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    g0Var3 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i11 & 2) != 0) {
                        jD = sc.f19294a.a(h0VarA0, 6).d();
                        i12 &= -113;
                    }
                    if ((i11 & 4) != 0) {
                        jD2 = c6.d(jD, h0VarA0, (i12 >> 3) & 14);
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
                    g0Var3 = g0Var2;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1356170301, i12, -1, "androidx.compose.material.Badge (Badge.kt:129)");
                }
                float f10 = function32 != null ? f19356b : f19355a;
                androidx.compose.foundation.shape.n nVarH = androidx.compose.foundation.shape.o.h(f10);
                float f11 = f10 * 2;
                androidx.compose.ui.g0 g0VarU = androidx.compose.foundation.layout.d8.u(androidx.compose.ui.draw.l.a(androidx.compose.foundation.y.c(androidx.compose.foundation.layout.u9.a(g0Var3, f11, f11), jD, nVarH), nVarH), f19358d, 0.0f, 2, null);
                androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.m(), androidx.compose.ui.e.f31990a.q(), h0VarA0, 54);
                int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarU);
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
                Function2 function2A = n.a(aVar, h0VarA0, f1VarE, h0VarA0, z0VarU);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                    o.a(iJ, h0VarA0, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
                final androidx.compose.foundation.layout.h9 h9Var = androidx.compose.foundation.layout.h9.f10034a;
                if (function32 != null) {
                    h0VarA0.N(749640967);
                    androidx.compose.runtime.y0.f(d7.a().e(androidx.compose.ui.graphics.h2.n(jD2)), androidx.compose.runtime.internal.a0.e(1185347010, true, new Function2() { // from class: androidx.compose.material.p2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return t2.f(function32, h9Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    }, h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
                    h0VarA0.J();
                } else {
                    h0VarA0.N(749906203);
                    h0VarA0.J();
                }
                h0VarA0.y();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }
            final long j12 = jD2;
            final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33 = function32;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                final androidx.compose.ui.g0 g0Var4 = g0Var3;
                final long j13 = jD;
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.q2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return t2.h(g0Var4, j13, j12, function33, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
        final long j122 = jD2;
        final Function3 function332 = function32;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 6216, key = 1185347010, startOffset = 6030)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit f(final Function3 function3, final androidx.compose.foundation.layout.f9 f9Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1185347010, i10, -1, "androidx.compose.material.Badge.<anonymous>.<anonymous> (Badge.kt:146)");
            }
            hq.l(androidx.compose.ui.text.v4.m(sc.f19294a.c(h0Var, 6).e(), 0L, f19357c, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null), androidx.compose.runtime.internal.a0.e(-2001396045, true, new Function2() { // from class: androidx.compose.material.o2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t2.g(function3, f9Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 6201, key = -2001396045, startOffset = 6188)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit g(Function3 function3, androidx.compose.foundation.layout.f9 f9Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2001396045, i10, -1, "androidx.compose.material.Badge.<anonymous>.<anonymous>.<anonymous> (Badge.kt:147)");
            }
            function3.r(f9Var, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(androidx.compose.ui.g0 g0Var, long j10, long j11, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        e(g0Var, j10, j11, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 4541, key = 898422008, startOffset = z4.f.W)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@qd.l final Function3<? super androidx.compose.foundation.layout.h0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.ui.g0 g0Var, @qd.l final Function3<? super androidx.compose.foundation.layout.h0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(898422008);
        if ((i10 & 6) == 0) {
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
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i12 |= h0VarA0.t0(function32) ? 256 : 128;
            }
            if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) == 146, i12 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
            } else {
                g0Var3 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(898422008, i12, -1, "androidx.compose.material.BadgedBox (Badge.kt:61)");
                }
                Object objR0 = h0VarA0.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = a.f19361a;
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
                Function2 function2A = n.a(aVar, h0VarA0, f1Var, h0VarA0, z0VarU);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                    o.a(iJ, h0VarA0, iJ, function2A);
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
                Function2 function2A2 = n.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU2);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                    o.a(iJ2, h0VarA0, iJ2, function2A2);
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
                Function2 function2A3 = n.a(aVar, h0VarA0, f1VarK2, h0VarA0, z0VarU3);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                    o.a(iJ3, h0VarA0, iJ3, function2A3);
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
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.n2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return t2.j(function3, g0Var4, function32, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 48;
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) == 146, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function3 function3, androidx.compose.ui.g0 g0Var, Function3 function32, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        i(function3, g0Var, function32, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    public static final float k() {
        return f19360f;
    }

    public static final float l() {
        return f19355a;
    }

    public static final float m() {
        return f19359e;
    }

    public static final float n() {
        return f19358d;
    }

    public static final float o() {
        return f19356b;
    }
}