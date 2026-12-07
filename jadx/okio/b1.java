package okio;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lokio/b1;", "Lokio/j;", "Ljava/net/Socket;", "socket", "<init>", "(Ljava/net/Socket;)V", "Ljava/io/IOException;", "cause", "C", "(Ljava/io/IOException;)Ljava/io/IOException;", "", "G", "()V", "u", "Ljava/net/Socket;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class b1 extends j {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final Socket f115721u;

    public b1(@qd.l Socket socket) {
        Intrinsics.p(socket, "socket");
        this.f115721u = socket;
    }

    @Override // okio.j
    @qd.l
    protected IOException C(@qd.m IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // okio.j
    protected void G() {
        try {
            this.f115721u.close();
        } catch (AssertionError e10) {
            if (!n0.j(e10)) {
                throw e10;
            }
            n0.f115903a.log(Level.WARNING, "Failed to close timed out socket " + this.f115721u, (Throwable) e10);
        } catch (Exception e11) {
            n0.f115903a.log(Level.WARNING, "Failed to close timed out socket " + this.f115721u, (Throwable) e11);
        }
    }
}