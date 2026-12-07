package kotlinx.coroutines.scheduling;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.internal.y;
import kotlinx.coroutines.m0;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0017¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lkotlinx/coroutines/scheduling/l;", "Lkotlinx/coroutines/m0;", "<init>", "()V", "Lkotlin/coroutines/CoroutineContext;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "w0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "q0", "", "parallelism", "", "name", "M0", "(ILjava/lang/String;)Lkotlinx/coroutines/m0;", "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class l extends m0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final l f110656c = new l();

    private l() {
    }

    @Override // kotlinx.coroutines.m0
    @qd.l
    public m0 M0(int i10, @qd.m String str) {
        y.a(i10);
        return i10 >= k.f110651d ? y.b(this, str) : super.M0(i10, str);
    }

    @Override // kotlinx.coroutines.m0
    public void q0(@qd.l CoroutineContext coroutineContext, @qd.l Runnable runnable) {
        d.f110638i.W0(runnable, true, false);
    }

    @Override // kotlinx.coroutines.m0
    @qd.l
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // kotlinx.coroutines.m0
    @h2
    public void w0(@qd.l CoroutineContext coroutineContext, @qd.l Runnable runnable) {
        d.f110638i.W0(runnable, true, true);
    }
}