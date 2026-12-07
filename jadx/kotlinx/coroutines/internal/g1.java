package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n3;

/* JADX INFO: compiled from: ThreadContext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"*\u0010\u0014\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"2\u0010\u0017\u001a \u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00150\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013\"&\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00180\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013¨\u0006\u001b"}, d2 = {"Lkotlin/coroutines/CoroutineContext;", "context", "", "g", "(Lkotlin/coroutines/CoroutineContext;)Ljava/lang/Object;", "countOrElement", "i", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;", "oldState", "", "f", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "Lkotlinx/coroutines/internal/x0;", "a", "Lkotlinx/coroutines/internal/x0;", "NO_THREAD_ELEMENTS", "Lkotlin/Function2;", "Lkotlin/coroutines/CoroutineContext$Element;", "b", "Lkotlin/jvm/functions/Function2;", "countAll", "Lkotlinx/coroutines/n3;", "c", "findOne", "Lkotlinx/coroutines/internal/m1;", "d", "updateState", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final x0 f110438a = new x0("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final Function2<Object, CoroutineContext.Element, Object> f110439b = new d1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final Function2<n3<?>, CoroutineContext.Element, n3<?>> f110440c = new e1();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final Function2<m1, CoroutineContext.Element, m1> f110441d = new f1();

    public static /* synthetic */ m1 c(m1 m1Var, CoroutineContext.Element element) {
        h(m1Var, element);
        return m1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object obj, CoroutineContext.Element element) {
        if (!(element instanceof n3)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? element : Integer.valueOf(iIntValue + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n3<?> e(n3<?> n3Var, CoroutineContext.Element element) {
        if (n3Var != null) {
            return n3Var;
        }
        if (element instanceof n3) {
            return (n3) element;
        }
        return null;
    }

    public static final void f(@qd.l CoroutineContext coroutineContext, @qd.m Object obj) {
        if (obj == f110438a) {
            return;
        }
        if (obj instanceof m1) {
            ((m1) obj).b(coroutineContext);
            return;
        }
        Object objK = coroutineContext.k(null, f110440c);
        Intrinsics.n(objK, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((n3) objK).D(coroutineContext, obj);
    }

    @qd.l
    public static final Object g(@qd.l CoroutineContext coroutineContext) {
        Object objK = coroutineContext.k(0, f110439b);
        Intrinsics.m(objK);
        return objK;
    }

    private static final m1 h(m1 m1Var, CoroutineContext.Element element) {
        if (element instanceof n3) {
            n3<?> n3Var = (n3) element;
            m1Var.a(n3Var, n3Var.E0(m1Var.f110468a));
        }
        return m1Var;
    }

    @qd.m
    public static final Object i(@qd.l CoroutineContext coroutineContext, @qd.m Object obj) {
        if (obj == null) {
            obj = g(coroutineContext);
        }
        return obj == 0 ? f110438a : obj instanceof Integer ? coroutineContext.k(new m1(coroutineContext, ((Number) obj).intValue()), f110441d) : ((n3) obj).E0(coroutineContext);
    }
}