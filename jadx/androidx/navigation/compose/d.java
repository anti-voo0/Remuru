package androidx.navigation.compose;

import androidx.compose.animation.l2;
import androidx.navigation.a2;
import androidx.navigation.g2;
import androidx.navigation.q2;
import androidx.navigation.t3;
import androidx.navigation.u3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ComposeNavGraphNavigator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/navigation/compose/d;", "Landroidx/navigation/q2;", "Landroidx/navigation/u3;", "navigatorProvider", "<init>", "(Landroidx/navigation/u3;)V", "Landroidx/navigation/g2;", "r", "()Landroidx/navigation/g2;", "a", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@t3.b("navigation")
public final class d extends q2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f58721g = 8;

    /* JADX INFO: compiled from: ComposeNavGraphNavigator.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005RB\u0010\u0012\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011RB\u0010\u0017\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0006¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0011RB\u0010\u001b\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011RB\u0010\u001f\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0006¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001e\u0010\u0011RB\u0010$\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\u0006¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010\r\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011¨\u0006%"}, d2 = {"Landroidx/navigation/compose/d$a;", "Landroidx/navigation/g2;", "Landroidx/navigation/t3;", "navGraphNavigator", "<init>", "(Landroidx/navigation/t3;)V", "Lkotlin/Function1;", "Landroidx/compose/animation/m;", "Landroidx/navigation/p0;", "Landroidx/compose/animation/n0;", "Lkotlin/jvm/JvmSuppressWildcards;", "Lkotlin/ExtensionFunctionType;", "j", "Lkotlin/jvm/functions/Function1;", "i1", "()Lkotlin/jvm/functions/Function1;", "n1", "(Lkotlin/jvm/functions/Function1;)V", "enterTransition", "Landroidx/compose/animation/p0;", "k", "j1", "o1", "exitTransition", "l", "k1", "p1", "popEnterTransition", "m", "l1", "q1", "popExitTransition", "Landroidx/compose/animation/l2;", "n", "m1", "r1", "sizeTransform", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class a extends g2 {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f58722o = 8;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.m
        private Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> f58723j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.m
        private Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> f58724k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @qd.m
        private Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> f58725l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @qd.m
        private Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> f58726m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @qd.m
        private Function1<androidx.compose.animation.m<androidx.navigation.p0>, l2> f58727n;

        public a(@qd.l t3<? extends g2> t3Var) {
            super(t3Var);
        }

        @qd.m
        public final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> i1() {
            return this.f58723j;
        }

        @qd.m
        public final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> j1() {
            return this.f58724k;
        }

        @qd.m
        public final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> k1() {
            return this.f58725l;
        }

        @qd.m
        public final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> l1() {
            return this.f58726m;
        }

        @qd.m
        public final Function1<androidx.compose.animation.m<androidx.navigation.p0>, l2> m1() {
            return this.f58727n;
        }

        public final void n1(@qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1) {
            this.f58723j = function1;
        }

        public final void o1(@qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function1) {
            this.f58724k = function1;
        }

        public final void p1(@qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1) {
            this.f58725l = function1;
        }

        public final void q1(@qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function1) {
            this.f58726m = function1;
        }

        public final void r1(@qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, l2> function1) {
            this.f58727n = function1;
        }
    }

    public d(@qd.l u3 u3Var) {
        super(u3Var);
    }

    @Override // androidx.navigation.q2, androidx.navigation.t3
    public a2 c() {
        return new a(this);
    }

    @Override // androidx.navigation.q2
    @qd.l
    /* JADX INFO: renamed from: r */
    public g2 c() {
        return new a(this);
    }
}