package com.airbnb.lottie.compose;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.t8;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.v;

/* JADX INFO: compiled from: LottieRetrySignal.kt */
/* JADX INFO: loaded from: classes3.dex */
@a9
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\tR+\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/airbnb/lottie/compose/q;", "", "<init>", "()V", "", "c", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/p;", "Lkotlinx/coroutines/channels/p;", "channel", "", "<set-?>", "b", "Landroidx/compose/runtime/e5;", "()Z", "d", "(Z)V", "isAwaitingRetry", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLottieRetrySignal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LottieRetrySignal.kt\ncom/airbnb/lottie/compose/LottieRetrySignal\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,50:1\n76#2:51\n102#2,2:52\n*S KotlinDebug\n*F\n+ 1 LottieRetrySignal.kt\ncom/airbnb/lottie/compose/LottieRetrySignal\n*L\n35#1:51\n35#1:52,2\n*E\n"})
public final class q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f70201c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.channels.p<Unit> f70202a = kotlinx.coroutines.channels.s.d(1, kotlinx.coroutines.channels.j.DROP_OLDEST, null, 4, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final e5 f70203b = t8.l(Boolean.FALSE, null, 2, null);

    /* JADX INFO: compiled from: LottieRetrySignal.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.airbnb.lottie.compose.LottieRetrySignal", f = "LottieRetrySignal.kt", i = {0}, l = {45}, m = "awaitRetry", n = {"this"}, s = {"L$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f70204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f70205b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f70207d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f70205b = obj;
            this.f70207d |= Integer.MIN_VALUE;
            return q.this.a(this);
        }
    }

    private final void d(boolean z10) {
        this.f70203b.setValue(Boolean.valueOf(z10));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@qd.l Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        q qVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f70207d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f70207d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f70205b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f70207d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qVar = (q) aVar.f70204a;
            try {
                ResultKt.n(obj);
                qVar.d(false);
                return Unit.f107790a;
            } catch (Throwable th) {
                th = th;
                qVar.d(false);
                throw th;
            }
        }
        ResultKt.n(obj);
        try {
            d(true);
            kotlinx.coroutines.channels.p<Unit> pVar = this.f70202a;
            aVar.f70204a = this;
            aVar.f70207d = 1;
            if (pVar.X(aVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            qVar = this;
            qVar.d(false);
            return Unit.f107790a;
        } catch (Throwable th2) {
            th = th2;
            qVar = this;
            qVar.d(false);
            throw th;
        }
    }

    public final boolean b() {
        return ((Boolean) this.f70203b.getValue()).booleanValue();
    }

    public final void c() {
        v.m0(this.f70202a, Unit.f107790a);
    }
}