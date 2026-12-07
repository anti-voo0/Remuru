package s7;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Clock.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ&\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, d2 = {"Ls7/g;", "", "", "posixTimeMs", "timeSinceLastNtpSyncMs", "<init>", "(JLjava/lang/Long;)V", "a", "()J", "b", "()Ljava/lang/Long;", "c", "(JLjava/lang/Long;)Ls7/g;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "e", "Ljava/lang/Long;", "f", "kronos-java"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f118544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private final Long f118545b;

    public g(long j10, @m Long l10) {
        this.f118544a = j10;
        this.f118545b = l10;
    }

    public static g d(g gVar, long j10, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = gVar.f118544a;
        }
        if ((i10 & 2) != 0) {
            l10 = gVar.f118545b;
        }
        gVar.getClass();
        return new g(j10, l10);
    }

    public final long a() {
        return this.f118544a;
    }

    @m
    public final Long b() {
        return this.f118545b;
    }

    @l
    public final g c(long j10, @m Long l10) {
        return new g(j10, l10);
    }

    public final long e() {
        return this.f118544a;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f118544a == gVar.f118544a && Intrinsics.g(this.f118545b, gVar.f118545b);
    }

    @m
    public final Long f() {
        return this.f118545b;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.f118544a) * 31;
        Long l10 = this.f118545b;
        return iHashCode + (l10 == null ? 0 : l10.hashCode());
    }

    @l
    public String toString() {
        return "KronosTime(posixTimeMs=" + this.f118544a + ", timeSinceLastNtpSyncMs=" + this.f118545b + ")";
    }
}