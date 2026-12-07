package androidx.work;

import androidx.annotation.c1;
import androidx.work.d;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.z1;

/* JADX INFO: compiled from: Configuration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 H2\u00020\u0001:\u0003\u0007\r\u0012B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0018\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0007\u0010\u0017R\u0017\u0010\u001e\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010#\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0017\u0010)\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001f\u0010/\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b\u001a\u0010.R\u001f\u00102\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*8\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u0010.R\u001f\u00106\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010*8\u0006¢\u0006\f\n\u0004\b4\u0010-\u001a\u0004\b5\u0010.R\u001f\u00108\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010*8\u0006¢\u0006\f\n\u0004\b'\u0010-\u001a\u0004\b7\u0010.R\u0019\u0010<\u001a\u0004\u0018\u0001098\u0006¢\u0006\f\n\u0004\b1\u0010:\u001a\u0004\b\u0012\u0010;R\u0017\u0010@\u001a\u00020=8G¢\u0006\f\n\u0004\b\u0013\u0010>\u001a\u0004\b4\u0010?R\u0017\u0010B\u001a\u00020=8\u0006¢\u0006\f\n\u0004\bA\u0010>\u001a\u0004\b0\u0010?R\u0017\u0010C\u001a\u00020=8\u0006¢\u0006\f\n\u0004\b\u000f\u0010>\u001a\u0004\b%\u0010?R\u0017\u0010D\u001a\u00020=8\u0006¢\u0006\f\n\u0004\b7\u0010>\u001a\u0004\b\r\u0010?R\u0017\u0010E\u001a\u00020=8G¢\u0006\f\n\u0004\b\u001c\u0010>\u001a\u0004\b,\u0010?R\u0017\u0010J\u001a\u00020F8G¢\u0006\f\n\u0004\b5\u0010G\u001a\u0004\bH\u0010IR \u0010N\u001a\u00020F8GX\u0087\u0004¢\u0006\u0012\n\u0004\bK\u0010G\u0012\u0004\bL\u0010M\u001a\u0004\bK\u0010IR\u0017\u0010R\u001a\u00020O8G¢\u0006\f\n\u0004\bL\u0010P\u001a\u0004\bA\u0010Q¨\u0006S"}, d2 = {"Landroidx/work/c;", "", "Landroidx/work/c$a;", "builder", "<init>", "(Landroidx/work/c$a;)V", "Ljava/util/concurrent/Executor;", "a", "Ljava/util/concurrent/Executor;", "d", "()Ljava/util/concurrent/Executor;", "executor", "Lkotlin/coroutines/CoroutineContext;", "b", "Lkotlin/coroutines/CoroutineContext;", "o", "()Lkotlin/coroutines/CoroutineContext;", "workerCoroutineContext", "c", "m", "taskExecutor", "Landroidx/work/b;", "Landroidx/work/b;", "()Landroidx/work/b;", "clock", "Landroidx/work/e1;", "e", "Landroidx/work/e1;", "q", "()Landroidx/work/e1;", "workerFactory", "Landroidx/work/t;", "f", "Landroidx/work/t;", "()Landroidx/work/t;", "inputMergerFactory", "Landroidx/work/t0;", "g", "Landroidx/work/t0;", "k", "()Landroidx/work/t0;", "runnableScheduler", "Landroidx/core/util/e;", "", "h", "Landroidx/core/util/e;", "()Landroidx/core/util/e;", "initializationExceptionHandler", "i", "l", "schedulingExceptionHandler", "Landroidx/work/d1;", "j", "r", "workerInitializationExceptionHandler", "p", "workerExecutionExceptionHandler", "", "Ljava/lang/String;", "()Ljava/lang/String;", "defaultProcessName", "", "I", "()I", "minimumLoggingLevel", "n", "minJobSchedulerId", "maxJobSchedulerId", "contentUriTriggerWorkersLimit", "maxSchedulerLimit", "", "Z", "u", "()Z", "isUsingDefaultTaskExecutor", "s", "t", "()V", "isMarkingJobsAsImportantWhileForeground", "Landroidx/work/w0;", "Landroidx/work/w0;", "()Landroidx/work/w0;", "tracer", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    public static final b f64906u = new b();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f64907v = 20;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Executor f64908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final CoroutineContext f64909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Executor f64910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.work.b f64911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final e1 f64912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final t f64913f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final t0 f64914g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final androidx.core.util.e<Throwable> f64915h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private final androidx.core.util.e<Throwable> f64916i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private final androidx.core.util.e<d1> f64917j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private final androidx.core.util.e<d1> f64918k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private final String f64919l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f64920m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f64921n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f64922o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f64923p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f64924q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f64925r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f64926s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final w0 f64927t;

    /* JADX INFO: compiled from: Configuration.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/work/c$b;", "", "<init>", "()V", "", "MIN_SCHEDULER_LIMIT", "I", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: renamed from: androidx.work.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Configuration.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Landroidx/work/c$c;", "", "Landroidx/work/c;", "a", "()Landroidx/work/c;", "workManagerConfiguration", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface InterfaceC0641c {
        @qd.l
        c a();
    }

    public c(@qd.l a builder) {
        Intrinsics.p(builder, "builder");
        CoroutineContext coroutineContextQ = builder.q();
        Executor executorE = builder.e();
        if (executorE == null) {
            executorE = coroutineContextQ != null ? d.d(coroutineContextQ) : null;
            if (executorE == null) {
                executorE = d.e(false);
            }
        }
        this.f64908a = executorE;
        this.f64909b = coroutineContextQ == null ? builder.e() != null ? z1.c(executorE) : kotlinx.coroutines.j1.a() : coroutineContextQ;
        this.f64925r = builder.o() == null;
        Executor executorO = builder.o();
        this.f64910c = executorO == null ? d.e(true) : executorO;
        androidx.work.b bVarB = builder.b();
        this.f64911d = bVarB == null ? new v0() : bVarB;
        e1 e1VarS = builder.s();
        this.f64912e = e1VarS == null ? j.f65913a : e1VarS;
        t tVarG = builder.g();
        this.f64913f = tVarG == null ? g0.f65034a : tVarG;
        t0 t0VarM = builder.m();
        this.f64914g = t0VarM == null ? new androidx.work.impl.e() : t0VarM;
        this.f64920m = builder.h();
        this.f64921n = builder.l();
        this.f64922o = builder.j();
        this.f64924q = builder.k();
        this.f64915h = builder.f();
        this.f64916i = builder.n();
        this.f64917j = builder.t();
        this.f64918k = builder.r();
        this.f64919l = builder.d();
        this.f64923p = builder.c();
        this.f64926s = builder.i();
        w0 w0VarP = builder.p();
        this.f64927t = w0VarP == null ? new d.b() : w0VarP;
    }

    @p
    public static /* synthetic */ void t() {
    }

    @qd.l
    public final androidx.work.b a() {
        return this.f64911d;
    }

    public final int b() {
        return this.f64923p;
    }

    @qd.m
    public final String c() {
        return this.f64919l;
    }

    @qd.l
    public final Executor d() {
        return this.f64908a;
    }

    @qd.m
    public final androidx.core.util.e<Throwable> e() {
        return this.f64915h;
    }

    @qd.l
    public final t f() {
        return this.f64913f;
    }

    public final int g() {
        return this.f64922o;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.g0(from = 20, to = 50)
    public final int h() {
        return this.f64924q;
    }

    public final int i() {
        return this.f64921n;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final int j() {
        return this.f64920m;
    }

    @qd.l
    public final t0 k() {
        return this.f64914g;
    }

    @qd.m
    public final androidx.core.util.e<Throwable> l() {
        return this.f64916i;
    }

    @qd.l
    public final Executor m() {
        return this.f64910c;
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final w0 n() {
        return this.f64927t;
    }

    @qd.l
    public final CoroutineContext o() {
        return this.f64909b;
    }

    @qd.m
    public final androidx.core.util.e<d1> p() {
        return this.f64918k;
    }

    @qd.l
    public final e1 q() {
        return this.f64912e;
    }

    @qd.m
    public final androidx.core.util.e<d1> r() {
        return this.f64917j;
    }

    @p
    public final boolean s() {
        return this.f64926s;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final boolean u() {
        return this.f64925r;
    }

    /* JADX INFO: compiled from: Configuration.kt */
    @Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bQ\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0012J\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010 \u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u001d¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u001d¢\u0006\u0004\b&\u0010$J\u0015\u0010(\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u001d¢\u0006\u0004\b(\u0010$J\u0015\u0010+\u001a\u00020\u00002\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u001b\u00100\u001a\u00020\u00002\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b0\u00101J\u001b\u00103\u001a\u00020\u00002\f\u00102\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b3\u00101J\u001b\u00106\u001a\u00020\u00002\f\u00105\u001a\b\u0012\u0004\u0012\u0002040-¢\u0006\u0004\b6\u00101J\u001b\u00107\u001a\u00020\u00002\f\u00105\u001a\b\u0012\u0004\u0012\u0002040-¢\u0006\u0004\b7\u00101J\u0015\u0010:\u001a\u00020\u00002\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u00020\u00002\u0006\u0010=\u001a\u00020<H\u0007¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\u00002\u0006\u0010A\u001a\u00020@H\u0007¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u0004¢\u0006\u0004\bD\u0010ER$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bD\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010Q\u001a\u0004\u0018\u00010\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R$\u0010\u0017\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bG\u0010F\u001a\u0004\b^\u0010H\"\u0004\b_\u0010JR$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bK\u0010b\"\u0004\bc\u0010dR$\u0010*\u001a\u0004\u0018\u00010)8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bZ\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR*\u0010o\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\b`\u0010l\"\u0004\bm\u0010nR*\u00102\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bp\u0010k\u001a\u0004\bq\u0010l\"\u0004\br\u0010nR*\u0010v\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010-8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bs\u0010k\u001a\u0004\bt\u0010l\"\u0004\bu\u0010nR*\u0010z\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010-8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bw\u0010k\u001a\u0004\bx\u0010l\"\u0004\by\u0010nR%\u0010\u0080\u0001\u001a\u0004\u0018\u0001088\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b{\u0010|\u001a\u0004\bX\u0010}\"\u0004\b~\u0010\u007fR&\u0010'\u001a\u00020\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bf\u0010\u0081\u0001\u001a\u0005\bj\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R&\u0010\u001e\u001a\u00020\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bq\u0010\u0081\u0001\u001a\u0005\b{\u0010\u0082\u0001\"\u0006\b\u0085\u0001\u0010\u0084\u0001R&\u0010\u001f\u001a\u00020\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b^\u0010\u0081\u0001\u001a\u0005\bs\u0010\u0082\u0001\"\u0006\b\u0086\u0001\u0010\u0084\u0001R'\u0010\"\u001a\u00020\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0087\u0001\u0010\u0081\u0001\u001a\u0005\bw\u0010\u0082\u0001\"\u0006\b\u0088\u0001\u0010\u0084\u0001R&\u0010%\u001a\u00020\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bM\u0010\u0081\u0001\u001a\u0005\bR\u0010\u0082\u0001\"\u0006\b\u0089\u0001\u0010\u0084\u0001R&\u0010\u008c\u0001\u001a\u00020<8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0004\bx\u00107\u001a\u0005\bp\u0010\u008a\u0001\"\u0006\b\u0081\u0001\u0010\u008b\u0001R)\u0010A\u001a\u0004\u0018\u00010@8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bT\u0010\u008d\u0001\u001a\u0006\b\u0087\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001¨\u0006\u0091\u0001"}, d2 = {"Landroidx/work/c$a;", "", "<init>", "()V", "Landroidx/work/c;", "configuration", "(Landroidx/work/c;)V", "Landroidx/work/e1;", "workerFactory", "b0", "(Landroidx/work/e1;)Landroidx/work/c$a;", "Landroidx/work/t;", "inputMergerFactory", "E", "(Landroidx/work/t;)Landroidx/work/c$a;", "Ljava/util/concurrent/Executor;", "executor", "A", "(Ljava/util/concurrent/Executor;)Landroidx/work/c$a;", "Lkotlin/coroutines/CoroutineContext;", "context", "Y", "(Lkotlin/coroutines/CoroutineContext;)Landroidx/work/c$a;", "taskExecutor", "T", "Landroidx/work/b;", "clock", "u", "(Landroidx/work/b;)Landroidx/work/c$a;", "", "minJobSchedulerId", "maxJobSchedulerId", "G", "(II)Landroidx/work/c$a;", "maxSchedulerLimit", "L", "(I)Landroidx/work/c$a;", "contentUriTriggerWorkersLimit", "w", "loggingLevel", "O", "Landroidx/work/t0;", "runnableScheduler", "P", "(Landroidx/work/t0;)Landroidx/work/c$a;", "Landroidx/core/util/e;", "", "exceptionHandler", "C", "(Landroidx/core/util/e;)Landroidx/work/c$a;", "schedulingExceptionHandler", "R", "Landroidx/work/d1;", "workerExceptionHandler", "d0", "Z", "", "processName", "y", "(Ljava/lang/String;)Landroidx/work/c$a;", "", "markAsImportant", "J", "(Z)Landroidx/work/c$a;", "Landroidx/work/w0;", "tracer", "V", "(Landroidx/work/w0;)Landroidx/work/c$a;", "a", "()Landroidx/work/c;", "Ljava/util/concurrent/Executor;", "e", "()Ljava/util/concurrent/Executor;", "B", "(Ljava/util/concurrent/Executor;)V", "b", "Lkotlin/coroutines/CoroutineContext;", "q", "()Lkotlin/coroutines/CoroutineContext;", "X", "(Lkotlin/coroutines/CoroutineContext;)V", "workerContext", "c", "Landroidx/work/e1;", "s", "()Landroidx/work/e1;", "c0", "(Landroidx/work/e1;)V", "d", "Landroidx/work/t;", "g", "()Landroidx/work/t;", "F", "(Landroidx/work/t;)V", "o", "U", "f", "Landroidx/work/b;", "()Landroidx/work/b;", "v", "(Landroidx/work/b;)V", "Landroidx/work/t0;", "m", "()Landroidx/work/t0;", "Q", "(Landroidx/work/t0;)V", "h", "Landroidx/core/util/e;", "()Landroidx/core/util/e;", "D", "(Landroidx/core/util/e;)V", "initializationExceptionHandler", "i", "n", "S", "j", "t", "e0", "workerInitializationExceptionHandler", "k", "r", "a0", "workerExecutionExceptionHandler", "l", "Ljava/lang/String;", "()Ljava/lang/String;", "z", "(Ljava/lang/String;)V", "defaultProcessName", "I", "()I", "H", "(I)V", "N", "K", "p", "M", "x", "()Z", "(Z)V", "markJobsAsImportantWhileForeground", "Landroidx/work/w0;", "()Landroidx/work/w0;", "W", "(Landroidx/work/w0;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private Executor f64928a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private CoroutineContext f64929b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private e1 f64930c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private t f64931d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        private Executor f64932e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        private androidx.work.b f64933f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.m
        private t0 f64934g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.m
        private androidx.core.util.e<Throwable> f64935h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.m
        private androidx.core.util.e<Throwable> f64936i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.m
        private androidx.core.util.e<d1> f64937j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.m
        private androidx.core.util.e<d1> f64938k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @qd.m
        private String f64939l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f64940m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f64941n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f64942o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f64943p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f64944q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f64945r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        @qd.m
        private w0 f64946s;

        public a() {
            this.f64940m = 4;
            this.f64942o = Integer.MAX_VALUE;
            this.f64943p = 20;
            this.f64944q = 8;
            this.f64945r = true;
        }

        @qd.l
        public final a A(@qd.l Executor executor) {
            Intrinsics.p(executor, "executor");
            this.f64928a = executor;
            return this;
        }

        public final void B(@qd.m Executor executor) {
            this.f64928a = executor;
        }

        @qd.l
        public final a C(@qd.l androidx.core.util.e<Throwable> exceptionHandler) {
            Intrinsics.p(exceptionHandler, "exceptionHandler");
            this.f64935h = exceptionHandler;
            return this;
        }

        public final void D(@qd.m androidx.core.util.e<Throwable> eVar) {
            this.f64935h = eVar;
        }

        @qd.l
        public final a E(@qd.l t inputMergerFactory) {
            Intrinsics.p(inputMergerFactory, "inputMergerFactory");
            this.f64931d = inputMergerFactory;
            return this;
        }

        public final void F(@qd.m t tVar) {
            this.f64931d = tVar;
        }

        @qd.l
        public final a G(int i10, int i11) {
            if (i11 - i10 < 1000) {
                throw new IllegalArgumentException("WorkManager needs a range of at least 1000 job ids.");
            }
            this.f64941n = i10;
            this.f64942o = i11;
            return this;
        }

        public final void H(int i10) {
            this.f64940m = i10;
        }

        public final void I(boolean z10) {
            this.f64945r = z10;
        }

        @qd.l
        @p
        public final a J(boolean z10) {
            this.f64945r = z10;
            return this;
        }

        public final void K(int i10) {
            this.f64942o = i10;
        }

        @qd.l
        public final a L(int i10) {
            if (i10 < 20) {
                throw new IllegalArgumentException("WorkManager needs to be able to schedule at least 20 jobs in JobScheduler.");
            }
            this.f64943p = Math.min(i10, 50);
            return this;
        }

        public final void M(int i10) {
            this.f64943p = i10;
        }

        public final void N(int i10) {
            this.f64941n = i10;
        }

        @qd.l
        public final a O(int i10) {
            this.f64940m = i10;
            return this;
        }

        @qd.l
        public final a P(@qd.l t0 runnableScheduler) {
            Intrinsics.p(runnableScheduler, "runnableScheduler");
            this.f64934g = runnableScheduler;
            return this;
        }

        public final void Q(@qd.m t0 t0Var) {
            this.f64934g = t0Var;
        }

        @qd.l
        public final a R(@qd.l androidx.core.util.e<Throwable> schedulingExceptionHandler) {
            Intrinsics.p(schedulingExceptionHandler, "schedulingExceptionHandler");
            this.f64936i = schedulingExceptionHandler;
            return this;
        }

        public final void S(@qd.m androidx.core.util.e<Throwable> eVar) {
            this.f64936i = eVar;
        }

        @qd.l
        public final a T(@qd.l Executor taskExecutor) {
            Intrinsics.p(taskExecutor, "taskExecutor");
            this.f64932e = taskExecutor;
            return this;
        }

        public final void U(@qd.m Executor executor) {
            this.f64932e = executor;
        }

        @qd.l
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public final a V(@qd.l w0 tracer) {
            Intrinsics.p(tracer, "tracer");
            this.f64946s = tracer;
            return this;
        }

        public final void W(@qd.m w0 w0Var) {
            this.f64946s = w0Var;
        }

        public final void X(@qd.m CoroutineContext coroutineContext) {
            this.f64929b = coroutineContext;
        }

        @qd.l
        public final a Y(@qd.l CoroutineContext context) {
            Intrinsics.p(context, "context");
            this.f64929b = context;
            return this;
        }

        @qd.l
        public final a Z(@qd.l androidx.core.util.e<d1> workerExceptionHandler) {
            Intrinsics.p(workerExceptionHandler, "workerExceptionHandler");
            this.f64938k = workerExceptionHandler;
            return this;
        }

        @qd.l
        public final c a() {
            return new c(this);
        }

        public final void a0(@qd.m androidx.core.util.e<d1> eVar) {
            this.f64938k = eVar;
        }

        @qd.m
        public final androidx.work.b b() {
            return this.f64933f;
        }

        @qd.l
        public final a b0(@qd.l e1 workerFactory) {
            Intrinsics.p(workerFactory, "workerFactory");
            this.f64930c = workerFactory;
            return this;
        }

        public final int c() {
            return this.f64944q;
        }

        public final void c0(@qd.m e1 e1Var) {
            this.f64930c = e1Var;
        }

        @qd.m
        public final String d() {
            return this.f64939l;
        }

        @qd.l
        public final a d0(@qd.l androidx.core.util.e<d1> workerExceptionHandler) {
            Intrinsics.p(workerExceptionHandler, "workerExceptionHandler");
            this.f64937j = workerExceptionHandler;
            return this;
        }

        @qd.m
        public final Executor e() {
            return this.f64928a;
        }

        public final void e0(@qd.m androidx.core.util.e<d1> eVar) {
            this.f64937j = eVar;
        }

        @qd.m
        public final androidx.core.util.e<Throwable> f() {
            return this.f64935h;
        }

        @qd.m
        public final t g() {
            return this.f64931d;
        }

        public final int h() {
            return this.f64940m;
        }

        public final boolean i() {
            return this.f64945r;
        }

        public final int j() {
            return this.f64942o;
        }

        public final int k() {
            return this.f64943p;
        }

        public final int l() {
            return this.f64941n;
        }

        @qd.m
        public final t0 m() {
            return this.f64934g;
        }

        @qd.m
        public final androidx.core.util.e<Throwable> n() {
            return this.f64936i;
        }

        @qd.m
        public final Executor o() {
            return this.f64932e;
        }

        @qd.m
        public final w0 p() {
            return this.f64946s;
        }

        @qd.m
        public final CoroutineContext q() {
            return this.f64929b;
        }

        @qd.m
        public final androidx.core.util.e<d1> r() {
            return this.f64938k;
        }

        @qd.m
        public final e1 s() {
            return this.f64930c;
        }

        @qd.m
        public final androidx.core.util.e<d1> t() {
            return this.f64937j;
        }

        @qd.l
        public final a u(@qd.l androidx.work.b clock) {
            Intrinsics.p(clock, "clock");
            this.f64933f = clock;
            return this;
        }

        public final void v(@qd.m androidx.work.b bVar) {
            this.f64933f = bVar;
        }

        @qd.l
        public final a w(int i10) {
            this.f64944q = Math.max(i10, 0);
            return this;
        }

        public final void x(int i10) {
            this.f64944q = i10;
        }

        @qd.l
        public final a y(@qd.l String processName) {
            Intrinsics.p(processName, "processName");
            this.f64939l = processName;
            return this;
        }

        public final void z(@qd.m String str) {
            this.f64939l = str;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public a(@qd.l c configuration) {
            Intrinsics.p(configuration, "configuration");
            this.f64940m = 4;
            this.f64942o = Integer.MAX_VALUE;
            this.f64943p = 20;
            this.f64944q = 8;
            this.f64945r = true;
            this.f64928a = configuration.d();
            this.f64930c = configuration.q();
            this.f64931d = configuration.f();
            this.f64932e = configuration.m();
            this.f64933f = configuration.a();
            this.f64940m = configuration.j();
            this.f64941n = configuration.i();
            this.f64942o = configuration.g();
            this.f64943p = configuration.h();
            this.f64934g = configuration.k();
            this.f64935h = configuration.e();
            this.f64936i = configuration.l();
            this.f64937j = configuration.r();
            this.f64938k = configuration.p();
            this.f64939l = configuration.c();
            this.f64944q = configuration.b();
            this.f64945r = configuration.s();
            this.f64946s = configuration.n();
        }
    }
}