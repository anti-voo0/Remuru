package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lkotlinx/coroutines/o1;", "Lkotlinx/coroutines/r2;", "Lkotlinx/coroutines/m1;", "handle", "<init>", "(Lkotlinx/coroutines/m1;)V", "", "cause", "", "D", "(Ljava/lang/Throwable;)V", "e", "Lkotlinx/coroutines/m1;", "", "C", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class o1 extends r2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final m1 f110541e;

    public o1(@qd.l m1 m1Var) {
        this.f110541e = m1Var;
    }

    @Override // kotlinx.coroutines.r2
    public boolean C() {
        return false;
    }

    @Override // kotlinx.coroutines.r2
    public void D(@qd.m Throwable th) {
        this.f110541e.dispose();
    }
}