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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\u0013\u0010 R\"\u0010(\u001a\u00020#8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010$\u001a\u0004\b\u000f\u0010%\"\u0004\b&\u0010'¨\u0006)"}, d2 = {"Landroidx/compose/material3/le;", "Landroidx/compose/material3/da0;", "Landroidx/compose/material3/ga0;", "state", "Landroidx/compose/animation/core/n;", "", "snapAnimationSpec", "Landroidx/compose/animation/core/g0;", "flingAnimationSpec", "Lkotlin/Function0;", "", "canScroll", "reverseLayout", "<init>", "(Landroidx/compose/material3/ga0;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function0;Z)V", "a", "Landroidx/compose/material3/ga0;", "getState", "()Landroidx/compose/material3/ga0;", "b", "Landroidx/compose/animation/core/n;", "c", "()Landroidx/compose/animation/core/n;", "Landroidx/compose/animation/core/g0;", "d", "()Landroidx/compose/animation/core/g0;", "Lkotlin/jvm/functions/Function0;", "g", "()Lkotlin/jvm/functions/Function0;", "e", "Z", "h", "()Z", "f", "isPinned", "Landroidx/compose/ui/input/nestedscroll/a;", "Landroidx/compose/ui/input/nestedscroll/a;", "()Landroidx/compose/ui/input/nestedscroll/a;", "i", "(Landroidx/compose/ui/input/nestedscroll/a;)V", "nestedScrollConnection", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class le implements da0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ga0 f24688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final androidx.compose.animation.core.n<Float> f24689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final androidx.compose.animation.core.g0<Float> f24690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function0<Boolean> f24691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f24692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f24693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.input.nestedscroll.a f24694g;

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ \u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"androidx/compose/material3/le$a", "Landroidx/compose/ui/input/nestedscroll/a;", "Lo0/g;", "available", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "ja", "(JI)J", "consumed", "L2", "(JJI)J", "Landroidx/compose/ui/unit/d0;", "M0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/EnterAlwaysScrollBehavior$nestedScrollConnection$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,3517:1\n69#2:3518\n69#2:3521\n69#2:3524\n70#3:3519\n70#3:3522\n70#3:3525\n22#4:3520\n22#4:3523\n22#4:3526\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/EnterAlwaysScrollBehavior$nestedScrollConnection$1\n*L\n3318#1:3518\n3340#1:3521\n3341#1:3524\n3318#1:3519\n3340#1:3522\n3341#1:3525\n3318#1:3520\n3340#1:3523\n3341#1:3526\n*E\n"})
    public static final class a implements androidx.compose.ui.input.nestedscroll.a {

        /* JADX INFO: renamed from: androidx.compose.material3.le$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AppBar.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material3.EnterAlwaysScrollBehavior$nestedScrollConnection$1", f = "AppBar.kt", i = {0}, l = {3354, 3356}, m = "onPostFling-RZ2iAVY", n = {"available"}, s = {"J$0"})
        static final class C0191a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f24696a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f24697b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f24699d;

            C0191a(Continuation<? super C0191a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f24697b = obj;
                this.f24699d |= Integer.MIN_VALUE;
                return a.this.M0(0L, 0L, this);
            }
        }

        a() {
        }

        @Override // androidx.compose.ui.input.nestedscroll.a
        public long L2(long j10, long j11, int i10) {
            if (!le.this.g().invoke().booleanValue()) {
                o0.g.f114490b.getClass();
                return o0.g.f114491c;
            }
            ga0 state = le.this.getState();
            int i11 = (int) (j10 & 4294967295L);
            state.k(Float.intBitsToFloat(i11) + state.g());
            if (!le.this.h()) {
                ga0 state2 = le.this.getState();
                state2.l(Float.intBitsToFloat(i11) + state2.h());
            }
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
            C0191a c0191a;
            a aVar;
            long j12;
            long jV;
            if (continuation instanceof C0191a) {
                c0191a = (C0191a) continuation;
                int i10 = c0191a.f24699d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0191a.f24699d = i10 - Integer.MIN_VALUE;
                } else {
                    c0191a = new C0191a(continuation);
                }
            }
            C0191a c0191a2 = c0191a;
            Object objA6 = c0191a2.f24697b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c0191a2.f24699d;
            if (i11 == 0) {
                ResultKt.n(objA6);
                if (androidx.compose.ui.unit.d0.n(j11) > 0.0f && (le.this.getState().h() == 0.0f || le.this.getState().h() == le.this.getState().i())) {
                    le.this.getState().k(0.0f);
                }
                c0191a2.f24696a = j11;
                c0191a2.f24699d = 1;
                aVar = this;
                objA6 = androidx.compose.ui.input.nestedscroll.a.A6(aVar, j10, j11, c0191a2);
                if (objA6 != coroutineSingletons) {
                    j12 = j11;
                }
                return coroutineSingletons;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jV = c0191a2.f24696a;
                ResultKt.n(objA6);
                return androidx.compose.ui.unit.d0.b(androidx.compose.ui.unit.d0.q(jV, ((androidx.compose.ui.unit.d0) objA6).v()));
            }
            j12 = c0191a2.f24696a;
            ResultKt.n(objA6);
            aVar = this;
            jV = ((androidx.compose.ui.unit.d0) objA6).v();
            ga0 state = le.this.getState();
            float fN = androidx.compose.ui.unit.d0.n(j12);
            androidx.compose.animation.core.g0<Float> g0VarD = le.this.d();
            androidx.compose.animation.core.n<Float> nVarC = le.this.c();
            c0191a2.f24696a = jV;
            c0191a2.f24699d = 2;
            objA6 = p1.h1(state, fN, g0VarD, nVarC, c0191a2);
        }

        @Override // androidx.compose.ui.input.nestedscroll.a
        public long ja(long j10, int i10) {
            if (!le.this.g().invoke().booleanValue()) {
                o0.g.f114490b.getClass();
                return o0.g.f114491c;
            }
            float fH = le.this.getState().h();
            ga0 state = le.this.getState();
            state.l(Float.intBitsToFloat((int) (4294967295L & j10)) + state.h());
            if (!le.this.h() && fH != le.this.getState().h()) {
                return o0.g.i(j10, 0.0f, 0.0f, 2, null);
            }
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }
    }

    public le(@qd.l ga0 ga0Var, @qd.m androidx.compose.animation.core.n<Float> nVar, @qd.m androidx.compose.animation.core.g0<Float> g0Var, @qd.l Function0<Boolean> function0, boolean z10) {
        this.f24688a = ga0Var;
        this.f24689b = nVar;
        this.f24690c = g0Var;
        this.f24691d = function0;
        this.f24692e = z10;
        this.f24694g = new a();
    }

    public static /* synthetic */ boolean e() {
        return true;
    }

    private static final boolean f() {
        return true;
    }

    @Override // androidx.compose.material3.da0
    @qd.l
    public androidx.compose.ui.input.nestedscroll.a a() {
        return this.f24694g;
    }

    @Override // androidx.compose.material3.da0
    public boolean b() {
        return this.f24693f;
    }

    @Override // androidx.compose.material3.da0
    @qd.m
    public androidx.compose.animation.core.n<Float> c() {
        return this.f24689b;
    }

    @Override // androidx.compose.material3.da0
    @qd.m
    public androidx.compose.animation.core.g0<Float> d() {
        return this.f24690c;
    }

    @qd.l
    public final Function0<Boolean> g() {
        return this.f24691d;
    }

    @Override // androidx.compose.material3.da0
    @qd.l
    public ga0 getState() {
        return this.f24688a;
    }

    public final boolean h() {
        return this.f24692e;
    }

    public void i(@qd.l androidx.compose.ui.input.nestedscroll.a aVar) {
        this.f24694g = aVar;
    }

    public /* synthetic */ le(ga0 ga0Var, androidx.compose.animation.core.n nVar, androidx.compose.animation.core.g0 g0Var, Function0 function0, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(ga0Var, nVar, g0Var, (i10 & 8) != 0 ? new androidx.activity.compose.q0() : function0, (i10 & 16) != 0 ? false : z10);
    }
}