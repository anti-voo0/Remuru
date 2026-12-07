package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlinx.coroutines.flow.l;

/* JADX INFO: compiled from: SharingStarted.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lkotlinx/coroutines/flow/u0;", "Lkotlinx/coroutines/flow/s0;", "<init>", "()V", "Lkotlinx/coroutines/flow/x0;", "", "subscriptionCount", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/q0;", "a", "(Lkotlinx/coroutines/flow/x0;)Lkotlinx/coroutines/flow/i;", "", "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class u0 implements s0 {
    @Override // kotlinx.coroutines.flow.s0
    @qd.l
    public i<q0> a(@qd.l x0<Integer> x0Var) {
        return new l.C1186l(q0.START);
    }

    @qd.l
    public String toString() {
        return "SharingStarted.Eagerly";
    }
}