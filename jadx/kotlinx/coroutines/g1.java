package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH ¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\fH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8 X \u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001e¨\u0006 "}, d2 = {"Lkotlinx/coroutines/g1;", "T", "Lkotlinx/coroutines/scheduling/i;", "Lkotlinx/coroutines/SchedulerTask;", "", "resumeMode", "<init>", "(I)V", "", "g", "()Ljava/lang/Object;", "takenState", "", "cause", "", "a", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "state", "e", "(Ljava/lang/Object;)Ljava/lang/Object;", "d", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "run", "()V", "exception", "f", "(Ljava/lang/Throwable;)V", "c", "I", "Lkotlin/coroutines/Continuation;", "()Lkotlin/coroutines/Continuation;", "delegate", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDispatchedTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n+ 4 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,208:1\n1#2:209\n103#3,10:210\n114#3,2:224\n206#4:220\n207#4:223\n57#5,2:221\n*S KotlinDebug\n*F\n+ 1 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTask\n*L\n83#1:210,10\n83#1:224,2\n96#1:220\n96#1:223\n96#1:221,2\n*E\n"})
public abstract class g1<T> extends kotlinx.coroutines.scheduling.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    public int f110387c;

    public g1(int i10) {
        this.f110387c = i10;
    }

    public void a(@qd.m Object obj, @qd.l Throwable th) {
    }

    @qd.l
    public abstract Continuation<T> c();

    @qd.m
    public Throwable d(@qd.m Object obj) {
        c0 c0Var = obj instanceof c0 ? (c0) obj : null;
        if (c0Var != null) {
            return c0Var.f108955a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T e(@qd.m Object obj) {
        return obj;
    }

    public final void f(@qd.l Throwable th) {
        o0.b(c().getContext(), new u0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    @qd.m
    public abstract Object g();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Continuation<T> continuationC = c();
            Intrinsics.n(continuationC, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            kotlinx.coroutines.internal.l lVar = (kotlinx.coroutines.internal.l) continuationC;
            Continuation<T> continuation = lVar.f110459e;
            Object obj = lVar.f110461g;
            CoroutineContext context = continuation.getContext();
            Object objI = kotlinx.coroutines.internal.g1.i(context, obj);
            m2 m2Var = null;
            y3<?> y3VarM = objI != kotlinx.coroutines.internal.g1.f110438a ? k0.m(continuation, context, objI) : null;
            try {
                CoroutineContext context2 = continuation.getContext();
                Object objG = g();
                Throwable thD = d(objG);
                if (thD == null && h1.c(this.f110387c)) {
                    m2Var = (m2) context2.e(m2.Z1);
                }
                if (m2Var != null && !m2Var.isActive()) {
                    CancellationException cancellationExceptionF0 = m2Var.f0();
                    a(objG, cancellationExceptionF0);
                    Result.Companion companion = Result.f107742b;
                    continuation.resumeWith(ResultKt.a(cancellationExceptionF0));
                } else if (thD != null) {
                    Result.Companion companion2 = Result.f107742b;
                    continuation.resumeWith(ResultKt.a(thD));
                } else {
                    Result.Companion companion3 = Result.f107742b;
                    continuation.resumeWith(e(objG));
                }
                Unit unit = Unit.f107790a;
                if (y3VarM == null || y3VarM.f2()) {
                    kotlinx.coroutines.internal.g1.f(context, objI);
                }
            } catch (Throwable th) {
                if (y3VarM == null || y3VarM.f2()) {
                    kotlinx.coroutines.internal.g1.f(context, objI);
                }
                throw th;
            }
        } catch (Throwable th2) {
            f(th2);
        }
    }
}