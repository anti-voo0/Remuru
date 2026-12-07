package kotlinx.coroutines;

import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.m2;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0012\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000f\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0014\u0010\u0012\u001a\u00020\u0011*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0017\u001a\u00020\u0011*\u00020\u00002\u0010\b\u0002\u0010\u0016\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u0015¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u0019\u001a\u00020\u0011*\u00020\u0000H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001c\u001a\u00020\u0011*\u00020\u00002\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010\u001f\u001a\u00020\u0011*\u00020\u001e2\u0010\b\u0002\u0010\u0016\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u0015¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010!\u001a\u00020\u0011*\u00020\u001eH\u0007¢\u0006\u0004\b!\u0010\"\u001a\u0011\u0010#\u001a\u00020\u0011*\u00020\u0000¢\u0006\u0004\b#\u0010\u001a\u001a\u0011\u0010$\u001a\u00020\u0011*\u00020\u001e¢\u0006\u0004\b$\u0010\"\u001a%\u0010'\u001a\u00020\u0011*\u00020\u00002\u0006\u0010&\u001a\u00020%2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b'\u0010(\u001a\u001f\u0010)\u001a\u00020\u0001*\u00020\u001e2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b)\u0010*\u001a#\u0010+\u001a\u00020\u0011*\u00020\u001e2\u0010\b\u0002\u0010\u0016\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u0015¢\u0006\u0004\b+\u0010 \u001a\u0013\u0010,\u001a\u00020\u0011*\u00020\u001eH\u0007¢\u0006\u0004\b,\u0010\"\u001a\u001f\u0010-\u001a\u00020\u0011*\u00020\u001e2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b-\u0010.\u001a\u001d\u00100\u001a\u00020\u001b*\u0004\u0018\u00010\u001b2\u0006\u0010/\u001a\u00020\u0000H\u0002¢\u0006\u0004\b0\u00101\"\u0015\u00104\u001a\u00020\u0001*\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b2\u00103\"\u0015\u0010/\u001a\u00020\u0000*\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00067"}, d2 = {"Lkotlinx/coroutines/m2;", "", "invokeImmediately", "Lkotlinx/coroutines/r2;", "handler", "Lkotlinx/coroutines/m1;", "A", "(Lkotlinx/coroutines/m2;ZLkotlinx/coroutines/r2;)Lkotlinx/coroutines/m1;", "parent", "Lkotlinx/coroutines/a0;", "a", "(Lkotlinx/coroutines/m2;)Lkotlinx/coroutines/a0;", "b", "(Lkotlinx/coroutines/m2;)Lkotlinx/coroutines/m2;", "handle", "w", "(Lkotlinx/coroutines/m2;Lkotlinx/coroutines/m1;)Lkotlinx/coroutines/m1;", "", "l", "(Lkotlinx/coroutines/m2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "r", "(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;)V", "p", "(Lkotlinx/coroutines/m2;)V", "", "q", "(Lkotlinx/coroutines/m2;Ljava/lang/Throwable;)V", "Lkotlin/coroutines/CoroutineContext;", "f", "(Lkotlin/coroutines/CoroutineContext;Ljava/util/concurrent/CancellationException;)V", "e", "(Lkotlin/coroutines/CoroutineContext;)V", "y", "x", "", "message", "g", "(Lkotlinx/coroutines/m2;Ljava/lang/String;Ljava/lang/Throwable;)V", "h", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)Z", "o", "m", "n", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "job", "D", "(Ljava/lang/Throwable;Lkotlinx/coroutines/m2;)Ljava/lang/Throwable;", "C", "(Lkotlin/coroutines/CoroutineContext;)Z", "isActive", "z", "(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/m2;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "kotlinx/coroutines/JobKt")
@SourceDebugExtension({"SMAP\nJob.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Job.kt\nkotlinx/coroutines/JobKt__JobKt\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,677:1\n1317#2,2:678\n1317#2,2:680\n1317#2,2:682\n1317#2,2:684\n*S KotlinDebug\n*F\n+ 1 Job.kt\nkotlinx/coroutines/JobKt__JobKt\n*L\n505#1:678,2\n519#1:680,2\n613#1:682,2\n637#1:684,2\n*E\n"})
public final /* synthetic */ class q2 {

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        a(Object obj) {
            super(1, obj, r2.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        }

        public final void i(Throwable th) {
            ((r2) this.receiver).D(th);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            i(th);
            return Unit.f107790a;
        }
    }

    @qd.l
    public static final m1 A(@qd.l m2 m2Var, boolean z10, @qd.l r2 r2Var) {
        return m2Var instanceof s2 ? ((s2) m2Var).o1(z10, r2Var) : m2Var.e0(r2Var.C(), z10, new a(r2Var));
    }

    public static m1 B(m2 m2Var, boolean z10, r2 r2Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return A(m2Var, z10, r2Var);
    }

    public static final boolean C(@qd.l CoroutineContext coroutineContext) {
        m2 m2Var = (m2) coroutineContext.e(m2.Z1);
        if (m2Var != null) {
            return m2Var.isActive();
        }
        return true;
    }

    private static final Throwable D(Throwable th, m2 m2Var) {
        return th == null ? new JobCancellationException("Job was cancelled", null, m2Var) : th;
    }

    @qd.l
    public static final a0 a(@qd.m m2 m2Var) {
        return new n2(m2Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    @JvmName(name = "Job")
    public static final m2 b(m2 m2Var) {
        return new n2(m2Var);
    }

    public static a0 c(m2 m2Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            m2Var = null;
        }
        return new n2(m2Var);
    }

    public static m2 d(m2 m2Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            m2Var = null;
        }
        return new n2(m2Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final void e(CoroutineContext coroutineContext) {
        f(coroutineContext, null);
    }

    public static final void f(@qd.l CoroutineContext coroutineContext, @qd.m CancellationException cancellationException) {
        m2 m2Var = (m2) coroutineContext.e(m2.Z1);
        if (m2Var != null) {
            m2Var.d(cancellationException);
        }
    }

    public static final void g(@qd.l m2 m2Var, @qd.l String str, @qd.m Throwable th) {
        m2Var.d(v1.a(str, th));
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ boolean h(CoroutineContext coroutineContext, Throwable th) throws Throwable {
        CoroutineContext.Element elementE = coroutineContext.e(m2.Z1);
        s2 s2Var = elementE instanceof s2 ? (s2) elementE : null;
        if (s2Var == null) {
            return false;
        }
        s2Var.I0(D(th, s2Var));
        return true;
    }

    public static void i(CoroutineContext coroutineContext, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        f(coroutineContext, cancellationException);
    }

    public static void j(m2 m2Var, String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        g(m2Var, str, th);
    }

    public static /* synthetic */ boolean k(CoroutineContext coroutineContext, Throwable th, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            th = null;
        }
        return h(coroutineContext, th);
    }

    @qd.m
    public static final Object l(@qd.l m2 m2Var, @qd.l Continuation<? super Unit> continuation) {
        m2.a.b(m2Var, null, 1, null);
        Object objO0 = m2Var.o0(continuation);
        return objO0 == CoroutineSingletons.COROUTINE_SUSPENDED ? objO0 : Unit.f107790a;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final void m(CoroutineContext coroutineContext) {
        o(coroutineContext, null);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ void n(CoroutineContext coroutineContext, Throwable th) throws Throwable {
        m2 m2Var = (m2) coroutineContext.e(m2.Z1);
        if (m2Var == null) {
            return;
        }
        for (m2 m2Var2 : m2Var.b0()) {
            s2 s2Var = m2Var2 instanceof s2 ? (s2) m2Var2 : null;
            if (s2Var != null) {
                s2Var.I0(D(th, m2Var));
            }
        }
    }

    public static final void o(@qd.l CoroutineContext coroutineContext, @qd.m CancellationException cancellationException) {
        Sequence<m2> sequenceB0;
        m2 m2Var = (m2) coroutineContext.e(m2.Z1);
        if (m2Var == null || (sequenceB0 = m2Var.b0()) == null) {
            return;
        }
        Iterator it = sequenceB0.iterator();
        while (it.hasNext()) {
            ((m2) it.next()).d(cancellationException);
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final void p(m2 m2Var) {
        r(m2Var, null);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ void q(m2 m2Var, Throwable th) throws Throwable {
        for (m2 m2Var2 : m2Var.b0()) {
            s2 s2Var = m2Var2 instanceof s2 ? (s2) m2Var2 : null;
            if (s2Var != null) {
                s2Var.I0(D(th, m2Var));
            }
        }
    }

    public static final void r(@qd.l m2 m2Var, @qd.m CancellationException cancellationException) {
        Iterator it = m2Var.b0().iterator();
        while (it.hasNext()) {
            ((m2) it.next()).d(cancellationException);
        }
    }

    public static /* synthetic */ void s(CoroutineContext coroutineContext, Throwable th, int i10, Object obj) throws Throwable {
        if ((i10 & 1) != 0) {
            th = null;
        }
        n(coroutineContext, th);
    }

    public static void t(CoroutineContext coroutineContext, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        o(coroutineContext, cancellationException);
    }

    public static /* synthetic */ void u(m2 m2Var, Throwable th, int i10, Object obj) throws Throwable {
        if ((i10 & 1) != 0) {
            th = null;
        }
        q(m2Var, th);
    }

    public static void v(m2 m2Var, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        r(m2Var, cancellationException);
    }

    @qd.l
    public static final m1 w(@qd.l m2 m2Var, @qd.l m1 m1Var) {
        return B(m2Var, false, new o1(m1Var), 1, null);
    }

    public static final void x(@qd.l CoroutineContext coroutineContext) {
        m2 m2Var = (m2) coroutineContext.e(m2.Z1);
        if (m2Var != null) {
            y(m2Var);
        }
    }

    public static final void y(@qd.l m2 m2Var) {
        if (!m2Var.isActive()) {
            throw m2Var.f0();
        }
    }

    @qd.l
    public static final m2 z(@qd.l CoroutineContext coroutineContext) {
        m2 m2Var = (m2) coroutineContext.e(m2.Z1);
        if (m2Var != null) {
            return m2Var;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + coroutineContext).toString());
    }
}