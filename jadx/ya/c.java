package ya;

import androidx.compose.foundation.h4;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: TimeoutConfig.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0014B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000bJ\r\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\r\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u000bJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000bJ\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000bJ\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000bJ\u0010\u0010\u0017\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J8\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\"\u001a\u0004\b#\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\"\u001a\u0004\b$\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\"\u001a\u0004\b%\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010&\u001a\u0004\b'\u0010\u0018¨\u0006("}, d2 = {"Lya/c;", "", "", "connectTimeout", "readTimeout", "writeTimeout", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "<init>", "(JJJLjava/util/concurrent/TimeUnit;)V", "f", "()J", "n", "p", "e", "m", "o", "", "toString", "()Ljava/lang/String;", "a", "b", "c", "d", "()Ljava/util/concurrent/TimeUnit;", "g", "(JJJLjava/util/concurrent/TimeUnit;)Lya/c;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "i", "j", "l", "Ljava/util/concurrent/TimeUnit;", "k", "NetworkModule_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    public static final a f119853e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f119854f = 30;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f119855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f119856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f119857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final TimeUnit f119858d;

    /* JADX INFO: compiled from: TimeoutConfig.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\nJ5\u0010\u0012\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lya/c$a;", "", "<init>", "()V", "Lya/c;", "f", "()Lya/c;", "", "timeout", "i", "(J)Lya/c;", "h", "g", "connect", "read", "write", "Ljava/util/concurrent/TimeUnit;", "unit", "d", "(JJJLjava/util/concurrent/TimeUnit;)Lya/c;", "DEFAULT_TIMEOUT_SECONDS", "J", "NetworkModule_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static /* synthetic */ c e(a aVar, long j10, long j11, long j12, TimeUnit timeUnit, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                j11 = j10;
            }
            if ((i10 & 4) != 0) {
                j12 = j10;
            }
            if ((i10 & 8) != 0) {
                timeUnit = TimeUnit.SECONDS;
            }
            return aVar.d(j10, j11, j12, timeUnit);
        }

        @JvmOverloads
        @l
        public final c a(long j10) {
            return e(this, j10, 0L, 0L, null, 14, null);
        }

        @JvmOverloads
        @l
        public final c b(long j10, long j11) {
            return e(this, j10, j11, 0L, null, 12, null);
        }

        @JvmOverloads
        @l
        public final c c(long j10, long j11, long j12) {
            return e(this, j10, j11, j12, null, 8, null);
        }

        @JvmOverloads
        @l
        public final c d(long j10, long j11, long j12, @l TimeUnit unit) {
            Intrinsics.p(unit, "unit");
            return new c(j10, j11, j12, unit);
        }

        @l
        public final c f() {
            return new c(c.f119854f, c.f119854f, c.f119854f, TimeUnit.SECONDS);
        }

        @l
        public final c g(long j10) {
            return new c(j10, j10, j10, TimeUnit.MILLISECONDS);
        }

        @l
        public final c h(long j10) {
            return new c(j10, j10, j10, TimeUnit.MINUTES);
        }

        @l
        public final c i(long j10) {
            return new c(j10, j10, j10, TimeUnit.SECONDS);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public c(long j10, long j11, long j12, @l TimeUnit timeUnit) {
        Intrinsics.p(timeUnit, "timeUnit");
        this.f119855a = j10;
        this.f119856b = j11;
        this.f119857c = j12;
        this.f119858d = timeUnit;
    }

    public static /* synthetic */ c h(c cVar, long j10, long j11, long j12, TimeUnit timeUnit, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = cVar.f119855a;
        }
        long j13 = j10;
        if ((i10 & 2) != 0) {
            j11 = cVar.f119856b;
        }
        long j14 = j11;
        if ((i10 & 4) != 0) {
            j12 = cVar.f119857c;
        }
        long j15 = j12;
        if ((i10 & 8) != 0) {
            timeUnit = cVar.f119858d;
        }
        return cVar.g(j13, j14, j15, timeUnit);
    }

    public final long a() {
        return this.f119855a;
    }

    public final long b() {
        return this.f119856b;
    }

    public final long c() {
        return this.f119857c;
    }

    @l
    public final TimeUnit d() {
        return this.f119858d;
    }

    public final long e() {
        return this.f119858d.toMillis(this.f119855a);
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f119855a == cVar.f119855a && this.f119856b == cVar.f119856b && this.f119857c == cVar.f119857c && this.f119858d == cVar.f119858d;
    }

    public final long f() {
        return this.f119858d.toSeconds(this.f119855a);
    }

    @l
    public final c g(long j10, long j11, long j12, @l TimeUnit timeUnit) {
        Intrinsics.p(timeUnit, "timeUnit");
        return new c(j10, j11, j12, timeUnit);
    }

    public int hashCode() {
        return this.f119858d.hashCode() + h4.a(this.f119857c, h4.a(this.f119856b, Long.hashCode(this.f119855a) * 31, 31), 31);
    }

    public final long i() {
        return this.f119855a;
    }

    public final long j() {
        return this.f119856b;
    }

    @l
    public final TimeUnit k() {
        return this.f119858d;
    }

    public final long l() {
        return this.f119857c;
    }

    public final long m() {
        return this.f119858d.toMillis(this.f119856b);
    }

    public final long n() {
        return this.f119858d.toSeconds(this.f119856b);
    }

    public final long o() {
        return this.f119858d.toMillis(this.f119857c);
    }

    public final long p() {
        return this.f119858d.toSeconds(this.f119857c);
    }

    @l
    public String toString() {
        long j10 = this.f119855a;
        String strName = this.f119858d.name();
        Locale locale = Locale.ROOT;
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.o(lowerCase, "toLowerCase(...)");
        long j11 = this.f119856b;
        String lowerCase2 = this.f119858d.name().toLowerCase(locale);
        Intrinsics.o(lowerCase2, "toLowerCase(...)");
        long j12 = this.f119857c;
        String lowerCase3 = this.f119858d.name().toLowerCase(locale);
        Intrinsics.o(lowerCase3, "toLowerCase(...)");
        StringBuilder sb2 = new StringBuilder("TimeoutConfig(connect=");
        sb2.append(j10);
        sb2.append(lowerCase);
        sb2.append(", read=");
        androidx.constraintlayout.core.parser.d.a(sb2, j11, lowerCase2, ", write=");
        sb2.append(j12);
        sb2.append(lowerCase3);
        sb2.append(")");
        return sb2.toString();
    }
}