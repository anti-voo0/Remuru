package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: compiled from: CancellableContinuation.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lkotlinx/coroutines/n1;", "Lkotlinx/coroutines/m;", "Lkotlinx/coroutines/m1;", "handle", "<init>", "(Lkotlinx/coroutines/m1;)V", "", "cause", "", "e", "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "a", "Lkotlinx/coroutines/m1;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class n1 implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final m1 f110537a;

    public n1(@qd.l m1 m1Var) {
        this.f110537a = m1Var;
    }

    @Override // kotlinx.coroutines.m
    public void e(@qd.m Throwable th) {
        this.f110537a.dispose();
    }

    @qd.l
    public String toString() {
        return "DisposeOnCancel[" + this.f110537a + ']';
    }
}