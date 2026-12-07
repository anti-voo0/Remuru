package kotlin.time;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.j;

/* JADX INFO: compiled from: TimeSources.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.9")
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\f\u0010\bR\u0016\u0010\u000f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lkotlin/time/TestTimeSource;", "Lkotlin/time/AbstractLongTimeSource;", "<init>", "()V", "Lkotlin/time/Duration;", "duration", "", "i", "(J)V", "", "g", "()J", "j", "d", "J", "reading", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@WasExperimental(markerClass = {ExperimentalTime.class})
@SourceDebugExtension({"SMAP\nTimeSources.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeSources.kt\nkotlin/time/TestTimeSource\n+ 2 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n1#1,210:1\n80#2:211\n80#2:212\n*S KotlinDebug\n*F\n+ 1 TimeSources.kt\nkotlin/time/TestTimeSource\n*L\n184#1:211\n191#1:212\n*E\n"})
public final class TestTimeSource extends AbstractLongTimeSource {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f108899d;

    public TestTimeSource() {
        super(DurationUnit.NANOSECONDS);
        a();
    }

    private final void i(long j10) {
        throw new IllegalStateException("TestTimeSource will overflow if its reading " + this.f108899d + DurationUnitKt__DurationUnitKt.h(e()) + " is advanced by " + ((Object) Duration.b0(j10)) + j.f116242a);
    }

    @Override // kotlin.time.AbstractLongTimeSource
    protected long g() {
        return this.f108899d;
    }

    public final void j(long j10) {
        long jZ = Duration.Z(j10, e());
        if (((jZ - 1) | 1) != Long.MAX_VALUE) {
            long j11 = this.f108899d;
            long j12 = j11 + jZ;
            if ((jZ ^ j11) < 0 || (j11 ^ j12) >= 0) {
                this.f108899d = j12;
                return;
            } else {
                i(j10);
                throw null;
            }
        }
        long jL = Duration.l(j10, 2);
        if ((1 | (Duration.Z(jL, e()) - 1)) == Long.MAX_VALUE) {
            i(j10);
            throw null;
        }
        long j13 = this.f108899d;
        try {
            j(jL);
            j(Duration.O(j10, jL));
        } catch (IllegalStateException e10) {
            this.f108899d = j13;
            throw e10;
        }
    }
}