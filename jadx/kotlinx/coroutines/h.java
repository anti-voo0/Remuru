package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: compiled from: EventLoop.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lkotlinx/coroutines/h;", "Lkotlinx/coroutines/r1;", "Ljava/lang/Thread;", "thread", "<init>", "(Ljava/lang/Thread;)V", "i", "Ljava/lang/Thread;", "K1", "()Ljava/lang/Thread;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h extends r1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final Thread f110391i;

    public h(@qd.l Thread thread) {
        this.f110391i = thread;
    }

    @Override // kotlinx.coroutines.s1
    @qd.l
    protected Thread K1() {
        return this.f110391i;
    }
}