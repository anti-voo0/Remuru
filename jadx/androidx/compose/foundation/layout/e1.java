package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.e1;
import androidx.compose.foundation.layout.p4;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FlowLayoutOverflow.kt */
/* JADX INFO: loaded from: classes.dex */
@o2
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0089\u0001\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u00120\b\u0002\u0010\u000f\u001a*\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e\u0018\u00010\u0007\u00120\b\u0002\u0010\u0010\u001a*\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/layout/e1;", "Landroidx/compose/foundation/layout/p4;", "Landroidx/compose/foundation/layout/p4$a;", "type", "", "minLinesToShowCollapse", "minCrossAxisSizeToShowCollapse", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/t4;", "Lkotlin/ParameterName;", "name", "state", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "seeMoreGetter", "collapseGetter", "<init>", "(Landroidx/compose/foundation/layout/p4$a;IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "g", "a", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@Deprecated(message = "ContextualFlowLayouts are no longer maintained")
public final class e1 extends p4 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f9896h = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final a f9895g = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final e1 f9897i = new e1(p4.a.Visible, 0, 0, null, null, 30, null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final e1 f9898j = new e1(p4.a.Clip, 0, 0, null, null, 30, null);

    /* JADX INFO: compiled from: FlowLayoutOverflow.kt */
    @o2
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u001c\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ_\u0010\u0013\u001a\u00020\n2\u001c\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0002\b\b2\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0002\b\b2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0015\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u0017\u0010\u0018R \u0010\u001a\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u001b\u0010\u0018¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/layout/e1$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f1;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "Landroidx/compose/foundation/layout/e1;", "g", "(Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/layout/e1;", "expandIndicator", "collapseIndicator", "", "minColumnsToShowCollapse", "Landroidx/compose/ui/unit/i;", "minWidthToShowCollapse", "j", "(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IFLandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/layout/e1;", "Visible", "Landroidx/compose/foundation/layout/e1;", "q", "()Landroidx/compose/foundation/layout/e1;", "r", "Clip", "o", "p", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated(message = "ContextualFlowLayouts are no longer maintained")
    @SourceDebugExtension({"SMAP\nFlowLayoutOverflow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayoutOverflow.kt\nandroidx/compose/foundation/layout/ContextualFlowColumnOverflow$Companion\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,851:1\n118#2:852\n75#3:853\n1#4:854\n1047#5,6:855\n*S KotlinDebug\n*F\n+ 1 FlowLayoutOverflow.kt\nandroidx/compose/foundation/layout/ContextualFlowColumnOverflow$Companion\n*L\n543#1:852\n546#1:853\n547#1:855,6\n*E\n"})
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Function2 h(final Function3 function3, final t4 t4Var) {
            return new androidx.compose.runtime.internal.z(-800948529, true, new Function2() { // from class: androidx.compose.foundation.layout.c1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return e1.a.i(t4Var, function3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        @androidx.compose.runtime.internal.k0(endOffset = 23946, key = -800948529, startOffset = 23814)
        @androidx.compose.runtime.q
        public static final Unit i(t4 t4Var, Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
            if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-800948529, i10, -1, "androidx.compose.foundation.layout.ContextualFlowColumnOverflow.Companion.expandIndicator.<anonymous>.<anonymous> (FlowLayoutOverflow.kt:504)");
                }
                function3.r(new g1(t4Var), h0Var, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0Var.E();
            }
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Function2 k(final Function3 function3, final t4 t4Var) {
            return new androidx.compose.runtime.internal.z(494662780, true, new Function2() { // from class: androidx.compose.foundation.layout.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return e1.a.l(t4Var, function3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        @androidx.compose.runtime.internal.k0(endOffset = 26591, key = 494662780, startOffset = 26439)
        @androidx.compose.runtime.q
        public static final Unit l(t4 t4Var, Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
            if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(494662780, i10, -1, "androidx.compose.foundation.layout.ContextualFlowColumnOverflow.Companion.expandOrCollapseIndicator.<anonymous>.<anonymous>.<anonymous> (FlowLayoutOverflow.kt:554)");
                }
                function3.r(new g1(t4Var), h0Var, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0Var.E();
            }
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Function2 m(final Function3 function3, final t4 t4Var) {
            return new androidx.compose.runtime.internal.z(1829455235, true, new Function2() { // from class: androidx.compose.foundation.layout.d1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return e1.a.n(t4Var, function3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        @androidx.compose.runtime.internal.k0(endOffset = 26870, key = 1829455235, startOffset = 26716)
        @androidx.compose.runtime.q
        public static final Unit n(t4 t4Var, Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
            if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1829455235, i10, -1, "androidx.compose.foundation.layout.ContextualFlowColumnOverflow.Companion.expandOrCollapseIndicator.<anonymous>.<anonymous>.<anonymous> (FlowLayoutOverflow.kt:561)");
                }
                function3.r(new g1(t4Var), h0Var, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0Var.E();
            }
            return Unit.f107790a;
        }

        @o2
        public static /* synthetic */ void p() {
        }

        @o2
        public static /* synthetic */ void r() {
        }

        @o2
        @qd.l
        public final e1 g(@qd.l final Function3<? super f1, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            return new e1(p4.a.ExpandIndicator, 0, 0, new Function1() { // from class: androidx.compose.foundation.layout.b1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return e1.a.h(function3, (t4) obj);
                }
            }, null, 22, null);
        }

        @o2
        @androidx.compose.runtime.internal.k0(endOffset = 27291, key = -1169622732, startOffset = 25670)
        @qd.l
        @androidx.compose.runtime.q
        public final e1 j(@qd.l final Function3<? super f1, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.l final Function3<? super f1, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, int i10, float f10, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
            boolean z10 = true;
            int i13 = (i12 & 4) != 0 ? 1 : i10;
            float f11 = (i12 & 8) != 0 ? 0 : f10;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1169622732, i11, -1, "androidx.compose.foundation.layout.ContextualFlowColumnOverflow.Companion.expandOrCollapseIndicator (FlowLayoutOverflow.kt:543)");
            }
            int iF8 = ((androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m())).f8(f11);
            boolean zT = ((((i11 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.T(i13)) || (i11 & androidx.media3.exoplayer.i5.R0) == 256) | h0Var.T(iF8) | ((((i11 & 14) ^ 6) > 4 && h0Var.M(function3)) || (i11 & 6) == 4);
            if ((((i11 & org.objectweb.asm.w.Y1) ^ 48) <= 32 || !h0Var.M(function32)) && (i11 & 48) != 32) {
                z10 = false;
            }
            boolean z11 = zT | z10;
            Object objR0 = h0Var.r0();
            if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                e1 e1Var = new e1(p4.a.ExpandOrCollapseIndicator, i13, iF8, new Function1() { // from class: androidx.compose.foundation.layout.z0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return e1.a.k(function3, (t4) obj);
                    }
                }, new Function1() { // from class: androidx.compose.foundation.layout.a1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return e1.a.m(function32, (t4) obj);
                    }
                }, null);
                h0Var.h0(e1Var);
                objR0 = e1Var;
            }
            e1 e1Var2 = (e1) objR0;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            return e1Var2;
        }

        @qd.l
        public final e1 o() {
            return e1.f9898j;
        }

        @qd.l
        public final e1 q() {
            return e1.f9897i;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private e1(p4.a aVar, int i10, int i11, Function1<? super t4, ? extends Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>> function1, Function1<? super t4, ? extends Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>> function12) {
        super(aVar, i10, i11, function1, function12, null);
    }

    e1(p4.a aVar, int i10, int i11, Function1 function1, Function1 function12, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        super(aVar, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? 0 : i11, (i12 & 8) != 0 ? null : function1, (i12 & 16) != 0 ? null : function12, null);
    }

    public e1(p4.a aVar, int i10, int i11, Function1 function1, Function1 function12, DefaultConstructorMarker defaultConstructorMarker) {
        super(aVar, i10, i11, function1, function12, null);
    }
}