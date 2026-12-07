package kotlin.time;

import androidx.media3.common.z;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Instant.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "2.1")
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00060\u0002j\u0002`\u0003:\u0001-B\u0019\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0086\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0086\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010#¨\u0006."}, d2 = {"Lkotlin/time/Instant;", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "epochSeconds", "", "nanosecondsOfSecond", "<init>", "(JI)V", "", "k", "()Ljava/lang/Object;", "Ljava/io/ObjectInputStream;", "Lkotlin/internal/ReadObjectParameterType;", "input", "", "i", "(Ljava/io/ObjectInputStream;)V", "j", "()J", "Lkotlin/time/Duration;", "duration", "h", "(J)Lkotlin/time/Instant;", "f", "other", "g", "(Lkotlin/time/Instant;)J", "c", "(Lkotlin/time/Instant;)I", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "J", "d", "b", "I", "e", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInstant.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Instant.kt\nkotlin/time/Instant\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Instant.kt\nkotlin/time/InstantKt\n+ 4 Duration.kt\nkotlin/time/Duration\n*L\n1#1,864:1\n1#2:865\n803#3,14:866\n786#3,6:880\n803#3,14:886\n786#3,6:900\n786#3,6:907\n548#4:906\n*S KotlinDebug\n*F\n+ 1 Instant.kt\nkotlin/time/Instant\n*L\n150#1:866,14\n153#1:880,6\n161#1:886,14\n164#1:900,6\n188#1:907,6\n184#1:906\n*E\n"})
@ExperimentalTime
public final class Instant implements Comparable<Instant>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    public static final Companion f108866c = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private static final Instant f108867d = new Instant(-31557014167219200L, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private static final Instant f108868e = new Instant(31556889864403199L, 999999999);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f108869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f108870b;

    /* JADX INFO: compiled from: Instant.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0006R\u0011\u0010\u001a\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0006R\u001a\u0010\u001b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0006R\u001a\u0010\u001e\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0006¨\u0006 "}, d2 = {"Lkotlin/time/Instant$Companion;", "", "<init>", "()V", "Lkotlin/time/Instant;", "i", "()Lkotlin/time/Instant;", "", "epochMilliseconds", "a", "(J)Lkotlin/time/Instant;", "epochSeconds", "nanosecondAdjustment", "c", "(JJ)Lkotlin/time/Instant;", "", "b", "(JI)Lkotlin/time/Instant;", "", "input", "j", "(Ljava/lang/CharSequence;)Lkotlin/time/Instant;", "k", "f", "DISTANT_PAST", "e", "DISTANT_FUTURE", "MIN", "Lkotlin/time/Instant;", "h", "MAX", "g", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nInstant.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Instant.kt\nkotlin/time/Instant$Companion\n+ 2 Instant.kt\nkotlin/time/InstantKt\n*L\n1#1,864:1\n786#2,6:865\n*S KotlinDebug\n*F\n+ 1 Instant.kt\nkotlin/time/Instant$Companion\n*L\n312#1:865,6\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Instant d(Companion companion, long j10, long j11, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                j11 = 0;
            }
            return companion.c(j10, j11);
        }

        @l
        public final Instant a(long j10) {
            long j11 = j10 / 1000;
            if ((j10 ^ 1000) < 0 && j11 * 1000 != j10) {
                j11--;
            }
            long j12 = j10 % 1000;
            return j11 < -31557014167219200L ? Instant.f108867d : j11 > 31556889864403199L ? Instant.f108868e : c(j11, (int) ((j12 + (1000 & (((j12 ^ 1000) & ((-j12) | j12)) >> 63))) * ((long) 1000000)));
        }

        @l
        public final Instant b(long j10, int i10) {
            return c(j10, i10);
        }

        @l
        public final Instant c(long j10, long j11) {
            long j12 = j11 / z.f49248k;
            if ((j11 ^ z.f49248k) < 0 && j12 * z.f49248k != j11) {
                j12--;
            }
            long j13 = j10 + j12;
            if ((j10 ^ j13) < 0 && (j12 ^ j10) >= 0) {
                if (j10 > 0) {
                    Instant.f108866c.getClass();
                    return Instant.f108868e;
                }
                Instant.f108866c.getClass();
                return Instant.f108867d;
            }
            if (j13 < -31557014167219200L) {
                return Instant.f108867d;
            }
            if (j13 > 31556889864403199L) {
                return Instant.f108868e;
            }
            long j14 = j11 % z.f49248k;
            return new Instant(j13, (int) (j14 + ((((j14 ^ z.f49248k) & ((-j14) | j14)) >> 63) & z.f49248k)));
        }

        @l
        public final Instant e() {
            return c(3093527980800L, 0);
        }

        @l
        public final Instant f() {
            return c(-3217862419201L, 999999999);
        }

        @l
        public final Instant g() {
            return Instant.f108868e;
        }

        @l
        public final Instant h() {
            return Instant.f108867d;
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "Use Clock.System.now() instead", replaceWith = @ReplaceWith(expression = "Clock.System.now()", imports = {"kotlin.time.Clock"}))
        @l
        public final Instant i() {
            throw new NotImplementedError(null, 1, null);
        }

        @l
        public final Instant j(@l CharSequence input) {
            Intrinsics.p(input, "input");
            return InstantKt.r(input).b();
        }

        @m
        @SinceKotlin(version = "2.2")
        public final Instant k(@l CharSequence input) {
            Intrinsics.p(input, "input");
            return InstantKt.r(input).a();
        }

        private Companion() {
        }
    }

    public Instant(long j10, int i10) {
        this.f108869a = j10;
        this.f108870b = i10;
        if (-31557014167219200L > j10 || j10 >= 31556889864403200L) {
            throw new IllegalArgumentException("Instant exceeds minimum or maximum instant");
        }
    }

    private final void i(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object k() {
        return InstantJvmKt.b(this);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(@l Instant other) {
        Intrinsics.p(other, "other");
        int iU = Intrinsics.u(this.f108869a, other.f108869a);
        return iU != 0 ? iU : Intrinsics.t(this.f108870b, other.f108870b);
    }

    public final long d() {
        return this.f108869a;
    }

    public final int e() {
        return this.f108870b;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Instant)) {
            return false;
        }
        Instant instant = (Instant) obj;
        return this.f108869a == instant.f108869a && this.f108870b == instant.f108870b;
    }

    @l
    public final Instant f(long j10) {
        return h(Duration.g0(j10));
    }

    public final long g(@l Instant other) {
        Intrinsics.p(other, "other");
        Duration.Companion companion = Duration.f108853b;
        return Duration.P(DurationKt.x(this.f108869a - other.f108869a, DurationUnit.SECONDS), DurationKt.w(this.f108870b - other.f108870b, DurationUnit.NANOSECONDS));
    }

    @l
    public final Instant h(long j10) {
        long jX = Duration.x(j10);
        int iB = Duration.B(j10);
        if (jX == 0 && iB == 0) {
            return this;
        }
        long j11 = this.f108869a;
        long j12 = j11 + jX;
        if ((j11 ^ j12) >= 0 || (jX ^ j11) < 0) {
            return f108866c.c(j12, this.f108870b + iB);
        }
        return Duration.N(j10) ? f108868e : f108867d;
    }

    public int hashCode() {
        return (this.f108870b * 51) + Long.hashCode(this.f108869a);
    }

    public final long j() {
        long j10 = this.f108869a;
        long j11 = 1000;
        if (j10 >= 0) {
            if (j10 != 1) {
                if (j10 != 0) {
                    long j12 = j10 * 1000;
                    if (j12 / 1000 != j10) {
                        return Long.MAX_VALUE;
                    }
                    j11 = j12;
                } else {
                    j11 = 0;
                }
            }
            long j13 = this.f108870b / 1000000;
            long j14 = j11 + j13;
            if ((j11 ^ j14) >= 0 || (j13 ^ j11) < 0) {
                return j14;
            }
            return Long.MAX_VALUE;
        }
        long j15 = j10 + 1;
        if (j15 != 1) {
            if (j15 != 0) {
                long j16 = j15 * 1000;
                if (j16 / 1000 != j15) {
                    return Long.MIN_VALUE;
                }
                j11 = j16;
            } else {
                j11 = 0;
            }
        }
        long j17 = (this.f108870b / 1000000) - 1000;
        long j18 = j11 + j17;
        if ((j11 ^ j18) >= 0 || (j17 ^ j11) < 0) {
            return j18;
        }
        return Long.MIN_VALUE;
    }

    @l
    public String toString() {
        return InstantKt.j(this);
    }
}