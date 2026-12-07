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

/* JADX INFO: compiled from: Selectable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001aI\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\r\u0010\u000e\u001aQ\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/g0;", "", "selected", "enabled", "Landroidx/compose/ui/semantics/n;", "role", "Lkotlin/Function0;", "", "onClick", "d", "(Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "f", "(Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/semantics/n;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/w3;", "indication", "b", "(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Selectable.kt\nandroidx/compose/foundation/selection/SelectableKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,335:1\n110#2:336\n621#3,17:337\n75#4:354\n1047#5,6:355\n*S KotlinDebug\n*F\n+ 1 Selectable.kt\nandroidx/compose/foundation/selection/SelectableKt\n*L\n75#1:336\n202#1:337,17\n83#1:354\n92#1:355,6\n*E\n"})
public final class e {

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Selectable.kt\nandroidx/compose/foundation/selection/SelectableKt\n*L\n1#1,2354:1\n1047#2,6:2355\n206#3,9:2361\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n638#1:2355,6\n*E\n"})
    public static final class a implements Function3<g0, h0, Integer, g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w3 f12790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f12791b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f12792c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.semantics.n f12793d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0 f12794e;

        public a(w3 w3Var, boolean z10, boolean z11, androidx.compose.ui.semantics.n nVar, Function0 function0) {
            this.f12790a = w3Var;
            this.f12791b = z10;
            this.f12792c = z11;
            this.f12793d = nVar;
            this.f12794e = function0;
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
            g0 g0VarW3 = a4.e(g0.O, jVar, this.f12790a).w3(new androidx.compose.foundation.selection.a(this.f12791b, jVar, null, false, this.f12792c, this.f12793d, this.f12794e, null));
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
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Selectable.kt\nandroidx/compose/foundation/selection/SelectableKt\n*L\n1#1,156:1\n76#2,6:157\n*E\n"})
    public static final class b extends Lambda implements Function1<n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f12795b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f12796c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.semantics.n f12797d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0 f12798e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z10, boolean z11, androidx.compose.ui.semantics.n nVar, Function0 function0) {
            super(1);
            this.f12795b = z10;
            this.f12796c = z11;
            this.f12797d = nVar;
            this.f12798e = function0;
        }

        public final void d(n2 n2Var) {
            n2Var.d("selectable");
            s1.a(this.f12796c, s1.a(this.f12795b, n2Var.b(), "selected", n2Var), "enabled", n2Var).c("role", this.f12797d);
            n2Var.b().c("onClick", this.f12798e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    @qd.l
    public static final g0 b(@qd.l g0 g0Var, boolean z10, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m w3 w3Var, boolean z11, @qd.m androidx.compose.ui.semantics.n nVar, @qd.l Function0<Unit> function0) {
        return g0Var.w3(w3Var instanceof e4 ? new androidx.compose.foundation.selection.a(z10, jVar, (e4) w3Var, false, z11, nVar, function0, null) : w3Var == null ? new androidx.compose.foundation.selection.a(z10, jVar, null, false, z11, nVar, function0, null) : jVar != null ? a4.e(g0.O, jVar, w3Var).w3(new androidx.compose.foundation.selection.a(z10, jVar, null, false, z11, nVar, function0, null)) : androidx.compose.ui.n.k(g0.O, null, new a(w3Var, z10, z11, nVar, function0), 1, null));
    }

    public static /* synthetic */ g0 c(g0 g0Var, boolean z10, androidx.compose.foundation.interaction.j jVar, w3 w3Var, boolean z11, androidx.compose.ui.semantics.n nVar, Function0 function0, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        boolean z12 = z11;
        if ((i10 & 16) != 0) {
            nVar = null;
        }
        return b(g0Var, z10, jVar, w3Var, z12, nVar, function0);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced with new overload that only supports IndicationNodeFactory instances inside LocalIndication, and does not use composed")
    public static final /* synthetic */ g0 d(g0 g0Var, final boolean z10, final boolean z11, final androidx.compose.ui.semantics.n nVar, final Function0 function0) {
        return androidx.compose.ui.n.f(g0Var, l2.e() ? new b(z10, z11, nVar, function0) : l2.b(), new Function3() { // from class: androidx.compose.foundation.selection.d
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return e.h(z10, z11, nVar, function0, (g0) obj, (h0) obj2, ((Integer) obj3).intValue());
            }
        });
    }

    public static /* synthetic */ g0 e(g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.semantics.n nVar, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            nVar = null;
        }
        return d(g0Var, z10, z11, nVar, function0);
    }

    @qd.l
    public static final g0 f(@qd.l g0 g0Var, boolean z10, boolean z11, @qd.m androidx.compose.ui.semantics.n nVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l Function0<Unit> function0) {
        return g0Var.w3(new androidx.compose.foundation.selection.a(z10, jVar, null, true, z11, nVar, function0, null));
    }

    public static /* synthetic */ g0 g(g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.semantics.n nVar, androidx.compose.foundation.interaction.j jVar, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        return f(g0Var, z10, z11, (i10 & 4) != 0 ? null : nVar, (i10 & 8) != 0 ? null : jVar, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = 4449, key = -2124609672, startOffset = 3643)
    @androidx.compose.runtime.q
    public static final g0 h(boolean z10, boolean z11, androidx.compose.ui.semantics.n nVar, Function0 function0, g0 g0Var, h0 h0Var, int i10) {
        androidx.compose.foundation.interaction.j jVar;
        h0Var.N(-2124609672);
        if (j0.G()) {
            j0.Q(-2124609672, i10, -1, "androidx.compose.foundation.selection.selectable.<anonymous> (Selectable.kt:82)");
        }
        w3 w3Var = (w3) h0Var.f0(a4.d());
        if (w3Var instanceof e4) {
            h0Var.N(686451247);
            h0Var.J();
            jVar = null;
        } else {
            h0Var.N(686583865);
            Object objR0 = h0Var.r0();
            if (objR0 == h0.f30440a.a()) {
                objR0 = androidx.compose.foundation.interaction.i.a();
                h0Var.h0(objR0);
            }
            jVar = (androidx.compose.foundation.interaction.j) objR0;
            h0Var.J();
        }
        g0 g0VarB = b(g0.O, z10, jVar, w3Var, z11, nVar, function0);
        if (j0.G()) {
            j0.P();
        }
        h0Var.J();
        return g0VarB;
    }
}