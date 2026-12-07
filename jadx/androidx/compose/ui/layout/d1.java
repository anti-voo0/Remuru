package androidx.compose.ui.layout;

import androidx.compose.runtime.h0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LookaheadScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a2\u0010\u0007\u001a\u00020\u00022!\u0010\u0006\u001a\u001d\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u0004¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a§\u0001\u0010\u001d\u001a\u00020\t*\u00020\t2!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u00002.\b\u0002\u0010\u0014\u001a(\u0012\u0004\u0012\u00020\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\u0002\b\u00052A\u0010\u001c\u001a=\u0012\u0004\u0012\u00020\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u001b0\u0015¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010 \u001a\u00020\u0012*\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u0012¢\u0006\u0004\b \u0010!\u001a3\u0010&\u001a\u00020#*\u00020\u00012\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u000eH\u0000¢\u0006\u0004\b&\u0010'\":\u0010)\u001a(\u0012\u0004\u0012\u00020\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\u0002\b\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(¨\u0006*"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/ui/layout/b1;", "", "Landroidx/compose/runtime/q;", "Landroidx/compose/ui/n0;", "Lkotlin/ExtensionFunctionType;", "content", "a", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/v;", "Lkotlin/ParameterName;", "name", "lookaheadSize", "", "isMeasurementApproachInProgress", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/t2$a;", "Landroidx/compose/ui/layout/j0;", "lookaheadCoordinates", "isPlacementApproachInProgress", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/h;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "approachMeasure", "c", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;", "sourceCoordinates", "f", "(Landroidx/compose/ui/layout/b1;Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;", "coordinates", "Lo0/g;", "relativeToSource", "includeMotionFrameOfReference", "e", "(Landroidx/compose/ui/layout/b1;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;JZ)J", "Lkotlin/jvm/functions/Function2;", "defaultPlacementApproachInProgress", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLookaheadScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadScope.kt\nandroidx/compose/ui/layout/LookaheadScopeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,310:1\n1047#2,6:311\n1047#2,6:317\n402#3,12:323\n150#4:335\n*S KotlinDebug\n*F\n+ 1 LookaheadScope.kt\nandroidx/compose/ui/layout/LookaheadScopeKt\n*L\n51#1:311,6\n53#1:317,6\n52#1:323,12\n282#1:335\n*E\n"})
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Function2<t2.a, j0, Boolean> f34081a = e.f34088b;

    /* JADX INFO: compiled from: LookaheadScope.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/node/l0;", "d", "()Landroidx/compose/ui/node/l0;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<androidx.compose.ui.node.l0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f34082b = new a(0);

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final androidx.compose.ui.node.l0 invoke() {
            return new androidx.compose.ui.node.l0(true, 0, 2, null);
        }
    }

    /* JADX INFO: compiled from: LookaheadScope.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/node/l0;", "", "d", "(Landroidx/compose/ui/node/l0;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<androidx.compose.ui.node.l0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f34083b = new b(1);

        b() {
            super(1);
        }

        public final void d(androidx.compose.ui.node.l0 l0Var) {
            l0Var.w2(true);
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(androidx.compose.ui.node.l0 l0Var) {
            l0Var.w2(true);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: LookaheadScope.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/l0;", "Landroidx/compose/ui/layout/c1;", "scope", "", "d", "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/layout/c1;)V"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function2<androidx.compose.ui.node.l0, c1, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f34084b = new c(2);

        /* JADX INFO: compiled from: LookaheadScope.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/layout/j0;", "d", "()Landroidx/compose/ui/layout/j0;"}, k = 3, mv = {2, 1, 0})
        static final class a extends Lambda implements Function0<j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.node.l0 f34085b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.compose.ui.node.l0 l0Var) {
                super(0);
                this.f34085b = l0Var;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final j0 invoke() {
                androidx.compose.ui.node.l0 l0VarL0 = this.f34085b.L0();
                Intrinsics.m(l0VarL0);
                androidx.compose.ui.node.m1 m1VarI0 = l0VarL0.i0();
                m1VarI0.getClass();
                return m1VarI0;
            }
        }

        c() {
            super(2);
        }

        public final void d(androidx.compose.ui.node.l0 l0Var, c1 c1Var) {
            c1Var.b(new a(l0Var));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.node.l0 l0Var, c1 c1Var) {
            d(l0Var, c1Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: LookaheadScope.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class d extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3<b1, androidx.compose.runtime.h0, Integer, Unit> f34086b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f34087c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function3<? super b1, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, int i10) {
            super(2);
            this.f34086b = function3;
            this.f34087c = i10;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            d1.a(this.f34086b, h0Var, n6.a(this.f34087c | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: LookaheadScope.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "Landroidx/compose/ui/layout/j0;", "it", "", "d", "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/j0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class e extends Lambda implements Function2<t2.a, j0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f34088b = new e(2);

        e() {
            super(2);
        }

        public final Boolean d(t2.a aVar, j0 j0Var) {
            return Boolean.FALSE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Boolean invoke(t2.a aVar, j0 j0Var) {
            return Boolean.FALSE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @androidx.compose.runtime.internal.k0(endOffset = 2590, key = 441837433, startOffset = 2022)
    @androidx.compose.runtime.q
    @androidx.compose.ui.n0
    public static final void a(@qd.l Function3<? super b1, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(441837433);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function3) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i12 = 1;
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(441837433, i11, -1, "androidx.compose.ui.layout.LookaheadScope (LookaheadScope.kt:49)");
            }
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            Function0 function0 = null;
            Object[] objArr = 0;
            if (objR0 == aVar.a()) {
                objR0 = new c1(function0, i12, objArr == true ? 1 : 0);
                h0VarA0.h0(objR0);
            }
            c1 c1Var = (c1) objR0;
            Object objR02 = h0VarA0.r0();
            if (objR02 == aVar.a()) {
                objR02 = a.f34082b;
                h0VarA0.h0(objR02);
            }
            Function0 function02 = (Function0) objR02;
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function02);
            } else {
                h0VarA0.v();
            }
            q9.j(h0VarA0, b.f34083b);
            q9.o(h0VarA0, c1Var, c.f34084b);
            function3.r(c1Var, h0VarA0, Integer.valueOf((i11 << 3) & org.objectweb.asm.w.Y1));
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new d(function3, i10));
        }
    }

    @qd.l
    public static final androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function1<? super androidx.compose.ui.unit.v, Boolean> function1, @qd.l Function2<? super t2.a, ? super j0, Boolean> function2, @qd.l Function3<? super h, ? super e1, ? super androidx.compose.ui.unit.c, ? extends g1> function3) {
        return g0Var.w3(new androidx.compose.ui.layout.e(function3, function1, function2));
    }

    public static /* synthetic */ androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, Function1 function1, Function2 function2, Function3 function3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function2 = f34081a;
        }
        return c(g0Var, function1, function2, function3);
    }

    public static final long e(@qd.l b1 b1Var, @qd.l j0 j0Var, @qd.l j0 j0Var2, long j10, boolean z10) {
        j0 j0VarO = b1Var.O(j0Var);
        j0 j0VarO2 = b1Var.O(j0Var2);
        return j0VarO instanceof z0 ? ((z0) j0VarO).S(j0VarO2, j10, z10) : j0VarO2 instanceof z0 ? ((z0) j0VarO2).S(j0VarO, j10, z10) ^ (-9223372034707292160L) : j0VarO.S(j0VarO, j10, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public static final j0 f(@qd.l b1 b1Var, @qd.l j0 j0Var) {
        if (j0Var instanceof androidx.compose.ui.node.u0) {
            return b1Var.T(((androidx.compose.ui.node.u0) j0Var).F2());
        }
        throw new IllegalArgumentException(("Invalid LayoutCoordinates: " + j0Var).toString());
    }
}