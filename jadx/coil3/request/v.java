package coil3.request;

import androidx.lifecycle.d0;
import androidx.lifecycle.n0;
import androidx.lifecycle.o0;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: RequestDelegate.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010!¨\u0006\""}, d2 = {"Lcoil3/request/v;", "Lcoil3/request/q;", "Landroidx/lifecycle/p;", "Lcoil3/t;", "imageLoader", "Lcoil3/request/f;", "initialRequest", "Lcoil3/target/d;", "target", "Landroidx/lifecycle/d0;", "lifecycle", "Lkotlinx/coroutines/m2;", "job", "<init>", "(Lcoil3/t;Lcoil3/request/f;Lcoil3/target/d;Landroidx/lifecycle/d0;Lkotlinx/coroutines/m2;)V", "", "e", "()V", "c", "start", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispose", "Landroidx/lifecycle/o0;", "owner", "onDestroy", "(Landroidx/lifecycle/o0;)V", "Lcoil3/t;", "b", "Lcoil3/request/f;", "Lcoil3/target/d;", "d", "Landroidx/lifecycle/d0;", "Lkotlinx/coroutines/m2;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class v implements q, androidx.lifecycle.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final coil3.t f69539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final f f69540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final coil3.target.d<?> f69541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final d0 f69542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final m2 f69543e;

    public v(@qd.l coil3.t tVar, @qd.l f fVar, @qd.l coil3.target.d<?> dVar, @qd.m d0 d0Var, @qd.l m2 m2Var) {
        this.f69539a = tVar;
        this.f69540b = fVar;
        this.f69541c = dVar;
        this.f69542d = d0Var;
        this.f69543e = m2Var;
    }

    @Override // coil3.request.q
    @qd.m
    public Object a(@qd.l Continuation<? super Unit> continuation) {
        d0 d0Var = this.f69542d;
        if (d0Var == null) {
            return Unit.f107790a;
        }
        Object objA = coil3.util.u.a(d0Var, continuation);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f107790a;
    }

    @Override // coil3.request.q
    public void c() {
        if (this.f69541c.getView().isAttachedToWindow()) {
            return;
        }
        x.a(this.f69541c.getView()).e(this);
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    @Override // coil3.request.q
    public void dispose() {
        d0 d0Var;
        m2.a.b(this.f69543e, null, 1, null);
        coil3.target.d<?> dVar = this.f69541c;
        if ((dVar instanceof n0) && (d0Var = this.f69542d) != null) {
            d0Var.g((n0) dVar);
        }
        d0 d0Var2 = this.f69542d;
        if (d0Var2 != null) {
            d0Var2.g(this);
        }
    }

    public final void e() {
        this.f69539a.d(this.f69540b);
    }

    @Override // androidx.lifecycle.p
    public void onDestroy(@qd.l o0 o0Var) {
        x.a(this.f69541c.getView()).a();
    }

    @Override // coil3.request.q
    public void start() {
        d0 d0Var;
        d0 d0Var2 = this.f69542d;
        if (d0Var2 != null) {
            d0Var2.c(this);
        }
        coil3.target.d<?> dVar = this.f69541c;
        if ((dVar instanceof n0) && (d0Var = this.f69542d) != null) {
            n0 n0Var = (n0) dVar;
            d0Var.g(n0Var);
            d0Var.c(n0Var);
        }
        x.a(this.f69541c.getView()).e(this);
    }
}