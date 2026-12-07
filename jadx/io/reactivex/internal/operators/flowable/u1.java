package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.j0;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableInterval.java */
/* JADX INFO: loaded from: classes7.dex */
public final class u1 extends io.reactivex.l<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.j0 f100229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f100230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f100231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final TimeUnit f100232d;

    /* JADX INFO: compiled from: FlowableInterval.java */
    static final class a extends AtomicLong implements org.reactivestreams.w, Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f100233d = -2809475196591179431L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super Long> f100234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f100235b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f100236c = new AtomicReference<>();

        a(org.reactivestreams.v<? super Long> vVar) {
            this.f100234a = vVar;
        }

        public void a(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this.f100236c, cVar);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            io.reactivex.internal.disposables.d.a(this.f100236c);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this, j10);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f100236c.get() != io.reactivex.internal.disposables.d.DISPOSED) {
                if (get() == 0) {
                    this.f100234a.onError(new MissingBackpressureException(android.support.v4.media.session.b.a(new StringBuilder("Can't deliver value "), this.f100235b, " due to lack of requests")));
                    io.reactivex.internal.disposables.d.a(this.f100236c);
                    return;
                }
                org.reactivestreams.v<? super Long> vVar = this.f100234a;
                long j10 = this.f100235b;
                this.f100235b = j10 + 1;
                vVar.onNext(Long.valueOf(j10));
                io.reactivex.internal.util.d.e(this, 1L);
            }
        }
    }

    public u1(long j10, long j11, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        this.f100230b = j10;
        this.f100231c = j11;
        this.f100232d = timeUnit;
        this.f100229a = j0Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super Long> vVar) {
        a aVar = new a(vVar);
        vVar.onSubscribe(aVar);
        io.reactivex.j0 j0Var = this.f100229a;
        if (!(j0Var instanceof io.reactivex.internal.schedulers.s)) {
            aVar.a(j0Var.h(aVar, this.f100230b, this.f100231c, this.f100232d));
            return;
        }
        j0.c cVarD = j0Var.d();
        aVar.a(cVarD);
        cVarD.d(aVar, this.f100230b, this.f100231c, this.f100232d);
    }
}