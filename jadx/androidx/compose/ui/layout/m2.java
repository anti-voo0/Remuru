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

/* JADX INFO: compiled from: OnVisibilityChangedModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b!\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B5\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u0016J\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u0016J\u000f\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u0016J\u000f\u0010\u001c\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u0016J\u000f\u0010\u001d\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u0016J\u000f\u0010\u001e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R.\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R.\u0010\t\u001a\u0004\u0018\u00010\b2\b\u00101\u001a\u0004\u0018\u00010\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010?\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010G\u001a\u0004\u0018\u00010@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010N\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010R\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010I\u001a\u0004\bP\u0010K\"\u0004\bQ\u0010MR$\u0010Y\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR$\u0010]\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010T\u001a\u0004\b[\u0010V\"\u0004\b\\\u0010XR#\u0010`\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\n8\u0006¢\u0006\f\n\u0004\b^\u0010,\u001a\u0004\b_\u0010.¨\u0006a"}, d2 = {"Landroidx/compose/ui/layout/m2;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/s1;", "Landroidx/compose/ui/node/u2;", "", "minDurationMs", "", "minFractionVisible", "Landroidx/compose/ui/layout/g0;", "viewportBounds", "Lkotlin/Function1;", "", "", "callback", "<init>", "(JFLandroidx/compose/ui/layout/g0;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/spatial/l;", "bounds", "viewport", "gc", "(FLandroidx/compose/ui/spatial/l;Landroidx/compose/ui/spatial/l;)V", "Ec", "()V", "ic", "hc", "Rb", "Fc", "Pb", "Qb", "X7", "wb", "p", "J", "qc", "()J", "Bc", "(J)V", "q", "F", "rc", "()F", "Cc", "(F)V", "r", "Lkotlin/jvm/functions/Function1;", "jc", "()Lkotlin/jvm/functions/Function1;", "uc", "(Lkotlin/jvm/functions/Function1;)V", "value", "s", "Landroidx/compose/ui/layout/g0;", "tc", "()Landroidx/compose/ui/layout/g0;", "Dc", "(Landroidx/compose/ui/layout/g0;)V", "Landroidx/compose/ui/node/j$a;", "t", "Landroidx/compose/ui/node/j$a;", "kc", "()Landroidx/compose/ui/node/j$a;", "vc", "(Landroidx/compose/ui/node/j$a;)V", "handle", "Lkotlinx/coroutines/m2;", "u", "Lkotlinx/coroutines/m2;", "lc", "()Lkotlinx/coroutines/m2;", "wc", "(Lkotlinx/coroutines/m2;)V", "job", "v", "Z", "oc", "()Z", "zc", "(Z)V", "lastResult", "w", "nc", "yc", "lastReportedResult", "x", "Landroidx/compose/ui/spatial/l;", "mc", "()Landroidx/compose/ui/spatial/l;", "xc", "(Landroidx/compose/ui/spatial/l;)V", "lastBounds", "y", "pc", "Ac", "lastViewport", "z", "sc", "rectChanged", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class m2 extends g0.d implements androidx.compose.ui.node.s1, androidx.compose.ui.node.u2 {
    public static final int A = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f34212p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f34213q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private Function1<? super Boolean, Unit> f34214r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private g0 f34215s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.m
    private j.a f34216t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.m2 f34217u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f34218v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f34219w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.spatial.l f34220x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.spatial.l f34221y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.spatial.l, Unit> f34222z = new b();

    /* JADX INFO: compiled from: OnVisibilityChangedModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.ui.layout.OnVisibilityChangedNode$checkVisibility$1", f = "OnVisibilityChangedModifier.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f34223a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return m2.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f34223a;
            if (i10 == 0) {
                ResultKt.n(obj);
                long jQc = m2.this.qc();
                this.f34223a = 1;
                if (kotlinx.coroutines.c1.b(jQc, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            m2.this.Ec();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: OnVisibilityChangedModifier.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/spatial/l;", "bounds", "", "d", "(Landroidx/compose/ui/spatial/l;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<androidx.compose.ui.spatial.l, Unit> {
        b() {
            super(1);
        }

        public final void d(androidx.compose.ui.spatial.l lVar) {
            m2 m2Var = m2.this;
            g0 g0VarTc = m2Var.tc();
            m2Var.Ac(g0VarTc != null ? g0VarTc.a() : null);
            m2 m2Var2 = m2.this;
            m2Var2.gc(m2Var2.rc(), lVar, m2.this.pc());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.spatial.l lVar) {
            d(lVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: OnVisibilityChangedModifier.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function0<Unit> {
        c() {
            super(0);
        }

        public final void d() {
            g0 g0VarTc = m2.this.tc();
            androidx.compose.ui.spatial.l lVarA = g0VarTc != null ? g0VarTc.a() : null;
            if (Intrinsics.g(m2.this.pc(), lVarA)) {
                return;
            }
            m2.this.Ac(lVarA);
            m2.this.ic();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    public m2(long j10, float f10, @qd.m g0 g0Var, @qd.l Function1<? super Boolean, Unit> function1) {
        this.f34212p = j10;
        this.f34213q = f10;
        this.f34214r = function1;
        this.f34215s = g0Var;
    }

    public final void Ac(@qd.m androidx.compose.ui.spatial.l lVar) {
        this.f34221y = lVar;
    }

    public final void Bc(long j10) {
        this.f34212p = j10;
    }

    public final void Cc(float f10) {
        this.f34213q = f10;
    }

    public final void Dc(@qd.m g0 g0Var) {
        this.f34215s = g0Var;
        Fc();
    }

    public final void Ec() {
        kotlinx.coroutines.m2 m2Var = this.f34217u;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        this.f34217u = null;
        this.f34214r.invoke(Boolean.valueOf(this.f34218v));
        this.f34219w = this.f34218v;
    }

    public final void Fc() {
        if (this.f34215s != null) {
            androidx.compose.ui.node.t1.a(this, new c());
        } else if (this.f34221y != null) {
            this.f34221y = null;
            ic();
        }
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        j.a aVar = this.f34216t;
        if (aVar != null) {
            aVar.a();
        }
        this.f34216t = a2.c(this, 0L, 0L, this.f34222z);
        Fc();
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        j.a aVar = this.f34216t;
        if (aVar != null) {
            aVar.a();
        }
        hc();
    }

    @Override // androidx.compose.ui.g0.d
    public void Rb() {
        hc();
        kotlinx.coroutines.m2 m2Var = this.f34217u;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        this.f34217u = null;
        this.f34218v = false;
        this.f34220x = null;
        this.f34221y = null;
    }

    @Override // androidx.compose.ui.node.s1
    public void X7() {
        Fc();
    }

    public final void gc(float f10, @qd.l androidx.compose.ui.spatial.l lVar, @qd.m androidx.compose.ui.spatial.l lVar2) {
        this.f34220x = lVar;
        if (lVar2 != null || this.f34215s == null) {
            float fB = lVar2 != null ? lVar.b(lVar2) : lVar.d();
            boolean z10 = fB > f10 || fB == 1.0f;
            if (z10 != this.f34218v) {
                this.f34218v = z10;
                kotlinx.coroutines.m2 m2Var = this.f34217u;
                if (m2Var != null) {
                    m2.a.b(m2Var, null, 1, null);
                }
                this.f34217u = null;
                if (z10 != this.f34219w) {
                    if (!z10 || this.f34212p <= 0) {
                        Ec();
                    } else {
                        this.f34217u = kotlinx.coroutines.k.f(Bb(), null, null, new a(null), 3, null);
                    }
                }
            }
        }
    }

    public final void hc() {
        kotlinx.coroutines.m2 m2Var = this.f34217u;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        this.f34217u = null;
        this.f34218v = false;
        if (this.f34219w) {
            Ec();
        }
    }

    public final void ic() {
        androidx.compose.ui.spatial.l lVar = this.f34220x;
        if (lVar != null) {
            gc(this.f34213q, lVar, this.f34221y);
        }
    }

    @qd.l
    public final Function1<Boolean, Unit> jc() {
        return this.f34214r;
    }

    @qd.m
    public final j.a kc() {
        return this.f34216t;
    }

    @qd.m
    public final kotlinx.coroutines.m2 lc() {
        return this.f34217u;
    }

    @qd.m
    public final androidx.compose.ui.spatial.l mc() {
        return this.f34220x;
    }

    public final boolean nc() {
        return this.f34219w;
    }

    public final boolean oc() {
        return this.f34218v;
    }

    @qd.m
    public final androidx.compose.ui.spatial.l pc() {
        return this.f34221y;
    }

    public final long qc() {
        return this.f34212p;
    }

    public final float rc() {
        return this.f34213q;
    }

    @qd.l
    public final Function1<androidx.compose.ui.spatial.l, Unit> sc() {
        return this.f34222z;
    }

    @qd.m
    public final g0 tc() {
        return this.f34215s;
    }

    public final void uc(@qd.l Function1<? super Boolean, Unit> function1) {
        this.f34214r = function1;
    }

    public final void vc(@qd.m j.a aVar) {
        this.f34216t = aVar;
    }

    @Override // androidx.compose.ui.node.u2
    public void wb() {
        hc();
    }

    public final void wc(@qd.m kotlinx.coroutines.m2 m2Var) {
        this.f34217u = m2Var;
    }

    public final void xc(@qd.m androidx.compose.ui.spatial.l lVar) {
        this.f34220x = lVar;
    }

    public final void yc(boolean z10) {
        this.f34219w = z10;
    }

    public final void zc(boolean z10) {
        this.f34218v = z10;
    }
}