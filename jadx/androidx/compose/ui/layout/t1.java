package androidx.compose.ui.layout;

import androidx.compose.ui.g0;
import androidx.compose.ui.node.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: OnFirstVisibleModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0014J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0014J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0014J\u000f\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u0014J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u0014J\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u0014J\u000f\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R.\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010/\u001a\u0004\u0018\u00010\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010=\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010E\u001a\u0004\u0018\u00010>8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010M\u001a\u00020F8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010T\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR.\u0010X\u001a\u0004\u0018\u00010\u000e2\b\u0010/\u001a\u0004\u0018\u00010\u000e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010O\u001a\u0004\bV\u0010Q\"\u0004\bW\u0010SR#\u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0Y8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Landroidx/compose/ui/layout/t1;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/s1;", "", "minDurationMs", "", "minFractionVisible", "Landroidx/compose/ui/layout/g0;", "viewportBounds", "Lkotlin/Function0;", "", "callback", "<init>", "(JFLandroidx/compose/ui/layout/g0;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/spatial/l;", "bounds", "viewport", "hc", "(FLandroidx/compose/ui/spatial/l;Landroidx/compose/ui/spatial/l;)V", "Cc", "()V", "gc", "Dc", "ic", "Ec", "Pb", "Rb", "Qb", "X7", "p", "J", "pc", "()J", "zc", "(J)V", "q", "F", "qc", "()F", "Ac", "(F)V", "r", "Lkotlin/jvm/functions/Function0;", "jc", "()Lkotlin/jvm/functions/Function0;", "tc", "(Lkotlin/jvm/functions/Function0;)V", "value", "s", "Landroidx/compose/ui/layout/g0;", "sc", "()Landroidx/compose/ui/layout/g0;", "Bc", "(Landroidx/compose/ui/layout/g0;)V", "Landroidx/compose/ui/node/j$a;", "t", "Landroidx/compose/ui/node/j$a;", "kc", "()Landroidx/compose/ui/node/j$a;", "uc", "(Landroidx/compose/ui/node/j$a;)V", "handle", "Lkotlinx/coroutines/m2;", "u", "Lkotlinx/coroutines/m2;", "lc", "()Lkotlinx/coroutines/m2;", "vc", "(Lkotlinx/coroutines/m2;)V", "job", "", "v", "Z", "nc", "()Z", "xc", "(Z)V", "lastResult", "w", "Landroidx/compose/ui/spatial/l;", "mc", "()Landroidx/compose/ui/spatial/l;", "wc", "(Landroidx/compose/ui/spatial/l;)V", "lastBounds", "x", "oc", "yc", "lastViewport", "Lkotlin/Function1;", "y", "Lkotlin/jvm/functions/Function1;", "rc", "()Lkotlin/jvm/functions/Function1;", "rectChanged", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class t1 extends g0.d implements androidx.compose.ui.node.s1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f34293p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f34294q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private Function0<Unit> f34295r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private g0 f34296s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.m
    private j.a f34297t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.m2 f34298u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f34299v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.spatial.l f34300w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.spatial.l f34301x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.spatial.l, Unit> f34302y = new a();

    /* JADX INFO: compiled from: OnFirstVisibleModifier.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/spatial/l;", "bounds", "", "d", "(Landroidx/compose/ui/spatial/l;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<androidx.compose.ui.spatial.l, Unit> {
        a() {
            super(1);
        }

        public final void d(androidx.compose.ui.spatial.l lVar) {
            t1 t1Var = t1.this;
            t1Var.hc(t1Var.qc(), lVar, t1.this.oc());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.spatial.l lVar) {
            d(lVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: OnFirstVisibleModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.ui.layout.OnFirstVisibleNode$startTimer$1", f = "OnFirstVisibleModifier.kt", i = {}, l = {org.objectweb.asm.w.D3}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f34304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f34305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ t1 f34306c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j10, t1 t1Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f34305b = j10;
            this.f34306c = t1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f34305b, this.f34306c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f34304a;
            if (i10 == 0) {
                ResultKt.n(obj);
                long j10 = this.f34305b;
                this.f34304a = 1;
                if (kotlinx.coroutines.c1.b(j10, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            this.f34306c.Dc();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: OnFirstVisibleModifier.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function0<Unit> {
        c() {
            super(0);
        }

        public final void d() {
            t1 t1Var = t1.this;
            g0 g0VarSc = t1Var.sc();
            t1Var.yc(g0VarSc != null ? g0VarSc.a() : null);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    public t1(long j10, float f10, @qd.m g0 g0Var, @qd.l Function0<Unit> function0) {
        this.f34293p = j10;
        this.f34294q = f10;
        this.f34295r = function0;
        this.f34296s = g0Var;
    }

    public final void Ac(float f10) {
        this.f34294q = f10;
    }

    public final void Bc(@qd.m g0 g0Var) {
        this.f34296s = g0Var;
        Ec();
    }

    public final void Cc() {
        long j10 = this.f34293p;
        if (j10 == 0) {
            Dc();
            return;
        }
        kotlinx.coroutines.m2 m2Var = this.f34298u;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        this.f34298u = kotlinx.coroutines.k.f(Bb(), null, null, new b(j10, this, null), 3, null);
    }

    public final void Dc() {
        j.a aVar = this.f34297t;
        if (aVar != null) {
            aVar.a();
        }
        kotlinx.coroutines.m2 m2Var = this.f34298u;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        this.f34295r.invoke();
    }

    public final void Ec() {
        if (this.f34296s == null) {
            yc(null);
        } else {
            androidx.compose.ui.node.t1.a(this, new c());
        }
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        j.a aVar = this.f34297t;
        if (aVar != null) {
            aVar.a();
        }
        Ec();
        this.f34297t = a2.c(this, 0L, 0L, this.f34302y);
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        j.a aVar = this.f34297t;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // androidx.compose.ui.g0.d
    public void Rb() {
        kotlinx.coroutines.m2 m2Var = this.f34298u;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        this.f34298u = null;
        this.f34299v = false;
        this.f34300w = null;
        yc(null);
    }

    @Override // androidx.compose.ui.node.s1
    public void X7() {
        Ec();
    }

    public final void gc() {
        kotlinx.coroutines.m2 m2Var = this.f34298u;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
    }

    public final void hc(float f10, @qd.l androidx.compose.ui.spatial.l lVar, @qd.m androidx.compose.ui.spatial.l lVar2) {
        this.f34300w = lVar;
        if (lVar2 != null || this.f34296s == null) {
            float fB = lVar2 != null ? lVar.b(lVar2) : lVar.d();
            boolean z10 = fB > f10 || fB == 1.0f;
            if (z10 && !this.f34299v) {
                Cc();
            } else if (!z10 && this.f34299v) {
                gc();
            }
            this.f34299v = z10;
        }
    }

    public final void ic() {
        androidx.compose.ui.spatial.l lVar = this.f34300w;
        if (lVar != null) {
            hc(this.f34294q, lVar, this.f34301x);
        }
    }

    @qd.l
    public final Function0<Unit> jc() {
        return this.f34295r;
    }

    @qd.m
    public final j.a kc() {
        return this.f34297t;
    }

    @qd.m
    public final kotlinx.coroutines.m2 lc() {
        return this.f34298u;
    }

    @qd.m
    public final androidx.compose.ui.spatial.l mc() {
        return this.f34300w;
    }

    public final boolean nc() {
        return this.f34299v;
    }

    @qd.m
    public final androidx.compose.ui.spatial.l oc() {
        return this.f34301x;
    }

    public final long pc() {
        return this.f34293p;
    }

    public final float qc() {
        return this.f34294q;
    }

    @qd.l
    public final Function1<androidx.compose.ui.spatial.l, Unit> rc() {
        return this.f34302y;
    }

    @qd.m
    public final g0 sc() {
        return this.f34296s;
    }

    public final void tc(@qd.l Function0<Unit> function0) {
        this.f34295r = function0;
    }

    public final void uc(@qd.m j.a aVar) {
        this.f34297t = aVar;
    }

    public final void vc(@qd.m kotlinx.coroutines.m2 m2Var) {
        this.f34298u = m2Var;
    }

    public final void wc(@qd.m androidx.compose.ui.spatial.l lVar) {
        this.f34300w = lVar;
    }

    public final void xc(boolean z10) {
        this.f34299v = z10;
    }

    public final void yc(@qd.m androidx.compose.ui.spatial.l lVar) {
        if (Intrinsics.g(this.f34301x, lVar)) {
            return;
        }
        this.f34301x = lVar;
        ic();
    }

    public final void zc(long j10) {
        this.f34293p = j10;
    }
}