package kotlin.time;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import qd.l;

/* JADX INFO: compiled from: TimeSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.9")
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lkotlin/time/TimeMark;", "", "Lkotlin/time/Duration;", "a", "()J", "duration", "a0", "(J)Lkotlin/time/TimeMark;", "e0", "", "c", "()Z", "b", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@WasExperimental(markerClass = {ExperimentalTime.class})
public interface TimeMark {

    /* JADX INFO: compiled from: TimeSource.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean a(@l TimeMark timeMark) {
            return Duration.M(timeMark.a());
        }

        public static boolean b(@l TimeMark timeMark) {
            return !Duration.M(timeMark.a());
        }

        @l
        public static TimeMark c(@l TimeMark timeMark, long j10) {
            return timeMark.a0(Duration.g0(j10));
        }

        @l
        public static TimeMark d(@l TimeMark timeMark, long j10) {
            return new b(timeMark, j10, null);
        }
    }

    long a();

    @l
    TimeMark a0(long j10);

    boolean b();

    boolean c();

    @l
    TimeMark e0(long j10);
}