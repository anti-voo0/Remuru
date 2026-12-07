package com.google.common.util.concurrent;

import com.google.common.collect.g6;
import com.google.common.collect.mb;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;

/* JADX INFO: compiled from: AggregateFuture.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
@com.google.common.annotations.b
abstract class u<InputT, OutputT> extends v<OutputT> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final s1 f85138h = new s1(u.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @z5.b
    @tb.a
    private g6<? extends t1<? extends InputT>> f85139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f85140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f85141g;

    /* JADX INFO: compiled from: AggregateFuture.java */
    enum a {
        OUTPUT_FUTURE_DONE,
        ALL_INPUT_FUTURES_PROCESSED
    }

    u(g6<? extends t1<? extends InputT>> futures, boolean allMustSucceed, boolean collectsValues) {
        super(futures.size());
        this.f85139e = futures;
        this.f85140f = allMustSucceed;
        this.f85141g = collectsValues;
    }

    private static boolean j(Set<Throwable> seen, Throwable param) {
        while (param != null) {
            if (!seen.add(param)) {
                return false;
            }
            param = param.getCause();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void l(int index, Future<? extends InputT> future) {
        try {
            k(index, d3.f(future));
        } catch (ExecutionException e10) {
            o(e10.getCause());
        } catch (Throwable th) {
            o(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(@tb.a g6<? extends Future<? extends InputT>> futuresIfNeedToCollectAtCompletion) {
        int iF = f();
        com.google.common.base.j0.h0(iF >= 0, "Less than 0 remaining futures");
        if (iF == 0) {
            s(futuresIfNeedToCollectAtCompletion);
        }
    }

    private void o(Throwable throwable) {
        throwable.getClass();
        if (this.f85140f && !setException(throwable) && j(g(), throwable)) {
            q(throwable);
        } else if (throwable instanceof Error) {
            q(throwable);
        }
    }

    private static void q(Throwable throwable) {
        f85138h.a().log(Level.SEVERE, throwable instanceof Error ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", throwable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(int index, t1<? extends InputT> future) {
        try {
            if (future.isCancelled()) {
                this.f85139e = null;
                cancel(false);
            } else {
                l(index, future);
            }
            m(null);
        } catch (Throwable th) {
            m(null);
            throw th;
        }
    }

    private void s(@tb.a g6<? extends Future<? extends InputT>> futuresIfNeedToCollectAtCompletion) {
        if (futuresIfNeedToCollectAtCompletion != null) {
            mb it = futuresIfNeedToCollectAtCompletion.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                Future<? extends InputT> future = (Future) it.next();
                if (!future.isCancelled()) {
                    l(i10, future);
                }
                i10++;
            }
        }
        e();
        n();
        t(a.ALL_INPUT_FUTURES_PROCESSED);
    }

    @Override // com.google.common.util.concurrent.f
    protected final void afterDone() {
        super.afterDone();
        g6<? extends t1<? extends InputT>> g6Var = this.f85139e;
        t(a.OUTPUT_FUTURE_DONE);
        if (isCancelled() && (g6Var != null)) {
            boolean zWasInterrupted = wasInterrupted();
            mb it = g6Var.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(zWasInterrupted);
            }
        }
    }

    @Override // com.google.common.util.concurrent.v
    final void d(Set<Throwable> seen) {
        seen.getClass();
        if (isCancelled()) {
            return;
        }
        Throwable thTryInternalFastPathGetFailure = tryInternalFastPathGetFailure();
        Objects.requireNonNull(thTryInternalFastPathGetFailure);
        j(seen, thTryInternalFastPathGetFailure);
    }

    abstract void k(int index, @d2 InputT returnValue);

    abstract void n();

    final void p() {
        Objects.requireNonNull(this.f85139e);
        if (this.f85139e.isEmpty()) {
            n();
            return;
        }
        if (!this.f85140f) {
            final g6<? extends t1<? extends InputT>> g6Var = this.f85141g ? this.f85139e : null;
            Runnable runnable = new Runnable() { // from class: com.google.common.util.concurrent.t
                @Override // java.lang.Runnable
                public final void run() {
                    this.f85135a.m(g6Var);
                }
            };
            mb it = this.f85139e.iterator();
            while (it.hasNext()) {
                t1 t1Var = (t1) it.next();
                if (t1Var.isDone()) {
                    m(g6Var);
                } else {
                    t1Var.addListener(runnable, m0.INSTANCE);
                }
            }
            return;
        }
        mb it2 = this.f85139e.iterator();
        final int i10 = 0;
        while (it2.hasNext()) {
            final t1<? extends InputT> t1Var2 = (t1) it2.next();
            int i11 = i10 + 1;
            if (t1Var2.isDone()) {
                r(i10, t1Var2);
            } else {
                t1Var2.addListener(new Runnable() { // from class: com.google.common.util.concurrent.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f85114a.r(i10, t1Var2);
                    }
                }, m0.INSTANCE);
            }
            i10 = i11;
        }
    }

    @Override // com.google.common.util.concurrent.f
    @tb.a
    protected final String pendingToString() {
        g6<? extends t1<? extends InputT>> g6Var = this.f85139e;
        if (g6Var == null) {
            return super.pendingToString();
        }
        return "futures=" + g6Var;
    }

    @y5.g
    @y5.r
    void t(a reason) {
        reason.getClass();
        this.f85139e = null;
    }
}