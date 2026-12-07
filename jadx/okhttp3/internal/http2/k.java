package okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import okio.n;

/* JADX INFO: compiled from: PushObserver.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tJ-\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lokhttp3/internal/http2/k;", "", "", "streamId", "", "Lokhttp3/internal/http2/b;", "requestHeaders", "", "a", "(ILjava/util/List;)Z", "responseHeaders", "last", "b", "(ILjava/util/List;Z)Z", "Lokio/n;", "source", "byteCount", "c", "(ILokio/n;IZ)Z", "Lokhttp3/internal/http2/a;", "errorCode", "", "d", "(ILokhttp3/internal/http2/a;)V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f115355a = a.f115357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final k f115356b = new a.C1264a();

    /* JADX INFO: compiled from: PushObserver.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\b"}, d2 = {"Lokhttp3/internal/http2/k$a;", "", "<init>", "()V", "Lokhttp3/internal/http2/k;", "CANCEL", "Lokhttp3/internal/http2/k;", "a", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f115357a = new a();

        /* JADX INFO: renamed from: okhttp3.internal.http2.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PushObserver.kt */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lokhttp3/internal/http2/k$a$a;", "Lokhttp3/internal/http2/k;", "<init>", "()V", "", "streamId", "", "Lokhttp3/internal/http2/b;", "requestHeaders", "", "a", "(ILjava/util/List;)Z", "responseHeaders", "last", "b", "(ILjava/util/List;Z)Z", "Lokio/n;", "source", "byteCount", "c", "(ILokio/n;IZ)Z", "Lokhttp3/internal/http2/a;", "errorCode", "", "d", "(ILokhttp3/internal/http2/a;)V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
        private static final class C1264a implements k {
            @Override // okhttp3.internal.http2.k
            public boolean a(int i10, @qd.l List<b> requestHeaders) {
                Intrinsics.p(requestHeaders, "requestHeaders");
                return true;
            }

            @Override // okhttp3.internal.http2.k
            public boolean b(int i10, @qd.l List<b> responseHeaders, boolean z10) {
                Intrinsics.p(responseHeaders, "responseHeaders");
                return true;
            }

            @Override // okhttp3.internal.http2.k
            public boolean c(int i10, @qd.l n source, int i11, boolean z10) throws IOException {
                Intrinsics.p(source, "source");
                source.skip(i11);
                return true;
            }

            @Override // okhttp3.internal.http2.k
            public void d(int i10, @qd.l okhttp3.internal.http2.a errorCode) {
                Intrinsics.p(errorCode, "errorCode");
            }
        }

        private a() {
        }
    }

    boolean a(int i10, @qd.l List<b> list);

    boolean b(int i10, @qd.l List<b> list, boolean z10);

    boolean c(int i10, @qd.l n nVar, int i11, boolean z10) throws IOException;

    void d(int i10, @qd.l okhttp3.internal.http2.a aVar);
}