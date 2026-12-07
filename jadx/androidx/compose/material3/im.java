package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MotionScheme.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\ba\u0018\u0000 \u00062\u00020\u0001:\u0003\u0006\n\u0007J\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0005J\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0002H&¢\u0006\u0004\b\u0007\u0010\u0005J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0002H&¢\u0006\u0004\b\b\u0010\u0005J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0002H&¢\u0006\u0004\b\t\u0010\u0005J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0002H&¢\u0006\u0004\b\n\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/material3/im;", "", "T", "Landroidx/compose/animation/core/z0;", "e", "()Landroidx/compose/animation/core/z0;", "a", "b", "f", "d", "c", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface im {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f22957a = a.f22958a;

    /* JADX INFO: compiled from: MotionScheme.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/compose/material3/im$a;", "", "<init>", "()V", "Landroidx/compose/material3/im;", "b", "()Landroidx/compose/material3/im;", "a", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f22958a = new a();

        private a() {
        }

        @qd.l
        public final im a() {
            return b.f22959b;
        }

        @qd.l
        public final im b() {
            return c.f22966b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MotionScheme.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0007J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0007J\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\f\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000f¨\u0006\u0018"}, d2 = {"Landroidx/compose/material3/im$b;", "Landroidx/compose/material3/im;", "<init>", "()V", "T", "Landroidx/compose/animation/core/z0;", "e", "()Landroidx/compose/animation/core/z0;", "a", "b", "f", "d", "c", "Landroidx/compose/animation/core/s2;", "", "Landroidx/compose/animation/core/s2;", "defaultSpatialSpec", "fastSpatialSpec", "slowSpatialSpec", "defaultEffectsSpec", "g", "fastEffectsSpec", "h", "slowEffectsSpec", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class b implements im {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final b f22959b = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private static final androidx.compose.animation.core.s2<Object> f22960c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private static final androidx.compose.animation.core.s2<Object> f22961d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private static final androidx.compose.animation.core.s2<Object> f22962e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private static final androidx.compose.animation.core.s2<Object> f22963f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private static final androidx.compose.animation.core.s2<Object> f22964g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private static final androidx.compose.animation.core.s2<Object> f22965h;

        static {
            c0.f0 f0Var = c0.f0.f67071a;
            f22960c = androidx.compose.animation.core.o.r(f0Var.c(), f0Var.d(), null, 4, null);
            f22961d = androidx.compose.animation.core.o.r(f0Var.g(), f0Var.h(), null, 4, null);
            f22962e = androidx.compose.animation.core.o.r(f0Var.k(), f0Var.l(), null, 4, null);
            f22963f = androidx.compose.animation.core.o.r(f0Var.a(), f0Var.b(), null, 4, null);
            f22964g = androidx.compose.animation.core.o.r(f0Var.e(), f0Var.f(), null, 4, null);
            f22965h = androidx.compose.animation.core.o.r(f0Var.i(), f0Var.j(), null, 4, null);
        }

        private b() {
        }

        @Override // androidx.compose.material3.im
        @qd.l
        public <T> androidx.compose.animation.core.z0<T> a() {
            androidx.compose.animation.core.s2<Object> s2Var = f22961d;
            Intrinsics.n(s2Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.ExpressiveMotionSchemeImpl.fastSpatialSpec>");
            return s2Var;
        }

        @Override // androidx.compose.material3.im
        @qd.l
        public <T> androidx.compose.animation.core.z0<T> b() {
            androidx.compose.animation.core.s2<Object> s2Var = f22962e;
            Intrinsics.n(s2Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.ExpressiveMotionSchemeImpl.slowSpatialSpec>");
            return s2Var;
        }

        @Override // androidx.compose.material3.im
        @qd.l
        public <T> androidx.compose.animation.core.z0<T> c() {
            androidx.compose.animation.core.s2<Object> s2Var = f22965h;
            Intrinsics.n(s2Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.ExpressiveMotionSchemeImpl.slowEffectsSpec>");
            return s2Var;
        }

        @Override // androidx.compose.material3.im
        @qd.l
        public <T> androidx.compose.animation.core.z0<T> d() {
            androidx.compose.animation.core.s2<Object> s2Var = f22964g;
            Intrinsics.n(s2Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.ExpressiveMotionSchemeImpl.fastEffectsSpec>");
            return s2Var;
        }

        @Override // androidx.compose.material3.im
        @qd.l
        public <T> androidx.compose.animation.core.z0<T> e() {
            androidx.compose.animation.core.s2<Object> s2Var = f22960c;
            Intrinsics.n(s2Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.ExpressiveMotionSchemeImpl.defaultSpatialSpec>");
            return s2Var;
        }

        @Override // androidx.compose.material3.im
        @qd.l
        public <T> androidx.compose.animation.core.z0<T> f() {
            androidx.compose.animation.core.s2<Object> s2Var = f22963f;
            Intrinsics.n(s2Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.ExpressiveMotionSchemeImpl.defaultEffectsSpec>");
            return s2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MotionScheme.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0007J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0007J\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\f\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000f¨\u0006\u0018"}, d2 = {"Landroidx/compose/material3/im$c;", "Landroidx/compose/material3/im;", "<init>", "()V", "T", "Landroidx/compose/animation/core/z0;", "e", "()Landroidx/compose/animation/core/z0;", "a", "b", "f", "d", "c", "Landroidx/compose/animation/core/s2;", "", "Landroidx/compose/animation/core/s2;", "defaultSpatialSpec", "fastSpatialSpec", "slowSpatialSpec", "defaultEffectsSpec", "g", "fastEffectsSpec", "h", "slowEffectsSpec", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class c implements im {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final c f22966b = new c();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private static final androidx.compose.animation.core.s2<Object> f22967c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private static final androidx.compose.animation.core.s2<Object> f22968d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private static final androidx.compose.animation.core.s2<Object> f22969e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private static final androidx.compose.animation.core.s2<Object> f22970f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private static final androidx.compose.animation.core.s2<Object> f22971g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private static final androidx.compose.animation.core.s2<Object> f22972h;

        static {
            c0.v2 v2Var = c0.v2.f68124a;
            f22967c = androidx.compose.animation.core.o.r(v2Var.c(), v2Var.d(), null, 4, null);
            f22968d = androidx.compose.animation.core.o.r(v2Var.g(), v2Var.h(), null, 4, null);
            f22969e = androidx.compose.animation.core.o.r(v2Var.k(), v2Var.l(), null, 4, null);
            f22970f = androidx.compose.animation.core.o.r(v2Var.a(), v2Var.b(), null, 4, null);
            f22971g = androidx.compose.animation.core.o.r(v2Var.e(), v2Var.f(), null, 4, null);
            f22972h = androidx.compose.animation.core.o.r(v2Var.i(), v2Var.j(), null, 4, null);
        }

        private c() {
        }

        @Override // androidx.compose.material3.im
        @qd.l
        public <T> androidx.compose.animation.core.z0<T> a() {
            androidx.compose.animation.core.s2<Object> s2Var = f22968d;
            Intrinsics.n(s2Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.fastSpatialSpec>");
            return s2Var;
        }

        @Override // androidx.compose.material3.im
        @qd.l
        public <T> androidx.compose.animation.core.z0<T> b() {
            androidx.compose.animation.core.s2<Object> s2Var = f22969e;
            Intrinsics.n(s2Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.slowSpatialSpec>");
            return s2Var;
        }

        @Override // androidx.compose.material3.im
        @qd.l
        public <T> androidx.compose.animation.core.z0<T> c() {
            androidx.compose.animation.core.s2<Object> s2Var = f22972h;
            Intrinsics.n(s2Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.slowEffectsSpec>");
            return s2Var;
        }

        @Override // androidx.compose.material3.im
        @qd.l
        public <T> androidx.compose.animation.core.z0<T> d() {
            androidx.compose.animation.core.s2<Object> s2Var = f22971g;
            Intrinsics.n(s2Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.fastEffectsSpec>");
            return s2Var;
        }

        @Override // androidx.compose.material3.im
        @qd.l
        public <T> androidx.compose.animation.core.z0<T> e() {
            androidx.compose.animation.core.s2<Object> s2Var = f22967c;
            Intrinsics.n(s2Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.defaultSpatialSpec>");
            return s2Var;
        }

        @Override // androidx.compose.material3.im
        @qd.l
        public <T> androidx.compose.animation.core.z0<T> f() {
            androidx.compose.animation.core.s2<Object> s2Var = f22970f;
            Intrinsics.n(s2Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.defaultEffectsSpec>");
            return s2Var;
        }
    }

    @qd.l
    <T> androidx.compose.animation.core.z0<T> a();

    @qd.l
    <T> androidx.compose.animation.core.z0<T> b();

    @qd.l
    <T> androidx.compose.animation.core.z0<T> c();

    @qd.l
    <T> androidx.compose.animation.core.z0<T> d();

    @qd.l
    <T> androidx.compose.animation.core.z0<T> e();

    @qd.l
    <T> androidx.compose.animation.core.z0<T> f();
}