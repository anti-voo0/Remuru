package kotlinx.coroutines;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.b1;

/* JADX INFO: compiled from: Delay.kt */
/* JADX INFO: loaded from: classes7.dex */
@h2
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\ba\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkotlinx/coroutines/d1;", "Lkotlinx/coroutines/b1;", "Lkotlin/time/Duration;", "timeout", "", "c", "(J)Ljava/lang/String;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface d1 extends b1 {

    /* JADX INFO: compiled from: Delay.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
        @qd.m
        public static Object a(@qd.l d1 d1Var, long j10, @qd.l Continuation<? super Unit> continuation) {
            Object objA = b1.a.a(d1Var, j10, continuation);
            return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f107790a;
        }

        @qd.l
        public static m1 b(@qd.l d1 d1Var, long j10, @qd.l Runnable runnable, @qd.l CoroutineContext coroutineContext) {
            return b1.a.b(d1Var, j10, runnable, coroutineContext);
        }
    }

    @qd.l
    String c(long j10);
}