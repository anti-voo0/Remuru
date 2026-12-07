package kotlin.time;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.ComparableTimeMark;
import kotlin.time.TimeMark;
import kotlin.time.TimeSource;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: TimeSources.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.9")
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b'\u0018\u00002\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H$¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0014\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\b¨\u0006\u0015"}, d2 = {"Lkotlin/time/AbstractLongTimeSource;", "Lkotlin/time/TimeSource$WithComparableMarks;", "Lkotlin/time/DurationUnit;", "unit", "<init>", "(Lkotlin/time/DurationUnit;)V", "", "d", "()J", "g", "Lkotlin/time/ComparableTimeMark;", "a", "()Lkotlin/time/ComparableTimeMark;", "b", "Lkotlin/time/DurationUnit;", "e", "()Lkotlin/time/DurationUnit;", "c", "Lkotlin/Lazy;", "f", "zero", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@WasExperimental(markerClass = {ExperimentalTime.class})
public abstract class AbstractLongTimeSource implements TimeSource.WithComparableMarks {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final DurationUnit f108843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final Lazy f108844c;

    /* JADX INFO: compiled from: TimeSources.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001c¨\u0006 "}, d2 = {"Lkotlin/time/AbstractLongTimeSource$a;", "Lkotlin/time/ComparableTimeMark;", "", "startedAt", "Lkotlin/time/AbstractLongTimeSource;", "timeSource", "Lkotlin/time/Duration;", "offset", "<init>", "(JLkotlin/time/AbstractLongTimeSource;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()J", "duration", "a0", "(J)Lkotlin/time/ComparableTimeMark;", "other", "N0", "(Lkotlin/time/ComparableTimeMark;)J", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "J", "b", "Lkotlin/time/AbstractLongTimeSource;", "c", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimeSources.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeSources.kt\nkotlin/time/AbstractLongTimeSource$LongTimeMark\n+ 2 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n1#1,210:1\n80#2:211\n*S KotlinDebug\n*F\n+ 1 TimeSources.kt\nkotlin/time/AbstractLongTimeSource$LongTimeMark\n*L\n67#1:211\n*E\n"})
    private static final class a implements ComparableTimeMark {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f108845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final AbstractLongTimeSource f108846b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f108847c;

        public /* synthetic */ a(long j10, AbstractLongTimeSource abstractLongTimeSource, long j11, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10, abstractLongTimeSource, j11);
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
                if (Intrinsics.g(this.f108846b, aVar.f108846b)) {
                    return Duration.P(LongSaturatedMathKt.h(this.f108845a, aVar.f108845a, this.f108846b.e()), Duration.O(this.f108847c, aVar.f108847c));
                }
            }
            throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + this + " and " + other);
        }

        @Override // kotlin.time.TimeMark
        public long a() {
            return Duration.O(LongSaturatedMathKt.h(this.f108846b.d(), this.f108845a, this.f108846b.e()), this.f108847c);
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
            if (!(obj instanceof a) || !Intrinsics.g(this.f108846b, ((a) obj).f108846b)) {
                return false;
            }
            long jN0 = N0((ComparableTimeMark) obj);
            Duration.f108853b.getClass();
            return Duration.n(jN0, Duration.f108854c);
        }

        @Override // kotlin.time.ComparableTimeMark
        public int hashCode() {
            return Long.hashCode(this.f108845a) + (Duration.H(this.f108847c) * 37);
        }

        @l
        public String toString() {
            return "LongTimeMark(" + this.f108845a + DurationUnitKt__DurationUnitKt.h(this.f108846b.e()) + " + " + ((Object) Duration.b0(this.f108847c)) + ", " + this.f108846b + ')';
        }

        private a(long j10, AbstractLongTimeSource timeSource, long j11) {
            Intrinsics.p(timeSource, "timeSource");
            this.f108845a = j10;
            this.f108846b = timeSource;
            this.f108847c = j11;
        }

        @Override // kotlin.time.TimeMark
        @l
        public ComparableTimeMark a0(long j10) {
            DurationUnit durationUnitE = this.f108846b.e();
            if (Duration.L(j10)) {
                long jD = LongSaturatedMathKt.d(this.f108845a, durationUnitE, j10);
                AbstractLongTimeSource abstractLongTimeSource = this.f108846b;
                Duration.f108853b.getClass();
                return new a(jD, abstractLongTimeSource, Duration.f108854c);
            }
            long jF0 = Duration.f0(j10, durationUnitE);
            long jP = Duration.P(Duration.O(j10, jF0), this.f108847c);
            long jD2 = LongSaturatedMathKt.d(this.f108845a, durationUnitE, jF0);
            long jF02 = Duration.f0(jP, durationUnitE);
            long jD3 = LongSaturatedMathKt.d(jD2, durationUnitE, jF02);
            long jO = Duration.O(jP, jF02);
            long jW = Duration.w(jO);
            if (jD3 != 0 && jW != 0 && (jD3 ^ jW) < 0) {
                long jW2 = DurationKt.w(Long.signum(jW), durationUnitE);
                jD3 = LongSaturatedMathKt.d(jD3, durationUnitE, jW2);
                jO = Duration.O(jO, jW2);
            }
            if ((1 | (jD3 - 1)) == Long.MAX_VALUE) {
                Duration.f108853b.getClass();
                jO = Duration.f108854c;
            }
            return new a(jD3, this.f108846b, jO);
        }

        @Override // kotlin.time.TimeMark
        public /* bridge */ TimeMark e0(long j10) {
            return ComparableTimeMark.DefaultImpls.d(this, j10);
        }
    }

    public AbstractLongTimeSource(@l DurationUnit unit) {
        Intrinsics.p(unit, "unit");
        this.f108843b = unit;
        this.f108844c = LazyKt.c(new Function0() { // from class: kotlin.time.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(this.f108914a.g());
            }
        });
    }

    public static long b(AbstractLongTimeSource abstractLongTimeSource) {
        return abstractLongTimeSource.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long d() {
        return g() - f();
    }

    private final long f() {
        return ((Number) this.f108844c.getValue()).longValue();
    }

    private static final long h(AbstractLongTimeSource abstractLongTimeSource) {
        return abstractLongTimeSource.g();
    }

    @l
    protected final DurationUnit e() {
        return this.f108843b;
    }

    protected abstract long g();

    @Override // kotlin.time.TimeSource
    @l
    public ComparableTimeMark a() {
        long jD = d();
        Duration.f108853b.getClass();
        return new a(jD, this, Duration.f108854c, null);
    }
}