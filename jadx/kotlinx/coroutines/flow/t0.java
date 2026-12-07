package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.time.Duration;
import kotlinx.coroutines.flow.s0;

/* JADX INFO: compiled from: SharingStarted.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkotlinx/coroutines/flow/s0$a;", "Lkotlin/time/Duration;", "stopTimeout", "replayExpiration", "Lkotlinx/coroutines/flow/s0;", "a", "(Lkotlinx/coroutines/flow/s0$a;JJ)Lkotlinx/coroutines/flow/s0;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class t0 {
    @qd.l
    public static final s0 a(@qd.l s0.a aVar, long j10, long j11) {
        return new w0(Duration.u(j10), Duration.u(j11));
    }

    public static s0 b(s0.a aVar, long j10, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            Duration.f108853b.getClass();
            j10 = Duration.c();
        }
        if ((i10 & 2) != 0) {
            Duration.f108853b.getClass();
            j11 = Duration.a();
        }
        return a(aVar, j10, j11);
    }
}