package com.squareup.okhttp.internal;

import com.squareup.okhttp.l;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: ConnectionSpecSelector.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<l> f94727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f94728b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f94729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f94730d;

    public a(List<l> list) {
        this.f94727a = list;
    }

    private boolean c(SSLSocket sSLSocket) {
        for (int i10 = this.f94728b; i10 < this.f94727a.size(); i10++) {
            if (this.f94727a.get(i10).g(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    public l a(SSLSocket sSLSocket) throws IOException {
        l lVar;
        int i10 = this.f94728b;
        int size = this.f94727a.size();
        while (true) {
            if (i10 >= size) {
                lVar = null;
                break;
            }
            lVar = this.f94727a.get(i10);
            if (lVar.g(sSLSocket)) {
                this.f94728b = i10 + 1;
                break;
            }
            i10++;
        }
        if (lVar != null) {
            this.f94729c = c(sSLSocket);
            d.f94785b.c(lVar, sSLSocket, this.f94730d);
            return lVar;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f94730d + ", modes=" + this.f94727a + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    public boolean b(IOException iOException) {
        this.f94730d = true;
        if (!this.f94729c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        boolean z10 = iOException instanceof SSLHandshakeException;
        if ((z10 && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        return z10 || (iOException instanceof SSLProtocolException);
    }
}