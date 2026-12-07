package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0012\u0010\u001eR\"\u0010&\u001a\u00020 8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b\u000e\u0010#\"\u0004\b$\u0010%¨\u0006'"}, d2 = {"Landroidx/compose/material3/ye;", "Landroidx/compose/material3/r2;", "Landroidx/compose/material3/u2;", "state", "Landroidx/compose/animation/core/n;", "", "snapAnimationSpec", "Landroidx/compose/animation/core/g0;", "flingAnimationSpec", "Lkotlin/Function0;", "", "canScroll", "<init>", "(Landroidx/compose/material3/u2;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function0;)V", "a", "Landroidx/compose/material3/u2;", "getState", "()Landroidx/compose/material3/u2;", "b", "Landroidx/compose/animation/core/n;", "c", "()Landroidx/compose/animation/core/n;", "Landroidx/compose/animation/core/g0;", "d", "()Landroidx/compose/animation/core/g0;", "Lkotlin/jvm/functions/Function0;", "g", "()Lkotlin/jvm/functions/Function0;", "e", "Z", "()Z", "isPinned", "Landroidx/compose/ui/input/nestedscroll/a;", "f", "Landroidx/compose/ui/input/nestedscroll/a;", "()Landroidx/compose/ui/input/nestedscroll/a;", "h", "(Landroidx/compose/ui/input/nestedscroll/a;)V", "nestedScrollConnection", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class ye implements r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final u2 f29169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final androidx.compose.animation.core.n<Float> f29170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final androidx.compose.animation.core.g0<Float> f29171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function0<Boolean> f29172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f29173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.input.nestedscroll.a f29174f;

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ \u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\tH\u0096@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"androidx/compose/material3/ye$a", "Landroidx/compose/ui/input/nestedscroll/a;", "Lo0/g;", "consumed", "available", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "L2", "(JJI)J", "Landroidx/compose/ui/unit/d0;", "M0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/ExitAlwaysScrollBehavior$nestedScrollConnection$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,3517:1\n69#2:3518\n69#2:3521\n70#3:3519\n70#3:3522\n22#4:3520\n22#4:3523\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/ExitAlwaysScrollBehavior$nestedScrollConnection$1\n*L\n2380#1:3518\n2381#1:3521\n2380#1:3519\n2381#1:3522\n2380#1:3520\n2381#1:3523\n*E\n"})
    public static final class a implements androidx.compose.ui.input.nestedscroll.a {

        /* JADX INFO: renamed from: androidx.compose.material3.ye$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AppBar.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material3.ExitAlwaysScrollBehavior$nestedScrollConnection$1", f = "AppBar.kt", i = {0}, l = {2394, 2396}, m = "onPostFling-RZ2iAVY", n = {"available"}, s = {"J$0"})
        static final class C0209a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f29176a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f29177b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f29179d;

            C0209a(Continuation<? super C0209a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f29177b = obj;
                this.f29179d |= Integer.MIN_VALUE;
                return a.this.M0(0L, 0L, this);
            }
        }

        a() {
        }

        @Override // androidx.compose.ui.input.nestedscroll.a
        public long L2(long j10, long j11, int i10) {
            if (!ye.this.g().invoke().booleanValue()) {
                o0.g.f114490b.getClass();
                return o0.g.f114491c;
            }
            u2 state = ye.this.getState();
            int i11 = (int) (j10 & 4294967295L);
            state.f(Float.intBitsToFloat(i11) + state.e());
            ye.this.getState().c(Float.intBitsToFloat(i11) + ye.this.getState().d());
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x00ae, code lost:
        
            if (r13 == r0) goto L31;
         */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
        @Override // androidx.compose.ui.input.nestedscroll.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object M0(long j10, long j11, Continuation<? super androidx.compose.ui.unit.d0> continuation) {
            C0209a c0209a;
            a aVar;
            long j12;
            long jV;
            if (continuation instanceof C0209a) {
                c0209a = (C0209a) continuation;
                int i10 = c0209a.f29179d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0209a.f29179d = i10 - Integer.MIN_VALUE;
                } else {
                    c0209a = new C0209a(continuation);
                }
            }
            C0209a c0209a2 = c0209a;
            Object objA6 = c0209a2.f29177b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c0209a2.f29179d;
            if (i11 == 0) {
                ResultKt.n(objA6);
                if (androidx.compose.ui.unit.d0.n(j11) > 0.0f && (ye.this.getState().d() == 0.0f || ye.this.getState().d() == ye.this.getState().b())) {
                    ye.this.getState().f(0.0f);
                }
                c0209a2.f29176a = j11;
                c0209a2.f29179d = 1;
                aVar = this;
                objA6 = androidx.compose.ui.input.nestedscroll.a.A6(aVar, j10, j11, c0209a2);
                if (objA6 != coroutineSingletons) {
                    j12 = j11;
                }
                return coroutineSingletons;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jV = c0209a2.f29176a;
                ResultKt.n(objA6);
                return androidx.compose.ui.unit.d0.b(androidx.compose.ui.unit.d0.q(jV, ((androidx.compose.ui.unit.d0) objA6).v()));
            }
            j12 = c0209a2.f29176a;
            ResultKt.n(objA6);
            aVar = this;
            jV = ((androidx.compose.ui.unit.d0) objA6).v();
            u2 state = ye.this.getState();
            float fN = androidx.compose.ui.unit.d0.n(j12);
            androidx.compose.animation.core.g0<Float> g0VarD = ye.this.d();
            androidx.compose.animation.core.n<Float> nVarC = ye.this.c();
            c0209a2.f29176a = jV;
            c0209a2.f29179d = 2;
            objA6 = p1.T0(state, fN, g0VarD, nVarC, c0209a2);
        }
    }

    public ye(@qd.l u2 u2Var, @qd.m androidx.compose.animation.core.n<Float> nVar, @qd.m androidx.compose.animation.core.g0<Float> g0Var, @qd.l Function0<Boolean> function0) {
        this.f29169a = u2Var;
        this.f29170b = nVar;
        this.f29171c = g0Var;
        this.f29172d = function0;
        this.f29174f = new a();
    }

    public static /* synthetic */ boolean e() {
        return true;
    }

    private static final boolean f() {
        return true;
    }

    @Override // androidx.compose.material3.r2
    @qd.l
    public androidx.compose.ui.input.nestedscroll.a a() {
        return this.f29174f;
    }

    @Override // androidx.compose.material3.r2
    public boolean b() {
        return this.f29173e;
    }

    @Override // androidx.compose.material3.r2
    @qd.m
    public androidx.compose.animation.core.n<Float> c() {
        return this.f29170b;
    }

    @Override // androidx.compose.material3.r2
    @qd.m
    public androidx.compose.animation.core.g0<Float> d() {
        return this.f29171c;
    }

    @qd.l
    public final Function0<Boolean> g() {
        return this.f29172d;
    }

    @Override // androidx.compose.material3.r2
    @qd.l
    public u2 getState() {
        return this.f29169a;
    }

    public void h(@qd.l androidx.compose.ui.input.nestedscroll.a aVar) {
        this.f29174f = aVar;
    }

    public /* synthetic */ ye(u2 u2Var, androidx.compose.animation.core.n nVar, androidx.compose.animation.core.g0 g0Var, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(u2Var, nVar, g0Var, (i10 & 8) != 0 ? new androidx.activity.compose.q0() : function0);
    }
}