package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;
import kotlin.time.DurationUnitKt;

/* JADX INFO: compiled from: Timeout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 \u00142\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\tJ\u000f\u0010\u0015\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b \u0010!J/\u0010&\u001a\u00028\u0000\"\u0004\b\u0000\u0010\"2\u0006\u0010#\u001a\u00020\u00002\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$H\u0086\bø\u0001\u0000¢\u0006\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010(R\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010*R\u0016\u0010+\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010,\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006."}, d2 = {"Lokio/f1;", "", "<init>", "()V", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "k", "(JLjava/util/concurrent/TimeUnit;)Lokio/f1;", "l", "()J", "", "h", "()Z", "f", "deadlineNanoTime", "g", "(J)Lokio/f1;", "duration", "e", "d", "()Lokio/f1;", "c", "", "j", "b", "Ljava/util/concurrent/locks/Condition;", "condition", "a", "(Ljava/util/concurrent/locks/Condition;)V", "monitor", "m", "(Ljava/lang/Object;)V", "T", "other", "Lkotlin/Function0;", "block", "i", "(Lokio/f1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Z", "hasDeadline", "J", "timeoutNanos", "Ljava/lang/Object;", "cancelMark", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimeout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Timeout.kt\nokio/Timeout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,358:1\n1#2:359\n*E\n"})
public class f1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final b f115746e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final f1 f115747f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f115748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f115749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f115750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private volatile Object f115751d;

    /* JADX INFO: compiled from: Timeout.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"okio/f1$a", "Lokio/f1;", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "k", "(JLjava/util/concurrent/TimeUnit;)Lokio/f1;", "deadlineNanoTime", "g", "(J)Lokio/f1;", "", "j", "()V", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a extends f1 {
        a() {
        }

        @Override // okio.f1
        @qd.l
        public f1 g(long j10) {
            return this;
        }

        @Override // okio.f1
        public void j() {
        }

        @Override // okio.f1
        @qd.l
        public f1 k(long j10, @qd.l TimeUnit unit) {
            Intrinsics.p(unit, "unit");
            return this;
        }
    }

    /* JADX INFO: compiled from: Timeout.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\r\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, d2 = {"Lokio/f1$b;", "", "<init>", "()V", "Lokio/f1;", "", "timeout", "Lkotlin/time/DurationUnit;", "unit", "b", "(Lokio/f1;JLkotlin/time/DurationUnit;)Lokio/f1;", "Lkotlin/time/Duration;", "duration", "c", "(Lokio/f1;J)Lokio/f1;", "aNanos", "bNanos", "a", "(JJ)J", "NONE", "Lokio/f1;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public final long a(long j10, long j11) {
            return (j10 != 0 && (j11 == 0 || j10 < j11)) ? j10 : j11;
        }

        @qd.l
        public final f1 b(@qd.l f1 f1Var, long j10, @qd.l DurationUnit unit) {
            Intrinsics.p(f1Var, "<this>");
            Intrinsics.p(unit, "unit");
            return f1Var.k(j10, DurationUnitKt.e(unit));
        }

        @qd.l
        public final f1 c(@qd.l f1 timeout, long j10) {
            Intrinsics.p(timeout, "$this$timeout");
            return timeout.k(Duration.w(j10), TimeUnit.NANOSECONDS);
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public void a(@qd.l Condition condition) throws InterruptedIOException {
        Intrinsics.p(condition, "condition");
        try {
            boolean zH = h();
            long jL = l();
            if (!zH && jL == 0) {
                condition.await();
                return;
            }
            if (zH && jL != 0) {
                jL = Math.min(jL, f() - System.nanoTime());
            } else if (zH) {
                jL = f() - System.nanoTime();
            }
            if (jL <= 0) {
                throw new InterruptedIOException("timeout");
            }
            Object obj = this.f115751d;
            if (condition.awaitNanos(jL) <= 0 && this.f115751d == obj) {
                throw new InterruptedIOException("timeout");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    public void b() {
        this.f115751d = new Object();
    }

    @qd.l
    public f1 c() {
        this.f115748a = false;
        return this;
    }

    @qd.l
    public f1 d() {
        this.f115750c = 0L;
        return this;
    }

    @qd.l
    public final f1 e(long j10, @qd.l TimeUnit unit) {
        Intrinsics.p(unit, "unit");
        if (j10 <= 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("duration <= 0: ", j10).toString());
        }
        return g(unit.toNanos(j10) + System.nanoTime());
    }

    public long f() {
        if (this.f115748a) {
            return this.f115749b;
        }
        throw new IllegalStateException("No deadline");
    }

    @qd.l
    public f1 g(long j10) {
        this.f115748a = true;
        this.f115749b = j10;
        return this;
    }

    public boolean h() {
        return this.f115748a;
    }

    public final <T> T i(@qd.l f1 other, @qd.l Function0<? extends T> block) {
        Intrinsics.p(other, "other");
        Intrinsics.p(block, "block");
        long jL = l();
        long jA = f115746e.a(other.l(), l());
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        k(jA, timeUnit);
        if (!h()) {
            if (other.h()) {
                g(other.f());
            }
            try {
                T tInvoke = block.invoke();
                k(jL, timeUnit);
                if (other.h()) {
                    c();
                }
                return tInvoke;
            } catch (Throwable th) {
                k(jL, TimeUnit.NANOSECONDS);
                if (other.h()) {
                    c();
                }
                throw th;
            }
        }
        long jF = f();
        if (other.h()) {
            g(Math.min(f(), other.f()));
        }
        try {
            T tInvoke2 = block.invoke();
            k(jL, timeUnit);
            if (other.h()) {
                g(jF);
            }
            return tInvoke2;
        } catch (Throwable th2) {
            k(jL, TimeUnit.NANOSECONDS);
            if (other.h()) {
                g(jF);
            }
            throw th2;
        }
    }

    public void j() throws IOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f115748a && this.f115749b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    @qd.l
    public f1 k(long j10, @qd.l TimeUnit unit) {
        Intrinsics.p(unit, "unit");
        if (j10 < 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("timeout < 0: ", j10).toString());
        }
        this.f115750c = unit.toNanos(j10);
        return this;
    }

    public long l() {
        return this.f115750c;
    }

    public void m(@qd.l Object monitor) throws InterruptedIOException {
        Intrinsics.p(monitor, "monitor");
        try {
            boolean zH = h();
            long jL = l();
            if (!zH && jL == 0) {
                monitor.wait();
                return;
            }
            long jNanoTime = System.nanoTime();
            if (zH && jL != 0) {
                jL = Math.min(jL, f() - jNanoTime);
            } else if (zH) {
                jL = f() - jNanoTime;
            }
            if (jL <= 0) {
                throw new InterruptedIOException("timeout");
            }
            Object obj = this.f115751d;
            long j10 = jL / 1000000;
            monitor.wait(j10, (int) (jL - (1000000 * j10)));
            if (System.nanoTime() - jNanoTime >= jL && this.f115751d == obj) {
                throw new InterruptedIOException("timeout");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }
}