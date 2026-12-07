package coil3.request;

import kotlin.Metadata;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.z0;

/* JADX INFO: compiled from: Disposable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcoil3/request/o;", "Lcoil3/request/d;", "Lkotlinx/coroutines/z0;", "Lcoil3/request/l;", "job", "<init>", "(Lkotlinx/coroutines/z0;)V", "", "dispose", "()V", "a", "Lkotlinx/coroutines/z0;", "()Lkotlinx/coroutines/z0;", "", "isDisposed", "()Z", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class o implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final z0<l> f69519a;

    /* JADX WARN: Multi-variable type inference failed */
    public o(@qd.l z0<? extends l> z0Var) {
        this.f69519a = z0Var;
    }

    @Override // coil3.request.d
    @qd.l
    public z0<l> a() {
        return this.f69519a;
    }

    @Override // coil3.request.d
    public void dispose() {
        if (isDisposed()) {
            return;
        }
        m2.a.b(this.f69519a, null, 1, null);
    }

    @Override // coil3.request.d
    public boolean isDisposed() {
        return !this.f69519a.isActive();
    }
}