package kotlin.time;

import androidx.collection.j0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.j;
import qd.l;

/* JADX INFO: compiled from: Instant.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001#B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJY\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\f2\u0006\u0010\r\u001a\u00020\u000226\u0010\u0014\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00028\u00000\u000eH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b\u001a\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b \u0010\u001dR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b\"\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b!\u0010\u001d\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006$"}, d2 = {"Lkotlin/time/UnboundLocalDateTime;", "", "", "year", "month", "day", "hour", "minute", "second", "nanosecond", "<init>", "(IIIIIII)V", "T", "offsetSeconds", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "epochSeconds", "nanosecondOfSecond", "buildInstant", "h", "(ILkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "a", "I", "g", "()I", "b", "d", "c", "e", "f", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@ExperimentalTime
final class UnboundLocalDateTime {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    public static final Companion f108906h = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f108907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f108908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f108909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f108910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f108911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f108912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f108913g;

    /* JADX INFO: compiled from: Instant.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/time/UnboundLocalDateTime$Companion;", "", "<init>", "()V", "Lkotlin/time/Instant;", "instant", "Lkotlin/time/UnboundLocalDateTime;", "a", "(Lkotlin/time/Instant;)Lkotlin/time/UnboundLocalDateTime;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @l
        public final UnboundLocalDateTime a(@l Instant instant) {
            long j10;
            long j11;
            Intrinsics.p(instant, "instant");
            long jD = instant.d();
            long j12 = jD / 86400;
            if ((jD ^ 86400) < 0 && j12 * 86400 != jD) {
                j12--;
            }
            long j13 = jD % 86400;
            int i10 = (int) (j13 + (86400 & (((j13 ^ 86400) & ((-j13) | j13)) >> 63)));
            long j14 = (j12 + ((long) 719528)) - ((long) 60);
            if (j14 < 0) {
                j10 = -1;
                long j15 = 146097;
                long j16 = ((j14 + 1) / j15) - 1;
                j11 = ((long) 400) * j16;
                j14 += (-j16) * j15;
            } else {
                j10 = -1;
                j11 = 0;
            }
            long j17 = 400;
            long j18 = ((j17 * j14) + ((long) 591)) / ((long) 146097);
            long j19 = 365;
            long j20 = 4;
            long j21 = 100;
            long j22 = j14 - ((j18 / j17) + (((j18 / j20) + (j19 * j18)) - (j18 / j21)));
            if (j22 < 0) {
                j18 += j10;
                j22 = j14 - ((j18 / j17) + (((j18 / j20) + (j19 * j18)) - (j18 / j21)));
            }
            int i11 = (int) j22;
            int i12 = ((i11 * 5) + 2) / 153;
            int i13 = i10 / 3600;
            int i14 = i10 - (i13 * 3600);
            int i15 = i14 / 60;
            return new UnboundLocalDateTime((int) (j18 + j11 + ((long) (i12 / 10))), ((i12 + 2) % 12) + 1, (i11 - (((i12 * 306) + 5) / 10)) + 1, i13, i15, i14 - (i15 * 60), instant.e());
        }

        private Companion() {
        }
    }

    public UnboundLocalDateTime(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f108907a = i10;
        this.f108908b = i11;
        this.f108909c = i12;
        this.f108910d = i13;
        this.f108911e = i14;
        this.f108912f = i15;
        this.f108913g = i16;
    }

    public final int a() {
        return this.f108909c;
    }

    public final int b() {
        return this.f108910d;
    }

    public final int c() {
        return this.f108911e;
    }

    public final int d() {
        return this.f108908b;
    }

    public final int e() {
        return this.f108913g;
    }

    public final int f() {
        return this.f108912f;
    }

    public final int g() {
        return this.f108907a;
    }

    public final <T> T h(int i10, @l Function2<? super Long, ? super Integer, ? extends T> buildInstant) {
        Intrinsics.p(buildInstant, "buildInstant");
        int i11 = this.f108907a;
        long j10 = i11;
        long j11 = ((long) 365) * j10;
        long j12 = j10 >= 0 ? ((j10 + ((long) 399)) / ((long) 400)) + (((((long) 3) + j10) / ((long) 4)) - ((((long) 99) + j10) / ((long) 100))) + j11 : j11 - ((j10 / ((long) (-400))) + ((j10 / ((long) (-4))) - (j10 / ((long) (-100)))));
        long j13 = j12 + ((long) (((r3 * 367) - 362) / 12)) + ((long) (this.f108909c - 1));
        if (this.f108908b > 2) {
            j13 = !InstantKt.p(i11) ? j13 - 2 : (-1) + j13;
        }
        return (T) buildInstant.invoke(Long.valueOf((((j13 - ((long) 719528)) * ((long) 86400)) + ((long) (((this.f108911e * 60) + (this.f108910d * 3600)) + this.f108912f))) - ((long) i10)), Integer.valueOf(this.f108913g));
    }

    @l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("UnboundLocalDateTime(");
        sb2.append(this.f108907a);
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        sb2.append(this.f108908b);
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        sb2.append(this.f108909c);
        sb2.append(' ');
        sb2.append(this.f108910d);
        sb2.append(':');
        sb2.append(this.f108911e);
        sb2.append(':');
        sb2.append(this.f108912f);
        sb2.append(j.f116242a);
        return j0.a(sb2, this.f108913g, ')');
    }
}