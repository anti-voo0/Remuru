package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AsyncTimeout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\b\u0016\u0018\u0000 +2\u00020\u0001:\u0002,\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u0015\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001a\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b \u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006-"}, d2 = {"Lokio/j;", "Lokio/f1;", "<init>", "()V", "", "now", "D", "(J)J", "", "A", "", "B", "()Z", "b", "G", "Lokio/a1;", "sink", "E", "(Lokio/a1;)Lokio/a1;", "Lokio/c1;", "source", "F", "(Lokio/c1;)Lokio/c1;", "T", "Lkotlin/Function0;", "block", "H", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Ljava/io/IOException;", "cause", "u", "(Ljava/io/IOException;)Ljava/io/IOException;", "C", "", "g", "I", "state", "h", "Lokio/j;", "next", "i", "J", "timeoutAt", "j", "a", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAsyncTimeout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncTimeout.kt\nokio/AsyncTimeout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,382:1\n1#2:383\n*E\n"})
public class j extends f1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final a f115872j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final ReentrantLock f115873k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final Condition f115874l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f115875m = 65536;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f115876n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f115877o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f115878p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f115879q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f115880r = 2;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f115881s = 3;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.m
    private static j f115882t;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f115883g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private j f115884h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f115885i;

    /* JADX INFO: compiled from: AsyncTimeout.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\"\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010#\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010 R\u0014\u0010$\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lokio/j$a;", "", "<init>", "()V", "Lokio/j;", "node", "", "timeoutNanos", "", "hasDeadline", "", "f", "(Lokio/j;JZ)V", "g", "(Lokio/j;)V", "c", "()Lokio/j;", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "e", "()Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/Condition;", "condition", "Ljava/util/concurrent/locks/Condition;", "d", "()Ljava/util/concurrent/locks/Condition;", "IDLE_TIMEOUT_MILLIS", "J", "IDLE_TIMEOUT_NANOS", "", "STATE_CANCELED", "I", "STATE_IDLE", "STATE_IN_QUEUE", "STATE_TIMED_OUT", "TIMEOUT_WRITE_SIZE", "head", "Lokio/j;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void f(j jVar, long j10, boolean z10) {
            if (j.f115882t == null) {
                j.f115882t = new j();
                new b().start();
            }
            long jNanoTime = System.nanoTime();
            if (j10 != 0 && z10) {
                jVar.f115885i = Math.min(j10, jVar.f() - jNanoTime) + jNanoTime;
            } else if (j10 != 0) {
                jVar.f115885i = j10 + jNanoTime;
            } else {
                if (!z10) {
                    throw new AssertionError();
                }
                jVar.f115885i = jVar.f();
            }
            long jV = j.v(jVar, jNanoTime);
            j jVar2 = j.f115882t;
            Intrinsics.m(jVar2);
            while (jVar2.f115884h != null) {
                j jVar3 = jVar2.f115884h;
                Intrinsics.m(jVar3);
                if (jV < j.v(jVar3, jNanoTime)) {
                    break;
                }
                jVar2 = jVar2.f115884h;
                Intrinsics.m(jVar2);
            }
            jVar.f115884h = jVar2.f115884h;
            jVar2.f115884h = jVar;
            if (jVar2 == j.f115882t) {
                j.f115874l.signal();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void g(j jVar) {
            for (j jVar2 = j.f115882t; jVar2 != null; jVar2 = jVar2.f115884h) {
                if (jVar2.f115884h == jVar) {
                    jVar2.f115884h = jVar.f115884h;
                    jVar.f115884h = null;
                    return;
                }
            }
            throw new IllegalStateException("node was not found in the queue");
        }

        @qd.m
        public final j c() throws InterruptedException {
            j jVar = j.f115882t;
            Intrinsics.m(jVar);
            j jVar2 = jVar.f115884h;
            if (jVar2 == null) {
                long jNanoTime = System.nanoTime();
                j.f115874l.await(j.f115876n, TimeUnit.MILLISECONDS);
                j jVar3 = j.f115882t;
                Intrinsics.m(jVar3);
                if (jVar3.f115884h != null || System.nanoTime() - jNanoTime < j.f115877o) {
                    return null;
                }
                return j.f115882t;
            }
            long jV = j.v(jVar2, System.nanoTime());
            if (jV > 0) {
                j.f115874l.await(jV, TimeUnit.NANOSECONDS);
                return null;
            }
            j jVar4 = j.f115882t;
            Intrinsics.m(jVar4);
            jVar4.f115884h = jVar2.f115884h;
            jVar2.f115884h = null;
            jVar2.f115883g = 2;
            return jVar2;
        }

        @qd.l
        public final Condition d() {
            return j.f115874l;
        }

        @qd.l
        public final ReentrantLock e() {
            return j.f115873k;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: AsyncTimeout.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"Lokio/j$b;", "Ljava/lang/Thread;", "<init>", "()V", "", "run", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ReentrantLock reentrantLock;
            j jVarC;
            while (true) {
                try {
                    j.f115872j.getClass();
                    reentrantLock = j.f115873k;
                    reentrantLock.lock();
                    try {
                        jVarC = j.f115872j.c();
                    } finally {
                        reentrantLock.unlock();
                    }
                } catch (InterruptedException unused) {
                }
                if (jVarC == j.f115882t) {
                    a unused2 = j.f115872j;
                    j.f115882t = null;
                    return;
                } else {
                    Unit unit = Unit.f107790a;
                    reentrantLock.unlock();
                    if (jVarC != null) {
                        jVarC.G();
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: AsyncTimeout.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"okio/j$c", "Lokio/a1;", "Lokio/l;", "source", "", "byteCount", "", "m3", "(Lokio/l;J)V", "flush", "()V", "close", "Lokio/j;", "a", "()Lokio/j;", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAsyncTimeout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncTimeout.kt\nokio/AsyncTimeout$sink$1\n+ 2 AsyncTimeout.kt\nokio/AsyncTimeout\n*L\n1#1,382:1\n171#2,11:383\n171#2,11:394\n171#2,11:405\n*S KotlinDebug\n*F\n+ 1 AsyncTimeout.kt\nokio/AsyncTimeout$sink$1\n*L\n127#1:383,11\n133#1:394,11\n137#1:405,11\n*E\n"})
    public static final class c implements a1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a1 f115887b;

        c(a1 a1Var) {
            this.f115887b = a1Var;
        }

        @Override // okio.a1
        public f1 I() {
            return j.this;
        }

        @qd.l
        public j a() {
            return j.this;
        }

        @Override // okio.a1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            j jVar = j.this;
            a1 a1Var = this.f115887b;
            jVar.A();
            try {
                a1Var.close();
                Unit unit = Unit.f107790a;
                if (jVar.B()) {
                    throw jVar.C(null);
                }
            } catch (IOException e10) {
                if (!jVar.B()) {
                    throw e10;
                }
                throw jVar.C(e10);
            } finally {
                jVar.B();
            }
        }

        @Override // okio.a1, java.io.Flushable
        public void flush() throws IOException {
            j jVar = j.this;
            a1 a1Var = this.f115887b;
            jVar.A();
            try {
                a1Var.flush();
                Unit unit = Unit.f107790a;
                if (jVar.B()) {
                    throw jVar.C(null);
                }
            } catch (IOException e10) {
                if (!jVar.B()) {
                    throw e10;
                }
                throw jVar.C(e10);
            } finally {
                jVar.B();
            }
        }

        @Override // okio.a1
        public void m3(@qd.l l source, long j10) throws IOException {
            Intrinsics.p(source, "source");
            i.e(source.size(), 0L, j10);
            while (true) {
                long j11 = 0;
                if (j10 <= 0) {
                    return;
                }
                x0 x0Var = source.f115892a;
                Intrinsics.m(x0Var);
                while (true) {
                    if (j11 >= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                        break;
                    }
                    j11 += (long) (x0Var.f115989c - x0Var.f115988b);
                    if (j11 >= j10) {
                        j11 = j10;
                        break;
                    } else {
                        x0Var = x0Var.f115992f;
                        Intrinsics.m(x0Var);
                    }
                }
                j jVar = j.this;
                a1 a1Var = this.f115887b;
                jVar.A();
                try {
                    try {
                        a1Var.m3(source, j11);
                        Unit unit = Unit.f107790a;
                        if (jVar.B()) {
                            throw jVar.C(null);
                        }
                        j10 -= j11;
                    } catch (IOException e10) {
                        if (!jVar.B()) {
                            throw e10;
                        }
                        throw jVar.C(e10);
                    }
                } catch (Throwable th) {
                    jVar.B();
                    throw th;
                }
            }
        }

        @qd.l
        public String toString() {
            return "AsyncTimeout.sink(" + this.f115887b + ')';
        }
    }

    /* JADX INFO: compiled from: AsyncTimeout.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"okio/j$d", "Lokio/c1;", "Lokio/l;", "sink", "", "byteCount", "D4", "(Lokio/l;J)J", "", "close", "()V", "Lokio/j;", "a", "()Lokio/j;", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAsyncTimeout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncTimeout.kt\nokio/AsyncTimeout$source$1\n+ 2 AsyncTimeout.kt\nokio/AsyncTimeout\n*L\n1#1,382:1\n171#2,11:383\n171#2,11:394\n*S KotlinDebug\n*F\n+ 1 AsyncTimeout.kt\nokio/AsyncTimeout$source$1\n*L\n153#1:383,11\n157#1:394,11\n*E\n"})
    public static final class d implements c1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1 f115889b;

        d(c1 c1Var) {
            this.f115889b = c1Var;
        }

        @Override // okio.c1
        public long D4(@qd.l l sink, long j10) throws IOException {
            Intrinsics.p(sink, "sink");
            j jVar = j.this;
            c1 c1Var = this.f115889b;
            jVar.A();
            try {
                long jD4 = c1Var.D4(sink, j10);
                if (jVar.B()) {
                    throw jVar.C(null);
                }
                return jD4;
            } catch (IOException e10) {
                if (jVar.B()) {
                    throw jVar.C(e10);
                }
                throw e10;
            } finally {
                jVar.B();
            }
        }

        @Override // okio.c1
        public f1 I() {
            return j.this;
        }

        @qd.l
        public j a() {
            return j.this;
        }

        @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            j jVar = j.this;
            c1 c1Var = this.f115889b;
            jVar.A();
            try {
                c1Var.close();
                Unit unit = Unit.f107790a;
                if (jVar.B()) {
                    throw jVar.C(null);
                }
            } catch (IOException e10) {
                if (!jVar.B()) {
                    throw e10;
                }
                throw jVar.C(e10);
            } finally {
                jVar.B();
            }
        }

        @qd.l
        public String toString() {
            return "AsyncTimeout.source(" + this.f115889b + ')';
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f115873k = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        Intrinsics.o(conditionNewCondition, "newCondition(...)");
        f115874l = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f115876n = millis;
        f115877o = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    private final long D(long j10) {
        return this.f115885i - j10;
    }

    public static final long v(j jVar, long j10) {
        return jVar.f115885i - j10;
    }

    public final void A() {
        long jL = l();
        boolean zH = h();
        if (jL != 0 || zH) {
            ReentrantLock reentrantLock = f115873k;
            reentrantLock.lock();
            try {
                if (this.f115883g != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f115883g = 1;
                f115872j.f(this, jL, zH);
                Unit unit = Unit.f107790a;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public final boolean B() {
        ReentrantLock reentrantLock = f115873k;
        reentrantLock.lock();
        try {
            int i10 = this.f115883g;
            this.f115883g = 0;
            if (i10 != 1) {
                return i10 == 2;
            }
            f115872j.g(this);
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    @qd.l
    protected IOException C(@qd.m IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    @qd.l
    public final a1 E(@qd.l a1 sink) {
        Intrinsics.p(sink, "sink");
        return new c(sink);
    }

    @qd.l
    public final c1 F(@qd.l c1 source) {
        Intrinsics.p(source, "source");
        return new d(source);
    }

    protected void G() {
    }

    public final <T> T H(@qd.l Function0<? extends T> block) throws IOException {
        Intrinsics.p(block, "block");
        A();
        try {
            T tInvoke = block.invoke();
            if (B()) {
                throw C(null);
            }
            return tInvoke;
        } catch (IOException e10) {
            if (B()) {
                throw C(e10);
            }
            throw e10;
        } finally {
            B();
        }
    }

    @Override // okio.f1
    public void b() {
        super.b();
        ReentrantLock reentrantLock = f115873k;
        reentrantLock.lock();
        try {
            if (this.f115883g == 1) {
                f115872j.g(this);
                this.f115883g = 3;
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @qd.l
    @PublishedApi
    public final IOException u(@qd.m IOException iOException) {
        return C(iOException);
    }
}