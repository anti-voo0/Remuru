package androidx.compose.foundation.selection;

import androidx.compose.foundation.a4;
import androidx.compose.foundation.e4;
import androidx.compose.foundation.s1;
import androidx.compose.foundation.w3;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.ui.g0;
import androidx.compose.ui.platform.l2;
import androidx.compose.ui.platform.n2;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Toggleable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001aE\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001aO\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\r\u0010\u000e\u001aW\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0011\u0010\u0012\u001a?\u0010\u0017\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aI\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0015¢\u0006\u0004\b\u0019\u0010\u001a\u001aQ\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0015¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/g0;", "", "value", "enabled", "Landroidx/compose/ui/semantics/n;", "role", "Lkotlin/Function1;", "", "onValueChange", "e", "(Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "g", "(Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/semantics/n;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/w3;", "indication", "c", "(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "Lx0/a;", "state", "Lkotlin/Function0;", "onClick", "l", "(Landroidx/compose/ui/g0;Lx0/a;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "n", "(Landroidx/compose/ui/g0;Lx0/a;ZLandroidx/compose/ui/semantics/n;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "j", "(Landroidx/compose/ui/g0;Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nToggleable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,658:1\n110#2:659\n110#2:677\n621#3,17:660\n621#3,17:678\n75#4:695\n75#4:702\n1047#5,6:696\n1047#5,6:703\n*S KotlinDebug\n*F\n+ 1 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n79#1:659\n386#1:677\n198#1:660,17\n512#1:678,17\n87#1:695\n394#1:702\n96#1:696,6\n403#1:703,6\n*E\n"})
public final class j {

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n1#1,2354:1\n1047#2,6:2355\n202#3,9:2361\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n638#1:2355,6\n*E\n"})
    public static final class a implements Function3<g0, h0, Integer, g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w3 f12815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f12816b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f12817c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.semantics.n f12818d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1 f12819e;

        public a(w3 w3Var, boolean z10, boolean z11, androidx.compose.ui.semantics.n nVar, Function1 function1) {
            this.f12815a = w3Var;
            this.f12816b = z10;
            this.f12817c = z11;
            this.f12818d = nVar;
            this.f12819e = function1;
        }

        @k0(endOffset = 30736, key = -1525724089, startOffset = 30481)
        @androidx.compose.runtime.q
        public final g0 d(g0 g0Var, h0 h0Var, int i10) {
            h0Var.N(-1525724089);
            if (j0.G()) {
                j0.Q(-1525724089, i10, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:637)");
            }
            Object objR0 = h0Var.r0();
            if (objR0 == h0.f30440a.a()) {
                objR0 = androidx.compose.foundation.interaction.i.a();
                h0Var.h0(objR0);
            }
            androidx.compose.foundation.interaction.j jVar = (androidx.compose.foundation.interaction.j) objR0;
            g0 g0VarW3 = a4.e(g0.O, jVar, this.f12815a).w3(new g(this.f12816b, jVar, null, false, this.f12817c, this.f12818d, this.f12819e, null));
            if (j0.G()) {
                j0.P();
            }
            h0Var.J();
            return g0VarW3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ g0 r(g0 g0Var, h0 h0Var, Integer num) {
            return d(g0Var, h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n1#1,156:1\n80#2,6:157\n*E\n"})
    public static final class b extends Lambda implements Function1<n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f12820b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f12821c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.semantics.n f12822d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1 f12823e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z10, boolean z11, androidx.compose.ui.semantics.n nVar, Function1 function1) {
            super(1);
            this.f12820b = z10;
            this.f12821c = z11;
            this.f12822d = nVar;
            this.f12823e = function1;
        }

        public final void d(n2 n2Var) {
            n2Var.d("toggleable");
            s1.a(this.f12821c, s1.a(this.f12820b, n2Var.b(), "value", n2Var), "enabled", n2Var).c("role", this.f12822d);
            n2Var.b().c("onValueChange", this.f12823e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n1#1,2354:1\n1047#2,6:2355\n516#3,9:2361\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n638#1:2355,6\n*E\n"})
    public static final class c implements Function3<g0, h0, Integer, g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w3 f12824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x0.a f12825b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f12826c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.semantics.n f12827d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0 f12828e;

        public c(w3 w3Var, x0.a aVar, boolean z10, androidx.compose.ui.semantics.n nVar, Function0 function0) {
            this.f12824a = w3Var;
            this.f12825b = aVar;
            this.f12826c = z10;
            this.f12827d = nVar;
            this.f12828e = function0;
        }

        @k0(endOffset = 30736, key = -1525724089, startOffset = 30481)
        @androidx.compose.runtime.q
        public final g0 d(g0 g0Var, h0 h0Var, int i10) {
            h0Var.N(-1525724089);
            if (j0.G()) {
                j0.Q(-1525724089, i10, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:637)");
            }
            Object objR0 = h0Var.r0();
            if (objR0 == h0.f30440a.a()) {
                objR0 = androidx.compose.foundation.interaction.i.a();
                h0Var.h0(objR0);
            }
            androidx.compose.foundation.interaction.j jVar = (androidx.compose.foundation.interaction.j) objR0;
            g0 g0VarW3 = a4.e(g0.O, jVar, this.f12824a).w3(new o(this.f12825b, jVar, null, false, this.f12826c, this.f12827d, this.f12828e, null));
            if (j0.G()) {
                j0.P();
            }
            h0Var.J();
            return g0VarW3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ g0 r(g0 g0Var, h0 h0Var, Integer num) {
            return d(g0Var, h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n1#1,156:1\n387#2,6:157\n*E\n"})
    public static final class d extends Lambda implements Function1<n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x0.a f12829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f12830c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.semantics.n f12831d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0 f12832e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(x0.a aVar, boolean z10, androidx.compose.ui.semantics.n nVar, Function0 function0) {
            super(1);
            this.f12829b = aVar;
            this.f12830c = z10;
            this.f12831d = nVar;
            this.f12832e = function0;
        }

        public final void d(n2 n2Var) {
            n2Var.d("triStateToggleable");
            n2Var.b().c("state", this.f12829b);
            s1.a(this.f12830c, n2Var.b(), "enabled", n2Var).c("role", this.f12831d);
            n2Var.b().c("onClick", this.f12832e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    @qd.l
    public static final g0 c(@qd.l g0 g0Var, boolean z10, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m w3 w3Var, boolean z11, @qd.m androidx.compose.ui.semantics.n nVar, @qd.l Function1<? super Boolean, Unit> function1) {
        return g0Var.w3(w3Var instanceof e4 ? new g(z10, jVar, (e4) w3Var, false, z11, nVar, function1, null) : w3Var == null ? new g(z10, jVar, null, false, z11, nVar, function1, null) : jVar != null ? a4.e(g0.O, jVar, w3Var).w3(new g(z10, jVar, null, false, z11, nVar, function1, null)) : androidx.compose.ui.n.k(g0.O, null, new a(w3Var, z10, z11, nVar, function1), 1, null));
    }

    public static /* synthetic */ g0 d(g0 g0Var, boolean z10, androidx.compose.foundation.interaction.j jVar, w3 w3Var, boolean z11, androidx.compose.ui.semantics.n nVar, Function1 function1, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        boolean z12 = z11;
        if ((i10 & 16) != 0) {
            nVar = null;
        }
        return c(g0Var, z10, jVar, w3Var, z12, nVar, function1);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced with new overload that only supports IndicationNodeFactory instances inside LocalIndication, and does not use composed")
    public static final /* synthetic */ g0 e(g0 g0Var, final boolean z10, final boolean z11, final androidx.compose.ui.semantics.n nVar, final Function1 function1) {
        return androidx.compose.ui.n.f(g0Var, l2.e() ? new b(z10, z11, nVar, function1) : l2.b(), new Function3() { // from class: androidx.compose.foundation.selection.h
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return j.i(z10, z11, nVar, function1, (g0) obj, (h0) obj2, ((Integer) obj3).intValue());
            }
        });
    }

    public static /* synthetic */ g0 f(g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.semantics.n nVar, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            nVar = null;
        }
        return e(g0Var, z10, z11, nVar, function1);
    }

    @qd.l
    public static final g0 g(@qd.l g0 g0Var, boolean z10, boolean z11, @qd.m androidx.compose.ui.semantics.n nVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l Function1<? super Boolean, Unit> function1) {
        return g0Var.w3(new g(z10, jVar, null, true, z11, nVar, function1, null));
    }

    public static /* synthetic */ g0 h(g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.semantics.n nVar, androidx.compose.foundation.interaction.j jVar, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        return g(g0Var, z10, z11, (i10 & 4) != 0 ? null : nVar, (i10 & 8) != 0 ? null : jVar, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = 4595, key = 290332169, startOffset = 3783)
    @androidx.compose.runtime.q
    public static final g0 i(boolean z10, boolean z11, androidx.compose.ui.semantics.n nVar, Function1 function1, g0 g0Var, h0 h0Var, int i10) {
        androidx.compose.foundation.interaction.j jVar;
        h0Var.N(290332169);
        if (j0.G()) {
            j0.Q(290332169, i10, -1, "androidx.compose.foundation.selection.toggleable.<anonymous> (Toggleable.kt:86)");
        }
        w3 w3Var = (w3) h0Var.f0(a4.d());
        if (w3Var instanceof e4) {
            h0Var.N(-778338818);
            h0Var.J();
            jVar = null;
        } else {
            h0Var.N(-778206200);
            Object objR0 = h0Var.r0();
            if (objR0 == h0.f30440a.a()) {
                objR0 = androidx.compose.foundation.interaction.i.a();
                h0Var.h0(objR0);
            }
            jVar = (androidx.compose.foundation.interaction.j) objR0;
            h0Var.J();
        }
        g0 g0VarC = c(g0.O, z10, jVar, w3Var, z11, nVar, function1);
        if (j0.G()) {
            j0.P();
        }
        h0Var.J();
        return g0VarC;
    }

    @qd.l
    public static final g0 j(@qd.l g0 g0Var, @qd.l x0.a aVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m w3 w3Var, boolean z10, @qd.m androidx.compose.ui.semantics.n nVar, @qd.l Function0<Unit> function0) {
        g0 g0VarK;
        if (w3Var instanceof e4) {
            g0VarK = new o(aVar, jVar, (e4) w3Var, false, z10, nVar, function0, null);
        } else if (w3Var == null) {
            g0VarK = new o(aVar, jVar, null, false, z10, nVar, function0, null);
        } else if (jVar != null) {
            g0VarK = a4.e(g0.O, jVar, w3Var).w3(new o(aVar, jVar, null, false, z10, nVar, function0, null));
        } else {
            g0VarK = androidx.compose.ui.n.k(g0.O, null, new c(w3Var, aVar, z10, nVar, function0), 1, null);
        }
        return g0Var.w3(g0VarK);
    }

    public static /* synthetic */ g0 k(g0 g0Var, x0.a aVar, androidx.compose.foundation.interaction.j jVar, w3 w3Var, boolean z10, androidx.compose.ui.semantics.n nVar, Function0 function0, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        boolean z11 = z10;
        if ((i10 & 16) != 0) {
            nVar = null;
        }
        return j(g0Var, aVar, jVar, w3Var, z11, nVar, function0);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced with new overload that only supports IndicationNodeFactory instances inside LocalIndication, and does not use composed")
    public static final /* synthetic */ g0 l(g0 g0Var, final x0.a aVar, final boolean z10, final androidx.compose.ui.semantics.n nVar, final Function0 function0) {
        return androidx.compose.ui.n.f(g0Var, l2.e() ? new d(aVar, z10, nVar, function0) : l2.b(), new Function3() { // from class: androidx.compose.foundation.selection.i
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return j.p(aVar, z10, nVar, function0, (g0) obj, (h0) obj2, ((Integer) obj3).intValue());
            }
        });
    }

    public static /* synthetic */ g0 m(g0 g0Var, x0.a aVar, boolean z10, androidx.compose.ui.semantics.n nVar, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            nVar = null;
        }
        return l(g0Var, aVar, z10, nVar, function0);
    }

    @qd.l
    public static final g0 n(@qd.l g0 g0Var, @qd.l x0.a aVar, boolean z10, @qd.m androidx.compose.ui.semantics.n nVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l Function0<Unit> function0) {
        return g0Var.w3(new o(aVar, jVar, null, true, z10, nVar, function0, null));
    }

    public static /* synthetic */ g0 o(g0 g0Var, x0.a aVar, boolean z10, androidx.compose.ui.semantics.n nVar, androidx.compose.foundation.interaction.j jVar, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return n(g0Var, aVar, z10, (i10 & 4) != 0 ? null : nVar, (i10 & 8) != 0 ? null : jVar, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = 17779, key = -1808118329, startOffset = 16971)
    @androidx.compose.runtime.q
    public static final g0 p(x0.a aVar, boolean z10, androidx.compose.ui.semantics.n nVar, Function0 function0, g0 g0Var, h0 h0Var, int i10) {
        androidx.compose.foundation.interaction.j jVar;
        h0Var.N(-1808118329);
        if (j0.G()) {
            j0.Q(-1808118329, i10, -1, "androidx.compose.foundation.selection.triStateToggleable.<anonymous> (Toggleable.kt:393)");
        }
        w3 w3Var = (w3) h0Var.f0(a4.d());
        if (w3Var instanceof e4) {
            h0Var.N(1826835840);
            h0Var.J();
            jVar = null;
        } else {
            h0Var.N(1826968458);
            Object objR0 = h0Var.r0();
            if (objR0 == h0.f30440a.a()) {
                objR0 = androidx.compose.foundation.interaction.i.a();
                h0Var.h0(objR0);
            }
            jVar = (androidx.compose.foundation.interaction.j) objR0;
            h0Var.J();
        }
        g0 g0VarJ = j(g0.O, aVar, jVar, w3Var, z10, nVar, function0);
        if (j0.G()) {
            j0.P();
        }
        h0Var.J();
        return g0VarJ;
    }
}