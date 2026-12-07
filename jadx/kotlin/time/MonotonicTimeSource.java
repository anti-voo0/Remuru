package kotlin.time;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.time.TimeSource;
import qd.l;

/* JADX INFO: compiled from: MonoTimeSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.3")
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016¨\u0006\u0018"}, d2 = {"Lkotlin/time/MonotonicTimeSource;", "Lkotlin/time/TimeSource$WithComparableMarks;", "<init>", "()V", "", "f", "()J", "", "toString", "()Ljava/lang/String;", "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "e", "timeMark", "Lkotlin/time/Duration;", "d", "(J)J", "one", "another", "c", "(JJ)J", "duration", "b", "J", "zero", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MonotonicTimeSource implements TimeSource.WithComparableMarks {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    public static final MonotonicTimeSource f108897b = new MonotonicTimeSource();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f108898c = System.nanoTime();

    private MonotonicTimeSource() {
    }

    private final long f() {
        return System.nanoTime() - f108898c;
    }

    @Override // kotlin.time.TimeSource.WithComparableMarks, kotlin.time.TimeSource
    public ComparableTimeMark a() {
        return TimeSource.Monotonic.ValueTimeMark.d(f());
    }

    public final long b(long j10, long j11) {
        return LongSaturatedMathKt.d(j10, DurationUnit.NANOSECONDS, j11);
    }

    public final long c(long j10, long j11) {
        return LongSaturatedMathKt.h(j10, j11, DurationUnit.NANOSECONDS);
    }

    public final long d(long j10) {
        return LongSaturatedMathKt.f(f(), j10, DurationUnit.NANOSECONDS);
    }

    public long e() {
        return f();
    }

    @l
    public String toString() {
        return "TimeSource(System.nanoTime())";
    }

    @Override // kotlin.time.TimeSource
    public TimeMark a() {
        return TimeSource.Monotonic.ValueTimeMark.d(f());
    }
}