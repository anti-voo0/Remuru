package okhttp3.internal.connection;

import java.io.IOException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: RouteException.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR$\u0010\u000f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00038\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u000e\u0010\f¨\u0006\u0010"}, d2 = {"Lokhttp3/internal/connection/RouteException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Ljava/io/IOException;", "firstConnectException", "<init>", "(Ljava/io/IOException;)V", "e", "", "a", "Ljava/io/IOException;", "b", "()Ljava/io/IOException;", "<set-?>", "c", "lastConnectException", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RouteException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final IOException f114964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private IOException f114965b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RouteException(@l IOException firstConnectException) {
        super(firstConnectException);
        Intrinsics.p(firstConnectException, "firstConnectException");
        this.f114964a = firstConnectException;
        this.f114965b = firstConnectException;
    }

    public final void a(@l IOException e10) {
        Intrinsics.p(e10, "e");
        ExceptionsKt.a(this.f114964a, e10);
        this.f114965b = e10;
    }

    @l
    public final IOException b() {
        return this.f114964a;
    }

    @l
    public final IOException c() {
        return this.f114965b;
    }
}