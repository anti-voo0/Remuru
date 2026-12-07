package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a6\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0080\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a:\u0010\u0019\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00102\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0080\b¢\u0006\u0004\b\u0019\u0010\u001a\u001a/\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001c*\u0006\u0012\u0002\b\u00030\u00172\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001a\u0010 \u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001c*\u00020\u001fH\u0080\u0010¢\u0006\u0004\b \u0010!\"\u0014\u0010%\u001a\u00020\"8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010$\"\u001a\u0010(\u001a\u0004\u0018\u00010\"*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lkotlinx/coroutines/r0;", "Lkotlin/coroutines/CoroutineContext;", "context", "k", "(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;", "addedContext", "j", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;", "", "h", "(Lkotlin/coroutines/CoroutineContext;)Z", "originalContext", "appendContext", "isNewCoroutine", "d", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Z)Lkotlin/coroutines/CoroutineContext;", "T", "", "countOrElement", "Lkotlin/Function0;", "block", "o", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lkotlin/coroutines/Continuation;", "continuation", "n", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "oldValue", "Lkotlinx/coroutines/y3;", "m", "(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Lkotlinx/coroutines/y3;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "l", "(Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)Lkotlinx/coroutines/y3;", "", "a", "Ljava/lang/String;", "DEBUG_THREAD_NAME_SEPARATOR", "g", "(Lkotlin/coroutines/CoroutineContext;)Ljava/lang/String;", "coroutineName", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f110526a = " @";

    private static final CoroutineContext d(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, final boolean z10) {
        boolean zH = h(coroutineContext);
        boolean zH2 = h(coroutineContext2);
        if (!zH && !zH2) {
            return coroutineContext.P(coroutineContext2);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f108336a = coroutineContext2;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f108033a;
        CoroutineContext coroutineContext3 = (CoroutineContext) coroutineContext.k(emptyCoroutineContext, new Function2() { // from class: kotlinx.coroutines.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return k0.e(objectRef, z10, (CoroutineContext) obj, (CoroutineContext.Element) obj2);
            }
        });
        if (zH2) {
            objectRef.f108336a = ((CoroutineContext) objectRef.f108336a).k(emptyCoroutineContext, new j0());
        }
        return coroutineContext3.P((CoroutineContext) objectRef.f108336a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoroutineContext e(Ref.ObjectRef objectRef, boolean z10, CoroutineContext coroutineContext, CoroutineContext.Element element) {
        if (!(element instanceof f0)) {
            return coroutineContext.P(element);
        }
        CoroutineContext.Element elementE = ((CoroutineContext) objectRef.f108336a).e(element.getKey());
        if (elementE == null) {
            return coroutineContext.P(z10 ? ((f0) element).C() : (f0) element);
        }
        objectRef.f108336a = ((CoroutineContext) objectRef.f108336a).a(element.getKey());
        return coroutineContext.P(((f0) element).t(elementE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoroutineContext f(CoroutineContext coroutineContext, CoroutineContext.Element element) {
        return element instanceof f0 ? coroutineContext.P(((f0) element).C()) : coroutineContext.P(element);
    }

    @qd.m
    public static final String g(@qd.l CoroutineContext coroutineContext) {
        return null;
    }

    private static final boolean h(CoroutineContext coroutineContext) {
        return ((Boolean) coroutineContext.k(Boolean.FALSE, new h0())).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(boolean z10, CoroutineContext.Element element) {
        return z10 || (element instanceof f0);
    }

    @h2
    @qd.l
    public static final CoroutineContext j(@qd.l CoroutineContext coroutineContext, @qd.l CoroutineContext coroutineContext2) {
        return !h(coroutineContext2) ? coroutineContext.P(coroutineContext2) : d(coroutineContext, coroutineContext2, false);
    }

    @qd.l
    @a2
    public static final CoroutineContext k(@qd.l r0 r0Var, @qd.l CoroutineContext coroutineContext) {
        CoroutineContext coroutineContextD = d(r0Var.getCoroutineContext(), coroutineContext, true);
        return (coroutineContextD == j1.a() || coroutineContextD.e(ContinuationInterceptor.X1) != null) ? coroutineContextD : coroutineContextD.P(j1.a());
    }

    @qd.m
    public static final y3<?> l(@qd.l CoroutineStackFrame coroutineStackFrame) {
        while (!(coroutineStackFrame instanceof f1) && (coroutineStackFrame = coroutineStackFrame.getCallerFrame()) != null) {
            if (coroutineStackFrame instanceof y3) {
                return (y3) coroutineStackFrame;
            }
        }
        return null;
    }

    @qd.m
    public static final y3<?> m(@qd.l Continuation<?> continuation, @qd.l CoroutineContext coroutineContext, @qd.m Object obj) {
        if (!(continuation instanceof CoroutineStackFrame) || coroutineContext.e(z3.f110859a) == null) {
            return null;
        }
        y3<?> y3VarL = l((CoroutineStackFrame) continuation);
        if (y3VarL != null) {
            y3VarL.g2(coroutineContext, obj);
        }
        return y3VarL;
    }

    public static final <T> T n(@qd.l Continuation<?> continuation, @qd.m Object obj, @qd.l Function0<? extends T> function0) {
        CoroutineContext context = continuation.getContext();
        Object objI = kotlinx.coroutines.internal.g1.i(context, obj);
        y3<?> y3VarM = objI != kotlinx.coroutines.internal.g1.f110438a ? m(continuation, context, objI) : null;
        try {
            T t10 = (T) function0.invoke();
            if (y3VarM != null && !y3VarM.f2()) {
                return t10;
            }
            kotlinx.coroutines.internal.g1.f(context, objI);
            return t10;
        } catch (Throwable th) {
            if (y3VarM == null || y3VarM.f2()) {
                kotlinx.coroutines.internal.g1.f(context, objI);
            }
            throw th;
        }
    }

    public static final <T> T o(@qd.l CoroutineContext coroutineContext, @qd.m Object obj, @qd.l Function0<? extends T> function0) {
        Object objI = kotlinx.coroutines.internal.g1.i(coroutineContext, obj);
        try {
            return (T) function0.invoke();
        } finally {
            kotlinx.coroutines.internal.g1.f(coroutineContext, objI);
        }
    }
}