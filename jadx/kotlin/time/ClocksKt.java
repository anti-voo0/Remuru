package kotlin.time;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: Clocks.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/time/TimeSource;", "Lkotlin/time/Instant;", "origin", "Lkotlin/time/Clock;", "a", "(Lkotlin/time/TimeSource;Lkotlin/time/Instant;)Lkotlin/time/Clock;", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ClocksKt {
    @SinceKotlin(version = "2.2")
    @l
    @JvmName(name = "fromTimeSource")
    @ExperimentalTime
    public static final Clock a(@l final TimeSource timeSource, @l final Instant origin) {
        Intrinsics.p(timeSource, "<this>");
        Intrinsics.p(origin, "origin");
        return new Clock(timeSource, origin) { // from class: kotlin.time.ClocksKt$asClock$1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final TimeMark f108851b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Instant f108852c;

            {
                this.f108852c = origin;
                this.f108851b = timeSource.a();
            }

            @Override // kotlin.time.Clock
            public Instant a() {
                return this.f108852c.h(this.f108851b.a());
            }
        };
    }
}