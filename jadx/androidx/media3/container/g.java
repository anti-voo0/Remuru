package androidx.media3.container;

import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: Mp4TimestampData.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class g implements g1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f49599d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f49600e = 2082844800;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f49601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f49602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f49603c;

    public g(long j10, long j11) {
        this.f49601a = j10;
        this.f49602b = j11;
        this.f49603c = -1L;
    }

    public static long d(long j10) {
        return (j10 / 1000) + 2082844800;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f49601a == gVar.f49601a && this.f49602b == gVar.f49602b && this.f49603c == gVar.f49603c;
    }

    public int hashCode() {
        return com.google.common.primitives.n.l(this.f49603c) + ((com.google.common.primitives.n.l(this.f49602b) + ((com.google.common.primitives.n.l(this.f49601a) + 527) * 31)) * 31);
    }

    public String toString() {
        return "Mp4Timestamp: creation time=" + this.f49601a + ", modification time=" + this.f49602b + ", timescale=" + this.f49603c;
    }

    public g(long j10, long j11, long j12) {
        this.f49601a = j10;
        this.f49602b = j11;
        this.f49603c = j12;
    }
}