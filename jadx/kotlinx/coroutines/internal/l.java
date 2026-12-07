package kotlinx.coroutines.internal;

import androidx.compose.runtime.c6;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.p3;
import kotlinx.coroutines.q1;
import kotlinx.coroutines.y3;

/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00000\u0005B\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0010¢\u0006\u0004\b!\u0010\"J\u001d\u0010%\u001a\u00020\u00122\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0016¢\u0006\u0004\b%\u0010&J\u001e\u0010'\u001a\u00020\u00122\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0080\b¢\u0006\u0004\b'\u0010&J\u001a\u0010)\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010 H\u0080\b¢\u0006\u0004\b)\u0010*J\u001e\u0010+\u001a\u00020\u00122\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0080\b¢\u0006\u0004\b+\u0010&J\u001f\u0010/\u001a\u00020\u00122\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00028\u0000H\u0000¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001e\u0010;\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b8\u00109\u0012\u0004\b:\u0010\u0014R\u0014\u0010<\u001a\u00020 8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b!\u00109R\u001a\u0010>\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010\u0018R\u001c\u0010A\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0013\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0E8\u0002X\u0082\u0004R\u000b\u0010-\u001a\u00020,8\u0016X\u0096\u0005¨\u0006G"}, d2 = {"Lkotlinx/coroutines/internal/l;", "T", "Lkotlinx/coroutines/g1;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lkotlin/coroutines/Continuation;", "Lkotlinx/coroutines/m0;", "dispatcher", "continuation", "<init>", "(Lkotlinx/coroutines/m0;Lkotlin/coroutines/Continuation;)V", "Ljava/lang/StackTraceElement;", "Lkotlinx/coroutines/internal/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "", "q", "()Z", "", "h", "()V", "t", "Lkotlinx/coroutines/p;", "j", "()Lkotlinx/coroutines/p;", "Lkotlinx/coroutines/n;", "", "B", "(Lkotlinx/coroutines/n;)Ljava/lang/Throwable;", "cause", "s", "(Ljava/lang/Throwable;)Z", "", "g", "()Ljava/lang/Object;", "Lkotlin/Result;", "result", "resumeWith", "(Ljava/lang/Object;)V", "u", "state", "x", "(Ljava/lang/Object;)Z", "z", "Lkotlin/coroutines/CoroutineContext;", "context", "value", "k", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "d", "Lkotlinx/coroutines/m0;", "e", "Lkotlin/coroutines/Continuation;", "f", "Ljava/lang/Object;", "p", "_state", "countOrElement", "l", "reusableCancellableContinuation", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "c", "()Lkotlin/coroutines/Continuation;", "delegate", "Lkotlinx/atomicfu/AtomicRef;", "_reusableCancellableContinuation", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDispatchedContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuationKt\n+ 4 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 5 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,297:1\n224#1,8:361\n236#1:369\n237#1,2:380\n239#1:384\n1#2:298\n1#2:304\n1#2:345\n277#3,5:299\n282#3,12:305\n294#3:339\n277#3,5:340\n282#3,12:346\n294#3:399\n186#4,3:317\n189#4,14:325\n186#4,3:358\n189#4,14:385\n91#5,5:320\n103#5,10:370\n114#5,2:382\n103#5,13:400\n*S KotlinDebug\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n*L\n214#1:361,8\n215#1:369\n215#1:380,2\n215#1:384\n195#1:304\n213#1:345\n195#1:299,5\n195#1:305,12\n195#1:339\n213#1:340,5\n213#1:346,12\n213#1:399\n195#1:317,3\n195#1:325,14\n213#1:358,3\n213#1:385,14\n196#1:320,5\n215#1:370,10\n215#1:382,2\n236#1:400,13\n*E\n"})
public final class l<T> extends kotlinx.coroutines.g1<T> implements CoroutineStackFrame, Continuation<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f110457h = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @JvmField
    public final kotlinx.coroutines.m0 f110458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    @JvmField
    public final Continuation<T> f110459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    @JvmField
    public Object f110460f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    @JvmField
    public final Object f110461g;

    /* JADX WARN: Multi-variable type inference failed */
    public l(@qd.l kotlinx.coroutines.m0 m0Var, @qd.l Continuation<? super T> continuation) {
        super(-1);
        this.f110458d = m0Var;
        this.f110459e = continuation;
        this.f110460f = m.f110463a;
        this.f110461g = g1.g(continuation.getContext());
    }

    private final /* synthetic */ void A(Object obj) {
        this._reusableCancellableContinuation$volatile = obj;
    }

    private final kotlinx.coroutines.p<?> l() {
        Object obj = f110457h.get(this);
        if (obj instanceof kotlinx.coroutines.p) {
            return (kotlinx.coroutines.p) obj;
        }
        return null;
    }

    private final /* synthetic */ Object m() {
        return this._reusableCancellableContinuation$volatile;
    }

    public static /* synthetic */ void p() {
    }

    private final /* synthetic */ void r(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Function1<Object, Unit> function1) {
        while (true) {
            function1.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    @qd.m
    public final Throwable B(@qd.l kotlinx.coroutines.n<?> nVar) {
        x0 x0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110457h;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            x0Var = m.f110464b;
            if (obj != x0Var) {
                if (!(obj instanceof Throwable)) {
                    throw new IllegalStateException(c6.a("Inconsistent state ", obj));
                }
                if (androidx.concurrent.futures.c.a(f110457h, this, obj, null)) {
                    return (Throwable) obj;
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
        } while (!androidx.concurrent.futures.c.a(f110457h, this, x0Var, nVar));
        return null;
    }

    @Override // kotlinx.coroutines.g1
    @qd.l
    public Continuation<T> c() {
        return this;
    }

    @Override // kotlinx.coroutines.g1
    @qd.m
    public Object g() {
        Object obj = this.f110460f;
        this.f110460f = m.f110463a;
        return obj;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    @qd.m
    public CoroutineStackFrame getCallerFrame() {
        Continuation<T> continuation = this.f110459e;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    @qd.l
    public CoroutineContext getContext() {
        return this.f110459e.getContext();
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    @qd.m
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    public final void h() {
        while (f110457h.get(this) == m.f110464b) {
        }
    }

    @qd.m
    public final kotlinx.coroutines.p<T> j() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110457h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f110457h.set(this, m.f110464b);
                return null;
            }
            if (obj instanceof kotlinx.coroutines.p) {
                if (androidx.concurrent.futures.c.a(f110457h, this, obj, m.f110464b)) {
                    return (kotlinx.coroutines.p) obj;
                }
            } else if (obj != m.f110464b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(c6.a("Inconsistent state ", obj));
            }
        }
    }

    public final void k(@qd.l CoroutineContext coroutineContext, T t10) {
        this.f110460f = t10;
        this.f110387c = 1;
        this.f110458d.w0(coroutineContext, this);
    }

    public final boolean q() {
        return f110457h.get(this) != null;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(@qd.l Object obj) {
        Object objB = kotlinx.coroutines.e0.b(obj);
        if (this.f110458d.H0(this.f110459e.getContext())) {
            this.f110460f = objB;
            this.f110387c = 0;
            this.f110458d.q0(this.f110459e.getContext(), this);
            return;
        }
        q1 q1VarB = p3.f110550a.b();
        if (q1VarB.y1()) {
            this.f110460f = objB;
            this.f110387c = 0;
            q1VarB.b1(this);
            return;
        }
        q1VarB.m1(true);
        try {
            CoroutineContext context = this.f110459e.getContext();
            Object objI = g1.i(context, this.f110461g);
            try {
                this.f110459e.resumeWith(obj);
                Unit unit = Unit.f107790a;
                while (q1VarB.I1()) {
                }
            } finally {
                g1.f(context, objI);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final boolean s(@qd.l Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110457h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            x0 x0Var = m.f110464b;
            if (Intrinsics.g(obj, x0Var)) {
                if (androidx.concurrent.futures.c.a(f110457h, this, x0Var, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (androidx.concurrent.futures.c.a(f110457h, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void t() {
        h();
        kotlinx.coroutines.p<?> pVarL = l();
        if (pVarL != null) {
            pVarL.q();
        }
    }

    @qd.l
    public String toString() {
        return "DispatchedContinuation[" + this.f110458d + ", " + kotlinx.coroutines.w0.c(this.f110459e) + ']';
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0085 A[Catch: all -> 0x005e, DONT_GENERATE, TryCatch #2 {all -> 0x005e, blocks: (B:11:0x003a, B:13:0x004a, B:15:0x0050, B:28:0x0088, B:18:0x0060, B:20:0x0070, B:25:0x007f, B:27:0x0085, B:33:0x0095, B:36:0x009e, B:35:0x009b, B:23:0x0076), top: B:47:0x003a, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(@qd.l Object obj) {
        m2 m2Var;
        Object objB = kotlinx.coroutines.e0.b(obj);
        if (this.f110458d.H0(this.f110459e.getContext())) {
            this.f110460f = objB;
            this.f110387c = 1;
            this.f110458d.q0(this.f110459e.getContext(), this);
            return;
        }
        q1 q1VarB = p3.f110550a.b();
        if (q1VarB.y1()) {
            this.f110460f = objB;
            this.f110387c = 1;
            q1VarB.b1(this);
            return;
        }
        q1VarB.m1(true);
        try {
            m2Var = (m2) this.f110459e.getContext().e(m2.Z1);
        } finally {
            try {
            } finally {
            }
        }
        if (m2Var == null || m2Var.isActive()) {
            Continuation<T> continuation = this.f110459e;
            Object obj2 = this.f110461g;
            CoroutineContext context = continuation.getContext();
            Object objI = g1.i(context, obj2);
            y3<?> y3VarM = objI != g1.f110438a ? kotlinx.coroutines.k0.m(continuation, context, objI) : null;
            try {
                this.f110459e.resumeWith(obj);
                Unit unit = Unit.f107790a;
            } finally {
                if (y3VarM == null || y3VarM.f2()) {
                    g1.f(context, objI);
                }
            }
        }
        CancellationException cancellationExceptionF0 = m2Var.f0();
        Result.Companion companion = Result.f107742b;
        resumeWith(ResultKt.a(cancellationExceptionF0));
        while (q1VarB.I1()) {
        }
    }

    public final boolean x(@qd.m Object obj) {
        m2 m2Var = (m2) this.f110459e.getContext().e(m2.Z1);
        if (m2Var == null || m2Var.isActive()) {
            return false;
        }
        CancellationException cancellationExceptionF0 = m2Var.f0();
        Result.Companion companion = Result.f107742b;
        resumeWith(ResultKt.a(cancellationExceptionF0));
        return true;
    }

    public final void z(@qd.l Object obj) {
        Continuation<T> continuation = this.f110459e;
        Object obj2 = this.f110461g;
        CoroutineContext context = continuation.getContext();
        Object objI = g1.i(context, obj2);
        y3<?> y3VarM = objI != g1.f110438a ? kotlinx.coroutines.k0.m(continuation, context, objI) : null;
        try {
            this.f110459e.resumeWith(obj);
            Unit unit = Unit.f107790a;
            if (y3VarM == null || y3VarM.f2()) {
                g1.f(context, objI);
            }
        } catch (Throwable th) {
            if (y3VarM == null || y3VarM.f2()) {
                g1.f(context, objI);
            }
            throw th;
        }
    }
}