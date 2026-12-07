package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lkotlinx/coroutines/t;", "Lkotlinx/coroutines/r2;", "Lkotlinx/coroutines/p;", "child", "<init>", "(Lkotlinx/coroutines/p;)V", "", "cause", "", "D", "(Ljava/lang/Throwable;)V", "e", "Lkotlinx/coroutines/p;", "", "C", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class t extends r2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    @JvmField
    public final p<?> f110788e;

    public t(@qd.l p<?> pVar) {
        this.f110788e = pVar;
    }

    @Override // kotlinx.coroutines.r2
    public boolean C() {
        return true;
    }

    @Override // kotlinx.coroutines.r2
    public void D(@qd.m Throwable th) {
        p<?> pVar = this.f110788e;
        pVar.X(pVar.t(B()));
    }
}