package coil3.request;

import android.view.View;
import androidx.annotation.l0;
import coil3.util.k0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.d2;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;

/* JADX INFO: compiled from: ViewTargetRequestManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u001a\u0010\u0005J\u0017\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u001b\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\"R\u0016\u0010%\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010$¨\u0006&"}, d2 = {"Lcoil3/request/w;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Lcoil3/request/u;", "disposable", "", "d", "(Lcoil3/request/u;)Z", "Lkotlinx/coroutines/z0;", "Lcoil3/request/l;", "job", "b", "(Lkotlinx/coroutines/z0;)Lcoil3/request/u;", "", "a", "()V", "c", "()Lcoil3/request/l;", "Lcoil3/request/v;", "request", "e", "(Lcoil3/request/v;)V", "v", "onViewAttachedToWindow", "onViewDetachedFromWindow", "Landroid/view/View;", "Lcoil3/request/u;", "currentDisposable", "Lkotlinx/coroutines/m2;", "Lkotlinx/coroutines/m2;", "pendingClear", "Lcoil3/request/v;", "currentRequest", "Z", "isRestart", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewTargetRequestManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewTargetRequestManager.kt\ncoil3/request/ViewTargetRequestManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
public final class w implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final View f69544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private u f69545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private m2 f69546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private v f69547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f69548e;

    /* JADX INFO: compiled from: ViewTargetRequestManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "coil3.request.ViewTargetRequestManager$dispose$1", f = "ViewTargetRequestManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f69549a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return w.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f69549a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            w.this.e(null);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public w(@qd.l View view) {
        this.f69544a = view;
    }

    public final synchronized void a() {
        try {
            m2 m2Var = this.f69546c;
            if (m2Var != null) {
                m2.a.b(m2Var, null, 1, null);
            }
            this.f69546c = kotlinx.coroutines.k.f(d2.f109322a, j1.e().U0(), null, new a(null), 2, null);
            this.f69545b = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @qd.l
    public final synchronized u b(@qd.l z0<? extends l> z0Var) {
        u uVar = this.f69545b;
        if (uVar != null && k0.k() && this.f69548e) {
            this.f69548e = false;
            uVar.b(z0Var);
            return uVar;
        }
        m2 m2Var = this.f69546c;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        this.f69546c = null;
        u uVar2 = new u(this.f69544a, z0Var);
        this.f69545b = uVar2;
        return uVar2;
    }

    @qd.m
    public final synchronized l c() {
        u uVar;
        z0<l> z0VarA;
        uVar = this.f69545b;
        return (uVar == null || (z0VarA = uVar.a()) == null) ? null : (l) coil3.util.g.a(z0VarA);
    }

    public final synchronized boolean d(@qd.l u uVar) {
        return uVar != this.f69545b;
    }

    @l0
    public final void e(@qd.m v vVar) {
        v vVar2 = this.f69547d;
        if (vVar2 != null) {
            vVar2.dispose();
        }
        this.f69547d = vVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    @l0
    public void onViewAttachedToWindow(@qd.l View view) {
        v vVar = this.f69547d;
        if (vVar == null) {
            return;
        }
        this.f69548e = true;
        vVar.e();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    @l0
    public void onViewDetachedFromWindow(@qd.l View view) {
        v vVar = this.f69547d;
        if (vVar != null) {
            vVar.dispose();
        }
    }
}