package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Throttler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\bJ\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u0016\u0010\n\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0016\u0010\u000b\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0016\u0010\f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR\u0017\u0010%\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010*\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lokio/e1;", "", "", "allocatedUntil", "<init>", "(J)V", "()V", "i", "(J)J", "f", "bytesPerSecond", "waitByteCount", "maxByteCount", "", "d", "(JJJ)V", "byteCount", "l", "now", "a", "(JJ)J", "Lokio/c1;", "source", "k", "(Lokio/c1;)Lokio/c1;", "Lokio/a1;", "sink", "j", "(Lokio/a1;)Lokio/a1;", "J", "b", "c", "Ljava/util/concurrent/locks/ReentrantLock;", "e", "Ljava/util/concurrent/locks/ReentrantLock;", "h", "()Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/Condition;", "Ljava/util/concurrent/locks/Condition;", "g", "()Ljava/util/concurrent/locks/Condition;", "condition", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f115736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f115737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f115738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f115739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final ReentrantLock f115740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Condition f115741f;

    /* JADX INFO: compiled from: Throttler.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"okio/e1$a", "Lokio/x;", "Lokio/l;", "source", "", "byteCount", "", "m3", "(Lokio/l;J)V", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a extends x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e1 f115742b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(a1 a1Var, e1 e1Var) {
            super(a1Var);
            this.f115742b = e1Var;
        }

        @Override // okio.x, okio.a1
        public void m3(@qd.l l source, long j10) throws IOException {
            Intrinsics.p(source, "source");
            while (j10 > 0) {
                try {
                    long jL = this.f115742b.l(j10);
                    super.m3(source, jL);
                    j10 -= jL;
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    throw new InterruptedIOException("interrupted");
                }
            }
        }
    }

    /* JADX INFO: compiled from: Throttler.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"okio/e1$b", "Lokio/y;", "Lokio/l;", "sink", "", "byteCount", "D4", "(Lokio/l;J)J", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b extends y {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e1 f115743b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(c1 c1Var, e1 e1Var) {
            super(c1Var);
            this.f115743b = e1Var;
        }

        @Override // okio.y, okio.c1
        public long D4(@qd.l l sink, long j10) throws InterruptedIOException {
            Intrinsics.p(sink, "sink");
            try {
                return super.D4(sink, this.f115743b.l(j10));
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException("interrupted");
            }
        }
    }

    public e1(long j10) {
        this.f115736a = j10;
        this.f115738c = PlaybackStateCompat.ACTION_PLAY_FROM_URI;
        this.f115739d = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f115740e = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        Intrinsics.o(conditionNewCondition, "newCondition(...)");
        this.f115741f = conditionNewCondition;
    }

    public static /* synthetic */ void e(e1 e1Var, long j10, long j11, long j12, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j11 = e1Var.f115738c;
        }
        long j13 = j11;
        if ((i10 & 4) != 0) {
            j12 = e1Var.f115739d;
        }
        e1Var.d(j10, j13, j12);
    }

    private final long f(long j10) {
        return (j10 * androidx.media3.common.z.f49248k) / this.f115737b;
    }

    private final long i(long j10) {
        return (j10 * this.f115737b) / androidx.media3.common.z.f49248k;
    }

    public final long a(long j10, long j11) {
        if (this.f115737b == 0) {
            return j11;
        }
        long jMax = Math.max(this.f115736a - j10, 0L);
        long jI = this.f115739d - i(jMax);
        if (jI >= j11) {
            this.f115736a = j10 + jMax + f(j11);
            return j11;
        }
        long j12 = this.f115738c;
        if (jI >= j12) {
            this.f115736a = j10 + f(this.f115739d);
            return jI;
        }
        long jMin = Math.min(j12, j11);
        long jF = jMax + f(jMin - this.f115739d);
        if (jF != 0) {
            return -jF;
        }
        this.f115736a = j10 + f(this.f115739d);
        return jMin;
    }

    @JvmOverloads
    public final void b(long j10) {
        e(this, j10, 0L, 0L, 6, null);
    }

    @JvmOverloads
    public final void c(long j10, long j11) {
        e(this, j10, j11, 0L, 4, null);
    }

    @JvmOverloads
    public final void d(long j10, long j11, long j12) {
        ReentrantLock reentrantLock = this.f115740e;
        reentrantLock.lock();
        try {
            if (j10 < 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (j11 <= 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (j12 < j11) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this.f115737b = j10;
            this.f115738c = j11;
            this.f115739d = j12;
            this.f115741f.signalAll();
            Unit unit = Unit.f107790a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @qd.l
    public final Condition g() {
        return this.f115741f;
    }

    @qd.l
    public final ReentrantLock h() {
        return this.f115740e;
    }

    @qd.l
    public final a1 j(@qd.l a1 sink) {
        Intrinsics.p(sink, "sink");
        return new a(sink, this);
    }

    @qd.l
    public final c1 k(@qd.l c1 source) {
        Intrinsics.p(source, "source");
        return new b(source, this);
    }

    public final long l(long j10) {
        if (j10 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        ReentrantLock reentrantLock = this.f115740e;
        reentrantLock.lock();
        while (true) {
            try {
                long jA = a(System.nanoTime(), j10);
                if (jA >= 0) {
                    return jA;
                }
                this.f115741f.awaitNanos(-jA);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public e1() {
        this(System.nanoTime());
    }
}