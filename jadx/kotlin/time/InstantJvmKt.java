package kotlin.time;

import kotlin.Metadata;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: InstantJvm.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\"\u001a\u0010\u000b\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u0012\u0004\b\b\u0010\n¨\u0006\f"}, d2 = {"Lkotlin/time/Instant;", "c", "()Lkotlin/time/Instant;", "instant", "", "b", "(Lkotlin/time/Instant;)Ljava/lang/Object;", "Lkotlin/time/Clock;", "a", "Lkotlin/time/Clock;", "()V", "systemClock", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class InstantJvmKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private static final Clock f108871a = PlatformImplementationsKt.f108073a.e();

    @ExperimentalTime
    private static /* synthetic */ void a() {
    }

    @l
    @ExperimentalTime
    public static final Object b(@l Instant instant) {
        Intrinsics.p(instant, "instant");
        return new InstantSerialized(instant.d(), instant.e());
    }

    @l
    @ExperimentalTime
    public static final Instant c() {
        return f108871a.a();
    }
}