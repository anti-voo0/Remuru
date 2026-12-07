package kotlinx.coroutines.android;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.m1;
import kotlinx.coroutines.w2;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: HandlerDispatcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0001\b¨\u0006\t"}, d2 = {"Lkotlinx/coroutines/android/f;", "Lkotlinx/coroutines/w2;", "Lkotlinx/coroutines/b1;", "<init>", "()V", "W0", "()Lkotlinx/coroutines/android/f;", "immediate", "Lkotlinx/coroutines/android/e;", "kotlinx-coroutines-android"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class f extends w2 implements b1 {
    public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @l
    public abstract f W0();

    @l
    public m1 l0(long j10, @l Runnable runnable, @l CoroutineContext coroutineContext) {
        return b1.a.b(this, j10, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.b1
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    @m
    public Object p0(long j10, @l Continuation<? super Unit> continuation) {
        return b1.a.a(this, j10, continuation);
    }

    private f() {
    }
}