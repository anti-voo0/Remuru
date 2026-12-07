package kotlin.time;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.ComparableTimeMark;
import qd.l;

/* JADX INFO: compiled from: TimeSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.9")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u0000 \u00032\u00020\u0001:\u0003\u0005\u0006\u0007J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"Lkotlin/time/TimeSource;", "", "Lkotlin/time/TimeMark;", "a", "()Lkotlin/time/TimeMark;", "WithComparableMarks", "Monotonic", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@WasExperimental(markerClass = {ExperimentalTime.class})
public interface TimeSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final Companion f108900a = Companion.f108901a;

    /* JADX INFO: compiled from: TimeSource.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/time/TimeSource$Companion;", "", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f108901a = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TimeSource.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lkotlin/time/TimeSource$Monotonic;", "Lkotlin/time/TimeSource$WithComparableMarks;", "<init>", "()V", "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "b", "()J", "", "toString", "()Ljava/lang/String;", "ValueTimeMark", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Monotonic implements WithComparableMarks {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        public static final Monotonic f108902b = new Monotonic();

        private Monotonic() {
        }

        @Override // kotlin.time.TimeSource.WithComparableMarks, kotlin.time.TimeSource
        public ComparableTimeMark a() {
            return ValueTimeMark.d(MonotonicTimeSource.f108897b.e());
        }

        public long b() {
            return MonotonicTimeSource.f108897b.e();
        }

        @l
        public String toString() {
            MonotonicTimeSource.f108897b.getClass();
            return "TimeSource(System.nanoTime())";
        }

        /* JADX INFO: compiled from: TimeSource.kt */
        @SinceKotlin(version = "1.9")
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001B\u0015\b\u0000\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0018\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0018\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0014\u0010\u000bJ\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b \u0010!\u0088\u0001\u0004\u0092\u0001\u00060\u0002j\u0002`\u0003¨\u0006\""}, d2 = {"Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "Lkotlin/time/ComparableTimeMark;", "", "Lkotlin/time/ValueTimeMarkReading;", "reading", "g", "(J)J", "Lkotlin/time/Duration;", "h", "duration", "s", "(JJ)J", "p", "", "l", "(J)Z", "k", "other", "q", "(JLkotlin/time/ComparableTimeMark;)J", "n", "", "e", "(JJ)I", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @JvmInline
        @WasExperimental(markerClass = {ExperimentalTime.class})
        public static final class ValueTimeMark implements ComparableTimeMark {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final long f108903a;

            private /* synthetic */ ValueTimeMark(long j10) {
                this.f108903a = j10;
            }

            public static final /* synthetic */ ValueTimeMark d(long j10) {
                return new ValueTimeMark(j10);
            }

            public static final int e(long j10, long j11) {
                long jN = n(j10, j11);
                Duration.f108853b.getClass();
                return Duration.h(jN, Duration.f108854c);
            }

            public static int f(long j10, @l ComparableTimeMark other) {
                Intrinsics.p(other, "other");
                return ComparableTimeMark.DefaultImpls.a(new ValueTimeMark(j10), other);
            }

            public static long g(long j10) {
                return j10;
            }

            public static long h(long j10) {
                return MonotonicTimeSource.f108897b.d(j10);
            }

            public static boolean i(long j10, Object obj) {
                return (obj instanceof ValueTimeMark) && j10 == ((ValueTimeMark) obj).f108903a;
            }

            public static final boolean j(long j10, long j11) {
                return j10 == j11;
            }

            public static boolean k(long j10) {
                return Duration.M(MonotonicTimeSource.f108897b.d(j10));
            }

            public static boolean l(long j10) {
                return !Duration.M(MonotonicTimeSource.f108897b.d(j10));
            }

            public static int m(long j10) {
                return Long.hashCode(j10);
            }

            public static final long n(long j10, long j11) {
                MonotonicTimeSource.f108897b.getClass();
                return LongSaturatedMathKt.h(j10, j11, DurationUnit.NANOSECONDS);
            }

            public static long p(long j10, long j11) {
                MonotonicTimeSource monotonicTimeSource = MonotonicTimeSource.f108897b;
                long jG0 = Duration.g0(j11);
                monotonicTimeSource.getClass();
                return LongSaturatedMathKt.d(j10, DurationUnit.NANOSECONDS, jG0);
            }

            public static long q(long j10, @l ComparableTimeMark other) {
                Intrinsics.p(other, "other");
                if (other instanceof ValueTimeMark) {
                    return n(j10, ((ValueTimeMark) other).f108903a);
                }
                throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + ((Object) t(j10)) + " and " + other);
            }

            public static long s(long j10, long j11) {
                MonotonicTimeSource.f108897b.getClass();
                return LongSaturatedMathKt.d(j10, DurationUnit.NANOSECONDS, j11);
            }

            public static String t(long j10) {
                return "ValueTimeMark(reading=" + j10 + ')';
            }

            @Override // kotlin.time.ComparableTimeMark
            public /* bridge */ int C4(@l ComparableTimeMark comparableTimeMark) {
                return ComparableTimeMark.DefaultImpls.a(this, comparableTimeMark);
            }

            @Override // kotlin.time.ComparableTimeMark
            public long N0(@l ComparableTimeMark other) {
                Intrinsics.p(other, "other");
                return q(this.f108903a, other);
            }

            @Override // kotlin.time.TimeMark
            public long a() {
                return MonotonicTimeSource.f108897b.d(this.f108903a);
            }

            @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
            public ComparableTimeMark a0(long j10) {
                return new ValueTimeMark(s(this.f108903a, j10));
            }

            @Override // kotlin.time.TimeMark
            public boolean b() {
                return k(this.f108903a);
            }

            @Override // kotlin.time.TimeMark
            public boolean c() {
                return l(this.f108903a);
            }

            @Override // java.lang.Comparable
            public /* bridge */ int compareTo(ComparableTimeMark comparableTimeMark) {
                return ComparableTimeMark.DefaultImpls.a(this, comparableTimeMark);
            }

            @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
            public ComparableTimeMark e0(long j10) {
                return new ValueTimeMark(p(this.f108903a, j10));
            }

            @Override // kotlin.time.ComparableTimeMark
            public boolean equals(Object obj) {
                return i(this.f108903a, obj);
            }

            @Override // kotlin.time.ComparableTimeMark
            public int hashCode() {
                return Long.hashCode(this.f108903a);
            }

            public long o(long j10) {
                return p(this.f108903a, j10);
            }

            public long r(long j10) {
                return s(this.f108903a, j10);
            }

            public String toString() {
                return t(this.f108903a);
            }

            public final /* synthetic */ long u() {
                return this.f108903a;
            }

            @Override // kotlin.time.TimeMark
            public TimeMark a0(long j10) {
                return new ValueTimeMark(s(this.f108903a, j10));
            }

            @Override // kotlin.time.TimeMark
            public TimeMark e0(long j10) {
                return new ValueTimeMark(p(this.f108903a, j10));
            }
        }

        @Override // kotlin.time.TimeSource
        public TimeMark a() {
            return ValueTimeMark.d(MonotonicTimeSource.f108897b.e());
        }
    }

    /* JADX INFO: compiled from: TimeSource.kt */
    @SinceKotlin(version = "1.9")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/time/TimeSource$WithComparableMarks;", "Lkotlin/time/TimeSource;", "Lkotlin/time/ComparableTimeMark;", "a", "()Lkotlin/time/ComparableTimeMark;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @WasExperimental(markerClass = {ExperimentalTime.class})
    public interface WithComparableMarks extends TimeSource {
        @Override // kotlin.time.TimeSource
        @l
        ComparableTimeMark a();
    }

    @l
    TimeMark a();
}