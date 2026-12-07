package coil3.request;

import android.view.View;
import kotlin.Metadata;
import kotlinx.coroutines.z0;

/* JADX INFO: compiled from: ViewTargetDisposable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\u0010\"\u0004\b\u000e\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcoil3/request/u;", "Lcoil3/request/d;", "Landroid/view/View;", "view", "Lkotlinx/coroutines/z0;", "Lcoil3/request/l;", "job", "<init>", "(Landroid/view/View;Lkotlinx/coroutines/z0;)V", "", "dispose", "()V", "a", "Landroid/view/View;", "b", "Lkotlinx/coroutines/z0;", "()Lkotlinx/coroutines/z0;", "(Lkotlinx/coroutines/z0;)V", "", "isDisposed", "()Z", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class u implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final View f69537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private volatile z0<? extends l> f69538b;

    public u(@qd.l View view, @qd.l z0<? extends l> z0Var) {
        this.f69537a = view;
        this.f69538b = z0Var;
    }

    @Override // coil3.request.d
    @qd.l
    public z0<l> a() {
        return this.f69538b;
    }

    public void b(@qd.l z0<? extends l> z0Var) {
        this.f69538b = z0Var;
    }

    @Override // coil3.request.d
    public void dispose() {
        if (isDisposed()) {
            return;
        }
        x.a(this.f69537a).a();
    }

    @Override // coil3.request.d
    public boolean isDisposed() {
        return x.a(this.f69537a).d(this);
    }
}