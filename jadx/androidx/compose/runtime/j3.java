package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Effects.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B8\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R5\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0002\b\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0006\u0012\u0002\b\u00030\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Landroidx/compose/runtime/j3;", "Landroidx/compose/runtime/f7;", "Lkotlinx/coroutines/n0;", "Lkotlin/coroutines/CoroutineContext;", "parentCoroutineContext", "Lkotlin/Function2;", "Lkotlinx/coroutines/r0;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "task", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)V", "j", "()V", "w", "q", "context", "", "exception", "L", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "a", "Lkotlin/coroutines/CoroutineContext;", "b", "Lkotlin/jvm/functions/Function2;", "c", "Lkotlinx/coroutines/r0;", "scope", "Lkotlinx/coroutines/m2;", "d", "Lkotlinx/coroutines/m2;", "job", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "key", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class j3 implements f7, kotlinx.coroutines.n0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f30804e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final CoroutineContext f30805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> f30806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f30807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.m2 f30808d;

    /* JADX WARN: Multi-variable type inference failed */
    public j3(@qd.l CoroutineContext coroutineContext, @qd.l Function2<? super kotlinx.coroutines.r0, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.f30805a = coroutineContext;
        this.f30806b = function2;
        CoroutineContext coroutineContextP = coroutineContext.P(this);
        this.f30807c = kotlinx.coroutines.s0.a(androidx.compose.runtime.tooling.h.f31399b ? coroutineContextP.P(k3.f30829d) : coroutineContextP);
    }

    @Override // kotlinx.coroutines.n0
    public void L(@qd.l CoroutineContext coroutineContext, @qd.l Throwable th) throws Throwable {
        androidx.compose.runtime.tooling.n nVar = (androidx.compose.runtime.tooling.n) coroutineContext.e(androidx.compose.runtime.tooling.n.f31414b);
        if (nVar != null) {
            nVar.j(th, this);
        }
        kotlinx.coroutines.n0 n0Var = (kotlinx.coroutines.n0) this.f30805a.e(kotlinx.coroutines.n0.Y1);
        if (n0Var == null) {
            throw th;
        }
        n0Var.L(coroutineContext, th);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @qd.l
    public CoroutineContext P(@qd.l CoroutineContext coroutineContext) {
        return CoroutineContext.Element.DefaultImpls.d(this, coroutineContext);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @qd.l
    public CoroutineContext a(@qd.l CoroutineContext.Key<?> key) {
        return CoroutineContext.Element.DefaultImpls.c(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @qd.m
    public <E extends CoroutineContext.Element> E e(@qd.l CoroutineContext.Key<E> key) {
        return (E) CoroutineContext.Element.DefaultImpls.b(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @qd.l
    public CoroutineContext.Key<?> getKey() {
        return kotlinx.coroutines.n0.Y1;
    }

    @Override // androidx.compose.runtime.f7
    public void j() {
        kotlinx.coroutines.m2 m2Var = this.f30808d;
        if (m2Var != null) {
            kotlinx.coroutines.q2.j(m2Var, "Old job was still running!", null, 2, null);
        }
        this.f30808d = kotlinx.coroutines.k.f(this.f30807c, null, null, this.f30806b, 3, null);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <R> R k(R r10, @qd.l Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) CoroutineContext.Element.DefaultImpls.a(this, r10, function2);
    }

    @Override // androidx.compose.runtime.f7
    public void q() {
        kotlinx.coroutines.m2 m2Var = this.f30808d;
        if (m2Var != null) {
            m2Var.d(new m3());
        }
        this.f30808d = null;
    }

    @Override // androidx.compose.runtime.f7
    public void w() {
        kotlinx.coroutines.m2 m2Var = this.f30808d;
        if (m2Var != null) {
            m2Var.d(new m3());
        }
        this.f30808d = null;
    }
}