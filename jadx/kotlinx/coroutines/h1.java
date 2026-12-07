package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0011\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\u000b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a.\u0010\u0013\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0080\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a \u0010\u0017\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0080\b¢\u0006\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001a\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019\"\u001a\u0010\u001d\u001a\u00020\u00028\u0000X\u0081T¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u0012\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001f\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019\"\u0014\u0010!\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b \u0010\u0019\"\u0014\u0010\"\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019\"\u0018\u0010$\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010#\"\u0018\u0010%\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010#¨\u0006&"}, d2 = {"T", "Lkotlinx/coroutines/g1;", "", "mode", "", "a", "(Lkotlinx/coroutines/g1;I)V", "Lkotlin/coroutines/Continuation;", "delegate", "", "undispatched", "e", "(Lkotlinx/coroutines/g1;Lkotlin/coroutines/Continuation;Z)V", "f", "(Lkotlinx/coroutines/g1;)V", "Lkotlinx/coroutines/q1;", "eventLoop", "Lkotlin/Function0;", "block", "h", "(Lkotlinx/coroutines/g1;Lkotlinx/coroutines/q1;Lkotlin/jvm/functions/Function0;)V", "", "exception", "g", "(Lkotlin/coroutines/Continuation;Ljava/lang/Throwable;)V", "I", "MODE_ATOMIC", "b", "()V", "MODE_CANCELLABLE", "c", "MODE_CANCELLABLE_REUSABLE", "d", "MODE_UNDISPATCHED", "MODE_UNINITIALIZED", "(I)Z", "isCancellableMode", "isReusableMode", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDispatchedTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n+ 4 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,208:1\n186#1,17:226\n1#2:209\n236#3:210\n237#3,2:221\n239#3:225\n103#4,10:211\n114#4,2:223\n57#5,2:243\n*S KotlinDebug\n*F\n+ 1 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n*L\n176#1:226,17\n164#1:210\n164#1:221,2\n164#1:225\n164#1:211,10\n164#1:223,2\n206#1:243,2\n*E\n"})
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f110392a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f110393b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f110394c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f110395d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f110396e = -1;

    public static final <T> void a(@qd.l g1<? super T> g1Var, int i10) {
        Continuation<? super T> continuationC = g1Var.c();
        boolean z10 = i10 == 4;
        if (z10 || !(continuationC instanceof kotlinx.coroutines.internal.l) || c(i10) != c(g1Var.f110387c)) {
            e(g1Var, continuationC, z10);
            return;
        }
        kotlinx.coroutines.internal.l lVar = (kotlinx.coroutines.internal.l) continuationC;
        m0 m0Var = lVar.f110458d;
        CoroutineContext context = lVar.f110459e.getContext();
        if (m0Var.H0(context)) {
            m0Var.q0(context, g1Var);
        } else {
            f(g1Var);
        }
    }

    @PublishedApi
    public static /* synthetic */ void b() {
    }

    public static final boolean c(int i10) {
        return i10 == 1 || i10 == 2;
    }

    public static final boolean d(int i10) {
        return i10 == 2;
    }

    public static final <T> void e(@qd.l g1<? super T> g1Var, @qd.l Continuation<? super T> continuation, boolean z10) {
        Object objE;
        Object objG = g1Var.g();
        Throwable thD = g1Var.d(objG);
        if (thD != null) {
            Result.Companion companion = Result.f107742b;
            objE = ResultKt.a(thD);
        } else {
            Result.Companion companion2 = Result.f107742b;
            objE = g1Var.e(objG);
        }
        if (!z10) {
            continuation.resumeWith(objE);
            return;
        }
        Intrinsics.n(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        kotlinx.coroutines.internal.l lVar = (kotlinx.coroutines.internal.l) continuation;
        Continuation<T> continuation2 = lVar.f110459e;
        Object obj = lVar.f110461g;
        CoroutineContext context = continuation2.getContext();
        Object objI = kotlinx.coroutines.internal.g1.i(context, obj);
        y3<?> y3VarM = objI != kotlinx.coroutines.internal.g1.f110438a ? k0.m(continuation2, context, objI) : null;
        try {
            lVar.f110459e.resumeWith(objE);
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
    }

    private static final void f(g1<?> g1Var) {
        q1 q1VarB = p3.f110550a.b();
        if (q1VarB.y1()) {
            q1VarB.b1(g1Var);
            return;
        }
        q1VarB.m1(true);
        try {
            e(g1Var, g1Var.c(), true);
            do {
            } while (q1VarB.I1());
        } catch (Throwable th) {
            try {
                g1Var.f(th);
            } finally {
                q1VarB.U0(true);
            }
        }
    }

    public static final void g(@qd.l Continuation<?> continuation, @qd.l Throwable th) {
        Result.Companion companion = Result.f107742b;
        continuation.resumeWith(ResultKt.a(th));
    }

    public static final void h(@qd.l g1<?> g1Var, @qd.l q1 q1Var, @qd.l Function0<Unit> function0) {
        q1Var.m1(true);
        try {
            function0.invoke();
            do {
            } while (q1Var.I1());
        } catch (Throwable th) {
            try {
                g1Var.f(th);
            } finally {
                q1Var.U0(true);
            }
        }
    }
}