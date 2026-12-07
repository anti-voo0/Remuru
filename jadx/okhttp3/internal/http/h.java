package okhttp3.internal.http;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.g0;
import okhttp3.x;
import okio.n;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: RealResponseBody.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u000fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lokhttp3/internal/http/h;", "Lokhttp3/g0;", "", "contentTypeString", "", "contentLength", "Lokio/n;", "source", "<init>", "(Ljava/lang/String;JLokio/n;)V", "g", "()J", "Lokhttp3/x;", "h", "()Lokhttp3/x;", "()Lokio/n;", "c", "Ljava/lang/String;", "d", "J", "e", "Lokio/n;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class h extends g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private final String f115090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f115091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final n f115092e;

    public h(@m String str, long j10, @l n source) {
        Intrinsics.p(source, "source");
        this.f115090c = str;
        this.f115091d = j10;
        this.f115092e = source;
    }

    @Override // okhttp3.g0
    public long g() {
        return this.f115091d;
    }

    @Override // okhttp3.g0
    @m
    public x h() {
        String str = this.f115090c;
        if (str != null) {
            return x.f115666e.d(str);
        }
        return null;
    }

    @Override // okhttp3.g0
    @l
    public n source() {
        return this.f115092e;
    }
}