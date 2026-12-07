package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.j0;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableIntervalRange.java */
/* JADX INFO: loaded from: classes7.dex */
public final class v1 extends io.reactivex.l<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.j0 f100287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f100288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f100289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f100290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f100291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final TimeUnit f100292f;

    /* JADX INFO: compiled from: FlowableIntervalRange.java */
    static final class a extends AtomicLong implements org.reactivestreams.w, Runnable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f100293e = -2809475196591179431L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super Long> f100294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f100295b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f100296c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f100297d = new AtomicReference<>();

        a(org.reactivestreams.v<? super Long> vVar, long j10, long j11) {
            this.f100294a = vVar;
            this.f100296c = j10;
            this.f100295b = j11;
        }

        public void a(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this.f100297d, cVar);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            io.reactivex.internal.disposables.d.a(this.f100297d);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this, j10);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            io.reactivex.disposables.c cVar = this.f100297d.get();
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (cVar != dVar) {
                long j10 = get();
                if (j10 == 0) {
                    this.f100294a.onError(new MissingBackpressureException(android.support.v4.media.session.b.a(new StringBuilder("Can't deliver value "), this.f100296c, " due to lack of requests")));
                    io.reactivex.internal.disposables.d.a(this.f100297d);
                    return;
                }
                long j11 = this.f100296c;
                this.f100294a.onNext(Long.valueOf(j11));
                if (j11 == this.f100295b) {
                    if (this.f100297d.get() != dVar) {
                        this.f100294a.onComplete();
                    }
                    io.reactivex.internal.disposables.d.a(this.f100297d);
                } else {
                    this.f100296c = j11 + 1;
                    if (j10 != Long.MAX_VALUE) {
                        decrementAndGet();
                    }
                }
            }
        }
    }

    public v1(long j10, long j11, long j12, long j13, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        this.f100290d = j12;
        this.f100291e = j13;
        this.f100292f = timeUnit;
        this.f100287a = j0Var;
        this.f100288b = j10;
        this.f100289c = j11;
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
        a aVar = new a(vVar, this.f100288b, this.f100289c);
        vVar.onSubscribe(aVar);
        io.reactivex.j0 j0Var = this.f100287a;
        if (!(j0Var instanceof io.reactivex.internal.schedulers.s)) {
            aVar.a(j0Var.h(aVar, this.f100290d, this.f100291e, this.f100292f));
            return;
        }
        j0.c cVarD = j0Var.d();
        aVar.a(cVarD);
        cVarD.d(aVar, this.f100290d, this.f100291e, this.f100292f);
    }
}