package okhttp3.internal.connection;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: ConnectionSpecSelector.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017¨\u0006\u001b"}, d2 = {"Lokhttp3/internal/connection/b;", "", "", "Lokhttp3/l;", "connectionSpecs", "<init>", "(Ljava/util/List;)V", "Ljavax/net/ssl/SSLSocket;", "socket", "", "c", "(Ljavax/net/ssl/SSLSocket;)Z", "sslSocket", "a", "(Ljavax/net/ssl/SSLSocket;)Lokhttp3/l;", "Ljava/io/IOException;", "e", "b", "(Ljava/io/IOException;)Z", "Ljava/util/List;", "", "I", "nextModeIndex", "Z", "isFallbackPossible", "d", "isFallback", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final List<okhttp3.l> f114967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f114968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f114969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f114970d;

    public b(@l List<okhttp3.l> connectionSpecs) {
        Intrinsics.p(connectionSpecs, "connectionSpecs");
        this.f114967a = connectionSpecs;
    }

    private final boolean c(SSLSocket sSLSocket) {
        int size = this.f114967a.size();
        for (int i10 = this.f114968b; i10 < size; i10++) {
            if (this.f114967a.get(i10).h(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    @l
    public final okhttp3.l a(@l SSLSocket sslSocket) throws IOException {
        okhttp3.l lVar;
        Intrinsics.p(sslSocket, "sslSocket");
        int i10 = this.f114968b;
        int size = this.f114967a.size();
        while (true) {
            if (i10 >= size) {
                lVar = null;
                break;
            }
            lVar = this.f114967a.get(i10);
            if (lVar.h(sslSocket)) {
                this.f114968b = i10 + 1;
                break;
            }
            i10++;
        }
        if (lVar != null) {
            this.f114969c = c(sslSocket);
            lVar.f(sslSocket, this.f114970d);
            return lVar;
        }
        StringBuilder sb2 = new StringBuilder("Unable to find acceptable protocols. isFallback=");
        sb2.append(this.f114970d);
        sb2.append(", modes=");
        sb2.append(this.f114967a);
        sb2.append(", supported protocols=");
        String[] enabledProtocols = sslSocket.getEnabledProtocols();
        Intrinsics.m(enabledProtocols);
        String string = Arrays.toString(enabledProtocols);
        Intrinsics.o(string, "toString(this)");
        sb2.append(string);
        throw new UnknownServiceException(sb2.toString());
    }

    public final boolean b(@l IOException e10) {
        Intrinsics.p(e10, "e");
        this.f114970d = true;
        if (!this.f114969c || (e10 instanceof ProtocolException) || (e10 instanceof InterruptedIOException)) {
            return false;
        }
        return (((e10 instanceof SSLHandshakeException) && (e10.getCause() instanceof CertificateException)) || (e10 instanceof SSLPeerUnverifiedException) || !(e10 instanceof SSLException)) ? false : true;
    }
}