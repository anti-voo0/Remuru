package androidx.compose.animation;

import androidx.compose.animation.b2;
import androidx.compose.animation.core.l5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SharedTransitionScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a7\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\u000b\u001a\u00020\u00042\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\"\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016\"\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019\"\u0014\u0010\u001d\u001a\u00020\u001b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010\u001c\",\u0010!\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00110\u001e0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 \"\u0018\u0010$\u001a\u00020\u001b*\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#\"\u0018\u0010$\u001a\u00020\u001b*\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/animation/b2;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "b", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Lkotlin/Function2;", "c", "(Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/layout/n;", "contentScale", "Landroidx/compose/ui/e;", "alignment", "Landroidx/compose/animation/q1;", "a", "(Landroidx/compose/ui/layout/n;Landroidx/compose/ui/e;)Landroidx/compose/animation/q1;", "Landroidx/compose/animation/core/s2;", "Lo0/j;", "Landroidx/compose/animation/core/s2;", "DefaultSpring", "Landroidx/compose/animation/b2$a;", "Landroidx/compose/animation/b2$a;", "ParentClip", "", "Z", "VisualDebugging", "Landroidx/collection/r2;", "d", "Landroidx/collection/r2;", "cachedScaleToBoundsImplMap", "g", "(Landroidx/compose/ui/e;)Z", "shouldCache", "h", "(Landroidx/compose/ui/layout/n;)Z", "animation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeKt\n+ 2 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1622:1\n683#2:1623\n683#2:1625\n1#3:1624\n1#3:1626\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeKt\n*L\n1556#1:1623\n1557#1:1625\n1556#1:1624\n1557#1:1626\n*E\n"})
public final class d2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f7074c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.s2<o0.j> f7072a = androidx.compose.animation.core.o.r(0.0f, 400.0f, l5.h(o0.j.f114495e), 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final b2.a f7073b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.collection.r2<androidx.compose.ui.layout.n, androidx.collection.r2<androidx.compose.ui.e, q1>> f7075d = new androidx.collection.r2<>(0, 1, null);

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"androidx/compose/animation/d2$a", "Landroidx/compose/animation/b2$a;", "Landroidx/compose/animation/b2$e;", "sharedContentState", "Lo0/j;", "bounds", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/graphics/d4;", "a", "(Landroidx/compose/animation/b2$e;Lo0/j;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/d4;", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements b2.a {
        a() {
        }

        @Override // androidx.compose.animation.b2.a
        public d4 a(b2.e eVar, o0.j jVar, androidx.compose.ui.unit.x xVar, androidx.compose.ui.unit.e eVar2) {
            b2.e eVarF = eVar.f();
            if (eVarF != null) {
                return eVarF.a();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/b2;", "Landroidx/compose/ui/g0;", "sharedTransitionModifier", "", "d", "(Landroidx/compose/animation/b2;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeKt$SharedTransitionLayout$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,1622:1\n70#2:1623\n67#2,9:1624\n77#2:1658\n81#3,6:1633\n88#3,6:1648\n96#3:1657\n391#4,9:1639\n400#4,3:1654\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeKt$SharedTransitionLayout$1\n*L\n127#1:1623\n127#1:1624,9\n127#1:1658\n127#1:1633,6\n127#1:1648,6\n127#1:1657\n127#1:1639,9\n127#1:1654,3\n*E\n"})
    static final class b extends Lambda implements Function4<b2, androidx.compose.ui.g0, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f7076b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<b2, androidx.compose.runtime.h0, Integer, Unit> f7077c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(androidx.compose.ui.g0 g0Var, Function3<? super b2, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            super(4);
            this.f7076b = g0Var;
            this.f7077c = function3;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(b2 b2Var, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(b2Var, g0Var, h0Var, num.intValue());
            return Unit.f107790a;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 6382, key = 1948801580, startOffset = 6103)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(b2 b2Var, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = (h0Var.M(b2Var) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= h0Var.M(g0Var) ? 32 : 16;
            }
            if (!h0Var.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1948801580, i11, -1, "androidx.compose.animation.SharedTransitionLayout.<anonymous> (SharedTransitionScope.kt:126)");
            }
            androidx.compose.ui.g0 g0VarW3 = this.f7076b.w3(g0Var);
            Function3<b2, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f7077c;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var, 0));
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarW3);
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
            h0.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            q9.i(h0Var, Integer.valueOf(iHashCode), aVar.c());
            q9.l(h0Var, aVar.a());
            q9.o(h0Var, g0VarN, aVar.g());
            function3.r(b2Var, h0Var, Integer.valueOf(i11 & 14));
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f7078b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<b2, androidx.compose.runtime.h0, Integer, Unit> f7079c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f7080d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f7081e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(androidx.compose.ui.g0 g0Var, Function3<? super b2, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, int i10, int i11) {
            super(2);
            this.f7078b = g0Var;
            this.f7079c = function3;
            this.f7080d = i10;
            this.f7081e = i11;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            d2.b(this.f7078b, this.f7079c, h0Var, n6.a(this.f7080d | 1), this.f7081e);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/b1;", "", "d", "(Landroidx/compose/ui/layout/b1;Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeKt$SharedTransitionScope$1\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n*L\n1#1,1622:1\n615#2:1623\n612#2,6:1624\n1047#3,3:1630\n1050#3,3:1634\n1047#3,6:1637\n613#4:1633\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeKt$SharedTransitionScope$1\n*L\n147#1:1623\n147#1:1624,6\n147#1:1630,3\n147#1:1634,3\n148#1:1637,6\n147#1:1633\n*E\n"})
    static final class d extends Lambda implements Function3<androidx.compose.ui.layout.b1, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function4<b2, androidx.compose.ui.g0, androidx.compose.runtime.h0, Integer, Unit> f7082b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function4<? super b2, ? super androidx.compose.ui.g0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
            super(3);
            this.f7082b = function4;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 7477, key = 2062852661, startOffset = 7246)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.ui.layout.b1 b1Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2062852661, i10, -1, "androidx.compose.animation.SharedTransitionScope.<anonymous> (SharedTransitionScope.kt:146)");
            }
            Object objR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0Var);
                h0Var.h0(objR0);
            }
            kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
            Object objR02 = h0Var.r0();
            if (objR02 == aVar.a()) {
                objR02 = new c2(b1Var, r0Var);
                h0Var.h0(objR02);
            }
            c2 c2Var = (c2) objR02;
            this.f7082b.H(c2Var, new e2(c2Var), h0Var, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(androidx.compose.ui.layout.b1 b1Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(b1Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class e extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function4<b2, androidx.compose.ui.g0, androidx.compose.runtime.h0, Integer, Unit> f7083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f7084c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Function4<? super b2, ? super androidx.compose.ui.g0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, int i10) {
            super(2);
            this.f7083b = function4;
            this.f7084c = i10;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            d2.c(this.f7083b, h0Var, n6.a(this.f7084c | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q1 a(androidx.compose.ui.layout.n nVar, androidx.compose.ui.e eVar) {
        if (!h(nVar) || !g(eVar)) {
            return new q1(nVar, eVar);
        }
        androidx.collection.r2<androidx.compose.ui.layout.n, androidx.collection.r2<androidx.compose.ui.e, q1>> r2Var = f7075d;
        Object objP = r2Var.p(nVar);
        if (objP == null) {
            objP = new androidx.collection.r2(0, 1, null);
            r2Var.q0(nVar, objP);
        }
        androidx.collection.r2 r2Var2 = (androidx.collection.r2) objP;
        Object objP2 = r2Var2.p(eVar);
        if (objP2 == null) {
            objP2 = new q1(nVar, eVar);
            r2Var2.q0(eVar, objP2);
        }
        return (q1) objP2;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 6384, key = 646379026, startOffset = 5951)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void b(@qd.m androidx.compose.ui.g0 g0Var, @qd.l Function3<? super b2, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(646379026);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function3) ? 32 : 16;
        }
        if (h0VarA0.r((i12 & 19) != 18, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(646379026, i12, -1, "androidx.compose.animation.SharedTransitionLayout (SharedTransitionScope.kt:122)");
            }
            c(androidx.compose.runtime.internal.a0.e(1948801580, true, new b(g0Var, function3), h0VarA0, 54), h0VarA0, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new c(g0Var, function3, i10, i11));
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7479, key = 1908320054, startOffset = 7136)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void c(@qd.l Function4<? super b2, ? super androidx.compose.ui.g0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1908320054);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function4) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1908320054, i11, -1, "androidx.compose.animation.SharedTransitionScope (SharedTransitionScope.kt:144)");
            }
            androidx.compose.ui.layout.d1.a(androidx.compose.runtime.internal.a0.e(2062852661, true, new d(function4), h0VarA0, 54), h0VarA0, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new e(function4, i10));
        }
    }

    private static final boolean g(androidx.compose.ui.e eVar) {
        e.a aVar = androidx.compose.ui.e.f31990a;
        return eVar == aVar.C() || eVar == aVar.y() || eVar == aVar.A() || eVar == aVar.o() || eVar == aVar.i() || eVar == aVar.k() || eVar == aVar.g() || eVar == aVar.c() || eVar == aVar.e();
    }

    private static final boolean h(androidx.compose.ui.layout.n nVar) {
        n.a aVar = androidx.compose.ui.layout.n.f34236a;
        return nVar == aVar.g() || nVar == aVar.e() || nVar == aVar.c() || nVar == aVar.i() || nVar == aVar.a() || nVar == aVar.m() || nVar == aVar.k();
    }
}