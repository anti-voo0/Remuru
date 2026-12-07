package kotlinx.coroutines.internal;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.h2;

/* JADX INFO: compiled from: NamedDispatcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\r\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ,\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\n\u0010\u0011\u001a\u00060\u000fj\u0002`\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u000fj\u0002`\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u000fj\u0002`\u0010H\u0017¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\bH\u0097A¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lkotlinx/coroutines/internal/m0;", "Lkotlinx/coroutines/m0;", "Lkotlinx/coroutines/b1;", "dispatcher", "", "name", "<init>", "(Lkotlinx/coroutines/m0;Ljava/lang/String;)V", "", "timeMillis", "Lkotlinx/coroutines/n;", "", "continuation", "c0", "(JLkotlinx/coroutines/n;)V", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/m1;", "l0", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/m1;", "", "H0", "(Lkotlin/coroutines/CoroutineContext;)Z", "q0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "w0", "toString", "()Ljava/lang/String;", "time", "delay", "(J)V", "d", "Lkotlinx/coroutines/m0;", "e", "Ljava/lang/String;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class m0 extends kotlinx.coroutines.m0 implements kotlinx.coroutines.b1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final /* synthetic */ kotlinx.coroutines.b1 f110465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.m0 f110466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final String f110467e;

    /* JADX WARN: Multi-variable type inference failed */
    public m0(@qd.l kotlinx.coroutines.m0 m0Var, @qd.l String str) {
        kotlinx.coroutines.b1 b1Var = m0Var instanceof kotlinx.coroutines.b1 ? (kotlinx.coroutines.b1) m0Var : null;
        this.f110465c = b1Var == null ? kotlinx.coroutines.y0.a() : b1Var;
        this.f110466d = m0Var;
        this.f110467e = str;
    }

    @Override // kotlinx.coroutines.m0
    public boolean H0(@qd.l CoroutineContext coroutineContext) {
        return this.f110466d.H0(coroutineContext);
    }

    @Override // kotlinx.coroutines.b1
    public void c0(long j10, @qd.l kotlinx.coroutines.n<? super Unit> nVar) {
        this.f110465c.c0(j10, nVar);
    }

    @Override // kotlinx.coroutines.b1
    @qd.l
    public kotlinx.coroutines.m1 l0(long j10, @qd.l Runnable runnable, @qd.l CoroutineContext coroutineContext) {
        return this.f110465c.l0(j10, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.b1
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    @qd.m
    public Object p0(long j10, @qd.l Continuation<? super Unit> continuation) {
        return this.f110465c.p0(j10, continuation);
    }

    @Override // kotlinx.coroutines.m0
    public void q0(@qd.l CoroutineContext coroutineContext, @qd.l Runnable runnable) {
        this.f110466d.q0(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.m0
    @qd.l
    public String toString() {
        return this.f110467e;
    }

    @Override // kotlinx.coroutines.m0
    @h2
    public void w0(@qd.l CoroutineContext coroutineContext, @qd.l Runnable runnable) {
        this.f110466d.w0(coroutineContext, runnable);
    }
}