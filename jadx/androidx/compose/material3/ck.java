package androidx.compose.material3;

import androidx.compose.animation.core.n3;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Menu.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0007\n\u0002\b\n\u001a\u0083\u0001\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u001c\u0010\u0018\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0084\u0001\u0010'\u001a\u00020\u00152\u0011\u0010\u001c\u001a\r\u0012\u0004\u0012\u00020\u00150\u001b¢\u0006\u0002\b\u00162\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u001b2\u0006\u0010\u0001\u001a\u00020\u00002\u0013\u0010\u001e\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001b¢\u0006\u0002\b\u00162\u0013\u0010\u001f\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001b¢\u0006\u0002\b\u00162\u0006\u0010 \u001a\u00020\u00032\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%H\u0001¢\u0006\u0004\b'\u0010(\u001a\u001f\u0010,\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)H\u0000¢\u0006\u0004\b,\u0010-\"\u001a\u00102\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0014\u00104\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010/\"\u0014\u00106\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010/\"\u001a\u00108\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010/\u001a\u0004\b7\u00101\"\u0014\u0010:\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010/\"\u0014\u0010<\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010/\"\u0014\u0010?\u001a\u00020=8\u0000X\u0080T¢\u0006\u0006\n\u0004\b>\u0010/\"\u0014\u0010A\u001a\u00020=8\u0000X\u0080T¢\u0006\u0006\n\u0004\b@\u0010/\"\u0014\u0010B\u001a\u00020=8\u0000X\u0080T¢\u0006\u0006\n\u0004\b'\u0010/\"\u0014\u0010D\u001a\u00020=8\u0000X\u0080T¢\u0006\u0006\n\u0004\bC\u0010/¨\u0006G²\u0006\f\u0010E\u001a\u00020=8\nX\u008a\u0084\u0002²\u0006\f\u0010F\u001a\u00020=8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/animation/core/y1;", "", "expandedState", "Landroidx/compose/runtime/e5;", "Landroidx/compose/ui/graphics/s5;", "transformOriginState", "Landroidx/compose/foundation/m6;", "scrollState", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "containerColor", "Landroidx/compose/ui/unit/i;", "tonalElevation", "shadowElevation", "Landroidx/compose/foundation/l1;", "border", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s0;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "d", "(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;JFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V", "Lkotlin/Function0;", "text", "onClick", "leadingIcon", "trailingIcon", "enabled", "Landroidx/compose/material3/yj;", "colors", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "i", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/yj;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/unit/t;", "anchorBounds", "menuBounds", "l", "(Landroidx/compose/ui/unit/t;Landroidx/compose/ui/unit/t;)J", "a", "F", "n", "()F", "MenuVerticalMargin", "b", "MenuListItemContainerHeight", "c", "DropdownMenuItemHorizontalPadding", "m", "DropdownMenuVerticalPadding", "e", "DropdownMenuItemDefaultMinWidth", "f", "DropdownMenuItemDefaultMaxWidth", "", "g", "ExpandedScaleTarget", "h", "ClosedScaleTarget", "ExpandedAlphaTarget", "j", "ClosedAlphaTarget", "scale", "alpha", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,535:1\n1925#2:536\n1923#2:537\n1832#2,7:538\n1925#2:545\n1923#2:546\n1832#2,7:547\n75#3:554\n1282#4,6:555\n99#5:561\n96#5,9:562\n106#5:601\n79#6,6:571\n86#6,3:586\n89#6,2:595\n93#6:600\n347#7,9:577\n356#7,3:597\n4206#8,6:589\n85#9:602\n85#9:603\n113#10:604\n113#10:605\n113#10:606\n113#10:607\n113#10:608\n113#10:609\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt\n*L\n377#1:536\n377#1:537\n377#1:538,7\n382#1:545\n382#1:546\n382#1:547,7\n386#1:554\n389#1:555,6\n430#1:561\n430#1:562,9\n430#1:601\n430#1:571,6\n430#1:586,3\n430#1:595,2\n430#1:600\n430#1:577,9\n430#1:597,3\n430#1:589,6\n377#1:602\n382#1:603\n523#1:604\n524#1:605\n525#1:606\n526#1:607\n527#1:608\n528#1:609\n*E\n"})
public final class ck {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f21156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f21157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f21158c = 12;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f21159d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f21160e = org.objectweb.asm.w.Y1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f21161f = 280;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f21162g = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f21163h = 0.8f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f21164i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float f21165j = 0.0f;

