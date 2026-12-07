package androidx.compose.material3;

import androidx.compose.animation.core.n3;
import androidx.compose.foundation.layout.t;
import androidx.compose.material3.d30;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Tab.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0087\u0001\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\b2\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u007f\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\b2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\b2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aw\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u001c\u0010\u0017\u001a\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u0014¢\u0006\u0002\b\b¢\u0006\u0002\b\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a:\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\bH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a9\u0010\u001e\u001a\u00020\u00032\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\b2\u0013\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\bH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a#\u0010%\u001a\u00020\u0003*\u00020 2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&\u001aK\u0010.\u001a\u00020\u0003*\u00020 2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020!2\u0006\u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020#H\u0002¢\u0006\u0004\b.\u0010/\"\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102\"\u0014\u00105\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102\"\u001a\u00109\u001a\u0002008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b7\u00108\"\u0014\u0010;\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00102\"\u0014\u0010=\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00102\"\u0014\u0010@\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010?\"\u0014\u0010B\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00102¨\u0006D²\u0006\f\u0010C\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, d2 = {"", "selected", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/g0;", "modifier", "enabled", "Landroidx/compose/runtime/q;", "text", "icon", "Landroidx/compose/ui/graphics/h2;", "selectedContentColor", "unselectedContentColor", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "i", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJLandroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "f", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZJJLandroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s0;", "Lkotlin/ExtensionFunctionType;", "content", "h", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZJJLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "activeColor", "inactiveColor", "l", "(JJZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "j", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/layout/t2$a;", "Landroidx/compose/ui/layout/t2;", "textOrIconPlaceable", "", "tabHeight", "z", "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;I)V", "Landroidx/compose/ui/unit/e;", "density", "textPlaceable", "iconPlaceable", "tabWidth", "firstBaseline", "lastBaseline", "y", "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;IIII)V", "Landroidx/compose/ui/unit/i;", "a", "F", "SmallTabHeight", "b", "LargeTabHeight", "c", "x", "()F", "HorizontalTextPadding", "d", "SingleLineTextBaselineWithIcon", "e", "DoubleLineTextBaselineWithIcon", "Landroidx/compose/ui/unit/a0;", "J", "IconDistanceFromBaseline", "g", "TextDistanceFromLeadingIcon", "color", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tab.kt\nandroidx/compose/material3/TabKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Transition.kt\nandroidx/compose/animation/TransitionKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,439:1\n75#2:440\n75#2:441\n75#2:442\n67#3:443\n65#3,5:444\n71#3:455\n1247#4,6:449\n1282#4,6:463\n1832#5,7:456\n79#6:469\n77#6,8:470\n86#6,3:487\n89#6,2:496\n79#6,6:509\n86#6,3:524\n89#6,2:533\n93#6:538\n79#6,6:550\n86#6,3:565\n89#6,2:574\n93#6:579\n93#6:583\n347#7,9:478\n356#7:498\n347#7,9:515\n356#7,3:535\n347#7,9:556\n356#7,3:576\n357#7,2:581\n4206#8,6:490\n4206#8,6:527\n4206#8,6:568\n70#9:499\n67#9,9:500\n77#9:539\n70#9:540\n67#9,9:541\n77#9:580\n85#10:584\n113#11:585\n113#11:586\n113#11:587\n113#11:588\n113#11:589\n*S KotlinDebug\n*F\n+ 1 Tab.kt\nandroidx/compose/material3/TabKt\n*L\n98#1:440\n162#1:441\n234#1:442\n279#1:443\n279#1:444,5\n279#1:455\n279#1:449,6\n309#1:463,6\n279#1:456,7\n302#1:469\n302#1:470,8\n302#1:487,3\n302#1:496,2\n304#1:509,6\n304#1:524,3\n304#1:533,2\n304#1:538\n307#1:550,6\n307#1:565,3\n307#1:574,2\n307#1:579\n302#1:583\n302#1:478,9\n302#1:498\n304#1:515,9\n304#1:535,3\n307#1:556,9\n307#1:576,3\n302#1:581,2\n302#1:490,6\n304#1:527,6\n307#1:568,6\n304#1:499\n304#1:500,9\n304#1:539\n307#1:540\n307#1:541,9\n307#1:580\n279#1:584\n421#1:585\n424#1:586\n428#1:587\n432#1:588\n438#1:589\n*E\n"})
public final class d30 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f21334a = c0.b2.f66734a.n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f21335b = 72;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f21336c = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f21337d = 14;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f21338e = 6;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f21339f = androidx.compose.ui.unit.b0.m(20);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f21340g = 8;

    /* JADX INFO: compiled from: Tab.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tab.kt\nandroidx/compose/material3/TabKt$LeadingIconTab$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,439:1\n99#2,6:440\n106#2:476\n79#3,6:446\n86#3,3:461\n89#3,2:470\n93#3:475\n347#4,9:452\n356#4,3:472\n4206#5,6:464\n*S KotlinDebug\n*F\n+ 1 Tab.kt\nandroidx/compose/material3/TabKt$LeadingIconTab$1\n*L\n172#1:440,6\n172#1:476\n172#1:446,6\n172#1:461,3\n172#1:470,2\n172#1:475\n172#1:452,9\n172#1:472,3\n172#1:464,6\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f21341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f21342b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f21343c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.e4 f21344d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f21345e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f21346f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21347g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21348h;

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.e4 e4Var, boolean z11, Function0<Unit> function0, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
            this.f21341a = g0Var;
            this.f21342b = z10;
            this.f21343c = jVar;
            this.f21344d = e4Var;
            this.f21345e = z11;
            this.f21346f = function0;
            this.f21347g = function2;
            this.f21348h = function22;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1831009258, i10, -1, "androidx.compose.material3.LeadingIconTab.<anonymous> (Tab.kt:171)");
            }
            androidx.compose.ui.g0 g0VarI = androidx.compose.foundation.layout.u9.i(this.f21341a, d30.f21334a);
            androidx.compose.ui.semantics.n.f35988b.getClass();
            androidx.compose.ui.g0 g0VarH = androidx.compose.foundation.layout.u9.h(androidx.compose.foundation.layout.d8.u(androidx.compose.foundation.selection.e.b(g0VarI, this.f21342b, this.f21343c, this.f21344d, this.f21345e, androidx.compose.ui.semantics.n.j(androidx.compose.ui.semantics.n.f35993g), this.f21346f), d30.x(), 0.0f, 2, null), 0.0f, 1, null);
            t.f fVarM = androidx.compose.foundation.layout.t.f10416a.m();
            e.c cVarQ = androidx.compose.ui.e.f31990a.q();
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f21347g;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f21348h;
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(fVarM, cVarQ, h0Var, 54);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarH);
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
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarE, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            function2.invoke(h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 0));
            androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.t(androidx.compose.ui.g0.O, d30.f21340g), h0Var, 6);
            androidx.compose.ui.text.v4 v4VarE = ma0.e(c0.b2.f66734a.z(), h0Var, 6);
            androidx.compose.ui.text.style.l.f37047b.getClass();
            q50.o(androidx.compose.ui.text.v4.m(v4VarE, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.l.f37050e, 0, 0L, null, null, null, 0, 0, null, 16744447, null), function22, h0Var, 0);
            h0Var.y();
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

    /* JADX INFO: compiled from: Tab.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21350b;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
            this.f21349a = function2;
            this.f21350b = function22;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.foundation.layout.s0 s0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 17) != 16, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-906085472, i10, -1, "androidx.compose.material3.Tab.<anonymous> (Tab.kt:120)");
            }
            d30.j(this.f21349a, this.f21350b, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(androidx.compose.foundation.layout.s0 s0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(s0Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Tab.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tab.kt\nandroidx/compose/material3/TabKt$Tab$3\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,439:1\n87#2,6:440\n94#2:476\n79#3,6:446\n86#3,3:461\n89#3,2:470\n93#3:475\n347#4,9:452\n356#4,3:472\n4206#5,6:464\n*S KotlinDebug\n*F\n+ 1 Tab.kt\nandroidx/compose/material3/TabKt$Tab$3\n*L\n245#1:440,6\n245#1:476\n245#1:446,6\n245#1:461,3\n245#1:470,2\n245#1:475\n245#1:452,9\n245#1:472,3\n245#1:464,6\n*E\n"})
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f21351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f21352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f21353c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.e4 f21354d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f21355e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f21356f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f21357g;

        /* JADX WARN: Multi-variable type inference failed */
        c(androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.e4 e4Var, boolean z11, Function0<Unit> function0, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f21351a = g0Var;
            this.f21352b = z10;
            this.f21353c = jVar;
            this.f21354d = e4Var;
            this.f21355e = z11;
            this.f21356f = function0;
            this.f21357g = function3;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1128552423, i10, -1, "androidx.compose.material3.Tab.<anonymous> (Tab.kt:244)");
            }
            androidx.compose.ui.semantics.n.f35988b.getClass();
            androidx.compose.ui.g0 g0VarH = androidx.compose.foundation.layout.u9.h(androidx.compose.foundation.selection.e.b(this.f21351a, this.f21352b, this.f21353c, this.f21354d, this.f21355e, androidx.compose.ui.semantics.n.j(androidx.compose.ui.semantics.n.f35993g), this.f21356f), 0.0f, 1, null);
            e.b bVarM = androidx.compose.ui.e.f31990a.m();
            t.f fVarM = androidx.compose.foundation.layout.t.f10416a.m();
            Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f21357g;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(fVarM, bVarM, h0Var, 54);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarH);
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

    /* JADX INFO: compiled from: Tab.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21358a;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f21358a = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1745256900, i10, -1, "androidx.compose.material3.Tab.<anonymous>.<anonymous> (Tab.kt:104)");
            }
            androidx.compose.ui.text.v4 v4VarE = ma0.e(c0.b2.f66734a.z(), h0Var, 6);
            androidx.compose.ui.text.style.l.f37047b.getClass();
            q50.o(androidx.compose.ui.text.v4.m(v4VarE, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.l.f37050e, 0, 0L, null, null, null, 0, 0, null, 16744447, null), this.f21358a, h0Var, 0);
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

    /* JADX INFO: compiled from: Tab.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tab.kt\nandroidx/compose/material3/TabKt$TabBaselineLayout$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,439:1\n563#2,2:440\n34#2,6:442\n565#2:448\n563#2,2:450\n34#2,6:452\n565#2:458\n1#3:449\n*S KotlinDebug\n*F\n+ 1 Tab.kt\nandroidx/compose/material3/TabKt$TabBaselineLayout$2$1\n*L\n313#1:440,2\n313#1:442,6\n313#1:448\n323#1:450,2\n323#1:452,6\n323#1:458\n*E\n"})
    static final class e implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21359a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21360b;

        /* JADX WARN: Multi-variable type inference failed */
        e(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
            this.f21359a = function2;
            this.f21360b = function22;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.t2 t2Var2, androidx.compose.ui.layout.h1 h1Var, int i10, int i11, Integer num, Integer num2, t2.a aVar) {
            if (t2Var != null && t2Var2 != null) {
                Intrinsics.m(num);
                int iIntValue = num.intValue();
                Intrinsics.m(num2);
                d30.y(aVar, h1Var, t2Var, t2Var2, i10, i11, iIntValue, num2.intValue());
            } else if (t2Var != null) {
                d30.z(aVar, t2Var, i11);
            } else if (t2Var2 != null) {
                d30.z(aVar, t2Var2, i11);
            }
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(final androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            androidx.compose.ui.layout.t2 t2VarZ0;
            androidx.compose.ui.layout.t2 t2VarZ02;
            if (this.f21359a != null) {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    androidx.compose.ui.layout.e1 e1Var = list.get(i10);
                    if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "text")) {
                        t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 11, null));
                    }
                }
                throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
            }
            t2VarZ0 = null;
            if (this.f21360b != null) {
                int size2 = list.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    androidx.compose.ui.layout.e1 e1Var2 = list.get(i11);
                    if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), "icon")) {
                        t2VarZ02 = e1Var2.Z0(j10);
                    }
                }
                throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
            }
            t2VarZ02 = null;
            final int iMax = Math.max(t2VarZ0 != null ? t2VarZ0.w1() : 0, t2VarZ02 != null ? t2VarZ02.w1() : 0);
            final int iMax2 = Math.max(h1Var.f8((t2VarZ0 == null || t2VarZ02 == null) ? d30.f21334a : d30.f21335b), h1Var.Ha(d30.f21339f) + (t2VarZ02 != null ? t2VarZ02.t1() : 0) + (t2VarZ0 != null ? t2VarZ0.t1() : 0));
            final Integer numValueOf = t2VarZ0 != null ? Integer.valueOf(t2VarZ0.L(androidx.compose.ui.layout.b.a())) : null;
            final Integer numValueOf2 = t2VarZ0 != null ? Integer.valueOf(t2VarZ0.L(androidx.compose.ui.layout.b.b())) : null;
            final androidx.compose.ui.layout.t2 t2Var = t2VarZ0;
            final androidx.compose.ui.layout.t2 t2Var2 = t2VarZ02;
            return androidx.compose.ui.layout.h1.h8(h1Var, iMax, iMax2, null, new Function1() { // from class: androidx.compose.material3.e30
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return d30.e.g(t2Var, t2Var2, h1Var, iMax, iMax2, numValueOf, numValueOf2, (t2.a) obj);
                }
            }, 4, null);
        }
    }

    /* JADX INFO: compiled from: Tab.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f implements Function3<n3.b<Boolean>, androidx.compose.runtime.h0, Integer, androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f21361a = new f();

        f() {
        }

        @androidx.compose.runtime.q
        public final androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> d(n3.b<Boolean> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
            androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> z0VarB;
            h0Var.N(1058649156);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1058649156, i10, -1, "androidx.compose.material3.TabTransition.<anonymous> (Tab.kt:280)");
            }
            if (bVar.f(Boolean.FALSE, Boolean.TRUE)) {
                h0Var.N(272207019);
                z0VarB = jm.b(c0.h1.DefaultEffects, h0Var, 6);
                h0Var.J();
            } else {
                h0Var.N(272326989);
                z0VarB = jm.b(c0.h1.FastEffects, h0Var, 6);
                h0Var.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return z0VarB;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> r(n3.b<Boolean> bVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(bVar, h0Var, num.intValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f7  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(final boolean z10, @qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, long j10, long j11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        boolean z12;
        int i12;
        Function0<Unit> function02;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z13;
        long jM;
        int i15;
        int i16;
        int i17;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z14;
        final long j12;
        androidx.compose.runtime.o7 o7VarC0;
        long j13;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-611535578);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            z12 = z10;
        } else {
            z12 = z10;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.P(z12) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function02) ? 32 : 16;
            }
        }
        if ((i11 & 4) != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i12 |= h0VarA0.t0(function2) ? 256 : 128;
            }
            if ((i11 & 8) == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    function23 = function22;
                    i12 |= h0VarA0.t0(function23) ? 2048 : 1024;
                }
                i13 = i11 & 16;
                if (i13 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        g0Var2 = g0Var;
                        i12 |= h0VarA0.M(g0Var2) ? 16384 : 8192;
                    }
                    i14 = i11 & 32;
                    if (i14 == 0) {
                        i12 |= n.c.f61245m;
                    } else {
                        if ((196608 & i10) == 0) {
                            z13 = z11;
                            i12 |= h0VarA0.P(z13) ? 131072 : 65536;
                        }
                        if ((1572864 & i10) == 0) {
                            jM = j10;
                            i12 |= ((i11 & 64) == 0 && h0VarA0.U(jM)) ? 1048576 : 524288;
                        } else {
                            jM = j10;
                        }
                        if ((12582912 & i10) == 0) {
                            i15 = i12 | (((i11 & 128) == 0 && h0VarA0.U(j11)) ? 8388608 : 4194304);
                        } else {
                            i15 = i12;
                        }
                        i16 = i11 & 256;
                        if (i16 == 0) {
                            if ((i10 & 100663296) == 0) {
                                i17 = i16;
                                i15 |= h0VarA0.M(jVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                jVar2 = jVar;
                                g0Var3 = g0Var2;
                                z14 = z13;
                                j12 = j11;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    if (i13 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if (i14 != 0) {
                                        z13 = true;
                                    }
                                    if ((i11 & 64) != 0) {
                                        jM = ((androidx.compose.ui.graphics.h2) h0VarA0.f0(f7.a())).M();
                                        i15 &= -3670017;
                                    }
                                    if ((i11 & 128) != 0) {
                                        i15 &= -29360129;
                                        j13 = jM;
                                    } else {
                                        j13 = j11;
                                    }
                                    if (i17 != 0) {
                                        jVar3 = null;
                                    }
                                    boolean z15 = z13;
                                    int i18 = i15;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-611535578, i18, -1, "androidx.compose.material3.LeadingIconTab (Tab.kt:164)");
                                    }
                                    androidx.compose.ui.g0 g0Var4 = g0Var2;
                                    int i19 = i18 >> 18;
                                    l(jM, j13, z10, androidx.compose.runtime.internal.a0.e(1831009258, true, new a(g0Var4, z12, jVar3, ht.e(true, 0.0f, jM, 2, null), z15, function02, function23, function2), h0VarA0, 54), h0VarA0, ((i18 << 6) & 896) | (i19 & org.objectweb.asm.w.Y1) | (i19 & 14) | 3072);
                                    h0Var2 = h0VarA0;
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var3 = g0Var4;
                                    jVar2 = jVar3;
                                    z14 = z15;
                                    j12 = j13;
                                } else {
                                    h0VarA0.E();
                                    if ((i11 & 64) != 0) {
                                        i15 &= -3670017;
                                    }
                                    if ((i11 & 128) != 0) {
                                        i15 &= -29360129;
                                    }
                                    j13 = j11;
                                }
                                jVar3 = jVar;
                                boolean z152 = z13;
                                int i182 = i15;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                androidx.compose.ui.g0 g0Var42 = g0Var2;
                                int i192 = i182 >> 18;
                                l(jM, j13, z10, androidx.compose.runtime.internal.a0.e(1831009258, true, new a(g0Var42, z12, jVar3, ht.e(true, 0.0f, jM, 2, null), z152, function02, function23, function2), h0VarA0, 54), h0VarA0, ((i182 << 6) & 896) | (i192 & org.objectweb.asm.w.Y1) | (i192 & 14) | 3072);
                                h0Var2 = h0VarA0;
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                g0Var3 = g0Var42;
                                jVar2 = jVar3;
                                z14 = z152;
                                j12 = j13;
                            }
                            final long j14 = jM;
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.a30
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return d30.g(z10, function0, function2, function22, g0Var3, z14, j14, j12, jVar2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i15 |= 100663296;
                        i17 = i16;
                        if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
                        }
                        final long j142 = jM;
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    z13 = z11;
                    if ((1572864 & i10) == 0) {
                    }
                    if ((12582912 & i10) == 0) {
                    }
                    i16 = i11 & 256;
                    if (i16 == 0) {
                    }
                    i17 = i16;
                    if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
                    }
                    final long j1422 = jM;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                g0Var2 = g0Var;
                i14 = i11 & 32;
                if (i14 == 0) {
                }
                z13 = z11;
                if ((1572864 & i10) == 0) {
                }
                if ((12582912 & i10) == 0) {
                }
                i16 = i11 & 256;
                if (i16 == 0) {
                }
                i17 = i16;
                if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
                }
                final long j14222 = jM;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            function23 = function22;
            i13 = i11 & 16;
            if (i13 != 0) {
            }
            g0Var2 = g0Var;
            i14 = i11 & 32;
            if (i14 == 0) {
            }
            z13 = z11;
            if ((1572864 & i10) == 0) {
            }
            if ((12582912 & i10) == 0) {
            }
            i16 = i11 & 256;
            if (i16 == 0) {
            }
            i17 = i16;
            if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
            }
            final long j142222 = jM;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        if ((i11 & 8) == 0) {
        }
        function23 = function22;
        i13 = i11 & 16;
        if (i13 != 0) {
        }
        g0Var2 = g0Var;
        i14 = i11 & 32;
        if (i14 == 0) {
        }
        z13 = z11;
        if ((1572864 & i10) == 0) {
        }
        if ((12582912 & i10) == 0) {
        }
        i16 = i11 & 256;
        if (i16 == 0) {
        }
        i17 = i16;
        if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
        }
        final long j1422222 = jM;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(boolean z10, Function0 function0, Function2 function2, Function2 function22, androidx.compose.ui.g0 g0Var, boolean z11, long j10, long j11, androidx.compose.foundation.interaction.j jVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        f(z10, function0, function2, function22, g0Var, z11, j10, j11, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0104  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(final boolean z10, @qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, long j10, long j11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        boolean z12;
        int i12;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z13;
        long jM;
        long j12;
        int i15;
        int i16;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z14;
        final long j13;
        final long j14;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.o7 o7VarC0;
        int i17;
        androidx.compose.ui.g0 g0Var4;
        long j15;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1573136853);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            z12 = z10;
        } else {
            z12 = z10;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.P(z12) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function0) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    g0Var2 = g0Var;
                    i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        z13 = z11;
                        i12 |= h0VarA0.P(z13) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i11 & 16) == 0) {
                            jM = j10;
                            int i18 = h0VarA0.U(jM) ? 16384 : 8192;
                            i12 |= i18;
                        } else {
                            jM = j10;
                        }
                        i12 |= i18;
                    } else {
                        jM = j10;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            j12 = j11;
                            int i19 = h0VarA0.U(j12) ? 131072 : 65536;
                            i12 |= i19;
                        } else {
                            j12 = j11;
                        }
                        i12 |= i19;
                    } else {
                        j12 = j11;
                    }
                    i15 = i11 & 64;
                    if (i15 == 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.M(jVar) ? 1048576 : 524288;
                    }
                    if ((i11 & 128) != 0) {
                        if ((i10 & 12582912) == 0) {
                            i12 |= h0VarA0.t0(function3) ? 8388608 : 4194304;
                        }
                        i16 = i12;
                        if (h0VarA0.r((i12 & 4793491) != 4793490, i16 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i13 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if (i14 != 0) {
                                    z13 = true;
                                }
                                if ((i11 & 16) != 0) {
                                    jM = ((androidx.compose.ui.graphics.h2) h0VarA0.f0(f7.a())).M();
                                    i17 = i16 & (-57345);
                                } else {
                                    i17 = i16;
                                }
                                if ((i11 & 32) != 0) {
                                    i17 &= -458753;
                                    j12 = jM;
                                }
                                if (i15 != 0) {
                                    g0Var4 = g0Var2;
                                    j15 = j12;
                                    jVar3 = null;
                                }
                                boolean z15 = z13;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-1573136853, i17, -1, "androidx.compose.material3.Tab (Tab.kt:237)");
                                }
                                int i20 = i17 >> 12;
                                l(jM, j15, z10, androidx.compose.runtime.internal.a0.e(1128552423, true, new c(g0Var4, z12, jVar3, ht.e(true, 0.0f, jM, 2, null), z15, function0, function3), h0VarA0, 54), h0VarA0, (i20 & org.objectweb.asm.w.Y1) | (i20 & 14) | 3072 | ((i17 << 6) & 896));
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                h0Var2 = h0VarA0;
                                j13 = jM;
                                jVar2 = jVar3;
                                j14 = j15;
                                g0Var3 = g0Var4;
                                z14 = z15;
                            } else {
                                h0VarA0.E();
                                i17 = (i11 & 16) != 0 ? i16 & (-57345) : i16;
                                if ((i11 & 32) != 0) {
                                    i17 &= -458753;
                                }
                            }
                            g0Var4 = g0Var2;
                            j15 = j12;
                            jVar3 = jVar;
                            boolean z152 = z13;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            int i202 = i17 >> 12;
                            l(jM, j15, z10, androidx.compose.runtime.internal.a0.e(1128552423, true, new c(g0Var4, z12, jVar3, ht.e(true, 0.0f, jM, 2, null), z152, function0, function3), h0VarA0, 54), h0VarA0, (i202 & org.objectweb.asm.w.Y1) | (i202 & 14) | 3072 | ((i17 << 6) & 896));
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            h0Var2 = h0VarA0;
                            j13 = jM;
                            jVar2 = jVar3;
                            j14 = j15;
                            g0Var3 = g0Var4;
                            z14 = z152;
                        } else {
                            h0VarA0.E();
                            g0Var3 = g0Var2;
                            h0Var2 = h0VarA0;
                            z14 = z13;
                            j13 = jM;
                            j14 = j12;
                            jVar2 = jVar;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.y20
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return d30.o(z10, function0, g0Var3, z14, j13, j14, jVar2, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 12582912;
                    i16 = i12;
                    if (h0VarA0.r((i12 & 4793491) != 4793490, i16 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z13 = z11;
                if ((i10 & 24576) != 0) {
                }
                if ((196608 & i10) != 0) {
                }
                i15 = i11 & 64;
                if (i15 == 0) {
                }
                if ((i11 & 128) != 0) {
                }
                i16 = i12;
                if (h0VarA0.r((i12 & 4793491) != 4793490, i16 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            g0Var2 = g0Var;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            z13 = z11;
            if ((i10 & 24576) != 0) {
            }
            if ((196608 & i10) != 0) {
            }
            i15 = i11 & 64;
            if (i15 == 0) {
            }
            if ((i11 & 128) != 0) {
            }
            i16 = i12;
            if (h0VarA0.r((i12 & 4793491) != 4793490, i16 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        g0Var2 = g0Var;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        z13 = z11;
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        i15 = i11 & 64;
        if (i15 == 0) {
        }
        if ((i11 & 128) != 0) {
        }
        i16 = i12;
        if (h0VarA0.r((i12 & 4793491) != 4793490, i16 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fd  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(final boolean z10, @qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, long j10, long j11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        boolean z12;
        int i12;
        Function0<Unit> function02;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z13;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        int i15;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        int i16;
        int i17;
        int i18;
        int i19;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z14;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        final long j12;
        final long j13;
        androidx.compose.runtime.o7 o7VarC0;
        long jM;
        long j14;
        boolean z15;
        androidx.compose.runtime.internal.g gVarE;
        long j15;
        long j16;
        int i20;
        androidx.compose.foundation.interaction.j jVar3;
        int i21;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1015017965);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            z12 = z10;
        } else {
            z12 = z10;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.P(z12) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function02) ? 32 : 16;
            }
        }
        int i22 = i11 & 4;
        if (i22 != 0) {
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
                    z13 = z11;
                    i12 |= h0VarA0.P(z13) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        function23 = function2;
                        i12 |= h0VarA0.t0(function23) ? 16384 : 8192;
                    }
                    i15 = i11 & 32;
                    if (i15 == 0) {
                        i12 |= n.c.f61245m;
                    } else {
                        if ((196608 & i10) == 0) {
                            function24 = function22;
                            i12 |= h0VarA0.t0(function24) ? 131072 : 65536;
                        }
                        if ((1572864 & i10) == 0) {
                            if ((i11 & 64) == 0) {
                                i21 = i12;
                                i17 = i22;
                                int i23 = h0VarA0.U(j10) ? 1048576 : 524288;
                                i16 = i21 | i23;
                            } else {
                                i21 = i12;
                                i17 = i22;
                            }
                            i16 = i21 | i23;
                        } else {
                            i16 = i12;
                            i17 = i22;
                        }
                        if ((i10 & 12582912) == 0) {
                            i16 |= ((i11 & 128) == 0 && h0VarA0.U(j11)) ? 8388608 : 4194304;
                        }
                        i18 = i11 & 256;
                        if (i18 == 0) {
                            if ((i10 & 100663296) == 0) {
                                i19 = i18;
                                i16 |= h0VarA0.M(jVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            if (h0VarA0.r((i16 & 38347923) == 38347922, i16 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                jVar2 = jVar;
                                g0Var3 = g0Var2;
                                z14 = z13;
                                function25 = function23;
                                function26 = function24;
                                j12 = j10;
                                j13 = j11;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    if (i17 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if (i13 != 0) {
                                        z13 = true;
                                    }
                                    if (i14 != 0) {
                                        function23 = null;
                                    }
                                    if (i15 != 0) {
                                        function24 = null;
                                    }
                                    if ((i11 & 64) != 0) {
                                        jM = ((androidx.compose.ui.graphics.h2) h0VarA0.f0(f7.a())).M();
                                        i16 &= -3670017;
                                    } else {
                                        jM = j10;
                                    }
                                    if ((i11 & 128) != 0) {
                                        i16 &= -29360129;
                                        j14 = jM;
                                    } else {
                                        j14 = j11;
                                    }
                                    z15 = z13;
                                    gVarE = null;
                                    if (i19 != 0) {
                                        j15 = jM;
                                        i20 = 1015017965;
                                        jVar3 = null;
                                        j16 = j14;
                                    } else {
                                        j15 = jM;
                                        j16 = j14;
                                        i20 = 1015017965;
                                        jVar3 = jVar;
                                    }
                                } else {
                                    h0VarA0.E();
                                    if ((i11 & 64) != 0) {
                                        i16 &= -3670017;
                                    }
                                    if ((i11 & 128) != 0) {
                                        i16 &= -29360129;
                                    }
                                    j15 = j10;
                                    jVar3 = jVar;
                                    z15 = z13;
                                    gVarE = null;
                                    i20 = 1015017965;
                                    j16 = j11;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(i20, i16, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                                }
                                if (function23 == null) {
                                    h0VarA0.N(1830899669);
                                } else {
                                    h0VarA0.N(1830899670);
                                    gVarE = androidx.compose.runtime.internal.a0.e(-1745256900, true, new d(function23), h0VarA0, 54);
                                }
                                h0VarA0.J();
                                int i24 = i16 >> 6;
                                h0Var2 = h0VarA0;
                                h(z12, function02, k2.j(g0Var2), z15, j15, j16, jVar3, androidx.compose.runtime.internal.a0.e(-906085472, true, new b(gVarE, function24), h0VarA0, 54), h0Var2, (i16 & 14) | 12582912 | (i16 & org.objectweb.asm.w.Y1) | (i16 & 7168) | (57344 & i24) | (458752 & i24) | (i24 & 3670016), 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var3 = g0Var2;
                                function25 = function23;
                                function26 = function24;
                                z14 = z15;
                                j12 = j15;
                                j13 = j16;
                                jVar2 = jVar3;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.z20
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return d30.p(z10, function0, g0Var3, z14, function25, function26, j12, j13, jVar2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i16 |= 100663296;
                        i19 = i18;
                        if (h0VarA0.r((i16 & 38347923) == 38347922, i16 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    function24 = function22;
                    if ((1572864 & i10) == 0) {
                    }
                    if ((i10 & 12582912) == 0) {
                    }
                    i18 = i11 & 256;
                    if (i18 == 0) {
                    }
                    i19 = i18;
                    if (h0VarA0.r((i16 & 38347923) == 38347922, i16 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function23 = function2;
                i15 = i11 & 32;
                if (i15 == 0) {
                }
                function24 = function22;
                if ((1572864 & i10) == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                i18 = i11 & 256;
                if (i18 == 0) {
                }
                i19 = i18;
                if (h0VarA0.r((i16 & 38347923) == 38347922, i16 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z13 = z11;
            i14 = i11 & 16;
            if (i14 != 0) {
            }
            function23 = function2;
            i15 = i11 & 32;
            if (i15 == 0) {
            }
            function24 = function22;
            if ((1572864 & i10) == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            i18 = i11 & 256;
            if (i18 == 0) {
            }
            i19 = i18;
            if (h0VarA0.r((i16 & 38347923) == 38347922, i16 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z13 = z11;
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        function23 = function2;
        i15 = i11 & 32;
        if (i15 == 0) {
        }
        function24 = function22;
        if ((1572864 & i10) == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        i18 = i11 & 256;
        if (i18 == 0) {
        }
        i19 = i18;
        if (h0VarA0.r((i16 & 38347923) == 38347922, i16 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void j(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1349901398);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function22) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1349901398, i11, -1, "androidx.compose.material3.TabBaselineLayout (Tab.kt:300)");
            }
            int i12 = i11 & 14;
            boolean z10 = (i12 == 4) | ((i11 & org.objectweb.asm.w.Y1) == 32);
            Object objR0 = h0VarA0.r0();
            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new e(function2, function22);
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR0;
            g0.a aVar = androidx.compose.ui.g0.O;
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, aVar);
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
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1Var, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
            if (function2 != null) {
                h0VarA0.N(870361332);
                androidx.compose.ui.g0 g0VarU = androidx.compose.foundation.layout.d8.u(androidx.compose.ui.layout.n0.b(aVar, "text"), f21336c, 0.0f, 2, null);
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarU);
                Function0<androidx.compose.ui.node.g> function0B2 = aVar2.b();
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
                Function2 function2A2 = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU2);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                    androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A2);
                }
                function2.invoke(h0VarA0, androidx.compose.material.j.a(aVar2, h0VarA0, g0VarN2, i12));
                h0VarA0.y();
                h0VarA0.J();
            } else {
                h0VarA0.N(870466081);
                h0VarA0.J();
            }
            if (function22 != null) {
                h0VarA0.N(870494880);
                androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(aVar, "icon");
                androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarB);
                Function0<androidx.compose.ui.node.g> function0B3 = aVar2.b();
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
                Function2 function2A3 = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK2, h0VarA0, z0VarU3);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                    androidx.compose.material.o.a(iJ3, h0VarA0, iJ3, function2A3);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN3, aVar2.g());
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i11 >> 3) & 14, function22, h0VarA0);
            } else {
                h0VarA0.N(870557345);
                h0VarA0.J();
            }
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.c30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return d30.k(function2, function22, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Function2 function2, Function2 function22, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        j(function2, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    private static final void l(final long j10, final long j11, boolean z10, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        final boolean z11;
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-833145221);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.U(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.U(j11) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            z11 = z10;
            i11 |= h0VarA0.P(z11) ? 256 : 128;
        } else {
            z11 = z10;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.t0(function2) ? 2048 : 1024;
        }
        if (h0VarA0.r((i11 & 1171) != 1170, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-833145221, i11, -1, "androidx.compose.material3.TabTransition (Tab.kt:274)");
            }
            int i13 = i11 >> 6;
            androidx.compose.animation.core.n3 n3VarI = androidx.compose.animation.core.y3.I(Boolean.valueOf(z11), null, h0VarA0, i13 & 14, 2);
            f fVar = f.f21361a;
            boolean zBooleanValue = ((Boolean) n3VarI.y()).booleanValue();
            h0VarA0.N(-1069234984);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1069234984, 0, -1, "androidx.compose.material3.TabTransition.<anonymous> (Tab.kt:289)");
            }
            long j12 = zBooleanValue ? j10 : j11;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0VarA0.J();
            androidx.compose.ui.graphics.colorspace.c cVarE = androidx.compose.ui.graphics.h2.E(j12);
            boolean zM = h0VarA0.M(cVarE);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = (androidx.compose.animation.core.b4) androidx.compose.animation.c0.a(androidx.compose.ui.graphics.h2.f32494b).invoke(cVarE);
                h0VarA0.h0(objR0);
            }
            androidx.compose.animation.core.b4 b4Var = (androidx.compose.animation.core.b4) objR0;
            boolean zBooleanValue2 = ((Boolean) n3VarI.p()).booleanValue();
            h0VarA0.N(-1069234984);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1069234984, 0, -1, "androidx.compose.material3.TabTransition.<anonymous> (Tab.kt:289)");
            }
            long j13 = zBooleanValue2 ? j10 : j11;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0VarA0.J();
            androidx.compose.ui.graphics.h2 h2VarN = androidx.compose.ui.graphics.h2.n(j13);
            boolean zBooleanValue3 = ((Boolean) n3VarI.y()).booleanValue();
            h0VarA0.N(-1069234984);
            if (androidx.compose.runtime.j0.G()) {
                i12 = i13;
                androidx.compose.runtime.j0.Q(-1069234984, 0, -1, "androidx.compose.material3.TabTransition.<anonymous> (Tab.kt:289)");
            } else {
                i12 = i13;
            }
            long j14 = zBooleanValue3 ? j10 : j11;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0VarA0.J();
            androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(m(androidx.compose.animation.core.y3.B(n3VarI, h2VarN, androidx.compose.ui.graphics.h2.n(j14), fVar.r(n3VarI.w(), h0VarA0, 0), b4Var, "ColorAnimation", h0VarA0, 0)))), function2, h0VarA0, androidx.compose.runtime.h6.f30453i | (i12 & org.objectweb.asm.w.Y1));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.b30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return d30.n(j10, j11, z11, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long m(androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9Var) {
        return d9Var.getValue().M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(long j10, long j11, boolean z10, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        l(j10, j11, z10, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(boolean z10, Function0 function0, androidx.compose.ui.g0 g0Var, boolean z11, long j10, long j11, androidx.compose.foundation.interaction.j jVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        h(z10, function0, g0Var, z11, j10, j11, jVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(boolean z10, Function0 function0, androidx.compose.ui.g0 g0Var, boolean z11, Function2 function2, Function2 function22, long j10, long j11, androidx.compose.foundation.interaction.j jVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        i(z10, function0, g0Var, z11, function2, function22, j10, j11, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    public static final float x() {
        return f21336c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(t2.a aVar, androidx.compose.ui.unit.e eVar, androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.t2 t2Var2, int i10, int i11, int i12, int i13) {
        int iF8 = eVar.f8(c0.b2.f66734a.g()) + eVar.f8(i12 == i13 ? f21337d : f21338e);
        int iHa = (eVar.Ha(f21339f) + t2Var2.t1()) - i12;
        int i14 = (i11 - i13) - iF8;
        t2.a.e0(aVar, t2Var, androidx.compose.material.o3.a(t2Var, i10, 2), i14, 0.0f, 4, null);
        t2.a.e0(aVar, t2Var2, androidx.compose.material.o3.a(t2Var2, i10, 2), i14 - iHa, 0.0f, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(t2.a aVar, androidx.compose.ui.layout.t2 t2Var, int i10) {
        t2.a.e0(aVar, t2Var, 0, androidx.compose.material.p3.a(t2Var, i10, 2), 0.0f, 4, null);
    }
}