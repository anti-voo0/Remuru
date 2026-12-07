package kotlin.time;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.ComparableTimeMark;
import kotlin.time.TimeMark;
import kotlin.time.TimeSource;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: TimeSources.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.3")
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H$¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Lkotlin/time/AbstractDoubleTimeSource;", "Lkotlin/time/TimeSource$WithComparableMarks;", "Lkotlin/time/DurationUnit;", "unit", "<init>", "(Lkotlin/time/DurationUnit;)V", "", "c", "()D", "Lkotlin/time/ComparableTimeMark;", "a", "()Lkotlin/time/ComparableTimeMark;", "b", "Lkotlin/time/DurationUnit;", "()Lkotlin/time/DurationUnit;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.ERROR, message = "Using AbstractDoubleTimeSource is no longer recommended, use AbstractLongTimeSource instead.")
@ExperimentalTime
public abstract class AbstractDoubleTimeSource implements TimeSource.WithComparableMarks {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final DurationUnit f108839b;

    /* JADX INFO: compiled from: TimeSources.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lkotlin/time/AbstractDoubleTimeSource$a;", "Lkotlin/time/ComparableTimeMark;", "", "startedAt", "Lkotlin/time/AbstractDoubleTimeSource;", "timeSource", "Lkotlin/time/Duration;", "offset", "<init>", "(DLkotlin/time/AbstractDoubleTimeSource;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()J", "duration", "a0", "(J)Lkotlin/time/ComparableTimeMark;", "other", "N0", "(Lkotlin/time/ComparableTimeMark;)J", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D", "b", "Lkotlin/time/AbstractDoubleTimeSource;", "c", "J", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class a implements ComparableTimeMark {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final double f108840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final AbstractDoubleTimeSource f108841b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f108842c;

        public /* synthetic */ a(double d10, AbstractDoubleTimeSource abstractDoubleTimeSource, long j10, DefaultConstructorMarker defaultConstructorMarker) {
            this(d10, abstractDoubleTimeSource, j10);
        }

        @Override // kotlin.time.ComparableTimeMark
        public /* bridge */ int C4(@l ComparableTimeMark comparableTimeMark) {
            return ComparableTimeMark.DefaultImpls.a(this, comparableTimeMark);
        }

        @Override // kotlin.time.ComparableTimeMark
        public long N0(@l ComparableTimeMark other) {
            Intrinsics.p(other, "other");
            if (other instanceof a) {
                a aVar = (a) other;
                if (Intrinsics.g(this.f108841b, aVar.f108841b)) {
                    if (Duration.n(this.f108842c, aVar.f108842c) && Duration.L(this.f108842c)) {
                        Duration.f108853b.getClass();
                        return Duration.f108854c;
                    }
                    long jO = Duration.O(this.f108842c, aVar.f108842c);
                    long jV = DurationKt.v(this.f108840a - aVar.f108840a, this.f108841b.b());
                    if (!Duration.n(jV, Duration.g0(jO))) {
                        return Duration.P(jV, jO);
                    }
                    Duration.f108853b.getClass();
                    return Duration.f108854c;
                }
            }
            throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + this + " and " + other);
        }

        @Override // kotlin.time.TimeMark
        public long a() {
            return Duration.O(DurationKt.v(this.f108841b.c() - this.f108840a, this.f108841b.b()), this.f108842c);
        }

        @Override // kotlin.time.TimeMark
        public boolean b() {
            return TimeMark.DefaultImpls.a(this);
        }

        @Override // kotlin.time.TimeMark
        public boolean c() {
            return TimeMark.DefaultImpls.b(this);
        }

        @Override // java.lang.Comparable
        public /* bridge */ int compareTo(ComparableTimeMark comparableTimeMark) {
            return ComparableTimeMark.DefaultImpls.a(this, comparableTimeMark);
        }

        @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
        @l
        public /* bridge */ ComparableTimeMark e0(long j10) {
            return ComparableTimeMark.DefaultImpls.d(this, j10);
        }

        @Override // kotlin.time.ComparableTimeMark
        public boolean equals(@m Object obj) {
            if (!(obj instanceof a) || !Intrinsics.g(this.f108841b, ((a) obj).f108841b)) {
                return false;
            }
            long jN0 = N0((ComparableTimeMark) obj);
            Duration.f108853b.getClass();
            return Duration.n(jN0, Duration.f108854c);
        }

        @Override // kotlin.time.ComparableTimeMark
        public int hashCode() {
            return Long.hashCode(Duration.P(DurationKt.v(this.f108840a, this.f108841b.b()), this.f108842c));
        }

        @l
        public String toString() {
            return "DoubleTimeMark(" + this.f108840a + DurationUnitKt__DurationUnitKt.h(this.f108841b.b()) + " + " + ((Object) Duration.b0(this.f108842c)) + ", " + this.f108841b + ')';
        }

        private a(double d10, AbstractDoubleTimeSource timeSource, long j10) {
            Intrinsics.p(timeSource, "timeSource");
            this.f108840a = d10;
            this.f108841b = timeSource;
            this.f108842c = j10;
        }

        @Override // kotlin.time.TimeMark
        @l
        public ComparableTimeMark a0(long j10) {
            return new a(this.f108840a, this.f108841b, Duration.P(this.f108842c, j10));
        }

        @Override // kotlin.time.TimeMark
        public /* bridge */ TimeMark e0(long j10) {
            return ComparableTimeMark.DefaultImpls.d(this, j10);
        }
    }

    public AbstractDoubleTimeSource(@l DurationUnit unit) {
        Intrinsics.p(unit, "unit");
        this.f108839b = unit;
    }

    @l
    protected final DurationUnit b() {
        return this.f108839b;
    }

    protected abstract double c();

    @Override // kotlin.time.TimeSource
    @l
    public ComparableTimeMark a() {
        double dC = c();
        Duration.f108853b.getClass();
        return new a(dC, this, Duration.f108854c, null);
    }
}