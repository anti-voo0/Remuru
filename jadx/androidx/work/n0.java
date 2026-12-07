package androidx.work;

import androidx.concurrent.futures.d;
import androidx.work.j0;
import com.google.common.util.concurrent.t1;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Operation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086H¢\u0006\u0004\b\u0002\u0010\u0003\u001a5\u0010\r\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/work/j0;", "Landroidx/work/j0$b$c;", "c", "(Landroidx/work/j0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/work/w0;", "tracer", "", "label", "Ljava/util/concurrent/Executor;", "executor", "Lkotlin/Function0;", "", "block", "e", "(Landroidx/work/w0;Ljava/lang/String;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)Landroidx/work/j0;", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/work/OperationKt\n+ 2 Tracer.kt\nandroidx/work/TracerKt\n*L\n1#1,71:1\n53#2,9:72\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/work/OperationKt\n*L\n48#1:72,9\n*E\n"})
public final class n0 {

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
    @DebugMetadata(c = "androidx.work.OperationKt", f = "Operation.kt", i = {}, l = {36}, m = "await", n = {}, s = {})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f65951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f65952b;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f65951a = obj;
            this.f65952b |= Integer.MIN_VALUE;
            return n0.c(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(@qd.l j0 j0Var, @qd.l Continuation<? super j0.b.c> continuation) throws Throwable {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f65952b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f65952b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objB = aVar.f65951a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f65952b;
        if (i11 == 0) {
            ResultKt.n(objB);
            t1<j0.b.c> result = j0Var.a();
            Intrinsics.o(result, "result");
            aVar.f65952b = 1;
            objB = androidx.concurrent.futures.f.b(result, aVar);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objB);
        }
        Intrinsics.o(objB, "result.await()");
        return objB;
    }

    private static final Object d(j0 j0Var, Continuation<? super j0.b.c> continuation) throws Throwable {
        t1<j0.b.c> result = j0Var.a();
        Intrinsics.o(result, "result");
        Object objB = androidx.concurrent.futures.f.b(result, continuation);
        Intrinsics.o(objB, "result.await()");
        return objB;
    }

    @qd.l
    public static final j0 e(@qd.l final w0 tracer, @qd.l final String label, @qd.l final Executor executor, @qd.l final Function0<Unit> block) {
        Intrinsics.p(tracer, "tracer");
        Intrinsics.p(label, "label");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(block, "block");
        final androidx.lifecycle.b1 b1Var = new androidx.lifecycle.b1(j0.f65915b);
        return new k0(b1Var, androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.work.l0
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                return n0.f(executor, tracer, label, block, b1Var, aVar);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Executor executor, final w0 w0Var, final String str, final Function0 function0, final androidx.lifecycle.b1 b1Var, final d.a completer) {
        Intrinsics.p(completer, "completer");
        executor.execute(new Runnable() { // from class: androidx.work.m0
            @Override // java.lang.Runnable
            public final void run() {
                n0.g(w0Var, str, function0, b1Var, completer);
            }
        });
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(w0 w0Var, String str, Function0 function0, androidx.lifecycle.b1 b1Var, d.a aVar) {
        boolean zIsEnabled = w0Var.isEnabled();
        if (zIsEnabled) {
            try {
                w0Var.a(str);
            } finally {
                if (zIsEnabled) {
                    w0Var.d();
                }
            }
        }
        try {
            function0.invoke();
            j0.b.c cVar = j0.f65914a;
            b1Var.o(cVar);
            aVar.c(cVar);
        } catch (Throwable th) {
            b1Var.o(new j0.b.a(th));
            aVar.f(th);
        }
        Unit unit = Unit.f107790a;
    }
}