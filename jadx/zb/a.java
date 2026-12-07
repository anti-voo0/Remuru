package zb;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.internal.m;
import qd.l;

/* JADX INFO: compiled from: Cancellable.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\u001a=\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001aQ\u0010\u000b\u001a\u00020\u0005\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\u0000*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t2\u0006\u0010\n\u001a\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u000e\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00050\u00022\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a*\u0010\u0012\u001a\u00020\u00052\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010H\u0082\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0015\u001a\u00020\u00052\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u000b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"T", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "completion", "", "d", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V", "R", "Lkotlin/Function2;", "receiver", "e", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V", "fatalCompletion", "c", "(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/Continuation;)V", "Lkotlin/Function0;", "block", "b", "(Lkotlin/coroutines/Continuation;Lkotlin/jvm/functions/Function0;)V", "", "a", "(Lkotlin/coroutines/Continuation;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCancellable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Cancellable.kt\nkotlinx/coroutines/intrinsics/CancellableKt\n*L\n1#1,64:1\n45#1,6:65\n45#1,6:71\n45#1,6:77\n*S KotlinDebug\n*F\n+ 1 Cancellable.kt\nkotlinx/coroutines/intrinsics/CancellableKt\n*L\n15#1:65,6\n25#1:71,6\n34#1:77,6\n*E\n"})
public final class a {
    private static final void a(Continuation<?> continuation, Throwable th) throws Throwable {
        Result.Companion companion = Result.f107742b;
        continuation.resumeWith(ResultKt.a(th));
        throw th;
    }

    private static final void b(Continuation<?> continuation, Function0<Unit> function0) throws Throwable {
        try {
            function0.invoke();
        } catch (Throwable th) {
            a(continuation, th);
            throw null;
        }
    }

    public static final void c(@l Continuation<? super Unit> continuation, @l Continuation<?> continuation2) {
        try {
            Continuation continuationE = IntrinsicsKt.e(continuation);
            Result.Companion companion = Result.f107742b;
            m.d(continuationE, Unit.f107790a);
        } catch (Throwable th) {
            a(continuation2, th);
            throw null;
        }
    }

    @h2
    public static final <T> void d(@l Function1<? super Continuation<? super T>, ? extends Object> function1, @l Continuation<? super T> continuation) throws Throwable {
        try {
            Continuation continuationE = IntrinsicsKt.e(IntrinsicsKt.b(function1, continuation));
            Result.Companion companion = Result.f107742b;
            m.d(continuationE, Unit.f107790a);
        } catch (Throwable th) {
            a(continuation, th);
            throw null;
        }
    }

    public static final <R, T> void e(@l Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2, R r10, @l Continuation<? super T> continuation) {
        try {
            Continuation continuationE = IntrinsicsKt.e(IntrinsicsKt.c(function2, r10, continuation));
            Result.Companion companion = Result.f107742b;
            m.d(continuationE, Unit.f107790a);
        } catch (Throwable th) {
            a(continuation, th);
            throw null;
        }
    }
}