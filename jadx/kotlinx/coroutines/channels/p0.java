package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.a4;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlinx/coroutines/channels/p0;", "", "Lkotlinx/coroutines/a4;", "waiter", "<init>", "(Lkotlinx/coroutines/a4;)V", "", "toString", "()Ljava/lang/String;", "a", "Lkotlinx/coroutines/a4;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public final a4 f109289a;

    public p0(@qd.l a4 a4Var) {
        this.f109289a = a4Var;
    }

    @qd.l
    public String toString() {
        return "WaiterEB(" + this.f109289a + ')';
    }
}