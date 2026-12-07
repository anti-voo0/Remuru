package coil3.request;

import androidx.lifecycle.d0;
import androidx.lifecycle.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: RequestDelegate.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcoil3/request/m;", "Lcoil3/request/q;", "Landroidx/lifecycle/p;", "Landroidx/lifecycle/d0;", "lifecycle", "Lkotlinx/coroutines/m2;", "job", "<init>", "(Landroidx/lifecycle/d0;Lkotlinx/coroutines/m2;)V", "", "start", "()V", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "dispose", "Landroidx/lifecycle/o0;", "owner", "onDestroy", "(Landroidx/lifecycle/o0;)V", "Landroidx/lifecycle/d0;", "Lkotlinx/coroutines/m2;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class m implements q, androidx.lifecycle.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final d0 f69516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final m2 f69517b;

    public m(@qd.l d0 d0Var, @qd.l m2 m2Var) {
        this.f69516a = d0Var;
        this.f69517b = m2Var;
    }

    @Override // coil3.request.q
    @qd.m
    public Object a(@qd.l Continuation<? super Unit> continuation) {
        Object objA = coil3.util.u.a(this.f69516a, continuation);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f107790a;
    }

    @Override // coil3.request.q
    public void b() {
        this.f69516a.g(this);
    }

    @Override // coil3.request.q
    public void dispose() {
        m2.a.b(this.f69517b, null, 1, null);
    }

    @Override // androidx.lifecycle.p
    public void onDestroy(@qd.l o0 o0Var) {
        dispose();
    }

    @Override // coil3.request.q
    public void start() {
        this.f69516a.c(this);
    }
}