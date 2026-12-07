package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: AbstractCoroutine.kt */
/* JADX INFO: loaded from: classes7.dex */
@h2
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u0005B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0004¢\u0006\u0004\b\u001b\u0010\u0010J\u001b\u0010\u001e\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c¢\u0006\u0004\b\u001e\u0010\u0010J\u0019\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001f\u0010\u0010J\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0011H\u0000¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0016H\u0010¢\u0006\u0004\b#\u0010\u0018JL\u0010+\u001a\u00020\u000e\"\u0004\b\u0001\u0010$2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00028\u00012'\u0010*\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00190(¢\u0006\u0002\b)¢\u0006\u0004\b+\u0010,R\u001d\u00103\u001a\u00020\u00068\u0006¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b1\u00102\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00100R\u0014\u00106\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00068"}, d2 = {"Lkotlinx/coroutines/a;", "T", "Lkotlinx/coroutines/s2;", "Lkotlinx/coroutines/m2;", "Lkotlin/coroutines/Continuation;", "Lkotlinx/coroutines/r0;", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "", "initParentJob", "active", "<init>", "(Lkotlin/coroutines/CoroutineContext;ZZ)V", "value", "", "d2", "(Ljava/lang/Object;)V", "", "cause", "handled", "c2", "(Ljava/lang/Throwable;Z)V", "", "L0", "()Ljava/lang/String;", "", "state", "G1", "Lkotlin/Result;", "result", "resumeWith", "a2", "exception", "m1", "(Ljava/lang/Throwable;)V", "y1", "R", "Lkotlinx/coroutines/t0;", "start", "receiver", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "block", "e2", "(Lkotlinx/coroutines/t0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "c", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "b2", "()V", "context", "getCoroutineContext", "coroutineContext", "isActive", "()Z", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class a<T> extends s2 implements m2, Continuation<T>, r0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final CoroutineContext f108931c;

    public a(@qd.l CoroutineContext coroutineContext, boolean z10, boolean z11) {
        super(z11);
        if (z10) {
            n1((m2) coroutineContext.e(m2.Z1));
        }
        this.f108931c = coroutineContext.P(this);
    }

    public static /* synthetic */ void b2() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.s2
    protected final void G1(@qd.m Object obj) {
        if (!(obj instanceof c0)) {
            d2(obj);
        } else {
            c0 c0Var = (c0) obj;
            c2(c0Var.f108955a, c0Var.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.s2
    @qd.l
    public String L0() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    protected void a2(@qd.m Object obj) {
        C0(obj);
    }

    protected void c2(@qd.l Throwable th, boolean z10) {
    }

    protected void d2(T t10) {
    }

    public final <R> void e2(@qd.l t0 t0Var, R r10, @qd.l Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2) {
        t0Var.c(function2, r10, this);
    }

    @Override // kotlin.coroutines.Continuation
    @qd.l
    public final CoroutineContext getContext() {
        return this.f108931c;
    }

    @Override // kotlinx.coroutines.r0
    @qd.l
    public CoroutineContext getCoroutineContext() {
        return this.f108931c;
    }

    @Override // kotlinx.coroutines.s2, kotlinx.coroutines.m2
    public boolean isActive() {
        return super.isActive();
    }

    @Override // kotlinx.coroutines.s2
    public final void m1(@qd.l Throwable th) {
        o0.b(this.f108931c, th);
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(@qd.l Object obj) {
        Object objX1 = x1(e0.b(obj));
        if (objX1 == t2.f110791b) {
            return;
        }
        a2(objX1);
    }

    @Override // kotlinx.coroutines.s2
    @qd.l
    public String y1() {
        return super.y1();
    }
}