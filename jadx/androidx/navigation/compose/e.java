package androidx.navigation.compose;

import androidx.compose.animation.l2;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.t8;
import androidx.navigation.a2;
import androidx.navigation.t3;
import androidx.navigation.y2;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ComposeNavigator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\t\b\u0007\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002()B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\r\u001a\u00020\f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u0018R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060!0 8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001d\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050 8F¢\u0006\u0006\u001a\u0004\b%\u0010#¨\u0006*"}, d2 = {"Landroidx/navigation/compose/e;", "Landroidx/navigation/t3;", "Landroidx/navigation/compose/e$b;", "<init>", "()V", "", "Landroidx/navigation/p0;", "entries", "Landroidx/navigation/y2;", "navOptions", "Landroidx/navigation/t3$a;", "navigatorExtras", "", "h", "(Ljava/util/List;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)V", "q", "()Landroidx/navigation/compose/e$b;", "popUpTo", "", "savedState", "o", "(Landroidx/navigation/p0;Z)V", "entry", "v", "(Landroidx/navigation/p0;)V", "u", "Landroidx/compose/runtime/e5;", "d", "Landroidx/compose/runtime/e5;", "t", "()Landroidx/compose/runtime/e5;", "isPop", "Lkotlinx/coroutines/flow/x0;", "", "s", "()Lkotlinx/coroutines/flow/x0;", "transitionsInProgress", "r", "backStack", "e", "b", "a", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@t3.b("composable")
@SourceDebugExtension({"SMAP\nComposeNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeNavigator.kt\nandroidx/navigation/compose/ComposeNavigator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,142:1\n1863#2,2:143\n*S KotlinDebug\n*F\n+ 1 ComposeNavigator.kt\nandroidx/navigation/compose/ComposeNavigator\n*L\n57#1:143,2\n*E\n"})
public final class e extends t3<b> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f58740f = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e5<Boolean> f58742d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final String f58741g = "composable";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f58739e = new a();

    /* JADX INFO: compiled from: ComposeNavigator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/navigation/compose/e$a;", "", "<init>", "()V", "", "NAME", "Ljava/lang/String;", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public e() {
        super("composable");
        this.f58742d = t8.l(Boolean.FALSE, null, 2, null);
    }

    @Override // androidx.navigation.t3
    public void h(@qd.l List<androidx.navigation.p0> list, @qd.m y2 y2Var, @qd.m t3.a aVar) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            e().m((androidx.navigation.p0) it.next());
        }
        this.f58742d.setValue(Boolean.FALSE);
    }

    @Override // androidx.navigation.t3
    public void o(@qd.l androidx.navigation.p0 p0Var, boolean z10) {
        e().j(p0Var, z10);
        this.f58742d.setValue(Boolean.TRUE);
    }

    @Override // androidx.navigation.t3
    @qd.l
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public b c() {
        return new b(this, (Function4<? super androidx.compose.animation.k, androidx.navigation.p0, ? super androidx.compose.runtime.h0, ? super Integer, Unit>) androidx.navigation.compose.b.f58707a.a());
    }

    @qd.l
    public final kotlinx.coroutines.flow.x0<List<androidx.navigation.p0>> r() {
        return e().c();
    }

    @qd.l
    public final kotlinx.coroutines.flow.x0<Set<androidx.navigation.p0>> s() {
        return e().d();
    }

    @qd.l
    public final e5<Boolean> t() {
        return this.f58742d;
    }

    public final void u(@qd.l androidx.navigation.p0 p0Var) {
        e().f(p0Var);
    }

    public final void v(@qd.l androidx.navigation.p0 p0Var) {
        e().k(p0Var);
    }

    /* JADX INFO: compiled from: ComposeNavigator.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B8\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012'\u0010\u000b\u001a#\u0012\u0004\u0012\u00020\u0005\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0002\b\t¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\rB/\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\u0006\u0012\t\u0012\u00070\b¢\u0006\u0002\b\u00070\u000e¢\u0006\u0002\b\t¢\u0006\u0004\b\f\u0010\u000fR;\u0010\u000b\u001a#\u0012\u0004\u0012\u00020\u0005\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0002\b\t¢\u0006\u0002\b\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013RB\u0010\u001c\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u000e¢\u0006\u0002\b\u0007¢\u0006\u0002\b\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bRB\u0010!\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u000e¢\u0006\u0002\b\u0007¢\u0006\u0002\b\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019\"\u0004\b \u0010\u001bRB\u0010%\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u000e¢\u0006\u0002\b\u0007¢\u0006\u0002\b\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0017\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001bRB\u0010)\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u000e¢\u0006\u0002\b\u0007¢\u0006\u0002\b\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0017\u001a\u0004\b'\u0010\u0019\"\u0004\b(\u0010\u001bRB\u0010.\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0014\u0012\u0006\u0012\u0004\u0018\u00010*\u0018\u00010\u000e¢\u0006\u0002\b\u0007¢\u0006\u0002\b\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0017\u001a\u0004\b,\u0010\u0019\"\u0004\b-\u0010\u001b¨\u0006/"}, d2 = {"Landroidx/navigation/compose/e$b;", "Landroidx/navigation/a2;", "Landroidx/navigation/compose/e;", "navigator", "Lkotlin/Function2;", "Landroidx/compose/animation/k;", "Landroidx/navigation/p0;", "Lkotlin/jvm/JvmSuppressWildcards;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "<init>", "(Landroidx/navigation/compose/e;Lkotlin/jvm/functions/Function4;)V", "Lkotlin/Function1;", "(Landroidx/navigation/compose/e;Lkotlin/jvm/functions/Function3;)V", "h", "Lkotlin/jvm/functions/Function4;", "v0", "()Lkotlin/jvm/functions/Function4;", "Landroidx/compose/animation/m;", "Landroidx/compose/animation/n0;", "i", "Lkotlin/jvm/functions/Function1;", "w0", "()Lkotlin/jvm/functions/Function1;", "B0", "(Lkotlin/jvm/functions/Function1;)V", "enterTransition", "Landroidx/compose/animation/p0;", "j", "x0", "C0", "exitTransition", "k", "y0", "D0", "popEnterTransition", "l", "z0", "E0", "popExitTransition", "Landroidx/compose/animation/l2;", "m", "A0", "F0", "sizeTransform", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    @a2.a(androidx.compose.runtime.q.class)
    public static final class b extends a2 {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int f58743n = 8;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private final Function4<androidx.compose.animation.k, androidx.navigation.p0, androidx.compose.runtime.h0, Integer, Unit> f58744h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.m
        private Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> f58745i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.m
        private Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> f58746j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.m
        private Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> f58747k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @qd.m
        private Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> f58748l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @qd.m
        private Function1<androidx.compose.animation.m<androidx.navigation.p0>, l2> f58749m;

        /* JADX INFO: compiled from: ComposeNavigator.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function4<androidx.compose.animation.k, androidx.navigation.p0, androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function3<androidx.navigation.p0, androidx.compose.runtime.h0, Integer, Unit> f58750a;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super androidx.navigation.p0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
                this.f58750a = function3;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit H(androidx.compose.animation.k kVar, androidx.navigation.p0 p0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
                d(kVar, p0Var, h0Var, num.intValue());
                return Unit.f107790a;
            }

            @androidx.compose.runtime.q
            public final void d(androidx.compose.animation.k kVar, androidx.navigation.p0 p0Var, androidx.compose.runtime.h0 h0Var, int i10) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1587956030, i10, -1, "androidx.navigation.compose.ComposeNavigator.Destination.<init>.<anonymous> (ComposeNavigator.kt:109)");
                }
                this.f58750a.r(p0Var, h0Var, Integer.valueOf((i10 >> 3) & 14));
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(@qd.l e eVar, @qd.l Function4<? super androidx.compose.animation.k, androidx.navigation.p0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
            super(eVar);
            this.f58744h = function4;
        }

        @qd.m
        public final Function1<androidx.compose.animation.m<androidx.navigation.p0>, l2> A0() {
            return this.f58749m;
        }

        public final void B0(@qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1) {
            this.f58745i = function1;
        }

        public final void C0(@qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function1) {
            this.f58746j = function1;
        }

        public final void D0(@qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1) {
            this.f58747k = function1;
        }

        public final void E0(@qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function1) {
            this.f58748l = function1;
        }

        public final void F0(@qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, l2> function1) {
            this.f58749m = function1;
        }

        @qd.l
        public final Function4<androidx.compose.animation.k, androidx.navigation.p0, androidx.compose.runtime.h0, Integer, Unit> v0() {
            return this.f58744h;
        }

        @qd.m
        public final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> w0() {
            return this.f58745i;
        }

        @qd.m
        public final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> x0() {
            return this.f58746j;
        }

        @qd.m
        public final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> y0() {
            return this.f58747k;
        }

        @qd.m
        public final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> z0() {
            return this.f58748l;
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in favor of Destination that supports AnimatedContent")
        public b(e eVar, Function3 function3) {
            this(eVar, (Function4<? super androidx.compose.animation.k, androidx.navigation.p0, ? super androidx.compose.runtime.h0, ? super Integer, Unit>) new androidx.compose.runtime.internal.z(1587956030, true, new a(function3)));
        }
    }
}