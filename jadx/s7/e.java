package s7;

import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import qd.l;

/* JADX INFO: compiled from: DefaultParam.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\f\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0006\u0010\u000f¨\u0006\u0016"}, d2 = {"Ls7/e;", "", "<init>", "()V", "", "", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "NTP_HOSTS", "", "c", "J", "a", "()J", "CACHE_EXPIRATION_MS", "MIN_WAIT_TIME_BETWEEN_SYNC_MS", "e", "TIMEOUT_MS", "f", "MAX_NTP_RESPONSE_TIME_MS", "kronos-java"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final e f118538a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private static final List<String> f118539b = CollectionsKt.Q("0.pool.ntp.org", "1.pool.ntp.org", "2.pool.ntp.org", "3.pool.ntp.org");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f118540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f118541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f118542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f118543f;

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        f118540c = timeUnit.toMillis(1L);
        f118541d = timeUnit.toMillis(1L);
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        f118542e = timeUnit2.toMillis(6L);
        f118543f = timeUnit2.toMillis(5L);
    }

    private e() {
    }

    public final long a() {
        return f118540c;
    }

    public final long b() {
        return f118543f;
    }

    public final long c() {
        return f118541d;
    }

    @l
    public final List<String> d() {
        return f118539b;
    }

    public final long e() {
        return f118542e;
    }
}