    /* JADX INFO: compiled from: Menu.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuContent$2\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,535:1\n87#2:536\n84#2,9:537\n94#2:576\n79#3,6:546\n86#3,3:561\n89#3,2:570\n93#3:575\n347#4,9:552\n356#4,3:572\n4206#5,6:564\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuContent$2\n*L\n407#1:536\n407#1:537,9\n407#1:576\n407#1:546,6\n407#1:561,3\n407#1:570,2\n407#1:575\n407#1:552,9\n407#1:572,3\n407#1:564,6\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f21166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.m6 f21167b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f21168c;

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.ui.g0 g0Var, androidx.compose.foundation.m6 m6Var, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f21166a = g0Var;
            this.f21167b = m6Var;
            this.f21168c = function3;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1463404422, i10, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:406)");
            }
            androidx.compose.ui.g0 g0VarM = androidx.compose.foundation.b6.m(androidx.compose.foundation.layout.x6.d(androidx.compose.foundation.layout.d8.u(this.f21166a, 0.0f, ck.m(), 1, null), androidx.compose.foundation.layout.z6.Max), this.f21167b, false, null, false, 14, null);
            Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f21168c;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0Var, 0);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarM);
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
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarB, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
            if (androidx.compose.foundation.contextmenu.e0.a(6, function3, androidx.compose.foundation.layout.u0.f10483a, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Menu.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<n3.b<Boolean>, androidx.compose.runtime.h0, Integer, androidx.compose.animation.core.z0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<Float> f21169a;

        b(androidx.compose.animation.core.z0<Float> z0Var) {
            this.f21169a = z0Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final androidx.compose.animation.core.z0<Float> d(n3.b<Boolean> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(2839488);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2839488, i10, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:381)");
            }
            androidx.compose.animation.core.z0<Float> z0Var = this.f21169a;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return z0Var;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.animation.core.z0<Float> r(n3.b<Boolean> bVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(bVar, h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: Menu.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function3<n3.b<Boolean>, androidx.compose.runtime.h0, Integer, androidx.compose.animation.core.z0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<Float> f21170a;

        c(androidx.compose.animation.core.z0<Float> z0Var) {
            this.f21170a = z0Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final androidx.compose.animation.core.z0<Float> d(n3.b<Boolean> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(-745957716);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-745957716, i10, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:376)");
            }
            androidx.compose.animation.core.z0<Float> z0Var = this.f21170a;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return z0Var;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.animation.core.z0<Float> r(n3.b<Boolean> bVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(bVar, h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: Menu.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ yj f21172b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f21173c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21174d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.f9 f21175e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21176f;

        /* JADX INFO: compiled from: Menu.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuItemContent$1$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,535:1\n70#2:536\n67#2,9:537\n77#2:576\n79#3,6:546\n86#3,3:561\n89#3,2:570\n93#3:575\n347#4,9:552\n356#4,3:572\n4206#5,6:564\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuItemContent$1$1$1\n*L\n455#1:536\n455#1:537,9\n455#1:576\n455#1:546,6\n455#1:561,3\n455#1:570,2\n455#1:575\n455#1:552,9\n455#1:572,3\n455#1:564,6\n*E\n"})
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21177a;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
                this.f21177a = function2;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1241781204, i10, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:454)");
                }
                androidx.compose.ui.g0 g0VarB = androidx.compose.foundation.layout.u9.b(androidx.compose.ui.g0.O, c0.d1.f66886a.F(), 0.0f, 2, null);
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f21177a;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarB);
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
                Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 0))) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: Menu.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuItemContent$1$1$2\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,535:1\n113#2:536\n113#2:537\n70#3:538\n67#3,9:539\n77#3:578\n79#4,6:548\n86#4,3:563\n89#4,2:572\n93#4:577\n347#5,9:554\n356#5,3:574\n4206#6,6:566\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuItemContent$1$1$2\n*L\n468#1:536\n474#1:537\n461#1:538\n461#1:539,9\n461#1:578\n461#1:548,6\n461#1:563,3\n461#1:572,2\n461#1:577\n461#1:554,9\n461#1:574,3\n461#1:566,6\n*E\n"})
        static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.layout.f9 f21178a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21179b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21180c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21181d;

            /* JADX WARN: Multi-variable type inference failed */
            b(androidx.compose.foundation.layout.f9 f9Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23) {
                this.f21178a = f9Var;
                this.f21179b = function2;
                this.f21180c = function22;
                this.f21181d = function23;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-893579015, i10, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:460)");
                }
                androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.foundation.layout.f9.q(this.f21178a, androidx.compose.ui.g0.O, 1.0f, false, 2, null), this.f21179b != null ? ck.f21158c : 0, 0.0f, this.f21180c != null ? ck.f21158c : 0, 0.0f, 10, null);
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f21181d;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarW);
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
                Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 0))) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: Menu.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuItemContent$1$1$3\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,535:1\n70#2:536\n67#2,9:537\n77#2:576\n79#3,6:546\n86#3,3:561\n89#3,2:570\n93#3:575\n347#4,9:552\n356#4,3:572\n4206#5,6:564\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuItemContent$1$1$3\n*L\n485#1:536\n485#1:537,9\n485#1:576\n485#1:546,6\n485#1:561,3\n485#1:570,2\n485#1:575\n485#1:552,9\n485#1:572,3\n485#1:564,6\n*E\n"})
        static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21182a;

            /* JADX WARN: Multi-variable type inference failed */
            c(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
                this.f21182a = function2;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-782441013, i10, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:484)");
                }
                androidx.compose.ui.g0 g0VarB = androidx.compose.foundation.layout.u9.b(androidx.compose.ui.g0.O, c0.d1.f66886a.Y(), 0.0f, 2, null);
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f21182a;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarB);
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
                Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 0))) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, yj yjVar, boolean z10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, androidx.compose.foundation.layout.f9 f9Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23) {
            this.f21171a = function2;
            this.f21172b = yjVar;
            this.f21173c = z10;
            this.f21174d = function22;
            this.f21175e = f9Var;
            this.f21176f = function23;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(865999929, i10, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:450)");
            }
            if (this.f21171a != null) {
                h0Var.N(-864613220);
                androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(this.f21172b.i(this.f21173c))), androidx.compose.runtime.internal.a0.e(1241781204, true, new a(this.f21171a), h0Var, 54), h0Var, androidx.compose.runtime.h6.f30453i | 48);
                h0Var.J();
            } else {
                h0Var.N(-864293207);
                h0Var.J();
            }
            androidx.compose.runtime.h6<androidx.compose.ui.graphics.h2> h6VarE = f7.a().e(androidx.compose.ui.graphics.h2.n(this.f21172b.j(this.f21173c)));
            androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(-893579015, true, new b(this.f21175e, this.f21171a, this.f21174d, this.f21176f), h0Var, 54);
            int i11 = androidx.compose.runtime.h6.f30453i | 48;
            androidx.compose.runtime.y0.f(h6VarE, gVarE, h0Var, i11);
            if (this.f21174d != null) {
                h0Var.N(-863394951);
                androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(this.f21172b.k(this.f21173c))), androidx.compose.runtime.internal.a0.e(-782441013, true, new c(this.f21174d), h0Var, 54), h0Var, i11);
                h0Var.J();
            } else {
                h0Var.N(-863072055);
                h0Var.J();
            }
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

    static {
        float f10 = 48;
        f21156a = f10;
        f21157b = f10;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void d(@qd.l final androidx.compose.ui.g0 g0Var, @qd.l final androidx.compose.animation.core.y1<Boolean> y1Var, @qd.l final androidx.compose.runtime.e5<androidx.compose.ui.graphics.s5> e5Var, @qd.l final androidx.compose.foundation.m6 m6Var, @qd.l final androidx.compose.ui.graphics.j5 j5Var, final long j10, final float f10, final float f11, @qd.m final androidx.compose.foundation.l1 l1Var, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) throws Throwable {
        int i11;
        androidx.compose.runtime.h0 h0Var2;
        Object obj;
        int i12;
        boolean z10;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(848986741);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? h0VarA0.M(y1Var) : h0VarA0.t0(y1Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.M(e5Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(m6Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.M(j5Var) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.U(j10) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.R(f10) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i11 |= h0VarA0.R(f11) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i11 |= h0VarA0.M(l1Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i10 & 805306368) == 0) {
            i11 |= h0VarA0.t0(function3) ? 536870912 : 268435456;
        }
        if (h0VarA0.r((i11 & 306783379) != 306783378, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(848986741, i11, -1, "androidx.compose.material3.DropdownMenuContent (Menu.kt:369)");
            }
            androidx.compose.animation.core.n3 n3VarH = androidx.compose.animation.core.y3.H(y1Var, "DropDownMenu", h0VarA0, androidx.compose.animation.core.y1.f7022e | 48 | ((i11 >> 3) & 14), 0);
            androidx.compose.animation.core.z0 z0VarB = jm.b(c0.h1.FastSpatial, h0VarA0, 6);
            androidx.compose.animation.core.z0 z0VarB2 = jm.b(c0.h1.FastEffects, h0VarA0, 6);
            c cVar = new c(z0VarB);
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.f108300a;
            androidx.compose.animation.core.b4 b4VarP = androidx.compose.animation.core.v4.P(floatCompanionObject);
            boolean zBooleanValue = ((Boolean) n3VarH.p()).booleanValue();
            h0VarA0.N(143964305);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(143964305, 0, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:377)");
            }
            float f12 = zBooleanValue ? 1.0f : 0.8f;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0VarA0.J();
            Float fValueOf = Float.valueOf(f12);
            boolean zBooleanValue2 = ((Boolean) n3VarH.y()).booleanValue();
            h0VarA0.N(143964305);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(143964305, 0, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:377)");
            }
            float f13 = zBooleanValue2 ? 1.0f : 0.8f;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0VarA0.J();
            final androidx.compose.runtime.d9 d9VarB = androidx.compose.animation.core.y3.B(n3VarH, fValueOf, Float.valueOf(f13), cVar.r(n3VarH.w(), h0VarA0, 0), b4VarP, "FloatAnimation", h0VarA0, 0);
            b bVar = new b(z0VarB2);
            androidx.compose.animation.core.b4 b4VarP2 = androidx.compose.animation.core.v4.P(floatCompanionObject);
            boolean zBooleanValue3 = ((Boolean) n3VarH.p()).booleanValue();
            h0VarA0.N(892761509);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(892761509, 0, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:382)");
            }
            float f14 = zBooleanValue3 ? 1.0f : 0.0f;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0VarA0.J();
            Float fValueOf2 = Float.valueOf(f14);
            boolean zBooleanValue4 = ((Boolean) n3VarH.y()).booleanValue();
            h0VarA0.N(892761509);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(892761509, 0, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:382)");
            }
            float f15 = zBooleanValue4 ? 1.0f : 0.0f;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0VarA0.J();
            final androidx.compose.runtime.d9 d9VarB2 = androidx.compose.animation.core.y3.B(n3VarH, fValueOf2, Float.valueOf(f15), bVar.r(n3VarH.w(), h0VarA0, 0), b4VarP2, "FloatAnimation", h0VarA0, 0);
            final boolean zBooleanValue5 = ((Boolean) h0VarA0.f0(androidx.compose.ui.platform.m2.a())).booleanValue();
            g0.a aVar = androidx.compose.ui.g0.O;
            boolean zP = h0VarA0.P(zBooleanValue5) | h0VarA0.M(d9VarB) | ((i11 & org.objectweb.asm.w.Y1) == 32 || ((i11 & 64) != 0 && h0VarA0.t0(y1Var))) | h0VarA0.M(d9VarB2) | ((i11 & 896) == 256);
            Object objR0 = h0VarA0.r0();
            if (zP || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                i12 = i11;
                z10 = true;
                obj = new Function1() { // from class: androidx.compose.material3.ak
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ck.g(zBooleanValue5, y1Var, e5Var, d9VarB, d9VarB2, (androidx.compose.ui.graphics.j3) obj2);
                    }
                };
                h0VarA0.h0(obj);
            } else {
                obj = objR0;
                z10 = true;
                i12 = i11;
            }
            androidx.compose.ui.g0 g0VarC = androidx.compose.ui.graphics.i3.c(aVar, (Function1) obj);
            androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(-1463404422, z10, new a(g0Var, m6Var, function3), h0VarA0, 54);
            int i13 = i12 >> 9;
            int i14 = i12 >> 6;
            t10.c(g0VarC, j5Var, j10, 0L, f10, f11, l1Var, gVarE, h0VarA0, (i13 & 896) | (i13 & org.objectweb.asm.w.Y1) | 12582912 | (57344 & i14) | (458752 & i14) | (i14 & 3670016), 8);
            h0Var2 = h0VarA0;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.bk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ck.h(g0Var, y1Var, e5Var, m6Var, j5Var, j10, f10, f11, l1Var, function3, i10, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final float e(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    private static final float f(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(boolean z10, androidx.compose.animation.core.y1 y1Var, androidx.compose.runtime.e5 e5Var, androidx.compose.runtime.d9 d9Var, androidx.compose.runtime.d9 d9Var2, androidx.compose.ui.graphics.j3 j3Var) {
        float fE = 0.8f;
        float f10 = 1.0f;
        j3Var.A(!z10 ? e(d9Var) : ((Boolean) y1Var.b()).booleanValue() ? 1.0f : 0.8f);
        if (!z10) {
            fE = e(d9Var);
        } else if (((Boolean) y1Var.b()).booleanValue()) {
            fE = 1.0f;
        }
        j3Var.D(fE);
        if (!z10) {
            f10 = f(d9Var2);
        } else if (!((Boolean) y1Var.b()).booleanValue()) {
            f10 = 0.0f;
        }
        j3Var.setAlpha(f10);
        j3Var.D2(((androidx.compose.ui.graphics.s5) e5Var.getValue()).o());
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(androidx.compose.ui.g0 g0Var, androidx.compose.animation.core.y1 y1Var, androidx.compose.runtime.e5 e5Var, androidx.compose.foundation.m6 m6Var, androidx.compose.ui.graphics.j5 j5Var, long j10, float f10, float f11, androidx.compose.foundation.l1 l1Var, Function3 function3, int i10, androidx.compose.runtime.h0 h0Var, int i11) throws Throwable {
        d(g0Var, y1Var, e5Var, m6Var, j5Var, j10, f10, f11, l1Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void i(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function0<Unit> function0, @qd.l final androidx.compose.ui.g0 g0Var, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, final boolean z10, @qd.l final yj yjVar, @qd.l final androidx.compose.foundation.layout.g8 g8Var, @qd.m final androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        int i11;
        Function0<Unit> function02;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        yj yjVar2;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1325192924);
        if ((i10 & 6) == 0) {
            function24 = function2;
            i11 = (h0VarA0.t0(function24) ? 4 : 2) | i10;
        } else {
            function24 = function2;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            function02 = function0;
            i11 |= h0VarA0.t0(function02) ? 32 : 16;
        } else {
            function02 = function0;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.M(g0Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            function25 = function22;
            i11 |= h0VarA0.t0(function25) ? 2048 : 1024;
        } else {
            function25 = function22;
        }
        if ((i10 & 24576) == 0) {
            function26 = function23;
            i11 |= h0VarA0.t0(function26) ? 16384 : 8192;
        } else {
            function26 = function23;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.P(z10) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            yjVar2 = yjVar;
            i11 |= h0VarA0.M(yjVar2) ? 1048576 : 524288;
        } else {
            yjVar2 = yjVar;
        }
        if ((12582912 & i10) == 0) {
            i11 |= h0VarA0.M(g8Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            jVar2 = jVar;
            i11 |= h0VarA0.M(jVar2) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        } else {
            jVar2 = jVar;
        }
        if (h0VarA0.r((38347923 & i11) != 38347922, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1325192924, i11, -1, "androidx.compose.material3.DropdownMenuItemContent (Menu.kt:428)");
            }
            androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.d8.q(androidx.compose.foundation.layout.u9.A(androidx.compose.foundation.layout.u9.h(androidx.compose.foundation.a2.o(g0Var, jVar2, ht.e(true, 0.0f, 0L, 6, null), z10, null, null, function02, 24, null), 0.0f, 1, null), f21160e, f21157b, f21161f, 0.0f, 8, null), g8Var);
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.w(), androidx.compose.ui.e.f31990a.q(), h0VarA0, 48);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarQ);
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
            yj yjVar3 = yjVar2;
            q50.o(qj.f26453a.e(h0VarA0, 6).w(), androidx.compose.runtime.internal.a0.e(865999929, true, new d(function25, yjVar3, z10, function26, androidx.compose.foundation.layout.h9.f10034a, function24), h0VarA0, 54), h0VarA0, 48);
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.zj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ck.j(function2, function0, g0Var, function22, function23, z10, yjVar, g8Var, jVar, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function2 function2, Function0 function0, androidx.compose.ui.g0 g0Var, Function2 function22, Function2 function23, boolean z10, yj yjVar, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.interaction.j jVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        i(function2, function0, g0Var, function22, function23, z10, yjVar, g8Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long l(@qd.l androidx.compose.ui.unit.t tVar, @qd.l androidx.compose.ui.unit.t tVar2) {
        float fMin;
        float fMin2 = 1.0f;
        if (tVar2.t() < tVar.x()) {
            if (tVar2.x() <= tVar.t()) {
                fMin = 1.0f;
            } else if (tVar2.G() == 0) {
                fMin = 0.0f;
            } else {
                fMin = (((Math.min(tVar.x(), tVar2.x()) + Math.max(tVar.t(), tVar2.t())) / 2) - tVar2.t()) / tVar2.G();
            }
        }
        if (tVar2.B() < tVar.j()) {
            if (tVar2.j() > tVar.B()) {
                if (tVar2.r() == 0) {
                    fMin2 = 0.0f;
                } else {
                    fMin2 = (((Math.min(tVar.j(), tVar2.j()) + Math.max(tVar.B(), tVar2.B())) / 2) - tVar2.B()) / tVar2.r();
                }
            }
        }
        return androidx.compose.ui.graphics.t5.a(fMin, fMin2);
    }

    public static final float m() {
        return f21159d;
    }

    public static final float n() {
        return f21156a;
    }
}