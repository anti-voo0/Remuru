package kotlin.time;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.WasExperimental;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.TimeSource;
import qd.l;

/* JADX INFO: compiled from: measureTime.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a.\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a2\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0007\u0010\b\u001a2\u0010\n\u001a\u00020\u0003*\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\n\u0010\u000b\u001a:\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a>\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\f*\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a>\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\f*\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0014"}, d2 = {"Lkotlin/Function0;", "", "block", "Lkotlin/time/Duration;", "a", "(Lkotlin/jvm/functions/Function0;)J", "Lkotlin/time/TimeSource;", "c", "(Lkotlin/time/TimeSource;Lkotlin/jvm/functions/Function0;)J", "Lkotlin/time/TimeSource$Monotonic;", "b", "(Lkotlin/time/TimeSource$Monotonic;Lkotlin/jvm/functions/Function0;)J", "T", "Lkotlin/time/TimedValue;", "d", "(Lkotlin/jvm/functions/Function0;)Lkotlin/time/TimedValue;", "f", "(Lkotlin/time/TimeSource;Lkotlin/jvm/functions/Function0;)Lkotlin/time/TimedValue;", "e", "(Lkotlin/time/TimeSource$Monotonic;Lkotlin/jvm/functions/Function0;)Lkotlin/time/TimedValue;", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nmeasureTime.kt\nKotlin\n*S Kotlin\n*F\n+ 1 measureTime.kt\nkotlin/time/MeasureTimeKt\n*L\n1#1,139:1\n63#1,3:140\n135#1,3:143\n*S KotlinDebug\n*F\n+ 1 measureTime.kt\nkotlin/time/MeasureTimeKt\n*L\n24#1:140,3\n95#1:143,3\n*E\n"})
public final class MeasureTimeKt {
    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalTime.class})
    public static final long a(@l Function0<Unit> block) {
        Intrinsics.p(block, "block");
        TimeSource.Monotonic.f108902b.getClass();
        MonotonicTimeSource monotonicTimeSource = MonotonicTimeSource.f108897b;
        long jE = monotonicTimeSource.e();
        block.invoke();
        return monotonicTimeSource.d(jE);
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalTime.class})
    public static final long b(@l TimeSource.Monotonic monotonic, @l Function0<Unit> block) {
        Intrinsics.p(monotonic, "<this>");
        Intrinsics.p(block, "block");
        MonotonicTimeSource monotonicTimeSource = MonotonicTimeSource.f108897b;
        long jE = monotonicTimeSource.e();
        block.invoke();
        return monotonicTimeSource.d(jE);
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalTime.class})
    public static final long c(@l TimeSource timeSource, @l Function0<Unit> block) {
        Intrinsics.p(timeSource, "<this>");
        Intrinsics.p(block, "block");
        TimeMark timeMarkA = timeSource.a();
        block.invoke();
        return timeMarkA.a();
    }

    @SinceKotlin(version = "1.9")
    @l
    @WasExperimental(markerClass = {ExperimentalTime.class})
    public static final <T> TimedValue<T> d(@l Function0<? extends T> block) {
        Intrinsics.p(block, "block");
        TimeSource.Monotonic.f108902b.getClass();
        MonotonicTimeSource monotonicTimeSource = MonotonicTimeSource.f108897b;
        return new TimedValue<>(block.invoke(), monotonicTimeSource.d(monotonicTimeSource.e()), null);
    }

    @SinceKotlin(version = "1.9")
    @l
    @WasExperimental(markerClass = {ExperimentalTime.class})
    public static final <T> TimedValue<T> e(@l TimeSource.Monotonic monotonic, @l Function0<? extends T> block) {
        Intrinsics.p(monotonic, "<this>");
        Intrinsics.p(block, "block");
        MonotonicTimeSource monotonicTimeSource = MonotonicTimeSource.f108897b;
        return new TimedValue<>(block.invoke(), monotonicTimeSource.d(monotonicTimeSource.e()), null);
    }

    @SinceKotlin(version = "1.9")
    @l
    @WasExperimental(markerClass = {ExperimentalTime.class})
    public static final <T> TimedValue<T> f(@l TimeSource timeSource, @l Function0<? extends T> block) {
        Intrinsics.p(timeSource, "<this>");
        Intrinsics.p(block, "block");
        return new TimedValue<>(block.invoke(), timeSource.a().a(), null);
    }
}