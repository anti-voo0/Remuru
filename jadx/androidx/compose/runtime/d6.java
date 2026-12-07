package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Recomposer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u00060\u0001j\u0002`\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\u0015\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/d6;", "", "<init>", "()V", "Landroidx/compose/runtime/platform/SynchronizedObject;", "lock", "", "c", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "Lkotlin/coroutines/Continuation;", "d", "()Lkotlin/coroutines/Continuation;", "a", "Ljava/lang/Object;", "pendingFrameContinuation", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/ProduceFrameSignal\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n*L\n1#1,1853:1\n33#2:1854\n33#2:1864\n351#3,9:1855\n360#3,2:1865\n49#4,4:1867\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/ProduceFrameSignal\n*L\n1775#1:1854\n1782#1:1864\n1781#1:1855,9\n1781#1:1865,2\n1800#1:1867,4\n*E\n"})
final class d6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private Object f30220a;

    @qd.m
    public final Object c(@qd.l Object obj, @qd.l Continuation<? super Unit> continuation) {
        kotlinx.coroutines.p pVar;
        synchronized (obj) {
            if (this.f30220a == c7.b()) {
                this.f30220a = c7.a();
                return Unit.f107790a;
            }
            Unit unit = Unit.f107790a;
            kotlinx.coroutines.p pVar2 = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
            pVar2.j0();
            synchronized (obj) {
                try {
                    if (this.f30220a == c7.b()) {
                        this.f30220a = c7.a();
                        pVar = pVar2;
                    } else {
                        this.f30220a = pVar2;
                        pVar = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (pVar != null) {
                Result.Companion companion = Result.f107742b;
                pVar.resumeWith(unit);
            }
            Object objX = pVar2.x();
            return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : unit;
        }
    }

    @qd.m
    public final Continuation<Unit> d() {
        Object obj = this.f30220a;
        if (obj instanceof Continuation) {
            this.f30220a = c7.a();
            return (Continuation) obj;
        }
        if (Intrinsics.g(obj, c7.b()) || Intrinsics.g(obj, c7.a())) {
            return null;
        }
        if (obj != null) {
            throw new IllegalStateException(c6.a("invalid pendingFrameContinuation ", obj));
        }
        this.f30220a = c7.b();
        return null;
    }

    public final void e() {
        if (!(this.f30220a == c7.a())) {
            z5.e("frame not pending");
        }
        this.f30220a = null;
    }
}