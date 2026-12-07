package okhttp3.internal.http1;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.u;
import okio.n;
import qd.l;

/* JADX INFO: compiled from: HeadersReader.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u0000 \u00072\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010¨\u0006\u0012"}, d2 = {"Lokhttp3/internal/http1/a;", "", "Lokio/n;", "source", "<init>", "(Lokio/n;)V", "", "c", "()Ljava/lang/String;", "Lokhttp3/u;", "b", "()Lokhttp3/u;", "a", "Lokio/n;", "()Lokio/n;", "", "J", "headerLimit", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    public static final C1259a f115105c = new C1259a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f115106d = 262144;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final n f115107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f115108b;

    /* JADX INFO: renamed from: okhttp3.internal.http1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HeadersReader.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lokhttp3/internal/http1/a$a;", "", "<init>", "()V", "", "HEADER_LIMIT", "I", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C1259a {
        private C1259a() {
        }

        public C1259a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public a(@l n source) {
        Intrinsics.p(source, "source");
        this.f115107a = source;
        this.f115108b = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
    }

    @l
    public final n a() {
        return this.f115107a;
    }

    @l
    public final u b() throws IOException {
        u.a aVar = new u.a();
        while (true) {
            String strC = c();
            if (strC.length() == 0) {
                return aVar.i();
            }
            aVar.f(strC);
        }
    }

    @l
    public final String c() throws IOException {
        String strA3 = this.f115107a.a3(this.f115108b);
        this.f115108b -= (long) strA3.length();
        return strA3;
    }
}